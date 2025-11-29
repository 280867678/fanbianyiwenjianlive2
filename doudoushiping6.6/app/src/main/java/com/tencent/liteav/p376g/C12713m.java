package com.tencent.liteav.p376g;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.liteav.g.m */
/* loaded from: classes5.dex */
public class C12713m {

    /* renamed from: c */
    private AbstractC12701c f44119c;

    /* renamed from: d */
    private AbstractC12699a f44120d;

    /* renamed from: e */
    private List<C12707i> f44121e;

    /* renamed from: k */
    private C12707i f44127k;

    /* renamed from: l */
    private C12707i f44128l;

    /* renamed from: p */
    private long f44132p;

    /* renamed from: q */
    private boolean f44133q;

    /* renamed from: r */
    private C12586e f44134r;

    /* renamed from: s */
    private long f44135s;

    /* renamed from: t */
    private long f44136t;

    /* renamed from: v */
    private C12586e f44138v;

    /* renamed from: w */
    private long f44139w;

    /* renamed from: x */
    private long f44140x;

    /* renamed from: z */
    private long f44142z;

    /* renamed from: a */
    private final String f44117a = "VideoJoinDecAndDemuxPreview";

    /* renamed from: m */
    private long f44129m = -1;

    /* renamed from: n */
    private long f44130n = -1;

    /* renamed from: o */
    private long f44131o = -1;

    /* renamed from: u */
    private boolean f44137u = true;

    /* renamed from: y */
    private Object f44141y = new Object();

    /* renamed from: f */
    private AtomicInteger f44122f = new AtomicInteger(1);

    /* renamed from: b */
    private C12750t f44118b = C12750t.m28482a();

    /* renamed from: g */
    private HandlerThread f44123g = new HandlerThread("video_handler_thread");

    /* renamed from: i */
    private HandlerC12715b f44125i = new HandlerC12715b(this.f44123g.getLooper());

    /* renamed from: h */
    private HandlerThread f44124h = new HandlerThread("audio_handler_thread");

    /* renamed from: j */
    private HandlerC12714a f44126j = new HandlerC12714a(this.f44124h.getLooper());

    public C12713m() {
        this.f44123g.start();
        this.f44124h.start();
    }

    /* renamed from: a */
    public void m28638a(List<C12707i> list) {
        this.f44121e = list;
    }

    /* renamed from: a */
    public void m28642a(AbstractC12701c cVar) {
        synchronized (this.f44141y) {
            this.f44119c = cVar;
        }
    }

    /* renamed from: a */
    public void m28643a(AbstractC12699a aVar) {
        synchronized (this.f44141y) {
            this.f44120d = aVar;
        }
    }

