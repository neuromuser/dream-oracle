package com.neuromuser.dreamoracle.sound;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent MUSIC_DREAM_AERIE = registerSound("music.dreamoracle.dream_aerie");
    public static final SoundEvent MUSIC_DREAM_FLOATING = registerSound("music.dreamoracle.dream_floating");
    public static final SoundEvent MUSIC_DREAM_MEMORIES = registerSound("music.dreamoracle.dream_memories");
    public static final SoundEvent MUSIC_DREAM_MICE_ON_VENUS = registerSound("music.dreamoracle.dream_mice_on_venus");
    public static final SoundEvent MUSIC_DREAM_SUBWOOFER = registerSound("music.dreamoracle.dream_subwoofer");
    public static final SoundEvent MUSIC_DREAM_SWEDEN = registerSound("music.dreamoracle.dream_sweden");
    public static final SoundEvent MUSIC_DREAM_WET_HANDS = registerSound("music.dreamoracle.dream_wet_hands");
    
    public static final SoundEvent MUSIC_NIGHTMARE_11 = registerSound("music.dreamoracle.nightmare_11");
    public static final SoundEvent MUSIC_NIGHTMARE_13 = registerSound("music.dreamoracle.nightmare_13");
    public static final SoundEvent MUSIC_NIGHTMARE_5 = registerSound("music.dreamoracle.nightmare_5");
    public static final SoundEvent MUSIC_NIGHTMARE_ANCESTRY = registerSound("music.dreamoracle.nightmare_ancestry");
    public static final SoundEvent MUSIC_NIGHTMARE_STAL = registerSound("music.dreamoracle.nightmare_stal");

    private static SoundEvent registerSound(String id) {
        Identifier identifier = new Identifier("dream-oracle", id);
        return Registry.register(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    public static void initialize() {
    }
}