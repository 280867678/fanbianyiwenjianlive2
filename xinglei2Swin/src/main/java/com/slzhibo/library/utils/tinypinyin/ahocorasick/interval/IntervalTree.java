package com.slzhibo.library.utils.tinypinyin.ahocorasick.interval;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class IntervalTree {
    private final IntervalNode rootNode;

    public IntervalTree(List<Intervalable> list) {
        this.rootNode = new IntervalNode(list);
    }

    public List<Intervalable> removeOverlaps(List<Intervalable> list) {
        Collections.sort(list, new IntervalableComparatorBySize());
        Set<Intervalable> treeSet = new TreeSet();
        for (Intervalable intervalable : list) {
            if (!treeSet.contains(intervalable)) {
                treeSet.addAll(findOverlaps(intervalable));
            }
        }
        for (Intervalable remove : treeSet) {
            list.remove(remove);
        }
        Collections.sort(list, new IntervalableComparatorByPosition());
        return list;
    }

    public List<Intervalable> findOverlaps(Intervalable intervalable) {
        return this.rootNode.findOverlaps(intervalable);
    }
}
