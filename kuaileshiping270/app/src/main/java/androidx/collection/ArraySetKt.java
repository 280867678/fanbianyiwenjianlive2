package androidx.collection;

import androidx.lifecycle.SavedStateHandle;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ArraySetKt {
    public static final <T> ArraySet<T> arraySetOf() {
        return new ArraySet<>();
    }

    public static final <T> ArraySet<T> arraySetOf(T... tArr) {
        C1907tw.OooO0o(tArr, SavedStateHandle.VALUES);
        ArraySet<T> arraySet = new ArraySet<>(tArr.length);
        for (T t : tArr) {
            arraySet.add(t);
        }
        return arraySet;
    }
}
