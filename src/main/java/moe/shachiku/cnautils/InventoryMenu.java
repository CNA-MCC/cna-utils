package moe.shachiku.cnautils;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class InventoryMenu implements InventoryHolder {

    private Inventory inv;
    private List<Consumer<InventoryClickEvent>> handlers;
    private Consumer<InventoryClickEvent> preHandler, postHandler;
    private Consumer<InventoryCloseEvent> closeHandler;


    public InventoryMenu(String title, int size) {
        this.inv = Bukkit.createInventory(this, size, title);
        this.handlers = new ArrayList<>(Collections.nCopies(size, null));
    }


    public void setItem(int index, ItemStack item) {
        setItem(index, item, null);
    }


    public void setItem(int index, ItemStack item, Consumer<InventoryClickEvent> handler) {
        inv.setItem(index, item);
        handlers.set(index, handler);
    }


    public void fireItemHandler(InventoryClickEvent event) {
        Consumer<InventoryClickEvent> handler;

        if (event.getSlot() < 45 && preHandler != null)
            preHandler.accept(event);

        if (event.getCurrentItem() != null && (handler = handlers.get(event.getSlot())) != null)
            handler.accept(event);

        if (event.getSlot() < 45 && postHandler != null)
            postHandler.accept(event);
    }


    public void fireCloseHandler(InventoryCloseEvent event) {
        if (closeHandler != null)
            closeHandler.accept(event);
    }


    /**
     * クリック時にアイテムが持つイベントハンドラが実行される前に実行される、インベントリ共通のハンドラを設定します。
     * @param preHandler
     */
    public void setPreHandler(Consumer<InventoryClickEvent> preHandler) {
        this.preHandler = preHandler;
    }


    /**
     * クリック時にアイテムが持つイベントハンドラが実行された後に実行される、インベントリ共通のハンドラを設定します。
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


    public void open(Player player) {
        player.openInventory(inv);
    }


    public void close() {
        List.copyOf(inv.getViewers()).forEach(human -> human.closeInventory());
    }


    @Override
    public Inventory getInventory() {
        return inv;
    }
}
