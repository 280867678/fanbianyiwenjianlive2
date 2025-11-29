package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

final class ForwardLongestSelector implements SegmentationSelector {
    static final EmitComparator HIT_COMPARATOR = new EmitComparator();

    ForwardLongestSelector() {
    }

    public List<Emit> select(Collection<Emit> collection) {
        if (collection == null) {
            return null;
        }
        List<Emit> arrayList = new ArrayList(collection);
        Collections.sort(arrayList, HIT_COMPARATOR);
        collection = -1;
        Collection treeSet = new TreeSet();
        for (Emit emit : arrayList) {
            if (emit.getStart() <= collection || emit.getEnd() <= collection) {
                treeSet.add(emit);
            } else {
                collection = emit.getEnd();
            }
        }
        arrayList.removeAll(treeSet);
        return arrayList;
    }
}
