package com.banglish.data.generator;

import com.banglish.data.generator.data.BanglaWords;
import com.banglish.data.generator.data.BanglishWords;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Generator for synthetic Banglish (Romanized Bengali) and direct Bengali Unicode (বাংলা)
 * words, sentences, titles, and paragraphs.
 * <p>
 * Note: Generated text is synthetic test data designed for QA testing, mock
 * generation, and database seeding, and may not always reflect formal grammar.
 */
public class TextGenerator {

    private final Random random;

    /**
     * Constructs a TextGenerator with a specific random number generator.
     *
     * @param random random source
     */
    public TextGenerator(Random random) {
        this.random = Objects.requireNonNull(random, "Random generator must not be null");
    }

    // =========================================================================
    // Banglish Text Generation
    // =========================================================================

    /**
     * Generates a single random Banglish word.
     *
     * @return a Banglish word in lower case
     */
    public String getWord() {
        return pickRandom(BanglishWords.VOCABULARY);
    }

    /**
     * Generates a space-separated string of between {@code min} and {@code max} Banglish words.
     * Avoids immediate consecutive word repetition.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return space-separated Banglish words
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getWords(int min, int max) {
        return generateWordSequence(min, max, "words", BanglishWords.VOCABULARY, false);
    }

    /**
     * Generates a single readable Banglish sentence starting with a capital letter
     * and ending with proper punctuation.
     *
     * @return a single Banglish sentence
     */
    public String getSentence() {
        return generateSentence(BanglishWords.VOCABULARY, BanglishWords.SENTENCE_TEMPLATES, false);
    }

    /**
     * Generates between {@code min} and {@code max} Banglish sentences, separated by a single space.
     *
     * @param min minimum number of sentences (must be &ge; 0)
     * @param max maximum number of sentences (must be &ge; min)
     * @return space-separated sentences
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getSentences(int min, int max) {
        return generateSentenceSequence(min, max, this::getSentence);
    }

    /**
     * Generates a single paragraph consisting of 3 to 6 Banglish sentences.
     *
     * @return a Banglish paragraph
     */
    public String getParagraph() {
        return getSentences(3, 6);
    }

    /**
     * Generates between {@code min} and {@code max} Banglish paragraphs separated by double newlines.
     *
     * @param min minimum number of paragraphs (must be &ge; 0)
     * @param max maximum number of paragraphs (must be &ge; min)
     * @return paragraphs separated by {@code \n\n}
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getParagraphs(int min, int max) {
        return generateParagraphSequence(min, max, this::getParagraph);
    }

    /**
     * Generates a capitalized title consisting of between {@code min} and {@code max} words.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return title-cased string of words
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getTitle(int min, int max) {
        return generateWordSequence(min, max, "title words", BanglishWords.VOCABULARY, true);
    }

    // =========================================================================
    // Direct Bangla (বাংলা) Text Generation
    // =========================================================================

    /**
     * Generates a single random Bangla word in Bengali Unicode script.
     *
     * @return a Bangla word
     */
    public String getBanglaWord() {
        return pickRandom(BanglaWords.VOCABULARY);
    }

    /**
     * Generates a space-separated string of between {@code min} and {@code max} Bangla words.
     * Avoids immediate consecutive word repetition.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return space-separated Bangla words
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getBanglaWords(int min, int max) {
        return generateWordSequence(min, max, "words", BanglaWords.VOCABULARY, false);
    }

    /**
     * Generates a single readable Bangla sentence ending with Bengali punctuation
     * ({@code ।} or {@code ?}).
     *
     * @return a single Bangla sentence
     */
    public String getBanglaSentence() {
        return generateSentence(BanglaWords.VOCABULARY, BanglaWords.SENTENCE_TEMPLATES, true);
    }

    /**
     * Generates between {@code min} and {@code max} Bangla sentences, separated by a single space.
     *
     * @param min minimum number of sentences (must be &ge; 0)
     * @param max maximum number of sentences (must be &ge; min)
     * @return space-separated Bangla sentences
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getBanglaSentences(int min, int max) {
        return generateSentenceSequence(min, max, this::getBanglaSentence);
    }

    /**
     * Generates a single paragraph consisting of 3 to 6 Bangla sentences.
     *
     * @return a Bangla paragraph
     */
    public String getBanglaParagraph() {
        return getBanglaSentences(3, 6);
    }

