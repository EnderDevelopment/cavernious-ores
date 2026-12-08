package com.example.oreboost;

import net.fabricmc.api.ModInitializer;

/**
 * OreBoost World. The gameplay changes ship as vanilla worldgen JSON
 * overrides under {@code data/minecraft/} inside this jar: boosted ore
 * veins, deeper/taller cave carvers and an expanded overworld height.
 * Nothing needs to be registered in code.
 */
public class OreBoostMod implements ModInitializer {
    public static final String MOD_ID = "oreboost";

    @Override
    public void onInitialize() {
    }
}
