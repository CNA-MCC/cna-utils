package moe.shachiku.cnautils;

import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;

public class CNAUtilMessages {

    private CNAUtil plugin;

    private String prefix;
    private String notEnoughPermissionMessage;
    private String cnautilsHelpMessage;
    private String versionMessage;


    CNAUtilMessages(CNAUtil plugin) {
        this.plugin = plugin;

        reloadMessages();
    }


    public void reloadMessages() {
        ConfigurationSection msgsSection = plugin.getConfig().getConfigurationSection("messages");

        prefix = get("plugin-prefix");
        notEnoughPermissionMessage = get("not-enough-permission");
        cnautilsHelpMessage = get("cnautils-help-message");
        versionMessage = get("version-message");
    }


    private String get(String key) {
        return ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("messages." + key));
    }


    public String getPrefix() {
        return prefix;
    }


    public String getNotEnoughPermissionMessage(String permission) {
        return notEnoughPermissionMessage.replace("${permission}", permission);
    }


    public String getCnautilsHelpMessage() {
        return cnautilsHelpMessage;
    }


    public String getVersionMessage(String version) {
        return versionMessage.replace("${version}", version);
    }

}
