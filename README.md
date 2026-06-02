# cna-utils
[![](https://jitpack.io/v/CNA-MCC/cna-utils.svg)](https://jitpack.io/#CNA-MCC/cna-utils)  
CNAサーバーで使う便利機能をまとめたSpigotライブラリプラグインです。
## ライブラリが提供する機能
- [パーミッションチェック+エラーメッセージ送信メソッド](#checkpermission)
- [アイテムIDやダメージ値、アイテム名、アイテム説明からアイテムを１行で作れるメソッド](#createitem)
- [ItemStackのリストを、インベントリで一覧表示するクラス](#itemlistinventory)
- [ItemStackごとにクリック時の処理を紐づけたインベントリを作れるクラス](#inventorymenu)
## ライブラリの利用方法
`pom.xml`の`<project>`配下に以下を追加してください。
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```
```xml
<dependencies>
    <dependency>
        <groupId>com.github.CNA-MCC</groupId>
        <artifactId>cna-utils</artifactId>
        <version>1.1.0</version>
    </dependency>
</dependencies>
```
## ビルド方法
以下のコマンドを実行すると、`target/cna-utils-<バージョン>.jar`のようなファイルが生成されます。
```
mvn package
```
# 使用例
## checkPermission()
パーミッションをチェックし、権限がない場合はメッセージを表示しfalseが、権限がある場合はメッセージは表示せずtrueを返します。
#### public static boolean checkPermission(CommandSender sender, String permission)
```java
@Override
public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
    if (command.getName().equalsIgnoreCase("example") && CNAUtils.checkPermission(sender, "cnautils.commands.example"))
        sender.sendMessage("Hello World");
}
```
## createItem()
アイテムの種類、ダメージ値、アイテム名、アイテム説明を指定して、１行でアイテムを作成できます。
#### public static ItemStack createItem(Material material, String name, String... lore)
```java
CNAUtils.createItem(Material.STONE, "とても強い石", "絶対に壊されない強い意思を持っている。");
```
#### public static ItemStack createItem(Material material, short damage, String name, String... lore)
```java
CNAUtils.createItem(Material.DIAMOND_PICKAXE, "とても強いダイヤピッケル", "絶対に何でも破壊する強い意思を持っている。");
```
## ItemListInventory
ItemStackをリスト表示するインベントリを簡単に作成できます。  
1ページ45アイテムまで表示でき、それ以上は複数のページに分けられます。  
1インスタンスで、同時に開けるのは1プレーヤーのみです。    
アイテムクリック時、  
1. setPostHandler()で指定した処理
2. addItem()やsetItemHandler()で指定したアイテムの個別の処理
3. setPostHandler()で指定した処理

の順で実行されます。 
#### public ItemListInventory(String title)
コンストラクタ。インベントリのタイトルを指定して、ItemListInventoryを作成します。
#### public void setPreHandler(Consumer<InventoryClickEvent> preHandler)
アイテムクリック時、アイテム個別の処理が実行される前に実行される共通の処理を指定します。
#### public void setPostHandler(Consumer<InventoryClickEvent> postHandler)
アイテムクリック時、アイテム個別の処理が実行された後に実行される共通の処理を指定します。
#### public void setCloseHandler(Consumer<InventoryCloseEvent> closeHandler)
インベントリが閉じられた時に実行する処理が実行されます。
#### public void addItem(ItemStack item)
リストにアイテムを追加します。アイテム個別の処理はありません。
#### public void addAllItems(Collection<ItemStack> items)
リストにアイテムをリストで追加します。アイテム個別の処理はありません。
#### public void addItem(ItemStack item, Consumer<InventoryClickEvent> handler)
リストにアイテムをクリック時の処理とともに追加します。
#### public void removeItem(ItemStack item)
リストからアイテムを削除します。
#### public Consumer<InventoryClickEvent> getItemHandler(ItemStack item)
アイテムに紐づいている個別処理を取得します。
#### public void setItemHandler(ItemStack item, Consumer<InventoryClickEvent> handler)
アイテムにクリック時の個別処理を設定します。元の処理があった場合は新たな処理に上書きされます。nullを指定すると削除できます。
#### public boolean contains(ItemStack item)
リストにアイテムが含まれているか確認します。
#### public void changePage(int page)
ページを強制的に変更します。
#### public void open(Player player)
指定したプレーヤーにインベントリを表示します。

```java
ItemListInventory ili = new ItemListInventory("ItemList");
ili.addItem(new ItemStack(Material.WATER_BUCKET), e -> e.getWhoClicked().sendMessage("つめた～い"));
ili.addItem(new ItemStack(Material.LAVA_BUCKET), e -> e.getWhoClicked().sendMessage("(感覚が消えて)つめた～い"));
for(Material m : Material.values())
    ili.addItem(new ItemStack(m));
ili.setPreHandler(e -> player.getInventory().addItem(e.getCurrentItem()));
ili.setCloseHandler(e -> e.getPlayer().sendMessage("clsoed"));
ili.open(player);
```
