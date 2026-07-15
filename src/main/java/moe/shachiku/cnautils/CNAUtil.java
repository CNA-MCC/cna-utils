package moe.shachiku.cnautils;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.List;

public class CNAUtil extends JavaPlugin {

    private static CNAUtilMessages messages;
    private static CNAUtil instance;


    @Override
    public void onDisable() {
        super.onDisable();

        instance = null;
        messages = null;
    }


    @Override
    public void onEnable() {
        super.onEnable();

        saveDefaultConfig();
        messages = new CNAUtilMessages(this);
        instance = this;

        Bukkit.getPluginManager().registerEvents(new EventProcessor(), this);
    }


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        switch(command.getName().toLowerCase()) {

            case "cnautils": {
                if (checkPermission(sender, "cnautils.commands.cnautils")) {
                    if (args.length == 0) {
                        sendCnautilsHelp(sender);
                        return true;
                    }

                    switch(args[0]) {
                        case "help":
                            sendCnautilsHelp(sender);
                            break;
                        case "version":
                            sender.sendMessage(messages.getPrefix() + messages.getVersionMessage(this.getDescription().getVersion()));
                            break;
                        case "test": {
                            ItemListInventory ili = new ItemListInventory("ItemList");
//                            ili.addItem(new ItemStack(Material.WATER_BUCKET), e -> e.getWhoClicked().sendMessage("water"));
//                            ili.addItem(new ItemStack(Material.LAVA_BUCKET), e -> e.getWhoClicked().sendMessage("lava"));
                            Player player = (Player)sender;
//                            player.getInventory().forEach(item -> ili.addItem(item, e -> player.getInventory().addItem(new ItemStack(item))));
                            for(Material m : Material.values())
                                ili.addItem(new ItemStack(m));
                            ili.setPreHandler(e -> player.getInventory().addItem(e.getCurrentItem()));
                            ili.setCloseHandler(e -> e.getPlayer().sendMessage("clsoed"));
                            ili.open(player);
                            Bukkit.getScheduler().scheduleSyncDelayedTask(this, () -> ili.close(), 100);
                            break;
                        }
                        case "test2": {
                            ItemListInventory ili = new ItemListInventory("ItemList");
//                            ili.addItem(new ItemStack(Material.WATER_BUCKET), e -> e.getWhoClicked().sendMessage("water"));
//                            ili.addItem(new ItemStack(Material.LAVA_BUCKET), e -> e.getWhoClicked().sendMessage("lava"));
                            for(int i = 0 ; i < Integer.parseInt(args[1]) ; i++)
                                ili.addItem(createItem(Material.STONE, "アイテム" + i), e -> e.getWhoClicked().getInventory().addItem(e.getCurrentItem()));
                            Player player = (Player)sender;
//                            player.getInventory().forEach(item -> ili.addItem(item, e -> player.getInventory().addItem(new ItemStack(item))));
                            ili.setPreHandler(e -> player.getInventory().addItem(e.getCurrentItem()));
                            ili.open(player);
                            break;
                        }
                        case "test3": {
                            InventoryMenu menu = new InventoryMenu("menu", 27);
                            menu.setItem(10, new ItemStack(Material.WOODEN_PICKAXE), e -> e.getWhoClicked().sendMessage("木のピッケル"));
                            menu.setItem(13, new ItemStack(Material.IRON_PICKAXE), e -> e.getWhoClicked().sendMessage("鉄のピッケル"));
                            menu.setItem(16, new ItemStack(Material.NETHERITE_PICKAXE), e -> e.getWhoClicked().sendMessage("ネザライトピッケル"));
                            menu.setCloseHandler(e -> e.getPlayer().sendMessage("clsoed"));
                            menu.open((Player)sender);
                            break;
                        }
                        default:
                            sendCnautilsHelp(sender);
                            break;
                    }
                }
                return true;
            }

            default:
                return false;
        }
    }


    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        switch(command.getName().toLowerCase()) {
            case "cnautils" -> {
                if (args.length == 1)
                    return List.of("version", "help").stream().filter(s -> s.startsWith(args[0])).toList();
            }
        }
        return null;
    }


    private void sendCnautilsHelp(CommandSender sender) {
        sender.sendMessage(messages.getPrefix() + "\n" + messages.getCnautilsHelpMessage());
    }


    public CNAUtil getInstance() {
        return instance;
    }


    public static boolean checkPermission(CommandSender sender, String permission) {
        if (sender.hasPermission(permission)) {
            return true;
        } else {
            sender.sendMessage(messages.getPrefix() + messages.getNotEnoughPermissionMessage(permission));
            return false;
        }
    }


    public static ItemStack createItem(Material material, String name, String... lore) {
        return createItem(material, (short)0, name, lore);
    }


    public static ItemStack createItem(Material material, short damage, String name, String... lore) {
        ItemStack item = new ItemStack(material);
        item.setDurability(damage);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return item;
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        item.setItemMeta(meta);
        return item;
    }

}
