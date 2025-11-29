package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.dex.file.EncodedMember */
/* loaded from: classes.dex */
public abstract class EncodedMember implements ToHuman {

    /* renamed from: a */
    public final int f10068a;

    public EncodedMember(int i) {
        this.f10068a = i;
    }

    /* renamed from: a */
    public final int m34216a() {
        return this.f10068a;
    }

    /* renamed from: a */
    public abstract int mo34214a(DexFile dexFile, AnnotatedOutput annotatedOutput, int i, int i2);
}
