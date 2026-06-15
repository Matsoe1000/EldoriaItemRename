package Dev.Mats.eldoriaItemRename;

import Dev.Mats.eldoriaItemRename.commands.ItemRenameCommand;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public final class EldoriaItemRename extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("rename").setExecutor((CommandExecutor) new ItemRenameCommand());
            }

    @Override
    public void onDisable() {
    }
}
