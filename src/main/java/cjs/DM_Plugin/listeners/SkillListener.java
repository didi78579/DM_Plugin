package cjs.DM_Plugin.listeners;

import cjs.DM_Plugin.skills.SkillManager;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class SkillListener implements Listener {

    private final SkillManager skillManager;

    public SkillListener(SkillManager skillManager) {
        this.skillManager = skillManager;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!event.getView().getTitle().equals("§4마피아 스킬")) return;

        event.setCancelled(true); // 아이템을 가져가지 못하게 막음

        Player player = (Player) event.getWhoClicked();
        ItemStack clickedItem = event.getCurrentItem();

        if (clickedItem == null || clickedItem.getType() == Material.AIR) return;

        player.closeInventory(); // 스킬 사용 후 GUI 닫기

        if (clickedItem.getType() == Material.COAL_BLOCK) {
            skillManager.useBlackoutSkill(player);
        } else if (clickedItem.getType() == Material.BLAZE_POWDER) {
            skillManager.useEnhanceSkill(player);
        } else if (clickedItem.getType() == Material.GHAST_TEAR) {
            // TODO: 고스트 스킬 구현
            player.sendMessage("§f[고스트] §7해당 스킬은 아직 구현되지 않았습니다.");
        }
    }
}