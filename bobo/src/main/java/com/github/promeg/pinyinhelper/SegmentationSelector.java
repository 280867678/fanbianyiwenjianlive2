package com.github.promeg.pinyinhelper;

import java.util.Collection;
import java.util.List;
import org.ahocorasick.trie.Emit;

/* access modifiers changed from: package-private */
public interface SegmentationSelector {
    List<Emit> select(Collection<Emit> collection);
}
