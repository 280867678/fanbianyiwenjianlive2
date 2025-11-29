package com.android.p331dx.ssa;

import com.android.p331dx.util.BitIntSet;
import com.android.p331dx.util.IntSet;
import com.android.p331dx.util.ListIntSet;

/* renamed from: com.android.dx.ssa.SetFactory */
/* loaded from: classes.dex */
public final class SetFactory {
    /* renamed from: a */
    public static IntSet m33591a(int i) {
        return i <= 3072 ? new BitIntSet(i) : new ListIntSet();
    }

    /* renamed from: b */
    public static IntSet m33590b(int i) {
        return i <= 3072 ? new BitIntSet(i) : new ListIntSet();
    }

    /* renamed from: c */
    public static IntSet m33589c(int i) {
        return i <= 3072 ? new BitIntSet(i) : new ListIntSet();
    }
}
