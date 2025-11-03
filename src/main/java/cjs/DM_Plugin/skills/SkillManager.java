package cjs.DM_Plugin.skills;

import cjs.DM_Plugin.DM_Plugin;
import cjs.DM_Plugin.game.GameManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SkillManager {

    private final GameManager gameManager;
    private final Map<UUID, Long> blackoutCooldowns = new HashMap<>();
    private final Map<UUID, Long> enhanceCooldowns = new HashMap<>();

    public SkillManager(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    public boolean useBlackoutSkill(Player mafia) {
        if (isOnCooldown(mafia, blackoutCooldowns, 300)) return false;

        // 마피아가 아닌 모든 플레이어에게 어둠 효과 부여
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (!gameManager.isMafia(player)) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, 200, 0)); // 10초
                player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 200, 0)); // 10초
            }
        }
        mafia.sendMessage("§8[암전] §f스킬을 사용했습니다.");
        setCooldown(mafia, blackoutCooldowns);
        return true;
    }

    public boolean useEnhanceSkill(Player mafia) {
        if (isOnCooldown(mafia, enhanceCooldowns, 120)) return false;

        mafia.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 200, 0)); // 신속1 10초
        mafia.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, 200, 0)); // 힘1 10초
        mafia.sendMessage("§6[강화] §f스킬을 사용했습니다.");
        setCooldown(mafia, enhanceCooldowns);
        return true;
    }

    private boolean isOnCooldown(Player player, Map<UUID, Long> cooldowns, int coolTimeSeconds) {
        if (cooldowns.containsKey(player.getUniqueId())) {
            long secondsLeft = ((cooldowns.get(player.getUniqueId()) / 1000) + coolTimeSeconds) - (System.currentTimeMillis() / 1000);
            if (secondsLeft > 0) {
                player.sendMessage("§c아직 스킬을 사용할 수 없습니다. (" + secondsLeft + "초 남음)");
                return true;
            }
        }
        return false;
    }

    private void setCooldown(Player player, Map<UUID, Long> cooldowns) {
        cooldowns.put(player.getUniqueId(), System.currentTimeMillis());
    }
}