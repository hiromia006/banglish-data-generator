package com.banglish.data.generator;

import com.banglish.data.generator.model.Language;

import java.util.Random;

/**
 * Convenience entry point for direct Bengali Unicode script (বাংলা) data generation.
 * <p>
 * Equivalent to calling {@link BanglishGenerator#getBanglaInstance()} or
 * {@link BanglishGenerator#getInstance(Language)} with {@link Language#BANGLA}.
 *
 * <pre>{@code
 * Banglish bangla = BanglaGenerator.getInstance();
 * String sentence = bangla.getSentence();   // e.g. "আমি আজকে অফিসে যাব।"
 * String name     = bangla.getName();       // e.g. "তানভীর আহমেদ"
 * String district = bangla.getDistrict();   // e.g. "ঢাকা"
 * }</pre>
 */
public class BanglaGenerator extends BanglishGenerator {

    private static final BanglaGenerator DEFAULT_INSTANCE = new BanglaGenerator();

    /**
     * Returns the shared, thread-safe default instance configured for direct Bangla script.
     *
     * @return the default BanglaGenerator instance
     */
    public static Banglish getInstance() {
        return DEFAULT_INSTANCE;
    }

    /**
     * Creates a new deterministic Bangla-mode generator seeded with the given value.
     *
     * @param seed initial seed for reproducibility
     * @return a new deterministic BanglaGenerator instance
     */
    public static Banglish getInstance(long seed) {
        return new BanglaGenerator(seed);
    }

    /**
     * Constructs a new BanglaGenerator using a default {@link Random}.
     */
    public BanglaGenerator() {
        super(Language.BANGLA);
    }

    /**
     * Constructs a new BanglaGenerator seeded with the specified value.
     *
     * @param seed random seed
     */
    public BanglaGenerator(long seed) {
        super(Language.BANGLA, seed);
    }

    /**
     * Constructs a new BanglaGenerator using the provided {@link Random} instance.
     *
     * @param random random source
     */
    public BanglaGenerator(Random random) {
        super(Language.BANGLA, random);
    }
}
