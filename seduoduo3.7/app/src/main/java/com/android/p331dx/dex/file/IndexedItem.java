package com.android.p331dx.dex.file;

/* renamed from: com.android.dx.dex.file.IndexedItem */
/* loaded from: classes.dex */
public abstract class IndexedItem extends Item {

    /* renamed from: a */
    public int f10076a = -1;

    /* renamed from: a */
    public final void m34200a(int i) {
        if (this.f10076a == -1) {
            this.f10076a = i;
            return;
        }
        throw new RuntimeException("index already set");
    }

    /* renamed from: e */
    public final int m34199e() {
        int i = this.f10076a;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("index not yet set");
    }

    /* renamed from: f */
    public final boolean m34198f() {
        return this.f10076a >= 0;
    }

    /* renamed from: g */
    public final String m34197g() {
        return '[' + Integer.toHexString(this.f10076a) + ']';
    }
}
