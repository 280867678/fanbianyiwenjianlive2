package com.tencent.liteav.g;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: VideoJoinDecAndDemuxPreview.java */
/* loaded from: classes3.dex */
public class m {
    private c c;
    private com.tencent.liteav.g.a d;
    private List<i> e;
    private i k;
    private i l;
    private long p;
    private boolean q;
    private e r;
    private long s;
    private long t;
    private e v;
    private long w;
    private long x;
    private long z;

    /* renamed from: a  reason: collision with root package name */
    private final String f1140a = "VideoJoinDecAndDemuxPreview";
    private long m = -1;
    private long n = -1;
    private long o = -1;
    private boolean u = true;
    private Object y = new Object();
    private AtomicInteger f = new AtomicInteger(1);

    /* renamed from: b  reason: collision with root package name */
    private t f1141b = t.a();
    private HandlerThread g = new HandlerThread("video_handler_thread");
    private b i = new b(this.g.getLooper());
    private HandlerThread h = new HandlerThread("audio_handler_thread");
    private a j = new a(this.h.getLooper());

    public m() {
        this.g.start();
        this.h.start();
    }

    public void a(List<i> list) {
        this.e = list;
    }

    public void a(c cVar) {
        synchronized (this.y) {
            this.c = cVar;
        }
    }

    public void a(com.tencent.liteav.g.a aVar) {
        synchronized (this.y) {
            this.d = aVar;
        }
    }

    public synchronized void a() {
        TXCLog.e("VideoJoinDecAndDemuxPreview", Ad.TYPE_START);
        if (this.f.get() == 2) {
            TXCLog.e("VideoJoinDecAndDemuxPreview", "start ignore, mCurrentState = " + this.f.get());
            return;
        }
        this.u = true;
        this.f1141b.l();
        this.f.set(2);
        this.i.sendEmptyMessage(101);
        this.j.sendEmptyMessage(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
    }

    public synchronized void b() {
        TXCLog.e("VideoJoinDecAndDemuxPreview", "stop");
        if (this.f.get() == 1) {
            TXCLog.e("VideoJoinDecAndDemuxPreview", "stop(), mCurrentState in stop, ignore");
            return;
        }
        this.f.set(1);
        this.i.sendEmptyMessage(103);
        this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_VERSION_ERROR);
    }

