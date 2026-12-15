package com.github.thedeathlycow.scorchful.registry;

import com.github.thedeathlycow.scorchful.Scorchful;
import com.google.common.collect.ImmutableSet;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.world.poi.ExtendPoiTypesEvent;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Stream;

public final class SPointsOfInterest {
    public static final Set<BlockState> SAND_CAULDRONS = Stream.of(
                    SBlocks.SAND_CAULDRON,
                    SBlocks.RED_SAND_CAULDRON
            )
            .flatMap(block -> block.getStateDefinition().getPossibleStates().stream())
            .collect(ImmutableSet.toImmutableSet());

    private static final Set<BlockState> EXTRA_LEATHERWORKER_STATES = new LinkedHashSet<>();

    public static void addLeatherworkerStates(Set<BlockState> states) {
        EXTRA_LEATHERWORKER_STATES.addAll(states);
    }

    public static void extendPoiTypes(ExtendPoiTypesEvent event) {
        Scorchful.LOGGER.debug("Initialized Scorchful POIs");
        event.addStatesToPoi(PoiTypes.LEATHERWORKER, SAND_CAULDRONS);
        if (!EXTRA_LEATHERWORKER_STATES.isEmpty()) {
            event.addStatesToPoi(PoiTypes.LEATHERWORKER, EXTRA_LEATHERWORKER_STATES);
        }
    }

    private SPointsOfInterest() {

    }

}
