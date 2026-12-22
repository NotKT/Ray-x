package com.xraymod.client.config;

public class UtilityConfig {
    public boolean flyEnabled = false;
    public float flySpeed = 0.05f;
    public String flyModule = "Vanilla"; // Vanilla, Elytra, Jetpack, Glide

    public boolean fastBreakEnabled = false;
    public int fastBreakSpeed = 3; // block-breaking updates per tick (1 = vanilla)

    public boolean reachEnabled = false;
    public float reachDistance = 6.0f; // vanilla block reach is 4.5
}