    /* renamed from: a */
    public synchronized void m28646a() {
        TXCLog.m29916e("VideoJoinDecAndDemuxPreview", C6639b.f21503L);
        if (this.f44122f.get() == 2) {
            TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "start ignore, mCurrentState = " + this.f44122f.get());
            return;
        }
        this.f44137u = true;
        this.f44118b.m28470l();
        this.f44122f.set(2);
        this.f44125i.sendEmptyMessage(101);
        this.f44126j.sendEmptyMessage(201);
    }

    /* renamed from: b */
    public synchronized void m28636b() {
        TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "stop");
        if (this.f44122f.get() == 1) {
            TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "stop(), mCurrentState in stop, ignore");
            return;
        }
        this.f44122f.set(1);
        this.f44125i.sendEmptyMessage(103);
        this.f44126j.sendEmptyMessage(203);
    }

    /* renamed from: c */
    public synchronized void m28631c() {
        int i = this.f44122f.get();
        if (!(i == 3 || i == 1)) {
            this.f44122f.set(3);
            this.f44125i.sendEmptyMessage(104);
            this.f44126j.sendEmptyMessage(204);
            return;
        }
        TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "pause ignore, current state = " + i);
    }

    /* renamed from: d */
    public synchronized void m28628d() {
        int i = this.f44122f.get();
        if (!(i == 1 || i == 2)) {
            this.f44122f.set(2);
            this.f44125i.sendEmptyMessage(102);
            this.f44126j.sendEmptyMessage(202);
            return;
        }
        TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "resume ignore, state = " + i);
    }

    /* renamed from: a */
    public void m28637a(boolean z) {
        this.f44137u = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.g.m$a */
    /* loaded from: classes5.dex */
    public class HandlerC12714a extends Handler {
        public HandlerC12714a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 201:
                    C12713m.this.m28613k();
                    C12713m.this.f44126j.sendEmptyMessage(202);
                    return;
                case 202:
                    C12713m.this.m28625e();
                    return;
                case 203:
                    C12713m.this.f44126j.removeMessages(202);
                    C12713m.this.m28612l();
                    C12713m.this.f44131o = -1L;
                    C12713m.this.f44138v = null;
                    C12713m.this.f44136t = 0L;
                    return;
                case 204:
                    C12713m.this.f44126j.removeMessages(202);
                    C12713m.this.f44131o = -1L;
                    C12713m.this.f44138v = null;
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.g.m$b */
    /* loaded from: classes5.dex */
    public class HandlerC12715b extends Handler {
        public HandlerC12715b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 101:
                    C12713m.this.m28611m();
                    C12713m.this.f44125i.sendEmptyMessage(102);
                    return;
                case 102:
                    C12713m.this.m28619g();
                    return;
                case 103:
                    C12713m.this.f44125i.removeMessages(102);
                    C12713m.this.m28610n();
                    C12713m.this.f44134r = null;
                    C12713m.this.f44129m = -1L;
                    C12713m.this.f44130n = -1L;
                    C12713m.this.f44132p = -1L;
                    C12713m.this.f44135s = 0L;
                    return;
                case 104:
                    C12713m.this.f44125i.removeMessages(102);
                    C12713m.this.f44134r = null;
                    C12713m.this.f44129m = -1L;
                    C12713m.this.f44130n = -1L;
                    C12713m.this.f44132p = -1L;
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m28625e() {
        if (!this.f44137u) {
            this.f44126j.sendEmptyMessageDelayed(202, 10L);
            return;
        }
        C12586e eVar = null;
        if (this.f44128l.m28697f() != null) {
            this.f44128l.m28685r();
            eVar = this.f44128l.m28683t();
            if (eVar == null) {
                this.f44126j.sendEmptyMessage(202);
                return;
            }
            TXCLog.m29913w("VideoJoinDecAndDemuxPreview", "before:" + eVar.m29331e() + ",after:" + (eVar.m29331e() + this.f44136t));
            eVar.m29345a(eVar.m29331e() + this.f44136t);
            if (eVar != null) {
                TXCLog.m29915i("lyj", "====:" + eVar.m29331e() + ",len:" + eVar.m29327g() + ",mEOFAudioFrameUs:" + this.f44136t + ",flag:" + eVar.m29329f());
            }
        } else if (Build.VERSION.SDK_INT >= 16) {
            eVar = m28622f();
        }
        if (!eVar.m29311p()) {
            if (this.f44138v == null) {
                this.f44131o = System.currentTimeMillis();
            }
            this.f44138v = eVar;
            m28644a(eVar);
            this.f44126j.sendEmptyMessage(202);
        } else if (this.f44118b.m28471k()) {
            if (this.f44118b.m28472j() && this.f44127k.m28688o()) {
                TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "throw last audio");
                m28644a(eVar);
                synchronized (this) {
                    this.f44122f.set(1);
                }
            }
            this.f44126j.sendEmptyMessage(203);
        } else {
            long j = 1024000000 / this.f44138v.m29321j();
            this.f44136t = this.f44138v.m29331e() + j;
            TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "mEOFAudioFrameUs:" + this.f44136t + ",mCurrentAudioDuration:" + this.f44140x);
            long j2 = this.f44136t;
            long j3 = this.f44140x;
            if (j2 < j3) {
                int i = (int) ((j3 - j2) / j);
                TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "count:" + i);
                for (int i2 = 0; i2 < i; i2++) {
                    m28645a(j);
                }
                this.f44136t = this.f44140x;
            }
            m28615i();
            this.f44126j.sendEmptyMessage(202);
        }
    }

    /* renamed from: f */
    private C12586e m28622f() {
        MediaFormat g;
        if (Build.VERSION.SDK_INT < 16 || (g = C12750t.m28482a().m28475g()) == null) {
            return null;
        }
        int integer = g.getInteger("sample-rate");
        int integer2 = g.getInteger("channel-count");
        long j = 1024000000 / integer;
        int i = integer2 * 2048;
        C12586e eVar = new C12586e(C6828n.f22589r, ByteBuffer.allocate(i), new MediaCodec.BufferInfo());
        eVar.m29326g(integer);
        eVar.m29324h(integer2);
        eVar.m29333d(i);
        long j2 = 0;
        C12586e eVar2 = this.f44138v;
        if (eVar2 != null) {
            j2 = eVar2.m29331e() + j;
        }
        if (j2 >= this.f44140x) {
            eVar.m29336c(4);
        }
        eVar.m29345a(j2);
        return eVar;
    }

    /* renamed from: a */
    public void m28645a(long j) {
        this.f44138v.m29343a(ByteBuffer.allocate(this.f44138v.m29327g()));
        C12586e eVar = new C12586e(this.f44138v.m29348a(), this.f44138v.m29340b(), this.f44138v.m29312o());
        eVar.m29346a(this.f44138v.m29337c());
        eVar.m29339b(this.f44138v.m29334d());
        eVar.m29326g(this.f44138v.m29321j());
        eVar.m29324h(this.f44138v.m29319k());
        eVar.m29345a(this.f44138v.m29331e() + j);
        this.f44138v = eVar;
        TXCLog.m29917d("VideoJoinDecAndDemuxPreview", "------insertEmptyAudioFrame--------");
        m28644a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m28619g() {
        if (this.f44129m >= 0) {
            if (this.f44133q) {
                m28635b(this.f44134r);
            } else if (!m28617h()) {
                this.f44125i.sendEmptyMessageDelayed(102, 5L);
                return;
            } else {
                m28635b(this.f44134r);
            }
        }
        this.f44127k.m28686q();
        C12586e s = this.f44127k.m28684s();
        if (s == null) {
            this.f44125i.sendEmptyMessage(102);
            return;
        }
        s.m29345a(s.m29331e() + this.f44135s);
        if (s.m29311p()) {
            if (this.f44118b.m28472j()) {
                if (this.f44118b.m28471k() && this.f44128l.m28687p()) {
                    TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "throw last video");
                    m28635b(s);
                    this.f44122f.set(1);
                    this.f44139w = 0L;
                }
                this.f44125i.sendEmptyMessage(103);
                return;
            }
            this.f44135s = this.f44134r.m29331e();
            TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "mEOFVideoFrameUs:" + this.f44135s + ",mCurrentVideoDuration:" + this.f44139w);
            long j = this.f44135s;
            long j2 = this.f44139w;
            if (j != j2) {
                this.f44135s = j2;
            }
            m28614j();
            this.f44125i.sendEmptyMessage(102);
        } else if (s.m29331e() > this.f44139w) {
            TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "dropOne");
            this.f44125i.sendEmptyMessage(102);
        } else {
            this.f44134r = s;
            this.f44129m = s.m29331e() / 1000;
            if (this.f44130n < 0) {
                this.f44130n = this.f44129m;
                long j3 = this.f44131o;
                if (j3 > 0) {
                    this.f44132p = j3;
                    TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "mTimelineMs get AudioFrame:" + this.f44131o);
                } else {
                    this.f44132p = System.currentTimeMillis();
                    TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "mTimelineMs get SystemTime:" + this.f44132p);
                }
                this.f44133q = true;
                this.f44125i.sendEmptyMessage(102);
                return;
            }
            this.f44133q = false;
            this.f44125i.sendEmptyMessageDelayed(102, 5L);
        }
    }

    /* renamed from: h */
    private boolean m28617h() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f44129m = this.f44134r.m29331e() / 1000;
        return Math.abs(this.f44129m - this.f44130n) < currentTimeMillis - this.f44132p;
    }

    /* renamed from: i */
    private void m28615i() {
        if (!this.f44118b.m28473i()) {
            TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "isAllReadEOF");
            this.f44126j.sendEmptyMessage(203);
            return;
        }
        this.f44128l = this.f44118b.m28477e();
        this.f44140x += this.f44128l.m28693j();
        this.f44126j.sendEmptyMessage(202);
    }

    /* renamed from: j */
    private void m28614j() {
        if (!this.f44118b.m28476f()) {
            TXCLog.m29916e("VideoJoinDecAndDemuxPreview", "isAllReadEOF");
            this.f44125i.sendEmptyMessage(103);
            return;
        }
        this.f44127k = this.f44118b.m28478d();
        this.f44139w += this.f44127k.m28693j();
        TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "Duration :" + this.f44127k.m28693j());
        this.f44125i.sendEmptyMessage(102);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m28613k() {
        TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "startAudioDecoder");
        List<C12707i> c = C12750t.m28482a().m28479c();
        for (int i = 0; i < c.size(); i++) {
            C12707i iVar = c.get(i);
            iVar.m28699d();
            iVar.m28690m();
        }
        this.f44128l = this.f44118b.m28477e();
        this.f44140x = this.f44128l.m28693j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m28612l() {
        TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "stopAudioDecoder");
        List<C12707i> c = C12750t.m28482a().m28479c();
        for (int i = 0; i < c.size(); i++) {
            c.get(i).m28689n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m28611m() {
        TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "startVideoDecoder");
        List<C12707i> c = C12750t.m28482a().m28479c();
        for (int i = 0; i < c.size(); i++) {
            C12707i iVar = c.get(i);
            iVar.m28700c();
            iVar.m28692k();
        }
        this.f44127k = this.f44118b.m28478d();
        this.f44139w = this.f44127k.m28693j();
        TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "Duration :" + this.f44127k.m28693j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m28610n() {
        TXCLog.m29915i("VideoJoinDecAndDemuxPreview", "stopVideoDecoder");
        List<C12707i> c = C12750t.m28482a().m28479c();
        for (int i = 0; i < c.size(); i++) {
            c.get(i).m28691l();
        }
    }

    /* renamed from: a */
    private void m28644a(C12586e eVar) {
        synchronized (this.f44141y) {
            if (this.f44120d != null) {
                TXCLog.m29917d("VideoJoinDecAndDemuxPreview", "source:" + this.f44128l.f44077a + ",throwOutAudioFrame: " + eVar.m29331e());
                this.f44120d.mo28495a(eVar, this.f44128l);
            }
        }
    }

    /* renamed from: b */
    private void m28635b(C12586e eVar) {
        synchronized (this.f44141y) {
            if (!(this.f44119c == null || eVar.m29331e() == this.f44142z)) {
                TXCLog.m29917d("VideoJoinDecAndDemuxPreview", "source:" + this.f44127k.f44077a + ",throwOutVideoFrame: " + eVar.m29331e());
                this.f44119c.mo28496a(eVar, this.f44127k);
                this.f44142z = eVar.m29331e();
            }
        }
    }
}
