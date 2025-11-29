package p063c.p118i.p119a.p120a.p124e2;

import android.media.MediaCodec;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.e2.b */
/* loaded from: classes.dex */
public final class C1760b {

    /* renamed from: a */
    public byte[] f7705a;

    /* renamed from: b */
    public byte[] f7706b;

    /* renamed from: c */
    public int f7707c;

    /* renamed from: d */
    public int[] f7708d;

    /* renamed from: e */
    public int[] f7709e;

    /* renamed from: f */
    public int f7710f;

    /* renamed from: g */
    public int f7711g;

    /* renamed from: h */
    public int f7712h;

    /* renamed from: i */
    private final MediaCodec.CryptoInfo f7713i;

    /* renamed from: j */
    private final C1762b f7714j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.e2.b$b */
    /* loaded from: classes.dex */
    public static final class C1762b {

        /* renamed from: a */
        private final MediaCodec.CryptoInfo f7715a;

        /* renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f7716b;

        private C1762b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f7715a = cryptoInfo;
            this.f7716b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* renamed from: b */
        public void m19836b(int i, int i2) {
            this.f7716b.set(i, i2);
            this.f7715a.setPattern(this.f7716b);
        }
    }

    public C1760b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f7713i = cryptoInfo;
        this.f7714j = C2476p0.f10472a >= 24 ? new C1762b(cryptoInfo) : null;
    }

    /* renamed from: a */
    public MediaCodec.CryptoInfo m19840a() {
        return this.f7713i;
    }

    /* renamed from: b */
    public void m19839b(int i) {
        if (i == 0) {
            return;
        }
        if (this.f7708d == null) {
            int[] iArr = new int[1];
            this.f7708d = iArr;
            this.f7713i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f7708d;
        iArr2[0] = iArr2[0] + i;
    }

    /* renamed from: c */
    public void m19838c(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f7710f = i;
        this.f7708d = iArr;
        this.f7709e = iArr2;
        this.f7706b = bArr;
        this.f7705a = bArr2;
        this.f7707c = i2;
        this.f7711g = i3;
        this.f7712h = i4;
        MediaCodec.CryptoInfo cryptoInfo = this.f7713i;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (C2476p0.f10472a >= 24) {
            ((C1762b) C2445f.m17560e(this.f7714j)).m19836b(i3, i4);
        }
    }
}
