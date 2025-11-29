package p063c.p120j.p121a.p122a.p126e2;

import android.media.MediaCodec;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.e2.b */
/* loaded from: classes.dex */
public final class C1784b {

    /* renamed from: a */
    public byte[] f7733a;

    /* renamed from: b */
    public byte[] f7734b;

    /* renamed from: c */
    public int f7735c;

    /* renamed from: d */
    public int[] f7736d;

    /* renamed from: e */
    public int[] f7737e;

    /* renamed from: f */
    public int f7738f;

    /* renamed from: g */
    public int f7739g;

    /* renamed from: h */
    public int f7740h;

    /* renamed from: i */
    private final MediaCodec.CryptoInfo f7741i;

    /* renamed from: j */
    private final C1786b f7742j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.e2.b$b */
    /* loaded from: classes.dex */
    public static final class C1786b {

        /* renamed from: a */
        private final MediaCodec.CryptoInfo f7743a;

        /* renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f7744b;

        private C1786b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f7743a = cryptoInfo;
            this.f7744b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* renamed from: b */
        public void m20843b(int i, int i2) {
            this.f7744b.set(i, i2);
            this.f7743a.setPattern(this.f7744b);
        }
    }

    public C1784b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f7741i = cryptoInfo;
        this.f7742j = C2500p0.f10500a >= 24 ? new C1786b(cryptoInfo) : null;
    }

    /* renamed from: a */
    public MediaCodec.CryptoInfo m20847a() {
        return this.f7741i;
    }

    /* renamed from: b */
    public void m20846b(int i) {
        if (i == 0) {
            return;
        }
        if (this.f7736d == null) {
            int[] iArr = new int[1];
            this.f7736d = iArr;
            this.f7741i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f7736d;
        iArr2[0] = iArr2[0] + i;
    }

    /* renamed from: c */
    public void m20845c(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f7738f = i;
        this.f7736d = iArr;
        this.f7737e = iArr2;
        this.f7734b = bArr;
        this.f7733a = bArr2;
        this.f7735c = i2;
        this.f7739g = i3;
        this.f7740h = i4;
        MediaCodec.CryptoInfo cryptoInfo = this.f7741i;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (C2500p0.f10500a >= 24) {
            ((C1786b) C2469f.m18567e(this.f7742j)).m20843b(i3, i4);
        }
    }
}
