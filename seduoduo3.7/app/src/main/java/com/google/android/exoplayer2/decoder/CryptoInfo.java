package com.google.android.exoplayer2.decoder;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class CryptoInfo {
    @Nullable

    /* renamed from: a */
    public byte[] f14827a;
    @Nullable

    /* renamed from: b */
    public byte[] f14828b;

    /* renamed from: c */
    public int f14829c;
    @Nullable

    /* renamed from: d */
    public int[] f14830d;
    @Nullable

    /* renamed from: e */
    public int[] f14831e;

    /* renamed from: f */
    public int f14832f;

    /* renamed from: g */
    public int f14833g;

    /* renamed from: h */
    public int f14834h;

    /* renamed from: i */
    public final MediaCodec.CryptoInfo f14835i = new MediaCodec.CryptoInfo();
    @Nullable

    /* renamed from: j */
    public final PatternHolderV24 f14836j;

    /* loaded from: classes.dex */
    private static final class PatternHolderV24 {

        /* renamed from: a */
        public final MediaCodec.CryptoInfo f14837a;

        /* renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f14838b;

        public PatternHolderV24(MediaCodec.CryptoInfo cryptoInfo) {
            this.f14837a = cryptoInfo;
            this.f14838b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* renamed from: a */
        public final void m29588a(int i, int i2) {
            this.f14838b.set(i, i2);
            this.f14837a.setPattern(this.f14838b);
        }
    }

    public CryptoInfo() {
        this.f14836j = Util.f19577a >= 24 ? new PatternHolderV24(this.f14835i) : null;
    }

    /* renamed from: a */
    public void m29589a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f14832f = i;
        this.f14830d = iArr;
        this.f14831e = iArr2;
        this.f14828b = bArr;
        this.f14827a = bArr2;
        this.f14829c = i2;
        this.f14833g = i3;
        this.f14834h = i4;
        MediaCodec.CryptoInfo cryptoInfo = this.f14835i;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (Util.f19577a >= 24) {
            PatternHolderV24 patternHolderV24 = this.f14836j;
            Assertions.m25717a(patternHolderV24);
            patternHolderV24.m29588a(i3, i4);
        }
    }

    /* renamed from: a */
    public MediaCodec.CryptoInfo m29591a() {
        return this.f14835i;
    }

    /* renamed from: a */
    public void m29590a(int i) {
        if (i != 0) {
            if (this.f14830d == null) {
                this.f14830d = new int[1];
                this.f14835i.numBytesOfClearData = this.f14830d;
            }
            int[] iArr = this.f14830d;
            iArr[0] = iArr[0] + i;
        }
    }
}
