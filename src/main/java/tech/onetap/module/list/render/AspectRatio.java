package tech.onetap.module.list.render;

import tech.onetap.module.Module;
import tech.onetap.module.ModuleCategory;
import tech.onetap.module.ModuleInformation;
import tech.onetap.module.settings.SliderSetting;
import tech.onetap.util.base.Instance;

@ModuleInformation(moduleName = "Aspect Ratio", moduleDesc = "Соотношение сторон", moduleCategory = ModuleCategory.RENDER)
public class AspectRatio extends Module {

    public final SliderSetting multiplier = new SliderSetting("Множитель", 1.33f, 1.0f, 2.5f, 0.01f);

    public float getAspectMultiplier() {
        return multiplier.getFloatValue();
    }

    public static AspectRatio getInstance() {
        return Instance.get(AspectRatio.class);
    }

}
