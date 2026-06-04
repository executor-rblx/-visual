package tech.onetap.module.list.player;

import tech.onetap.module.Module;
import tech.onetap.module.ModuleCategory;
import tech.onetap.module.ModuleInformation;
import tech.onetap.module.settings.SliderSetting;

@ModuleInformation(moduleName = "Item Scroller", moduleDesc = "Шифт+ЛКМ+вод по предметам", moduleCategory = ModuleCategory.PLAYER)
public class ItemScroller extends Module {

    private final SliderSetting delaySetting = new SliderSetting("Задержка", 0.0f, 0.0f, 150.0f, 1.0f);

    public long getDelay() {
        return (long) delaySetting.getFloatValue();
    }
}
