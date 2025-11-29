package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p126e2.C1784b;
import p063c.p120j.p121a.p122a.p143j2.C2128x;

/* renamed from: c.j.a.a.j2.q */
/* loaded from: classes.dex */
public interface AbstractC2111q {

    /* renamed from: c.j.a.a.j2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC2112a {

        /* renamed from: a */
        public static final AbstractC2112a f9127a = new C2128x.C2130b();

        /* renamed from: a */
        AbstractC2111q mo19666a(MediaCodec mediaCodec);
    }

    /* renamed from: c.j.a.a.j2.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC2113b {
        /* renamed from: a */
        void mo11736a(AbstractC2111q abstractC2111q, long j, long j2);
    }

    /* renamed from: a */
    void mo19682a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i);

    /* renamed from: b */
    void mo19681b(int i, int i2, C1784b c1784b, long j, int i3);

    /* renamed from: c */
    MediaFormat mo19680c();

    /* renamed from: d */
    void mo19679d(Bundle bundle);

    /* renamed from: e */
    void mo19678e(int i, long j);

    /* renamed from: f */
    int mo19677f();

    void flush();

    /* renamed from: g */
    int mo19676g(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: h */
    void mo19675h(AbstractC2113b abstractC2113b, Handler handler);

    /* renamed from: i */
    void mo19674i(int i, boolean z);

    /* renamed from: j */
    void mo19673j(int i);

    /* renamed from: k */
    ByteBuffer mo19672k(int i);

    /* renamed from: l */
    void mo19671l(Surface surface);

    /* renamed from: m */
    void mo19670m(int i, int i2, int i3, long j, int i4);

    /* renamed from: n */
    ByteBuffer mo19669n(int i);

    void release();

    void start();
}
