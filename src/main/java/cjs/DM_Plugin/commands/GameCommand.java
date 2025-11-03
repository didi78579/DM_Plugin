package cjs.DM_Plugin.commands;

import cjs.DM_Plugin.game.GameManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GameCommand implements CommandExecutor {

    private final GameManager gameManager;

    public GameCommand(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("이 명령어는 플레이어만 사용할 수 있습니다.");
            return true;
        }

        if (args.length > 0 && args[0].equalsIgnoreCase("start")) {
            // OP 권한을 가진 사람만 시작할 수 있도록 설정
            if (sender.isOp()) {
                gameManager.startGame();
            } else {
                sender.sendMessage("§c[알림] §f이 명령어를 사용할 권한이 없습니다.");
            }
            return true;
        }
        return false;
    }
}