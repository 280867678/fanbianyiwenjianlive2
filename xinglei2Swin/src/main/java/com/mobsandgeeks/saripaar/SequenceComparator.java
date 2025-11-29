package com.mobsandgeeks.saripaar;

import android.util.Pair;
import com.mobsandgeeks.saripaar.adapter.ViewDataAdapter;
import java.util.Comparator;

final class SequenceComparator implements Comparator<Pair<Rule, ViewDataAdapter>> {
    SequenceComparator() {
    }

    public int compare(Pair<Rule, ViewDataAdapter> pair, Pair<Rule, ViewDataAdapter> pair2) {
        pair = ((Rule) pair.first).getSequence();
        pair2 = ((Rule) pair2.first).getSequence();
        if (pair == pair2) {
            return null;
        }
        return pair > pair2 ? 1 : -1;
    }
}
