package com.google.android.exoplayer2.decoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.decoder.b */
/* loaded from: classes.dex */
public final class CryptoInfo {

    /* renamed from: a */
    public byte[] f15699a;

    /* renamed from: b */
    public byte[] f15700b;

    /* renamed from: c */
    public int f15701c;

    /* renamed from: d */
    public int[] f15702d;

    /* renamed from: e */
    public int[] f15703e;

    /* renamed from: f */
    public int f15704f;

    /* renamed from: g */
    public int f15705g;

    /* renamed from: h */
    public int f15706h;

    /* renamed from: i */
    private final MediaCodec.CryptoInfo f15707i;

    /* renamed from: j */
    private final C2475a f15708j;

    public CryptoInfo() {
        this.f15707i = C2855ab.f20360a >= 16 ? m25987b() : null;
        this.f15708j = C2855ab.f20360a >= 24 ? new C2475a(this.f15707i) : null;
    }

    /* renamed from: a */
    public void m25988a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f15704f = i;
        this.f15702d = iArr;
        this.f15703e = iArr2;
        this.f15700b = bArr;
        this.f15699a = bArr2;
        this.f15701c = i2;
        this.f15705g = i3;
        this.f15706h = i4;
        if (C2855ab.f20360a >= 16) {
            m25986c();
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public MediaCodec.CryptoInfo m25989a() {
        return this.f15707i;
    }

    @TargetApi(16)
    /* renamed from: b */
    private MediaCodec.CryptoInfo m25987b() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    /* renamed from: c */
    private void m25986c() {
        MediaCodec.CryptoInfo cryptoInfo = this.f15707i;
        cryptoInfo.numSubSamples = this.f15704f;
        cryptoInfo.numBytesOfClearData = this.f15702d;
        cryptoInfo.numBytesOfEncryptedData = this.f15703e;
        cryptoInfo.key = this.f15700b;
        cryptoInfo.iv = this.f15699a;
        cryptoInfo.mode = this.f15701c;
        if (C2855ab.f20360a >= 24) {
            this.f15708j.m25985a(this.f15705g, this.f15706h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CryptoInfo.java */
    @TargetApi(24)
    /* renamed from: com.google.android.exoplayer2.decoder.b$a */
    /* loaded from: classes.dex */
    public static final class C2475a {

        /* renamed from: a */
        private final MediaCodec.CryptoInfo f15709a;

        /* renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f15710b;

        private C2475a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f15709a = cryptoInfo;
            this.f15710b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25985a(int i, int i2) {
            this.f15710b.set(i, i2);
            this.f15709a.setPattern(this.f15710b);
        }
    }
}
