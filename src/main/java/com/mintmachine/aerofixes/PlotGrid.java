package com.mintmachine.aerofixes;

import dev.ryanhcode.sable.Sable;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

/** Sable's plot grid: the far-off area (about 20 million blocks out) where ships keep their blocks. */
final class PlotGrid {
    private PlotGrid() {}

    /** Whether the block column at x, z is in the plot grid of {@code level}. */
    static boolean contains(Level level, double x, double z) {
        return Sable.HELPER.isInPlotGrid(level, Mth.floor(x) >> 4, Mth.floor(z) >> 4);
    }
}
