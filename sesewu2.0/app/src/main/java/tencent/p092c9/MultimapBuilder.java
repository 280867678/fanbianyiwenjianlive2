package tencent.p092c9;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import tencent.p060b9.Supplier;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.g0 */
/* loaded from: classes.dex */
public final class MultimapBuilder<V> implements Supplier<List<V>>, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder(int i) {
        AnimatorSetCompat.m2334k(i, "expectedValuesPerKey");
        this.expectedValuesPerKey = i;
    }

    @Override // tencent.p060b9.Supplier
    public Object get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
