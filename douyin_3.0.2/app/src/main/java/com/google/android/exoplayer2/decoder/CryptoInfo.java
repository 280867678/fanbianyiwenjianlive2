package com.google.android.exoplayer2.decoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.decoder.b */
/* loaded from: classes.dex */
public final class CryptoInfo {

    /* renamed from: a */
    public byte[] f13673a;

    /* renamed from: b */
    public byte[] f13674b;

    /* renamed from: c */
    public int f13675c;

    /* renamed from: d */
    public int[] f13676d;

    /* renamed from: e */
    public int[] f13677e;

    /* renamed from: f */
    public int f13678f;

    /* renamed from: g */
    public int f13679g;

    /* renamed from: h */
    public int f13680h;

    /* renamed from: i */
    private final MediaCodec.CryptoInfo f13681i;

    /* renamed from: j */
    private final C2113a f13682j;

    public CryptoInfo() {
        this.f13681i = C2493ab.f18334a >= 16 ? m23402b() : null;
        this.f13682j = C2493ab.f18334a >= 24 ? new C2113a(this.f13681i) : null;
    }

    /* renamed from: a */
    public void m23403a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f13678f = i;
        this.f13676d = iArr;
        this.f13677e = iArr2;
        this.f13674b = bArr;
        this.f13673a = bArr2;
        this.f13675c = i2;
        this.f13679g = i3;
        this.f13680h = i4;
        if (C2493ab.f18334a >= 16) {
            m23401c();
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public MediaCodec.CryptoInfo m23404a() {
        return this.f13681i;
    }

    @TargetApi(16)
    /* renamed from: b */
    private MediaCodec.CryptoInfo m23402b() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    /* renamed from: c */
    private void m23401c() {
        MediaCodec.CryptoInfo cryptoInfo = this.f13681i;
        cryptoInfo.numSubSamples = this.f13678f;
        cryptoInfo.numBytesOfClearData = this.f13676d;
        cryptoInfo.numBytesOfEncryptedData = this.f13677e;
        cryptoInfo.key = this.f13674b;
        cryptoInfo.iv = this.f13673a;
        cryptoInfo.mode = this.f13675c;
        if (C2493ab.f18334a >= 24) {
            this.f13682j.m23400a(this.f13679g, this.f13680h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CryptoInfo.java */
    @TargetApi(24)
    /* renamed from: com.google.android.exoplayer2.decoder.b$a */
    /* loaded from: classes.dex */
    public static final class C2113a {

        /* renamed from: a */
        private final MediaCodec.CryptoInfo f13683a;

        /* renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f13684b;

        private C2113a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f13683a = cryptoInfo;
            this.f13684b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m23400a(int i, int i2) {
            this.f13684b.set(i, i2);
            this.f13683a.setPattern(this.f13684b);
        }
    }
}
