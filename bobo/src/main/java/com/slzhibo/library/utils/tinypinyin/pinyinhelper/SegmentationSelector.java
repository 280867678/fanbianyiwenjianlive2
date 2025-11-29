package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import java.util.Collection;
import java.util.List;

/* access modifiers changed from: package-private */
public interface SegmentationSelector {
    List<Emit> select(Collection<Emit> collection);
}
