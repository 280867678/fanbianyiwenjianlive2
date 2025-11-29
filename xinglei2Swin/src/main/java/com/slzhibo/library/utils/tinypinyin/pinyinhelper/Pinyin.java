package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Trie;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Pinyin {
    static List<PinyinDict> mPinyinDicts;
    static SegmentationSelector mSelector;
    static Trie mTrieDict;

    public static final class Config {
        List<PinyinDict> mPinyinDicts;
        SegmentationSelector mSelector;

        private Config(List<PinyinDict> list) {
            if (list != null) {
                this.mPinyinDicts = new ArrayList(list);
            }
            this.mSelector = new ForwardLongestSelector();
        }

        public Config with(PinyinDict pinyinDict) {
            if (pinyinDict != null) {
                List list = this.mPinyinDicts;
                if (list == null) {
                    this.mPinyinDicts = new ArrayList();
                    this.mPinyinDicts.add(pinyinDict);
                } else if (!list.contains(pinyinDict)) {
                    this.mPinyinDicts.add(pinyinDict);
                }
            }
            return this;
        }

        boolean valid() {
            return (getPinyinDicts() == null || getSelector() == null) ? false : true;
        }

        SegmentationSelector getSelector() {
            return this.mSelector;
        }

        List<PinyinDict> getPinyinDicts() {
            return this.mPinyinDicts;
        }
    }

    private Pinyin() {
    }

    public static void init(Config config) {
        if (config == null) {
            mPinyinDicts = null;
            mTrieDict = null;
            mSelector = null;
        } else if (config.valid()) {
            mPinyinDicts = Collections.unmodifiableList(config.getPinyinDicts());
            mTrieDict = Utils.dictsToTrie(config.getPinyinDicts());
            mSelector = config.getSelector();
        }
    }

    public static void add(PinyinDict pinyinDict) {
        if (pinyinDict != null && pinyinDict.words() != null) {
            if (pinyinDict.words().size() != 0) {
                init(new Config(mPinyinDicts).with(pinyinDict));
            }
        }
    }

    public static Config newConfig() {
        return new Config(null);
    }

    public static String toPinyin(String str, String str2) {
        return Engine.toPinyin(str, mTrieDict, mPinyinDicts, str2, mSelector);
    }

    public static String toPinyin(String str, String str2, PinyinRules pinyinRules) {
        if (pinyinRules == null) {
            return toPinyin(str, str2);
        }
        List arrayList = new ArrayList();
        arrayList.add(pinyinRules.toPinyinMapDict());
        pinyinRules = mPinyinDicts;
        if (pinyinRules != null) {
            arrayList.addAll(pinyinRules);
        }
        return Engine.toPinyin(str, new Config(arrayList), str2);
    }

    public static String toPinyin(char c) {
        if (!isChinese(c)) {
            return String.valueOf(c);
        }
        if (c == '〇') {
            return "LING";
        }
        return PinyinData.PINYIN_TABLE[getPinyinCode(c)];
    }

    public static String toPinyin(char c, PinyinRules pinyinRules) {
        if (pinyinRules == null || pinyinRules.toPinyin(c) == null) {
            return toPinyin(c);
        }
        return pinyinRules.toPinyin(c);
    }

    public static boolean isChinese(char c) {
        return ('一' <= c && c <= '龥' && getPinyinCode(c) > 0) || '〇' == c;
    }

    private static int getPinyinCode(char c) {
        c -= 19968;
        if (c >= '\u0000' && c < '᭘') {
            return decodeIndex(PinyinCode1.PINYIN_CODE_PADDING, PinyinCode1.PINYIN_CODE, c);
        }
        if ('᭘' > c || c >= '㚰') {
            return decodeIndex(PinyinCode3.PINYIN_CODE_PADDING, PinyinCode3.PINYIN_CODE, c - '㚰');
        }
        return decodeIndex(PinyinCode2.PINYIN_CODE_PADDING, PinyinCode2.PINYIN_CODE, c - '᭘');
    }

    private static short decodeIndex(byte[] bArr, byte[] bArr2, int i) {
        bArr2 = (short) (bArr2[i] & 255);
        return (bArr[i / 8] & PinyinData.BIT_MASKS[i % 8]) != null ? (short) (bArr2 | 256) : bArr2;
    }
}
