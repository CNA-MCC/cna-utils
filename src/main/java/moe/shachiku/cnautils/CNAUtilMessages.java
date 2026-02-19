package moe.shachiku.cnautils;

import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;

public class CNAUtilMessages {

    private CNAUtil plugin;

    private String prefix;
    private String notEnoughPermissionMessage;


    CNAUtilMessages(CNAUtil plugin) {
        this.plugin = plugin;

        reloadMessages();
    }


    public void reloadMessages() {
        ConfigurationSection msgsSection = plugin.getConfig().getConfigurationSection("messages");

        prefix = ChatColor.translateAlternateColorCodes('&', msgsSection.getString("plugin-prefix"));
        notEnoughPermissionMessage = ChatColor.translateAlternateColorCodes('&', msgsSection.getString("not-enough-permission"));
    }


    public String getPrefix() {
        return prefix;
    }


    public String getNotEnoughPermissionMessage(String permission) {
        return notEnoughPermissionMessage.replace("${permission}", permission);
    }

}
