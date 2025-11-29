package e.j.a.a.j0;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import e.j.a.a.w0.i0;

/* compiled from: CryptoInfo.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f9075a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f9076b;

    /* renamed from: c  reason: collision with root package name */
    public int f9077c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f9078d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f9079e;

    /* renamed from: f  reason: collision with root package name */
    public int f9080f;

    /* renamed from: g  reason: collision with root package name */
    public int f9081g;

    /* renamed from: h  reason: collision with root package name */
    public int f9082h;

    /* renamed from: i  reason: collision with root package name */
    public final MediaCodec.CryptoInfo f9083i;
    public final C0090b j;

    /* compiled from: CryptoInfo.java */
    @TargetApi(24)
    /* renamed from: e.j.a.a.j0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0090b {

        /* renamed from: a  reason: collision with root package name */
        public final MediaCodec.CryptoInfo f9084a;

        /* renamed from: b  reason: collision with root package name */
        public final MediaCodec.CryptoInfo.Pattern f9085b;

        public C0090b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f9084a = cryptoInfo;
            this.f9085b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        public final void a(int i2, int i3) {
            this.f9085b.set(i2, i3);
            this.f9084a.setPattern(this.f9085b);
        }
    }

    public b() {
        this.f9083i = i0.f10860a >= 16 ? b() : null;
        this.j = i0.f10860a >= 24 ? new C0090b(this.f9083i) : null;
    }

    public void a(int i2, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i3, int i4, int i5) {
        this.f9080f = i2;
        this.f9078d = iArr;
        this.f9079e = iArr2;
        this.f9076b = bArr;
        this.f9075a = bArr2;
        this.f9077c = i3;
        this.f9081g = i4;
        this.f9082h = i5;
        if (i0.f10860a >= 16) {
            c();
        }
    }

    @TargetApi(16)
    public final MediaCodec.CryptoInfo b() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    public final void c() {
        MediaCodec.CryptoInfo cryptoInfo = this.f9083i;
        cryptoInfo.numSubSamples = this.f9080f;
        cryptoInfo.numBytesOfClearData = this.f9078d;
        cryptoInfo.numBytesOfEncryptedData = this.f9079e;
        cryptoInfo.key = this.f9076b;
        cryptoInfo.iv = this.f9075a;
        cryptoInfo.mode = this.f9077c;
        if (i0.f10860a >= 24) {
            this.j.a(this.f9081g, this.f9082h);
        }
    }

    @TargetApi(16)
    public MediaCodec.CryptoInfo a() {
        return this.f9083i;
    }
}
