package p067e.p170j.p171a.p172a.p175j0;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.j0.b */
/* loaded from: classes.dex */
public final class CryptoInfo {

    /* renamed from: a */
    public byte[] f13646a;

    /* renamed from: b */
    public byte[] f13647b;

    /* renamed from: c */
    public int f13648c;

    /* renamed from: d */
    public int[] f13649d;

    /* renamed from: e */
    public int[] f13650e;

    /* renamed from: f */
    public int f13651f;

    /* renamed from: g */
    public int f13652g;

    /* renamed from: h */
    public int f13653h;

    /* renamed from: i */
    public final MediaCodec.CryptoInfo f13654i;

    /* renamed from: j */
    public final C4379b f13655j;

    /* compiled from: CryptoInfo.java */
    @TargetApi(24)
    /* renamed from: e.j.a.a.j0.b$b */
    /* loaded from: classes.dex */
    public static final class C4379b {

        /* renamed from: a */
        public final MediaCodec.CryptoInfo f13656a;

        /* renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f13657b;

        public C4379b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f13656a = cryptoInfo;
            this.f13657b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* renamed from: a */
        public final void m8513a(int i, int i2) {
            this.f13657b.set(i, i2);
            this.f13656a.setPattern(this.f13657b);
        }
    }

    public CryptoInfo() {
        this.f13654i = C4643i0.f16423a >= 16 ? m8515b() : null;
        this.f13655j = C4643i0.f16423a >= 24 ? new C4379b(this.f13654i) : null;
    }

    /* renamed from: a */
    public void m8516a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f13651f = i;
        this.f13649d = iArr;
        this.f13650e = iArr2;
        this.f13647b = bArr;
        this.f13646a = bArr2;
        this.f13648c = i2;
        this.f13652g = i3;
        this.f13653h = i4;
        if (C4643i0.f16423a >= 16) {
            m8514c();
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    public final MediaCodec.CryptoInfo m8515b() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    /* renamed from: c */
    public final void m8514c() {
        MediaCodec.CryptoInfo cryptoInfo = this.f13654i;
        cryptoInfo.numSubSamples = this.f13651f;
        cryptoInfo.numBytesOfClearData = this.f13649d;
        cryptoInfo.numBytesOfEncryptedData = this.f13650e;
        cryptoInfo.key = this.f13647b;
        cryptoInfo.iv = this.f13646a;
        cryptoInfo.mode = this.f13648c;
        if (C4643i0.f16423a >= 24) {
            this.f13655j.m8513a(this.f13652g, this.f13653h);
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public MediaCodec.CryptoInfo m8517a() {
        return this.f13654i;
    }
}
