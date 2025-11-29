package p063c.p118i.p119a.p120a.p124e2;

import android.media.MediaCodec;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.e2.b */
/* loaded from: classes.dex */
public final class C1742b {

    /* renamed from: a */
    public byte[] f7699a;

    /* renamed from: b */
    public byte[] f7700b;

    /* renamed from: c */
    public int f7701c;

    /* renamed from: d */
    public int[] f7702d;

    /* renamed from: e */
    public int[] f7703e;

    /* renamed from: f */
    public int f7704f;

    /* renamed from: g */
    public int f7705g;

    /* renamed from: h */
    public int f7706h;

    /* renamed from: i */
    private final MediaCodec.CryptoInfo f7707i;

    /* renamed from: j */
    private final C1744b f7708j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.e2.b$b */
    /* loaded from: classes.dex */
    public static final class C1744b {

        /* renamed from: a */
        private final MediaCodec.CryptoInfo f7709a;

        /* renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f7710b;

        private C1744b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f7709a = cryptoInfo;
            this.f7710b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* renamed from: b */
        public void m8458b(int i, int i2) {
            this.f7710b.set(i, i2);
            this.f7709a.setPattern(this.f7710b);
        }
    }

    public C1742b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f7707i = cryptoInfo;
        this.f7708j = C2458p0.f10466a >= 24 ? new C1744b(cryptoInfo) : null;
    }

    /* renamed from: a */
    public MediaCodec.CryptoInfo mo7385a() {
        return this.f7707i;
    }

    /* renamed from: b */
    public void mo7386b(int i) {
        if (i == 0) {
            return;
        }
        if (this.f7702d == null) {
            int[] iArr = new int[1];
            this.f7702d = iArr;
            this.f7707i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f7702d;
        iArr2[0] = iArr2[0] + i;
    }

    /* renamed from: c */
    public void mo7387c(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f7704f = i;
        this.f7702d = iArr;
        this.f7703e = iArr2;
        this.f7700b = bArr;
        this.f7699a = bArr2;
        this.f7701c = i2;
        this.f7705g = i3;
        this.f7706h = i4;
        MediaCodec.CryptoInfo cryptoInfo = this.f7707i;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (C2458p0.f10466a >= 24) {
            ((C1744b) C2427f.m11766e(this.f7708j)).m8458b(i3, i4);
        }
    }
}
