package moe.shachiku.cnautils;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class CNAUtil extends JavaPlugin {

    private static CNAUtilMessages messages;


    @Override
    public void onDisable() {
        super.onDisable();

        messages = null;
    }


    @Override
    public void onEnable() {
        super.onEnable();

        saveDefaultConfig();
        messages = new CNAUtilMessages(this);
    }


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        switch(command.getName().toLowerCase()) {
            case "cnautils": {
                if (checkPermission(sender, "cnautils.commands.cnautils")) {

                }
                return true;
            }
            default:
                return false;
        }
    }


    public static boolean checkPermission(CommandSender sender, String permission) {
        if (sender.hasPermission(permission)) {
            return true;
        } else {
            sender.sendMessage(messages.getPrefix() + messages.getNotEnoughPermissionMessage(permission));
            return false;
        }
    }

}
