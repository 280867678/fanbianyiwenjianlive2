package com.google.android.exoplayer2.source.p204a;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.source.a.j */
/* loaded from: classes4.dex */
public abstract class AbstractC6369j extends AbstractC6358c {

    /* renamed from: a */
    private static final int f19974a = 16384;

    /* renamed from: j */
    private byte[] f19975j;

    /* renamed from: k */
    private int f19976k;

    /* renamed from: l */
    private volatile boolean f19977l;

    /* renamed from: a */
    protected abstract void mo49206a(byte[] bArr, int i) throws IOException;

    public AbstractC6369j(AbstractC6782h hVar, C6785j jVar, int i, Format format, int i2, Object obj, byte[] bArr) {
        super(hVar, jVar, i, format, i2, obj, C6011c.f17743b, C6011c.f17743b);
        this.f19975j = bArr;
    }

    /* renamed from: c */
    public byte[] m49587c() {
        return this.f19975j;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6358c
    /* renamed from: e */
    public long mo49197e() {
        return this.f19976k;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: a */
    public final void mo47858a() {
        this.f19977l = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: b */
    public final void mo47856b() throws IOException, InterruptedException {
        try {
            this.f19923i.mo47849a(this.f19916b);
            int i = 0;
            this.f19976k = 0;
            while (i != -1 && !this.f19977l) {
                m49586f();
                i = this.f19923i.mo47848a(this.f19975j, this.f19976k, 16384);
                if (i != -1) {
                    this.f19976k += i;
                }
            }
            if (!this.f19977l) {
                mo49206a(this.f19975j, this.f19976k);
            }
        } finally {
            C6812ad.m47782a(this.f19923i);
        }
    }

    /* renamed from: f */
    private void m49586f() {
        byte[] bArr = this.f19975j;
        if (bArr == null) {
            this.f19975j = new byte[16384];
        } else if (bArr.length < this.f19976k + 16384) {
            this.f19975j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }
}
