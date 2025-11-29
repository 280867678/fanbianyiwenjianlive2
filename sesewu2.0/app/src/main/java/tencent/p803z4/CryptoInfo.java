package tencent.p803z4;

import android.media.MediaCodec;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.z4.b */
/* loaded from: classes.dex */
public final class CryptoInfo {

    /* renamed from: a */
    public byte[] f26931a;

    /* renamed from: b */
    public byte[] f26932b;

    /* renamed from: c */
    public int f26933c;

    /* renamed from: d */
    public int[] f26934d;

    /* renamed from: e */
    public int[] f26935e;

    /* renamed from: f */
    public int f26936f;

    /* renamed from: g */
    public int f26937g;

    /* renamed from: h */
    public int f26938h;

    /* renamed from: i */
    public final MediaCodec.CryptoInfo f26939i;

    /* renamed from: j */
    public final C7125b f26940j;

    /* compiled from: CryptoInfo.java */
    /* renamed from: tencent.z4.b$b */
    /* loaded from: classes.dex */
    public static final class C7125b {

        /* renamed from: a */
        public final MediaCodec.CryptoInfo f26941a;

        /* renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f26942b = new MediaCodec.CryptoInfo.Pattern(0, 0);

        public C7125b(MediaCodec.CryptoInfo cryptoInfo, C7124a aVar) {
            this.f26941a = cryptoInfo;
        }
    }

    public CryptoInfo() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f26939i = cryptoInfo;
        this.f26940j = C6958m0.f26345a >= 24 ? new C7125b(cryptoInfo, null) : null;
    }
}
