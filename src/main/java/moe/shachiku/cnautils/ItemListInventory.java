package moe.shachiku.cnautils;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.function.Consumer;

public class ItemListInventory implements InventoryHolder {

    private String title;
    private Inventory inv;
    private List<ItemStack> items;
    private Map<ItemStack, Consumer<InventoryClickEvent>> handlers;
    private Consumer<InventoryClickEvent> preHandler, postHandler;
    private Consumer<InventoryCloseEvent> closeHandler;


    public ItemListInventory(String title) {
        inv = Bukkit.createInventory(this, 54, title);
        items = new ArrayList<>();
        handlers = new HashMap<>();
    }


    public void fireItemHandler(InventoryClickEvent event) {
        Consumer<InventoryClickEvent> handler;

        if (event.getSlot() < 45 && preHandler != null)
            preHandler.accept(event);

        if (event.getCurrentItem() != null && (handler = handlers.get(event.getCurrentItem())) != null)
            handler.accept(event);

        if (event.getSlot() < 45 && postHandler != null)
            postHandler.accept(event);
    }


    public void fireCloseHandler(InventoryCloseEvent event) {
        if (closeHandler != null)
            closeHandler.accept(event);
    }


    /**
     * クリック時にアイテムが持つイベントハンドラが実行される前に実行される、インベントリ共通のハンドラを設定できます。
     * @param preHandler
     */
    public void setPreHandler(Consumer<InventoryClickEvent> preHandler) {
        this.preHandler = preHandler;
    }


    /**
     * クリック時にアイテムが持つイベントハンドラが実行された後に実行される、インベントリ共通のハンドラを設定できます。
     * @param postHandler
     */
    public void setPostHandler(Consumer<InventoryClickEvent> postHandler) {
        this.postHandler = postHandler;
    }


    /**
     * インベントリが閉じられた時に実行されるハンドラを設定します。
     * @param closeHandler
     */
    public void setCloseHandler(Consumer<InventoryCloseEvent> closeHandler) {
        this.closeHandler = closeHandler;
    }


    public void addItem(ItemStack item) {
        items.add(item);
    }


    public void addAllItems(Collection<ItemStack> items) {
        items.addAll(items);
    }


    /**
     * 同一ItemStackをaddした場合、別のhandlerを割り当てることはできません。
     * 別の処理を割り当てたい場合は、
     * @param item
     * @param handler
     */
    public void addItem(ItemStack item, Consumer<InventoryClickEvent> handler) {
        items.add(item);
    }


    public void removeItem(ItemStack item) {
        items.remove(item);
        handlers.remove(item);
    }


    public Consumer<InventoryClickEvent> getItemHandler(ItemStack item) {
        return handlers.get(item);
    }


    public void setItemHandler(ItemStack item, Consumer<InventoryClickEvent> handler) {
        handlers.put(item, handler);
    }


    public boolean contains(ItemStack item) {
        return items.contains(item);
    }


    public void changePage(int page) {
        for (int i = 0; i < 45; i++) {
            int index = (page - 1) * 45 + i;
            if (items.size() <= index)
                inv.setItem(i, null);
            else
                inv.setItem(i, items.get(index));
        }

        int nPages = (int)Math.ceil(items.size() / 45.0);
        //TODO: 前のページへ　や　次のページへ　のフォーマットをconfigurableにする
        if (page > 1)
            setItem(CNAUtil.createItem(Material.RED_STAINED_GLASS_PANE, "§e(" + (page - 1) + "/" + nPages + ") §c前のページへ"), e -> {
                handlers.remove(e.getCurrentItem());
                changePage(page - 1);
            }, 45);
        else
            inv.setItem(45, null);

        if (page < nPages)
            setItem(CNAUtil.createItem(Material.LIME_STAINED_GLASS_PANE, "§e(" + (page + 1) + "/" + nPages + ") §a次のページへ"), e -> {
                handlers.remove(e.getCurrentItem());
                changePage(page + 1);
            }, 53);
        else
            inv.setItem(53, null);

        for(int i = 0 ; i < 7 ; i++) {
            float from = i / 7.0f, to = (i + 1) / 7.0f;
            final float percentage = (float)page / nPages;

            int fromPage = (int)(from * nPages) + 1;
            if (from <= percentage && percentage <= to) {
                setItem(CNAUtil.createItem(Material.LIGHT_BLUE_STAINED_GLASS_PANE, "§e" + fromPage + "ページ目へ"), e -> changePage(fromPage), 46 + i);
            } else {
                setItem(CNAUtil.createItem(Material.GRAY_STAINED_GLASS_PANE, "§e" + fromPage + "ページ目へ"), e -> changePage(fromPage), 46 + i);
            }
        }
    }


    private void setItem(ItemStack item, Consumer<InventoryClickEvent> handler, int slot) {
        inv.setItem(slot, item);
        handlers.put(item, handler);
    }


    public void open(Player player) {
        player.openInventory(inv);
        changePage(1);
    }


    public void close() {
        List.copyOf(inv.getViewers()).forEach(human -> human.closeInventory());
    }


    @Override
    public Inventory getInventory() {
        return inv;
    }
}
