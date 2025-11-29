package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Trie;
import com.slzhibo.library.utils.tinypinyin.pinyinhelper.Pinyin.Config;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

final class Engine {
    static final EmitComparator EMIT_COMPARATOR = new EmitComparator();

    static final class EmitComparator implements Comparator<Emit> {
        EmitComparator() {
        }

        public int compare(Emit emit, Emit emit2) {
            int i = 0;
            if (emit.getStart() == emit2.getStart()) {
                if (emit.size() < emit2.size()) {
                    i = 1;
                } else if (emit.size() != emit2.size()) {
                    i = -1;
                }
                return i;
            }
            if (emit.getStart() < emit2.getStart()) {
                i = -1;
            } else if (emit.getStart() != emit2.getStart()) {
                i = 1;
            }
            return i;
        }
    }

    private Engine() {
    }

    static String toPinyin(String str, Config config, String str2) {
        return toPinyin(str, Utils.dictsToTrie(config.getPinyinDicts()), Collections.unmodifiableList(config.getPinyinDicts()), str2, config.getSelector());
    }

    static String toPinyin(String str, Trie trie, List<PinyinDict> list, String str2, SegmentationSelector segmentationSelector) {
        if (str != null) {
            if (str.length() != 0) {
                if (trie != null) {
                    if (segmentationSelector != null) {
                        trie = segmentationSelector.select(trie.parseText(str));
                        Collections.sort(trie, EMIT_COMPARATOR);
                        segmentationSelector = new StringBuffer();
                        int i = 0;
                        int i2 = 0;
                        while (i < str.length()) {
                            if (i2 >= trie.size() || i != ((Emit) trie.get(i2)).getStart()) {
                                segmentationSelector.append(Pinyin.toPinyin(str.charAt(i)));
                                i++;
                            } else {
                                String[] pinyinFromDict = pinyinFromDict(((Emit) trie.get(i2)).getKeyword(), list);
                                for (int i3 = 0; i3 < pinyinFromDict.length; i3++) {
                                    segmentationSelector.append(pinyinFromDict[i3].toUpperCase());
                                    if (i3 != pinyinFromDict.length - 1) {
                                        segmentationSelector.append(str2);
                                    }
                                }
                                i += ((Emit) trie.get(i2)).size();
                                i2++;
                            }
                            if (i != str.length()) {
                                segmentationSelector.append(str2);
                            }
                        }
                        return segmentationSelector.toString();
                    }
                }
                trie = new StringBuffer();
                for (int i4 = 0; i4 < str.length(); i4++) {
                    trie.append(Pinyin.toPinyin(str.charAt(i4)));
                    if (i4 != str.length() - 1) {
                        trie.append(str2);
                    }
                }
                str = trie.toString();
            }
        }
        return str;
    }

    static String[] pinyinFromDict(String str, List<PinyinDict> list) {
        if (list != null) {
            for (PinyinDict pinyinDict : list) {
                if (pinyinDict != null && pinyinDict.words() != null && pinyinDict.words().contains(str)) {
                    return pinyinDict.toPinyin(str);
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No pinyin dict contains word: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
