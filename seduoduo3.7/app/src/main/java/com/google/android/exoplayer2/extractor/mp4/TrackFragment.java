package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TrackFragment {

    /* renamed from: a */
    public DefaultSampleValues f15539a;

    /* renamed from: b */
    public long f15540b;

    /* renamed from: c */
    public long f15541c;

    /* renamed from: d */
    public long f15542d;

    /* renamed from: e */
    public int f15543e;

    /* renamed from: f */
    public int f15544f;

    /* renamed from: m */
    public boolean f15551m;
    @Nullable

    /* renamed from: o */
    public TrackEncryptionBox f15553o;

    /* renamed from: q */
    public boolean f15555q;

    /* renamed from: r */
    public long f15556r;

    /* renamed from: s */
    public boolean f15557s;

    /* renamed from: g */
    public long[] f15545g = new long[0];

    /* renamed from: h */
    public int[] f15546h = new int[0];

    /* renamed from: i */
    public int[] f15547i = new int[0];

    /* renamed from: j */
    public int[] f15548j = new int[0];

    /* renamed from: k */
    public long[] f15549k = new long[0];

    /* renamed from: l */
    public boolean[] f15550l = new boolean[0];

    /* renamed from: n */
    public boolean[] f15552n = new boolean[0];

    /* renamed from: p */
    public final ParsableByteArray f15554p = new ParsableByteArray();

    /* renamed from: a */
    public void m28980a() {
        this.f15543e = 0;
        this.f15556r = 0L;
        this.f15557s = false;
        this.f15551m = false;
        this.f15555q = false;
        this.f15553o = null;
    }

    /* renamed from: b */
    public void m28975b(int i) {
        this.f15554p.m25503d(i);
        this.f15551m = true;
        this.f15555q = true;
    }

    /* renamed from: c */
    public boolean m28974c(int i) {
        return this.f15551m && this.f15552n[i];
    }

    /* renamed from: a */
    public void m28978a(int i, int i2) {
        this.f15543e = i;
        this.f15544f = i2;
        if (this.f15546h.length < i) {
            this.f15545g = new long[i];
            this.f15546h = new int[i];
        }
        if (this.f15547i.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f15547i = new int[i3];
            this.f15548j = new int[i3];
            this.f15549k = new long[i3];
            this.f15550l = new boolean[i3];
            this.f15552n = new boolean[i3];
        }
    }

    /* renamed from: a */
    public void m28977a(ExtractorInput extractorInput) throws IOException {
        extractorInput.readFully(this.f15554p.m25506c(), 0, this.f15554p.m25502e());
        this.f15554p.m25499f(0);
        this.f15555q = false;
    }

    /* renamed from: a */
    public void m28976a(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25509a(this.f15554p.m25506c(), 0, this.f15554p.m25502e());
        this.f15554p.m25499f(0);
        this.f15555q = false;
    }

    /* renamed from: a */
    public long m28979a(int i) {
        return this.f15549k[i] + this.f15548j[i];
    }
}