    /**
     * Generates between {@code min} and {@code max} Bangla paragraphs separated by double newlines.
     *
     * @param min minimum number of paragraphs (must be &ge; 0)
     * @param max maximum number of paragraphs (must be &ge; min)
     * @return Bangla paragraphs separated by {@code \n\n}
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getBanglaParagraphs(int min, int max) {
        return generateParagraphSequence(min, max, this::getBanglaParagraph);
    }

    /**
     * Generates a Bangla title consisting of between {@code min} and {@code max} words.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return space-separated Bangla title words
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getBanglaTitle(int min, int max) {
        // Bengali script is unicameral (no uppercase/lowercase distinction).
        return generateWordSequence(min, max, "title words", BanglaWords.VOCABULARY, false);
    }

    // =========================================================================
    // Shared Helpers
    // =========================================================================

    private String pickRandom(List<String> items) {
        int index;
        synchronized (random) {
            index = random.nextInt(items.size());
        }
        return items.get(index);
    }

    private int nextCountInRange(int min, int max) {
        if (max == 0) {
            return 0;
        }
        synchronized (random) {
            return min == max ? min : min + random.nextInt(max - min + 1);
        }
    }

    private String generateWordSequence(int min, int max, String label, List<String> vocabulary, boolean titleCase) {
        validateRange(min, max, label);
        int count = nextCountInRange(min, max);
        if (count == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        String previousWord = null;
        for (int i = 0; i < count; i++) {
            String word = getWordWithoutImmediateRepeat(vocabulary, previousWord);
            if (i > 0) {
                sb.append(' ');
            }
            if (titleCase) {
                sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
            } else {
                sb.append(word);
            }
            previousWord = word;
        }
        return sb.toString();
    }

    private String generateSentence(List<String> vocabulary, List<String> templates, boolean banglaScript) {
        boolean useTemplate;
        int templateIdx;
        synchronized (random) {
            useTemplate = random.nextBoolean();
            templateIdx = random.nextInt(templates.size());
        }

        if (useTemplate) {
            return templates.get(templateIdx);
        }

        // Construct synthetic sentence (5 to 10 words)
        int wordCount;
        boolean isQuestion;
        synchronized (random) {
            wordCount = 5 + random.nextInt(6);
            isQuestion = random.nextInt(4) == 0;
        }

        String rawWords = generateWordSequence(wordCount, wordCount, "words", vocabulary, false);
        if (rawWords.isEmpty()) {
            return "";
        }
        if (banglaScript) {
            return rawWords + (isQuestion ? "?" : "।");
        }
        String capitalized = Character.toUpperCase(rawWords.charAt(0)) + rawWords.substring(1);
        return capitalized + (isQuestion ? "?" : ".");
    }

    private String generateSentenceSequence(int min, int max, Supplier<String> sentenceSupplier) {
        validateRange(min, max, "sentences");
        int count = nextCountInRange(min, max);
        if (count == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        String prevSentence = null;
        for (int i = 0; i < count; i++) {
            String sentence;
            int attempts = 0;
            do {
                sentence = sentenceSupplier.get();
                attempts++;
            } while (sentence.equals(prevSentence) && attempts < 5);

            if (i > 0) {
                sb.append(' ');
            }
            sb.append(sentence);
            prevSentence = sentence;
        }
        return sb.toString();
    }

    private String generateParagraphSequence(int min, int max, Supplier<String> paragraphSupplier) {
        validateRange(min, max, "paragraphs");
        int count = nextCountInRange(min, max);
        if (count == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append("\n\n");
            }
            sb.append(paragraphSupplier.get());
        }
        return sb.toString();
    }

    private String getWordWithoutImmediateRepeat(List<String> vocabulary, String previous) {
        String word;
        int attempts = 0;
        do {
            word = pickRandom(vocabulary);
            attempts++;
        } while (word.equalsIgnoreCase(previous) && attempts < 10);
        return word;
    }

    private void validateRange(int min, int max, String label) {
        if (min < 0) {
            throw new IllegalArgumentException("Minimum " + label + " count must be non-negative: " + min);
        }
        if (max < min) {
            throw new IllegalArgumentException("Maximum " + label + " count (" + max + ") cannot be less than minimum (" + min + ")");
        }
    }
}
