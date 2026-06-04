package tech.onetap.module.list.render;

import com.google.common.eventbus.Subscribe;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import tech.onetap.event.list.EventAttack;
import tech.onetap.module.Module;
import tech.onetap.module.ModuleCategory;
import tech.onetap.module.ModuleInformation;
import tech.onetap.module.settings.BooleanSetting;
import tech.onetap.module.settings.ModeSetting;
import tech.onetap.module.settings.SliderSetting;

import java.util.HashMap;
import java.util.Map;

@ModuleInformation(moduleName = "Hit Sounds", moduleDesc = "Звук при ударе по entity", moduleCategory = ModuleCategory.RENDER)
public class HitSounds extends Module {

    private static final Map<String, SoundEvent> SOUNDS = new HashMap<>();

    public static void registerSounds() {
        String[] names = {"get", "magic", "magic_pok", "pok", "run"};
        for (String name : names) {
            Identifier id = Identifier.of("mre", name);
            SoundEvent event = SoundEvent.of(id);
            Registry.register(Registries.SOUND_EVENT, id, event);
            SOUNDS.put(name, event);
        }
    }

    private final ModeSetting soundMode = new ModeSetting("Звук", "get",
            "get", "magic", "magic_pok", "pok", "run");

    private final SliderSetting volume = new SliderSetting("Громкость", 1.0, 0.0, 2.0, 0.1);

    private final BooleanSetting critOnly = new BooleanSetting("Только крит", false);

    @Subscribe
    private void onAttack(EventAttack e) {
        if (mc.player == null) return;
        if (!e.isCrit() && critOnly.getValue()) return;

        SoundEvent sound = SOUNDS.get(soundMode.getValue());
        if (sound == null) return;
        mc.getSoundManager().play(PositionedSoundInstance.master(sound, 1.0f, volume.getFloatValue()));
    }
}
