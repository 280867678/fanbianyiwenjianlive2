package android.support.transition;

import android.support.p001v4.util.ArrayMap;
import android.support.p001v4.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;

/* loaded from: classes.dex */
public class TransitionValuesMaps {
    public final ArrayMap<View, TransitionValues> mViewValues = new ArrayMap<>();
    public final SparseArray<View> mIdValues = new SparseArray<>();
    public final LongSparseArray<View> mItemIdValues = new LongSparseArray<>();
    public final ArrayMap<String, View> mNameValues = new ArrayMap<>();
}
