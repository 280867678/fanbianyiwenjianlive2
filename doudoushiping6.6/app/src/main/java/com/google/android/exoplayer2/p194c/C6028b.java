package com.google.android.exoplayer2.p194c;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.c.b */
/* loaded from: classes4.dex */
public final class C6028b {

    /* renamed from: a */
    public byte[] f17800a;

    /* renamed from: b */
    public byte[] f17801b;

    /* renamed from: c */
    public int f17802c;

    /* renamed from: d */
    public int[] f17803d;

    /* renamed from: e */
    public int[] f17804e;

    /* renamed from: f */
    public int f17805f;

    /* renamed from: g */
    public int f17806g;

    /* renamed from: h */
    public int f17807h;

    /* renamed from: i */
    private final MediaCodec.CryptoInfo f17808i;

    /* renamed from: j */
    private final C6030a f17809j;

    public C6028b() {
        this.f17808i = C6812ad.f22479a >= 16 ? m50771b() : null;
        this.f17809j = C6812ad.f22479a >= 24 ? new C6030a(this.f17808i) : null;
    }

    /* renamed from: a */
    public void m50772a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f17805f = i;
        this.f17803d = iArr;
        this.f17804e = iArr2;
        this.f17801b = bArr;
        this.f17800a = bArr2;
        this.f17802c = i2;
        this.f17806g = i3;
        this.f17807h = i4;
        if (C6812ad.f22479a >= 16) {
            m50770c();
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    public MediaCodec.CryptoInfo m50773a() {
        return this.f17808i;
    }

    @TargetApi(16)
    /* renamed from: b */
    private MediaCodec.CryptoInfo m50771b() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    /* renamed from: c */
    private void m50770c() {
        MediaCodec.CryptoInfo cryptoInfo = this.f17808i;
        cryptoInfo.numSubSamples = this.f17805f;
        cryptoInfo.numBytesOfClearData = this.f17803d;
        cryptoInfo.numBytesOfEncryptedData = this.f17804e;
        cryptoInfo.key = this.f17801b;
        cryptoInfo.iv = this.f17800a;
        cryptoInfo.mode = this.f17802c;
        if (C6812ad.f22479a >= 24) {
            this.f17809j.m50769a(this.f17806g, this.f17807h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(24)
    /* renamed from: com.google.android.exoplayer2.c.b$a */
    /* loaded from: classes4.dex */
    public static final class C6030a {

        /* renamed from: a */
        private final MediaCodec.CryptoInfo f17810a;

        /* renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f17811b;

        private C6030a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f17810a = cryptoInfo;
            this.f17811b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m50769a(int i, int i2) {
            this.f17811b.set(i, i2);
            this.f17810a.setPattern(this.f17811b);
        }
    }
}
