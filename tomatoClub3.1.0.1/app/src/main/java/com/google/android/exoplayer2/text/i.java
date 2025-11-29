package com.google.android.exoplayer2.text;

import java.util.List;

/* compiled from: SubtitleOutputBuffer.java */
/* loaded from: classes.dex */
public abstract class i extends eb implements e {
    private e d;
    private long e;

    public void a(long j, e eVar, long j2) {
        this.b = j;
        this.d = eVar;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.b;
        }
        this.e = j2;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List<b> b(long j) {
        return this.d.b(j - this.e);
    }

    public abstract void f();

    @Override // defpackage.za
    public void b() {
        super.b();
        this.d = null;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a() {
        return this.d.a();
    }

    @Override // com.google.android.exoplayer2.text.e
    public long a(int i) {
        return this.d.a(i) + this.e;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a(long j) {
        return this.d.a(j - this.e);
    }
}
