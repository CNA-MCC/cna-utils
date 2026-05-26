package moe.shachiku.cnautils;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;

public class EventProcessor implements Listener {


    public EventProcessor() {

    }


    @EventHandler
    public void onInventoryClicked(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player))
            return;

        Inventory inv = event.getInventory();
        Inventory clickedInv = event.getClickedInventory();

        //クリックされたものがインベントリ枠外ではない場合 & クリックされたインベントリがプレーヤーインベントリではない場合
        if (clickedInv != null && clickedInv == inv) {
            boolean cancelled = true;
            switch(inv.getHolder()) {
                case ItemListInventory ili -> ili.fireItemHandler(event);
                case InventoryMenu menu -> menu.fireItemHandler(event);
                case null, default -> cancelled = false;
            }
            event.setCancelled(cancelled);
        }
    }


    @EventHandler
    public void onInventoryClosed(InventoryCloseEvent event) {
        Inventory inv = event.getInventory();

        switch(inv.getHolder()) {
            case ItemListInventory ili -> ili.fireCloseHandler(event);
            case InventoryMenu menu -> menu.fireCloseHandler(event);
            case null, default -> {}
        }

    }

}
