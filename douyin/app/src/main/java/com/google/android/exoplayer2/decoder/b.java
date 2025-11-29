package com.google.android.exoplayer2.decoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.google.android.exoplayer2.util.b0;

/* compiled from: CryptoInfo.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f4555a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f4556b;

    /* renamed from: c  reason: collision with root package name */
    public int f4557c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f4558d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    private final MediaCodec.CryptoInfo i;
    private final C0180b j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CryptoInfo.java */
    @TargetApi(24)
    /* renamed from: com.google.android.exoplayer2.decoder.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0180b {

        /* renamed from: a  reason: collision with root package name */
        private final MediaCodec.CryptoInfo f4559a;

        /* renamed from: b  reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f4560b;

        private C0180b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f4559a = cryptoInfo;
            this.f4560b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2) {
            this.f4560b.set(i, i2);
            this.f4559a.setPattern(this.f4560b);
        }
    }

    public b() {
        this.i = b0.f5637a >= 16 ? b() : null;
        this.j = b0.f5637a >= 24 ? new C0180b(this.i) : null;
    }

    @TargetApi(16)
    private MediaCodec.CryptoInfo b() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    private void c() {
        MediaCodec.CryptoInfo cryptoInfo = this.i;
        cryptoInfo.numSubSamples = this.f;
        cryptoInfo.numBytesOfClearData = this.f4558d;
        cryptoInfo.numBytesOfEncryptedData = this.e;
        cryptoInfo.key = this.f4556b;
        cryptoInfo.iv = this.f4555a;
        cryptoInfo.mode = this.f4557c;
        if (b0.f5637a >= 24) {
            this.j.a(this.g, this.h);
        }
    }

    public void a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f = i;
        this.f4558d = iArr;
        this.e = iArr2;
        this.f4556b = bArr;
        this.f4555a = bArr2;
        this.f4557c = i2;
        this.g = i3;
        this.h = i4;
        if (b0.f5637a >= 16) {
            c();
        }
    }

    @TargetApi(16)
    public MediaCodec.CryptoInfo a() {
        return this.i;
    }
}
