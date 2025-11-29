package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.file.Item */
/* loaded from: classes.dex */
public abstract class Item {
    /* renamed from: a */
    public abstract ItemType mo34109a();

    /* renamed from: a */
    public abstract void mo34108a(DexFile dexFile);

    /* renamed from: a */
    public abstract void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput);

    /* renamed from: c */
    public final String m34196c() {
        return mo34109a().mo33264c();
    }

    /* renamed from: d */
    public abstract int mo34124d();
}
