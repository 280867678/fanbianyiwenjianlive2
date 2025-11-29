package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Trie;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Trie.TrieBuilder;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

final class Utils {
    private Utils() {
    }

    static Trie dictsToTrie(List<PinyinDict> list) {
        Set<String> treeSet = new TreeSet();
        TrieBuilder builder = Trie.builder();
        if (list != null) {
            for (PinyinDict pinyinDict : list) {
                if (!(pinyinDict == null || pinyinDict.words() == null)) {
                    treeSet.addAll(pinyinDict.words());
                }
            }
            if (treeSet.size() > null) {
                for (String addKeyword : treeSet) {
                    builder.addKeyword(addKeyword);
                }
                return builder.build();
            }
        }
        return null;
    }
}
