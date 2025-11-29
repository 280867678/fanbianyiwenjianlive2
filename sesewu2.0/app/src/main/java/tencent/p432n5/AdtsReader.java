package tencent.p432n5;

import java.util.Arrays;
import tencent.p120d5.DummyTrackOutput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.k */
/* loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {

    /* renamed from: v */
    public static final byte[] f14428v = {73, 68, 51};

    /* renamed from: a */
    public final boolean f14429a;

    /* renamed from: d */
    public final String f14432d;

    /* renamed from: e */
    public String f14433e;

    /* renamed from: f */
    public TrackOutput f14434f;

    /* renamed from: g */
    public TrackOutput f14435g;

    /* renamed from: h */
    public int f14436h;

    /* renamed from: i */
    public int f14437i;

    /* renamed from: j */
    public int f14438j;

    /* renamed from: k */
    public boolean f14439k;

    /* renamed from: l */
    public boolean f14440l;

    /* renamed from: o */
    public int f14443o;

    /* renamed from: p */
    public boolean f14444p;

    /* renamed from: r */
    public int f14446r;

    /* renamed from: s */
    public long f14447s;

    /* renamed from: t */
    public TrackOutput f14448t;

    /* renamed from: u */
    public long f14449u;

    /* renamed from: b */
    public final ParsableBitArray f14430b = new ParsableBitArray(new byte[7]);

    /* renamed from: c */
    public final ParsableByteArray f14431c = new ParsableByteArray(Arrays.copyOf(f14428v, 10));

    /* renamed from: m */
    public int f14441m = -1;

    /* renamed from: n */
    public int f14442n = -1;

    /* renamed from: q */
    public long f14445q = -9223372036854775807L;

    public AdtsReader(boolean z, String str) {
        m6862h();
        this.f14429a = z;
        this.f14432d = str;
    }

    /* renamed from: g */
    public static boolean m6863g(int i) {
        return (i & 65526) == 65520;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14440l = false;
        m6862h();
    }

    /* renamed from: b */
    public final boolean m6864b(ParsableByteArray b0Var, byte[] bArr, int i) {
        int min = Math.min(b0Var.m730a(), i - this.f14437i);
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, this.f14437i, min);
        b0Var.f26284b += min;
        int i2 = this.f14437i + min;
        this.f14437i = i2;
        return i2 == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0258 A[EDGE_INSN: B:142:0x0258->B:93:0x0258 ?: BREAK  , SYNTHETIC] */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r18) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.AdtsReader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14447s = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14433e = dVar.m6869b();
        TrackOutput q = iVar.mo328q(dVar.m6868c(), 1);
        this.f14434f = q;
        this.f14448t = q;
        if (this.f14429a) {
            dVar.m6870a();
            TrackOutput q2 = iVar.mo328q(dVar.m6868c(), 5);
            this.f14435g = q2;
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22224a = dVar.m6869b();
            bVar.f22234k = "application/id3";
            q2.mo297d(bVar.m2579a());
            return;
        }
        this.f14435g = new DummyTrackOutput();
    }

    /* renamed from: h */
    public final void m6862h() {
        this.f14436h = 0;
        this.f14437i = 0;
        this.f14438j = 256;
    }

    /* renamed from: i */
    public final boolean m6861i(ParsableByteArray b0Var, byte[] bArr, int i) {
        if (b0Var.m730a() < i) {
            return false;
        }
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, i);
        b0Var.f26284b += i;
        return true;
    }
}