    public synchronized void c() {
        int i = this.f.get();
        if (!(i == 3 || i == 1)) {
            this.f.set(3);
            this.i.sendEmptyMessage(104);
            this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_INVALID);
            return;
        }
        TXCLog.e("VideoJoinDecAndDemuxPreview", "pause ignore, current state = " + i);
    }

    public synchronized void d() {
        int i = this.f.get();
        if (!(i == 1 || i == 2)) {
            this.f.set(2);
            this.i.sendEmptyMessage(102);
            this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
            return;
        }
        TXCLog.e("VideoJoinDecAndDemuxPreview", "resume ignore, state = " + i);
    }

    public void a(boolean z) {
        this.u = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoJoinDecAndDemuxPreview.java */
    /* loaded from: classes3.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                    m.this.k();
                    m.this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
                    return;
                case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                    m.this.e();
                    return;
                case TbsListener.ErrorCode.APK_VERSION_ERROR /* 203 */:
                    m.this.j.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
                    m.this.l();
                    m.this.o = -1L;
                    m.this.v = null;
                    m.this.t = 0L;
                    return;
                case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                    m.this.j.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
                    m.this.o = -1L;
                    m.this.v = null;
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoJoinDecAndDemuxPreview.java */
    /* loaded from: classes3.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 101:
                    m.this.m();
                    m.this.i.sendEmptyMessage(102);
                    return;
                case 102:
                    m.this.g();
                    return;
                case 103:
                    m.this.i.removeMessages(102);
                    m.this.n();
                    m.this.r = null;
                    m.this.m = -1L;
                    m.this.n = -1L;
                    m.this.p = -1L;
                    m.this.s = 0L;
                    return;
                case 104:
                    m.this.i.removeMessages(102);
                    m.this.r = null;
                    m.this.m = -1L;
                    m.this.n = -1L;
                    m.this.p = -1L;
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!this.u) {
            this.j.sendEmptyMessageDelayed(TbsListener.ErrorCode.APK_PATH_ERROR, 10L);
            return;
        }
        e eVar = null;
        if (this.l.f() != null) {
            this.l.r();
            eVar = this.l.t();
            if (eVar == null) {
                this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
                return;
            }
            TXCLog.w("VideoJoinDecAndDemuxPreview", "before:" + eVar.e() + ",after:" + (eVar.e() + this.t));
            eVar.a(eVar.e() + this.t);
            if (eVar != null) {
                TXCLog.i("lyj", "====:" + eVar.e() + ",len:" + eVar.g() + ",mEOFAudioFrameUs:" + this.t + ",flag:" + eVar.f());
            }
        } else if (Build.VERSION.SDK_INT >= 16) {
            eVar = f();
        }
        if (!eVar.p()) {
            if (this.v == null) {
                this.o = System.currentTimeMillis();
            }
            this.v = eVar;
            a(eVar);
            this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
        } else if (this.f1141b.k()) {
            if (this.f1141b.j() && this.k.o()) {
                TXCLog.i("VideoJoinDecAndDemuxPreview", "throw last audio");
                a(eVar);
                synchronized (this) {
                    this.f.set(1);
                }
            }
            this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_VERSION_ERROR);
        } else {
            long j = 1024000000 / this.v.j();
            this.t = this.v.e() + j;
            TXCLog.i("VideoJoinDecAndDemuxPreview", "mEOFAudioFrameUs:" + this.t + ",mCurrentAudioDuration:" + this.x);
            long j2 = this.t;
            long j3 = this.x;
            if (j2 < j3) {
                int i = (int) ((j3 - j2) / j);
                TXCLog.i("VideoJoinDecAndDemuxPreview", "count:" + i);
                for (int i2 = 0; i2 < i; i2++) {
                    a(j);
                }
                this.t = this.x;
            }
            i();
            this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
        }
    }

    private e f() {
        MediaFormat g;
        if (Build.VERSION.SDK_INT < 16 || (g = t.a().g()) == null) {
            return null;
        }
        int integer = g.getInteger("sample-rate");
        int integer2 = g.getInteger("channel-count");
        long j = 1024000000 / integer;
        int i = integer2 * 2048;
        e eVar = new e("audio/mp4a-latm", ByteBuffer.allocate(i), new MediaCodec.BufferInfo());
        eVar.g(integer);
        eVar.h(integer2);
        eVar.d(i);
        long j2 = 0;
        e eVar2 = this.v;
        if (eVar2 != null) {
            j2 = eVar2.e() + j;
        }
        if (j2 >= this.x) {
            eVar.c(4);
        }
        eVar.a(j2);
        return eVar;
    }

    public void a(long j) {
        this.v.a(ByteBuffer.allocate(this.v.g()));
        e eVar = new e(this.v.a(), this.v.b(), this.v.o());
        eVar.a(this.v.c());
        eVar.b(this.v.d());
        eVar.g(this.v.j());
        eVar.h(this.v.k());
        eVar.a(this.v.e() + j);
        this.v = eVar;
        TXCLog.d("VideoJoinDecAndDemuxPreview", "------insertEmptyAudioFrame--------");
        a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.m >= 0) {
            if (this.q) {
                b(this.r);
            } else if (!h()) {
                this.i.sendEmptyMessageDelayed(102, 5L);
                return;
            } else {
                b(this.r);
            }
        }
        this.k.q();
        e s = this.k.s();
        if (s == null) {
            this.i.sendEmptyMessage(102);
            return;
        }
        s.a(s.e() + this.s);
        if (s.p()) {
            if (this.f1141b.j()) {
                if (this.f1141b.k() && this.l.p()) {
                    TXCLog.i("VideoJoinDecAndDemuxPreview", "throw last video");
                    b(s);
                    this.f.set(1);
                    this.w = 0L;
                }
                this.i.sendEmptyMessage(103);
                return;
            }
            this.s = this.r.e();
            TXCLog.i("VideoJoinDecAndDemuxPreview", "mEOFVideoFrameUs:" + this.s + ",mCurrentVideoDuration:" + this.w);
            long j = this.s;
            long j2 = this.w;
            if (j != j2) {
                this.s = j2;
            }
            j();
            this.i.sendEmptyMessage(102);
        } else if (s.e() > this.w) {
            TXCLog.i("VideoJoinDecAndDemuxPreview", "dropOne");
            this.i.sendEmptyMessage(102);
        } else {
            this.r = s;
            this.m = s.e() / 1000;
            if (this.n < 0) {
                this.n = this.m;
                long j3 = this.o;
                if (j3 > 0) {
                    this.p = j3;
                    TXCLog.i("VideoJoinDecAndDemuxPreview", "mTimelineMs get AudioFrame:" + this.o);
                } else {
                    this.p = System.currentTimeMillis();
                    TXCLog.i("VideoJoinDecAndDemuxPreview", "mTimelineMs get SystemTime:" + this.p);
                }
                this.q = true;
                this.i.sendEmptyMessage(102);
                return;
            }
            this.q = false;
            this.i.sendEmptyMessageDelayed(102, 5L);
        }
    }

    private boolean h() {
        long currentTimeMillis = System.currentTimeMillis();
        this.m = this.r.e() / 1000;
        return Math.abs(this.m - this.n) < currentTimeMillis - this.p;
    }

    private void i() {
        if (!this.f1141b.i()) {
            TXCLog.e("VideoJoinDecAndDemuxPreview", "isAllReadEOF");
            this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_VERSION_ERROR);
            return;
        }
        this.l = this.f1141b.e();
        this.x += this.l.j();
        this.j.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
    }

    private void j() {
        if (!this.f1141b.f()) {
            TXCLog.e("VideoJoinDecAndDemuxPreview", "isAllReadEOF");
            this.i.sendEmptyMessage(103);
            return;
        }
        this.k = this.f1141b.d();
        this.w += this.k.j();
        TXCLog.i("VideoJoinDecAndDemuxPreview", "Duration :" + this.k.j());
        this.i.sendEmptyMessage(102);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        TXCLog.i("VideoJoinDecAndDemuxPreview", "startAudioDecoder");
        List<i> c = t.a().c();
        for (int i = 0; i < c.size(); i++) {
            i iVar = c.get(i);
            iVar.d();
            iVar.m();
        }
        this.l = this.f1141b.e();
        this.x = this.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        TXCLog.i("VideoJoinDecAndDemuxPreview", "stopAudioDecoder");
        List<i> c = t.a().c();
        for (int i = 0; i < c.size(); i++) {
            c.get(i).n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        TXCLog.i("VideoJoinDecAndDemuxPreview", "startVideoDecoder");
        List<i> c = t.a().c();
        for (int i = 0; i < c.size(); i++) {
            i iVar = c.get(i);
            iVar.c();
            iVar.k();
        }
        this.k = this.f1141b.d();
        this.w = this.k.j();
        TXCLog.i("VideoJoinDecAndDemuxPreview", "Duration :" + this.k.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        TXCLog.i("VideoJoinDecAndDemuxPreview", "stopVideoDecoder");
        List<i> c = t.a().c();
        for (int i = 0; i < c.size(); i++) {
            c.get(i).l();
        }
    }

    private void a(e eVar) {
        synchronized (this.y) {
            if (this.d != null) {
                TXCLog.d("VideoJoinDecAndDemuxPreview", "source:" + this.l.f1130a + ",throwOutAudioFrame: " + eVar.e());
                this.d.a(eVar, this.l);
            }
        }
    }

    private void b(e eVar) {
        synchronized (this.y) {
            if (!(this.c == null || eVar.e() == this.z)) {
                TXCLog.d("VideoJoinDecAndDemuxPreview", "source:" + this.k.f1130a + ",throwOutVideoFrame: " + eVar.e());
                this.c.a(eVar, this.k);
                this.z = eVar.e();
            }
        }
    }
}
