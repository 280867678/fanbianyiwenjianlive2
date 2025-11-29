package tencent.p247h6;

import android.util.Log;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p216g6.RtpPayloadFormat;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.h6.c */
/* loaded from: classes.dex */
public final class RtpH264Reader implements RtpPayloadReader {

    /* renamed from: i */
    public static final ParsableByteArray f10137i;

    /* renamed from: j */
    public static final int f10138j;

    /* renamed from: b */
    public final RtpPayloadFormat f10140b;

    /* renamed from: c */
    public TrackOutput f10141c;

    /* renamed from: d */
    public int f10142d;

    /* renamed from: g */
    public int f10145g;

    /* renamed from: h */
    public long f10146h;

    /* renamed from: a */
    public final ParsableByteArray f10139a = new ParsableByteArray();

    /* renamed from: e */
    public long f10143e = -9223372036854775807L;

    /* renamed from: f */
    public int f10144f = -1;

    static {
        byte[] bArr = NalUnitUtil.f26397a;
        f10137i = new ParsableByteArray(bArr);
        f10138j = bArr.length;
    }

    public RtpH264Reader(RtpPayloadFormat oVar) {
        this.f10140b = oVar;
    }

    /* renamed from: e */
    public static int m8329e(TrackOutput tVar) {
        ParsableByteArray b0Var = f10137i;
        int i = f10138j;
        tVar.m9212a(b0Var, i);
        b0Var.m732E(0);
        return i;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: a */
    public void mo8328a(long j, long j2) {
        this.f10143e = j;
        this.f10145g = 0;
        this.f10146h = j2;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: b */
    public void mo8327b(long j, int i) {
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: c */
    public void mo8326c(ParsableByteArray b0Var, long j, int i, boolean z) {
        try {
            int i2 = b0Var.f26283a[0] & 31;
            C5817h0.m2418v(this.f10141c);
            int i3 = 1;
            if (i2 > 0 && i2 < 24) {
                int a = b0Var.m730a();
                this.f10145g = m8329e(this.f10141c) + this.f10145g;
                this.f10141c.m9212a(b0Var, a);
                this.f10145g += a;
                if ((b0Var.f26283a[0] & 31) != 5) {
                    i3 = 0;
                }
                this.f10142d = i3;
            } else if (i2 == 24) {
                b0Var.m711t();
                while (b0Var.m730a() > 4) {
                    int y = b0Var.m706y();
                    this.f10145g = m8329e(this.f10141c) + this.f10145g;
                    this.f10141c.m9212a(b0Var, y);
                    this.f10145g += y;
                }
                this.f10142d = 0;
            } else if (i2 == 28) {
                byte[] bArr = b0Var.f26283a;
                byte b = bArr[0];
                byte b2 = bArr[1];
                int i4 = (b & 224) | (b2 & 31);
                boolean z2 = (b2 & 128) > 0;
                boolean z3 = (b2 & 64) > 0;
                if (z2) {
                    this.f10145g = m8329e(this.f10141c) + this.f10145g;
                    byte[] bArr2 = b0Var.f26283a;
                    bArr2[1] = (byte) i4;
                    this.f10139a.m735B(bArr2);
                    this.f10139a.m732E(1);
                } else {
                    int i5 = (this.f10144f + 1) % 65535;
                    if (i != i5) {
                        Log.w("RtpH264Reader", C6958m0.m615n("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i5), Integer.valueOf(i)));
                    } else {
                        this.f10139a.m735B(bArr);
                        this.f10139a.m732E(2);
                    }
                }
                int a2 = this.f10139a.m730a();
                this.f10141c.m9212a(this.f10139a, a2);
                this.f10145g += a2;
                if (z3) {
                    if ((i4 & 31) != 5) {
                        i3 = 0;
                    }
                    this.f10142d = i3;
                }
            } else {
                throw new ParserException(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)));
            }
            if (z) {
                if (this.f10143e == -9223372036854775807L) {
                    this.f10143e = j;
                }
                this.f10141c.mo298c(C6958m0.m637P(j - this.f10143e, 1000000L, 90000L) + this.f10146h, this.f10142d, this.f10145g, 0, null);
                this.f10145g = 0;
            }
            this.f10144f = i;
        } catch (IndexOutOfBoundsException e) {
            throw new ParserException(e);
        }
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: d */
    public void mo8325d(ExtractorOutput iVar, int i) {
        TrackOutput q = iVar.mo328q(i, 2);
        this.f10141c = q;
        int i2 = C6958m0.f26345a;
        q.mo297d(this.f10140b.f9765c);
    }
}
