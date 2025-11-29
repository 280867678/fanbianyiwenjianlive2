package tencent.p401m5;

import java.io.IOException;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.m5.a */
/* loaded from: classes.dex */
public final class RawCcExtractor implements Extractor {

    /* renamed from: a */
    public final Format f13652a;

    /* renamed from: c */
    public TrackOutput f13654c;

    /* renamed from: e */
    public int f13656e;

    /* renamed from: f */
    public long f13657f;

    /* renamed from: g */
    public int f13658g;

    /* renamed from: h */
    public int f13659h;

    /* renamed from: b */
    public final ParsableByteArray f13653b = new ParsableByteArray(9);

    /* renamed from: d */
    public int f13655d = 0;

    public RawCcExtractor(Format y0Var) {
        this.f13652a = y0Var;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f13655d = 0;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        iVar.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
        TrackOutput q = iVar.mo328q(0, 3);
        this.f13654c = q;
        q.mo297d(this.f13652a);
        iVar.mo332g();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        this.f13653b.m736A(8);
        hVar.mo8335r(this.f13653b.f26283a, 0, 8);
        return this.f13653b.m725f() == 1380139777;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        C5817h0.m2418v(this.f13654c);
        while (true) {
            int i = this.f13655d;
            boolean z = false;
            boolean z2 = true;
            if (i == 0) {
                this.f13653b.m736A(8);
                if (hVar.mo8341f(this.f13653b.f26283a, 0, 8, true)) {
                    if (this.f13653b.m725f() == 1380139777) {
                        this.f13656e = this.f13653b.m711t();
                        z = true;
                    } else {
                        throw new IOException("Input not RawCC");
                    }
                }
                if (!z) {
                    return -1;
                }
                this.f13655d = 1;
            } else if (i == 1) {
                int i2 = this.f13656e;
                if (i2 == 0) {
                    this.f13653b.m736A(5);
                    if (hVar.mo8341f(this.f13653b.f26283a, 0, 5, true)) {
                        this.f13657f = (this.f13653b.m710u() * 1000) / 45;
                        this.f13658g = this.f13653b.m711t();
                        this.f13659h = 0;
                    }
                    z2 = false;
                } else if (i2 == 1) {
                    this.f13653b.m736A(9);
                    if (hVar.mo8341f(this.f13653b.f26283a, 0, 9, true)) {
                        this.f13657f = this.f13653b.m718m();
                        this.f13658g = this.f13653b.m711t();
                        this.f13659h = 0;
                    }
                    z2 = false;
                } else {
                    throw new ParserException(outline.m3609p(39, "Unsupported version number: ", this.f13656e));
                }
                if (z2) {
                    this.f13655d = 2;
                } else {
                    this.f13655d = 0;
                    return -1;
                }
            } else if (i == 2) {
                while (this.f13658g > 0) {
                    this.f13653b.m736A(3);
                    hVar.readFully(this.f13653b.f26283a, 0, 3);
                    this.f13654c.m9212a(this.f13653b, 3);
                    this.f13659h += 3;
                    this.f13658g--;
                }
                int i3 = this.f13659h;
                if (i3 > 0) {
                    this.f13654c.mo298c(this.f13657f, 1, i3, 0, null);
                }
                this.f13655d = 1;
                return 0;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
