package com.slzhibo.library.utils.emoji;

import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.emoji.EmojiParser.UnicodeCandidate;
import com.slzhibo.library.utils.emoji.EmojiTrie.Matches;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EmojiManager {
    private static final List<Emoji> ALL_EMOJIS;
    private static final Map<String, Emoji> EMOJIS_BY_ALIAS = new HashMap();
    private static final Map<String, Set<Emoji>> EMOJIS_BY_TAG = new HashMap();
    private static final EmojiTrie EMOJI_TRIE;
    private static final String PATH = "emojis.json";

    static {
        try {
            InputStream open = SLLiveSDK.getSingleton().getApplication().getAssets().open(PATH);
            Collection<Emoji> loadEmojis = EmojiLoader.loadEmojis(open);
            ALL_EMOJIS = loadEmojis;
            for (Emoji emoji : loadEmojis) {
                for (String str : emoji.getTags()) {
                    if (EMOJIS_BY_TAG.get(str) == null) {
                        EMOJIS_BY_TAG.put(str, new HashSet());
                    }
                    ((Set) EMOJIS_BY_TAG.get(str)).add(emoji);
                }
                for (String str2 : emoji.getAliases()) {
                    EMOJIS_BY_ALIAS.put(str2, emoji);
                }
            }
            EMOJI_TRIE = new EmojiTrie(loadEmojis);
            open.close();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    private EmojiManager() {
    }

    public static Set<Emoji> getForTag(String str) {
        return str == null ? null : (Set) EMOJIS_BY_TAG.get(str);
    }

    public static Emoji getForAlias(String str) {
        return str == null ? null : (Emoji) EMOJIS_BY_ALIAS.get(trimAlias(str));
    }

    private static String trimAlias(String str) {
        String str2 = ":";
        if (str.startsWith(str2)) {
            str = str.substring(1);
        }
        return str.endsWith(str2) ? str.substring(0, str.length() - 1) : str;
    }

    public static Emoji getByUnicode(String str) {
        return str == null ? null : EMOJI_TRIE.getEmoji(str);
    }

    public static Collection<Emoji> getAll() {
        return ALL_EMOJIS;
    }

    public static boolean isEmoji(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        UnicodeCandidate nextUnicodeCandidate = EmojiParser.getNextUnicodeCandidate(str.toCharArray(), 0);
        if (nextUnicodeCandidate != null && nextUnicodeCandidate.getEmojiStartIndex() == 0 && nextUnicodeCandidate.getFitzpatrickEndIndex() == str.length()) {
            z = true;
        }
        return z;
    }

    public static boolean isOnlyEmojis(String str) {
        return (str == null || EmojiParser.removeAllEmojis(str).isEmpty() == null) ? null : true;
    }

    public static Matches isEmoji(char[] cArr) {
        return EMOJI_TRIE.isEmoji(cArr);
    }

    public static Collection<String> getAllTags() {
        return EMOJIS_BY_TAG.keySet();
    }
}
