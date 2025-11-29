package tencent.p494p5;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import tencent.p494p5.SynchronousMediaCodecAdapter;
import tencent.p679v4.Format;
import tencent.p803z4.CryptoInfo;

/* renamed from: tencent.p5.r */
/* loaded from: classes.dex */
public interface MediaCodecAdapter {

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: tencent.p5.r$a */
    /* loaded from: classes.dex */
    public static final class C4284a {

        /* renamed from: a */
        public final MediaCodecInfo f17006a;

        /* renamed from: b */
        public final MediaFormat f17007b;

        /* renamed from: c */
        public final Surface f17008c;

        /* renamed from: d */
        public final MediaCrypto f17009d;

        public C4284a(MediaCodecInfo tVar, MediaFormat mediaFormat, Format y0Var, Surface surface, MediaCrypto mediaCrypto, int i) {
            this.f17006a = tVar;
            this.f17007b = mediaFormat;
            this.f17008c = surface;
            this.f17009d = mediaCrypto;
        }
    }

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: tencent.p5.r$b */
    /* loaded from: classes.dex */
    public interface AbstractC4285b {

        /* renamed from: a */
        public static final AbstractC4285b f17010a = new SynchronousMediaCodecAdapter.C4296b();

        /* renamed from: a */
        MediaCodecAdapter mo4952a(C4284a aVar);
    }

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: tencent.p5.r$c */
    /* loaded from: classes.dex */
    public interface AbstractC4286c {
    }

    /* renamed from: a */
    int mo4965a(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: b */
    void mo4964b(AbstractC4286c cVar, Handler handler);

    /* renamed from: c */
    void mo4963c(int i, boolean z);

    /* renamed from: d */
    void mo4962d(int i, int i2, CryptoInfo bVar, long j, int i3);

    /* renamed from: e */
    void mo4961e(int i);

    /* renamed from: f */
    MediaFormat mo4960f();

    void flush();

    /* renamed from: g */
    ByteBuffer mo4959g(int i);

    /* renamed from: h */
    void mo4958h(Surface surface);

    /* renamed from: i */
    void mo4957i(int i, int i2, int i3, long j, int i4);

    /* renamed from: j */
    void mo4956j(Bundle bundle);

    /* renamed from: k */
    ByteBuffer mo4955k(int i);

    /* renamed from: l */
    void mo4954l(int i, long j);

    /* renamed from: m */
    int mo4953m();

    void release();
}
