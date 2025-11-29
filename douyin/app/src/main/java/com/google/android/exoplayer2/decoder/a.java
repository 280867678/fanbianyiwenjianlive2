package com.google.android.exoplayer2.decoder;

/* compiled from: Buffer.java */
/* loaded from: classes.dex */
public abstract class a {
    private int o0;

    public void b() {
        this.o0 = 0;
    }

    public final void c(int i) {
        this.o0 = (~i) & this.o0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean d(int i) {
        return (this.o0 & i) == i;
    }

    public final void e(int i) {
        this.o0 = i;
    }

    public final boolean f() {
        return d(Integer.MIN_VALUE);
    }

    public final boolean g() {
        return d(4);
    }

    public final boolean h() {
        return d(1);
    }

    public final void b(int i) {
        this.o0 = i | this.o0;
    }
}
