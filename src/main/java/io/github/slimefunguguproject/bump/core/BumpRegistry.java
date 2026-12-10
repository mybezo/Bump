package io.github.slimefunguguproject.bump.core;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

import io.github.slimefunguguproject.bump.api.appraise.AppraiseType;

import net.guizhanss.guizhanlib.slimefun.addon.AddonConfig;

import lombok.Getter;
import lombok.Setter;

/**
 * This class holds {@link Map Maps} and {@link List Lists} related to Bump.
 *
 * @author ybw0014
 */
public final class BumpRegistry {
    // config
    @Getter
    private final AddonConfig config;

    // appraise
    @Getter
    private final Map<NamespacedKey, AppraiseType> appraiseTypeKeys = new HashMap<>();
    @Getter
    // in registration order: the first one is the default type of the appraisal instrument
    private final Set<AppraiseType> appraiseTypes = new LinkedHashSet<>();
    @Getter
    // highest threshold first: the first one that the result reaches decides the stars
    private final Map<Byte, Byte> starThresholds = new TreeMap<>(Comparator.reverseOrder());

    // language
    @Getter
    @Setter
    private String language;

    @ParametersAreNonnullByDefault
    public BumpRegistry(JavaPlugin plugin, AddonConfig config) {
        this.config = config;
    }
}
