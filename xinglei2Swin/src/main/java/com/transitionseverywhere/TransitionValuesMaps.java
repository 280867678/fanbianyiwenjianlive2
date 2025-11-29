package com.transitionseverywhere;

import android.util.SparseArray;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;

class TransitionValuesMaps {
    SparseArray<View> idValues = new SparseArray();
    LongSparseArray<View> itemIdValues = new LongSparseArray();
    ArrayMap<String, View> nameValues = new ArrayMap();
    ArrayMap<View, TransitionValues> viewValues = new ArrayMap();

    TransitionValuesMaps() {
    }
}
