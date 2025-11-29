package p067e.p170j.p171a.p172a.p179m0.p187y;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.c0 */
/* loaded from: classes.dex */
public final class TsDurationReader {

    /* renamed from: c */
    public boolean f14480c;

    /* renamed from: d */
    public boolean f14481d;

    /* renamed from: e */
    public boolean f14482e;

    /* renamed from: a */
    public final TimestampAdjuster f14478a = new TimestampAdjuster(0);

    /* renamed from: f */
    public long f14483f = -9223372036854775807L;

    /* renamed from: g */
    public long f14484g = -9223372036854775807L;

    /* renamed from: h */
    public long f14485h = -9223372036854775807L;

    /* renamed from: b */
    public final ParsableByteArray f14479b = new ParsableByteArray();

    /* renamed from: a */
    public int m7973a(ExtractorInput hVar, PositionHolder nVar, int i) throws IOException, InterruptedException {
        if (i <= 0) {
            return m7974a(hVar);
        }
        if (!this.f14482e) {
            return m7967c(hVar, nVar, i);
        }
        if (this.f14484g == -9223372036854775807L) {
            return m7974a(hVar);
        }
        if (!this.f14481d) {
            return m7970b(hVar, nVar, i);
        }
        long j = this.f14483f;
        if (j == -9223372036854775807L) {
            return m7974a(hVar);
        }
        this.f14485h = this.f14478a.m6322b(this.f14484g) - this.f14478a.m6322b(j);
        return m7974a(hVar);
    }

    /* renamed from: b */
    public TimestampAdjuster m7971b() {
        return this.f14478a;
    }

    /* renamed from: c */
    public boolean m7968c() {
        return this.f14480c;
    }

    /* renamed from: b */
    public final int m7970b(ExtractorInput hVar, PositionHolder nVar, int i) throws IOException, InterruptedException {
        int min = (int) Math.min(112800L, hVar.mo8298a());
        long j = 0;
        if (hVar.getPosition() != j) {
            nVar.f13873a = j;
            return 1;
        }
        this.f14479b.m6119c(min);
        hVar.mo8290c();
        hVar.mo8295a(this.f14479b.f16474a, 0, min);
        this.f14483f = m7972a(this.f14479b, i);
        this.f14481d = true;
        return 0;
    }

    /* renamed from: c */
    public final int m7967c(ExtractorInput hVar, PositionHolder nVar, int i) throws IOException, InterruptedException {
        long a = hVar.mo8298a();
        int min = (int) Math.min(112800L, a);
        long j = a - min;
        if (hVar.getPosition() != j) {
            nVar.f13873a = j;
            return 1;
        }
        this.f14479b.m6119c(min);
        hVar.mo8290c();
        hVar.mo8295a(this.f14479b.f16474a, 0, min);
        this.f14484g = m7969b(this.f14479b, i);
        this.f14482e = true;
        return 0;
    }

    /* renamed from: b */
    public final long m7969b(ParsableByteArray vVar, int i) {
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        while (true) {
            d--;
            if (d < c) {
                return -9223372036854775807L;
            }
            if (vVar.f16474a[d] == 71) {
                long a = TsUtil.m7933a(vVar, d, i);
                if (a != -9223372036854775807L) {
                    return a;
                }
            }
        }
    }

    /* renamed from: a */
    public long m7975a() {
        return this.f14485h;
    }

    /* renamed from: a */
    public final int m7974a(ExtractorInput hVar) {
        this.f14479b.m6125a(C4643i0.f16428f);
        this.f14480c = true;
        hVar.mo8290c();
        return 0;
    }

    /* renamed from: a */
    public final long m7972a(ParsableByteArray vVar, int i) {
        int d = vVar.m6118d();
        for (int c = vVar.m6120c(); c < d; c++) {
            if (vVar.f16474a[c] == 71) {
                long a = TsUtil.m7933a(vVar, c, i);
                if (a != -9223372036854775807L) {
                    return a;
                }
            }
        }
        return -9223372036854775807L;
    }
}
