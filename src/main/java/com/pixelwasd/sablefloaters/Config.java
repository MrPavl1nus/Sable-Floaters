package com.pixelwasd.sablefloaters;

import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
        private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

        public static final ModConfigSpec.DoubleValue FLOATER_FORCE = BUILDER
                .comment("A floater force multiplier. Set is CAREFULLY")
                .translation("sablefloaters.config.floater_force")
                .defineInRange("floaterForce", 1, 0, Double.MAX_VALUE);

        public static final ModConfigSpec.DoubleValue BUNDLE_FLOATER_FORCE = BUILDER
                .comment("A floater bundle force multiplier. Set is CAREFULLY")
                .translation("sablefloaters.config.bundle_floater_force")
                .defineInRange("bundleFloaterForce", 1, 0, Double.MAX_VALUE);

        public static final ModConfigSpec.DoubleValue REINFORCED_FLOATER_FORCE = BUILDER
                .comment("A reinforced floater force multiplier. Set is CAREFULLY")
                .translation("sablefloaters.config.reinforced_floater_force")
                .defineInRange("reinforcedFloaterForce", 1, 0, Double.MAX_VALUE);

        public static final ModConfigSpec.DoubleValue FLOATER_MAX_LOAD = BUILDER
                .comment("A floater's max value of load")
                .translation("sablefloaters.config.floater_max_load")
                .defineInRange("floaterMaxLoad", 10, 0, Double.MAX_VALUE);

        public static final ModConfigSpec.BooleanValue LOGGING = BUILDER
                .comment("logging(for debug only)")
                .translation("sablefloaters.config.logging")
                .define("logging", false);

        public static final ModConfigSpec.DoubleValue DEPTH_OFFSET = BUILDER
                .comment("A offset for calculation depth of block")
                .translation("sablefloaters.config.depthOffset")
                .defineInRange("depthOffset", 0.0, -0.5, 0.5);

        static final ModConfigSpec SPEC = BUILDER.build();
}
