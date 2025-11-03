package cjs.DM_Plugin.listeners;

import cjs.DM_Plugin.game.GameManager;
import org.bukkit.GameMode;
import org.bukkit.advancement.Advancement;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerAdvancementDoneEvent;

public class GameRuleListener implements Listener {

    private final GameManager gameManager;

    public GameRuleListener(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    /**
     * 게임 중 채팅을 관리합니다.
     * - 생존자는 채팅을 볼 수 없습니다. (보이스 채팅 사용 유도)
     * - 관전자는 관전자끼리만 채팅이 가능합니다.
     */
    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        if (!gameManager.isGameRunning()) return;

        Player sender = event.getPlayer();

        // 모든 수신인 목록에서 조건에 맞지 않는 플레이어를 제거
        event.getRecipients().removeIf(recipient -> {
            // 보낸 사람이 관전자일 경우, 받는 사람도 관전자여야만 함
            if (sender.getGameMode() == GameMode.SPECTATOR) {
                return recipient.getGameMode() != GameMode.SPECTATOR;
            }
            // 보낸 사람이 생존자일 경우, 아무도 채팅을 볼 수 없음 (자기 자신 포함)
            return true;
        });
    }

    /**
     * 게임 중 도전과제 달성 메시지를 숨깁니다.
     */
    @EventHandler
    public void onAdvancement(PlayerAdvancementDoneEvent event) {
        if (!gameManager.isGameRunning()) return;

        Advancement advancement = event.getAdvancement();
        // 화면에 표시되는 도전과제(스토리 진행 등)만 메시지를 숨김
        if (advancement.getDisplay() != null && advancement.getDisplay().shouldAnnounceToChat()) {
            event.setMessage(null);
        }
    }
}