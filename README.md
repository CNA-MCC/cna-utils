# cna-utils
[![](https://jitpack.io/v/CNA-MCC/cna-utils.svg)](https://jitpack.io/#CNA-MCC/cna-utils)  
CNAサーバーで使う便利機能をまとめたSpigotライブラリプラグインです。
## ライブラリが提供する機能
- [パーミッションチェック+エラーメッセージ送信メソッド](#checkpermission)
- [アイテムIDやダメージ値、アイテム名、アイテム説明からアイテムを１行で作れるメソッド](#createitem)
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
