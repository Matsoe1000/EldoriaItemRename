package Dev.Mats.eldoriaItemRename.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemRenameCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Dit command is alleen voor spelers!");
            return true;
        }

        Player p = (Player) sender;

        if (!p.hasPermission("itemrename.use")) {
            p.sendMessage(ChatColor.RED + "Je hebt geen permissie om dit te gebruiken!");
            return true;
        }

        if (args.length == 0) {
            p.sendMessage(ChatColor.RED + "Gebruik: /rename <naam>");
            return true;
        }

        ItemStack item = p.getInventory().getItemInMainHand();

        if (item == null || item.getType().isAir()) {
            p.sendMessage(ChatColor.RED + "Je moet een item in je hand hebben.");
            return true;
        }

        String newName = ChatColor.translateAlternateColorCodes('&', String.join(" ", args));

        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(newName);
        item.setItemMeta(meta);

        p.sendMessage(ChatColor.GREEN + "Itemnaam aangepast naar: " + newName);
        return true;
    }
}
