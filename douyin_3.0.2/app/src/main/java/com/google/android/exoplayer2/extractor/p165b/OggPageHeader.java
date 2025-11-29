package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.b.e */
/* loaded from: classes.dex */
final class OggPageHeader {

    /* renamed from: a */
    public static final int f13896a = 27;

    /* renamed from: b */
    public static final int f13897b = 255;

    /* renamed from: c */
    public static final int f13898c = 65025;

    /* renamed from: d */
    public static final int f13899d = 65307;

    /* renamed from: o */
    private static final int f13900o = C2493ab.m20321h("OggS");

    /* renamed from: e */
    public int f13901e;

    /* renamed from: f */
    public int f13902f;

    /* renamed from: g */
    public long f13903g;

    /* renamed from: h */
    public long f13904h;

    /* renamed from: i */
    public long f13905i;

    /* renamed from: j */
    public long f13906j;

    /* renamed from: k */
    public int f13907k;

    /* renamed from: l */
    public int f13908l;

    /* renamed from: m */
    public int f13909m;

    /* renamed from: n */
    public final int[] f13910n = new int[255];

    /* renamed from: p */
    private final ParsableByteArray f13911p = new ParsableByteArray(255);

    /* renamed from: a */
    public void m23203a() {
        this.f13901e = 0;
        this.f13902f = 0;
        this.f13903g = 0L;
        this.f13904h = 0L;
        this.f13905i = 0L;
        this.f13906j = 0L;
        this.f13907k = 0;
        this.f13908l = 0;
        this.f13909m = 0;
    }

    /* renamed from: a */
    public boolean m23202a(ExtractorInput fVar, boolean z) throws IOException, InterruptedException {
        this.f13911p.m20200a();
        m23203a();
        if (!(fVar.mo23125d() == -1 || fVar.mo23125d() - fVar.mo23133b() >= 27) || !fVar.mo23129b(this.f13911p.f18482a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.f13911p.m20173q() == f13900o) {
            this.f13901e = this.f13911p.m20182h();
            if (this.f13901e == 0) {
                this.f13902f = this.f13911p.m20182h();
                this.f13903g = this.f13911p.m20168v();
                this.f13904h = this.f13911p.m20172r();
                this.f13905i = this.f13911p.m20172r();
                this.f13906j = this.f13911p.m20172r();
                this.f13907k = this.f13911p.m20182h();
                this.f13908l = this.f13907k + 27;
                this.f13911p.m20200a();
                fVar.mo23126c(this.f13911p.f18482a, 0, this.f13907k);
                for (int i = 0; i < this.f13907k; i++) {
                    this.f13910n[i] = this.f13911p.m20182h();
                    this.f13909m += this.f13910n[i];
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
