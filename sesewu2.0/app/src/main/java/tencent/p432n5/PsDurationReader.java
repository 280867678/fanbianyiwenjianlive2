package tencent.p432n5;

import tencent.p120d5.ExtractorInput;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.a0 */
/* loaded from: classes.dex */
public final class PsDurationReader {

    /* renamed from: c */
    public boolean f14300c;

    /* renamed from: d */
    public boolean f14301d;

    /* renamed from: e */
    public boolean f14302e;

    /* renamed from: a */
    public final TimestampAdjuster f14298a = new TimestampAdjuster(0);

    /* renamed from: f */
    public long f14303f = -9223372036854775807L;

    /* renamed from: g */
    public long f14304g = -9223372036854775807L;

    /* renamed from: h */
    public long f14305h = -9223372036854775807L;

    /* renamed from: b */
    public final ParsableByteArray f14299b = new ParsableByteArray();

    /* renamed from: c */
    public static long m6873c(ParsableByteArray b0Var) {
        int i = b0Var.f26284b;
        if (b0Var.m730a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, 9);
        b0Var.f26284b += 9;
        b0Var.m732E(i);
        if (!((bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3)) {
            return -9223372036854775807L;
        }
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: a */
    public final int m6875a(ExtractorInput hVar) {
        this.f14299b.m735B(C6958m0.f26350f);
        this.f14300c = true;
        hVar.mo8339j();
        return 0;
    }

    /* renamed from: b */
    public final int m6874b(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
