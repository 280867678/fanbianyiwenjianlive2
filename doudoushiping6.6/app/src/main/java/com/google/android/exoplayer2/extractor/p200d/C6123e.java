package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.d.e */
/* loaded from: classes4.dex */
final class C6123e {

    /* renamed from: a */
    public static final int f18368a = 27;

    /* renamed from: b */
    public static final int f18369b = 255;

    /* renamed from: c */
    public static final int f18370c = 65025;

    /* renamed from: d */
    public static final int f18371d = 65307;

    /* renamed from: o */
    private static final int f18372o = C6812ad.m47729h("OggS");

    /* renamed from: e */
    public int f18373e;

    /* renamed from: f */
    public int f18374f;

    /* renamed from: g */
    public long f18375g;

    /* renamed from: h */
    public long f18376h;

    /* renamed from: i */
    public long f18377i;

    /* renamed from: j */
    public long f18378j;

    /* renamed from: k */
    public int f18379k;

    /* renamed from: l */
    public int f18380l;

    /* renamed from: m */
    public int f18381m;

    /* renamed from: n */
    public final int[] f18382n = new int[255];

    /* renamed from: p */
    private final C6836r f18383p = new C6836r(255);

    /* renamed from: a */
    public void m50494a() {
        this.f18373e = 0;
        this.f18374f = 0;
        this.f18375g = 0L;
        this.f18376h = 0L;
        this.f18377i = 0L;
        this.f18378j = 0L;
        this.f18379k = 0;
        this.f18380l = 0;
        this.f18381m = 0;
    }

    /* renamed from: a */
    public boolean m50493a(AbstractC6140f fVar, boolean z) throws IOException, InterruptedException {
        this.f18383p.m47606a();
        m50494a();
        if (!(fVar.mo50433d() == -1 || fVar.mo50433d() - fVar.mo50441b() >= 27) || !fVar.mo50437b(this.f18383p.f22633a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.f18383p.m47579q() == f18372o) {
            this.f18373e = this.f18383p.m47588h();
            if (this.f18373e == 0) {
                this.f18374f = this.f18383p.m47588h();
                this.f18375g = this.f18383p.m47574v();
                this.f18376h = this.f18383p.m47578r();
                this.f18377i = this.f18383p.m47578r();
                this.f18378j = this.f18383p.m47578r();
                this.f18379k = this.f18383p.m47588h();
                this.f18380l = this.f18379k + 27;
                this.f18383p.m47606a();
                fVar.mo50434c(this.f18383p.f22633a, 0, this.f18379k);
                for (int i = 0; i < this.f18379k; i++) {
                    this.f18382n[i] = this.f18383p.m47588h();
                    this.f18381m += this.f18382n[i];
                }
                return true;
            } else if (z) {
                return false;
            } else {
                throw new ParserException("unsupported bit stream revision");
            }
        } else if (z) {
            return false;
        } else {
            throw new ParserException("expected OggS capture pattern at begin of page");
        }
    }
}
