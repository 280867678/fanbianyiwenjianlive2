package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p124e2.C1760b;
import p063c.p118i.p119a.p120a.p141j2.C2104x;

/* renamed from: c.i.a.a.j2.q */
/* loaded from: classes.dex */
public interface AbstractC2087q {

    /* renamed from: c.i.a.a.j2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC2088a {

        /* renamed from: a */
        public static final AbstractC2088a f9099a = new C2104x.C2106b();

        /* renamed from: a */
        AbstractC2087q mo18659a(MediaCodec mediaCodec);
    }

    /* renamed from: c.i.a.a.j2.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC2089b {
        /* renamed from: a */
        void mo10826a(AbstractC2087q abstractC2087q, long j, long j2);
    }

    /* renamed from: a */
    void mo18675a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i);

    /* renamed from: b */
    void mo18674b(int i, int i2, C1760b c1760b, long j, int i3);

    /* renamed from: c */
    MediaFormat mo18673c();

    /* renamed from: d */
    void mo18672d(Bundle bundle);

    /* renamed from: e */
    void mo18671e(int i, long j);

    /* renamed from: f */
    int mo18670f();

    void flush();

    /* renamed from: g */
    int mo18669g(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: h */
    void mo18668h(AbstractC2089b abstractC2089b, Handler handler);

    /* renamed from: i */
    void mo18667i(int i, boolean z);

    /* renamed from: j */
    void mo18666j(int i);

    /* renamed from: k */
    ByteBuffer mo18665k(int i);

    /* renamed from: l */
    void mo18664l(Surface surface);

    /* renamed from: m */
    void mo18663m(int i, int i2, int i3, long j, int i4);

    /* renamed from: n */
    ByteBuffer mo18662n(int i);

    void release();

    void start();
}
