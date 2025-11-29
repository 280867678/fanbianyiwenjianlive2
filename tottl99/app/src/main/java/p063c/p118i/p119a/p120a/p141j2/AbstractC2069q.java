package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.C1742b;
import p063c.p118i.p119a.p120a.p141j2.C2086x;

/* renamed from: c.i.a.a.j2.q */
/* loaded from: classes.dex */
public interface AbstractC2069q {

    /* renamed from: c.i.a.a.j2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC2070a {

        /* renamed from: a */
        public static final AbstractC2070a f9093a = new C2086x.C2088b();

        /* renamed from: a */
        AbstractC2069q mo7888a(MediaCodec mediaCodec);
    }

    /* renamed from: c.i.a.a.j2.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC2071b {
        /* renamed from: a */
        void mo7918a(AbstractC2069q abstractC2069q, long j, long j2);
    }

    /* renamed from: a */
    void mo7870a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i);

    /* renamed from: b */
    void mo7871b(int i, int i2, C1742b c1742b, long j, int i3);

    /* renamed from: c */
    MediaFormat mo7872c();

    /* renamed from: d */
    void mo7873d(Bundle bundle);

    /* renamed from: e */
    void mo7874e(int i, long j);

    /* renamed from: f */
    int mo7875f();

    void flush();

    /* renamed from: g */
    int mo7877g(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: h */
    void mo7878h(AbstractC2071b abstractC2071b, Handler handler);

    /* renamed from: i */
    void mo7879i(int i, boolean z);

    /* renamed from: j */
    void mo7880j(int i);

    /* renamed from: k */
    ByteBuffer mo7881k(int i);

    /* renamed from: l */
    void mo7882l(Surface surface);

    /* renamed from: m */
    void mo7883m(int i, int i2, int i3, long j, int i4);

    /* renamed from: n */
    ByteBuffer mo7884n(int i);

    void release();

    void start();
}
