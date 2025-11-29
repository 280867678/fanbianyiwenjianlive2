package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.flurry.android.Constants;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.v */
/* loaded from: classes.dex */
public final class PsDurationReader {

    /* renamed from: c */
    public boolean f14757c;

    /* renamed from: d */
    public boolean f14758d;

    /* renamed from: e */
    public boolean f14759e;

    /* renamed from: a */
    public final TimestampAdjuster f14755a = new TimestampAdjuster(0);

    /* renamed from: f */
    public long f14760f = -9223372036854775807L;

    /* renamed from: g */
    public long f14761g = -9223372036854775807L;

    /* renamed from: h */
    public long f14762h = -9223372036854775807L;

    /* renamed from: b */
    public final ParsableByteArray f14756b = new ParsableByteArray();

    /* renamed from: a */
    public int m7830a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        if (!this.f14759e) {
            return m7821c(hVar, nVar);
        }
        if (this.f14761g == -9223372036854775807L) {
            return m7831a(hVar);
        }
        if (!this.f14758d) {
            return m7825b(hVar, nVar);
        }
        long j = this.f14760f;
        if (j == -9223372036854775807L) {
            return m7831a(hVar);
        }
        this.f14762h = this.f14755a.m6322b(this.f14761g) - this.f14755a.m6322b(j);
        return m7831a(hVar);
    }

    /* renamed from: b */
    public TimestampAdjuster m7826b() {
        return this.f14755a;
    }

    /* renamed from: c */
    public boolean m7822c() {
        return this.f14757c;
    }

    /* renamed from: c */
    public static long m7820c(ParsableByteArray vVar) {
        int c = vVar.m6120c();
        if (vVar.m6129a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        vVar.m6123a(bArr, 0, bArr.length);
        vVar.m6115e(c);
        if (!m7828a(bArr)) {
            return -9223372036854775807L;
        }
        return m7823b(bArr);
    }

    /* renamed from: b */
    public final int m7825b(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        int min = (int) Math.min(20000L, hVar.mo8298a());
        long j = 0;
        if (hVar.getPosition() != j) {
            nVar.f13873a = j;
            return 1;
        }
        this.f14756b.m6119c(min);
        hVar.mo8290c();
        hVar.mo8295a(this.f14756b.f16474a, 0, min);
        this.f14760f = m7829a(this.f14756b);
        this.f14758d = true;
        return 0;
    }

    /* renamed from: c */
    public final int m7821c(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        long a = hVar.mo8298a();
        int min = (int) Math.min(20000L, a);
        long j = a - min;
        if (hVar.getPosition() != j) {
            nVar.f13873a = j;
            return 1;
        }
        this.f14756b.m6119c(min);
        hVar.mo8290c();
        hVar.mo8295a(this.f14756b.f16474a, 0, min);
        this.f14761g = m7824b(this.f14756b);
        this.f14759e = true;
        return 0;
    }

    /* renamed from: b */
    public final long m7824b(ParsableByteArray vVar) {
        int c = vVar.m6120c();
        for (int d = vVar.m6118d() - 4; d >= c; d--) {
            if (m7827a(vVar.f16474a, d) == 442) {
                vVar.m6115e(d + 4);
                long c2 = m7820c(vVar);
                if (c2 != -9223372036854775807L) {
                    return c2;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public long m7832a() {
        return this.f14762h;
    }

    /* renamed from: a */
    public final int m7831a(ExtractorInput hVar) {
        this.f14756b.m6125a(C4643i0.f16428f);
        this.f14757c = true;
        hVar.mo8290c();
        return 0;
    }

    /* renamed from: b */
    public static long m7823b(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: a */
    public final long m7829a(ParsableByteArray vVar) {
        int d = vVar.m6118d();
        for (int c = vVar.m6120c(); c < d - 3; c++) {
            if (m7827a(vVar.f16474a, c) == 442) {
                vVar.m6115e(c + 4);
                long c2 = m7820c(vVar);
                if (c2 != -9223372036854775807L) {
                    return c2;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final int m7827a(byte[] bArr, int i) {
        return (bArr[i + 3] & Constants.UNKNOWN) | ((bArr[i] & Constants.UNKNOWN) << 24) | ((bArr[i + 1] & Constants.UNKNOWN) << 16) | ((bArr[i + 2] & Constants.UNKNOWN) << 8);
    }

    /* renamed from: a */
    public static boolean m7828a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }
}
