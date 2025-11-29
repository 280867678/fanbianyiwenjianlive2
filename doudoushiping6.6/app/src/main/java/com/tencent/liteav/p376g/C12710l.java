package com.tencent.liteav.p376g;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.liteav.g.l */
/* loaded from: classes5.dex */
public class C12710l {

    /* renamed from: b */
    private AbstractC12701c f44098b;

    /* renamed from: c */
    private AbstractC12699a f44099c;

    /* renamed from: d */
    private C12708j f44100d;

    /* renamed from: j */
    private C12707i f44106j;

    /* renamed from: k */
    private C12707i f44107k;

    /* renamed from: l */
    private C12586e f44108l;

    /* renamed from: m */
    private long f44109m;

    /* renamed from: n */
    private long f44110n;

    /* renamed from: p */
    private C12586e f44112p;

    /* renamed from: q */
    private long f44113q;

    /* renamed from: r */
    private long f44114r;

    /* renamed from: a */
    private final String f44097a = "VideoJoinDecAndDemuxGenerate";

    /* renamed from: o */
    private boolean f44111o = true;

    /* renamed from: e */
    private AtomicInteger f44101e = new AtomicInteger(1);

    /* renamed from: f */
    private HandlerThread f44102f = new HandlerThread("video_handler_thread");

    /* renamed from: h */
    private HandlerC12712b f44104h = new HandlerC12712b(this.f44102f.getLooper());

    /* renamed from: g */
    private HandlerThread f44103g = new HandlerThread("audio_handler_thread");

    /* renamed from: i */
    private HandlerC12711a f44105i = new HandlerC12711a(this.f44103g.getLooper());

    public C12710l() {
        this.f44102f.start();
        this.f44103g.start();
    }

    /* renamed from: a */
    public void m28668a(C12708j jVar) {
        this.f44100d = jVar;
    }

    /* renamed from: a */
    public void m28669a(AbstractC12701c cVar) {
        this.f44098b = cVar;
    }

    /* renamed from: a */
    public void m28670a(AbstractC12699a aVar) {
        this.f44099c = aVar;
    }

    /* renamed from: a */
    public synchronized void m28673a() {
        TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", C6639b.f21503L);
        if (this.f44101e.get() == 2) {
            TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", "start ignore, mCurrentState = " + this.f44101e.get());
            return;
        }
        this.f44113q = 0L;
        this.f44114r = 0L;
        this.f44109m = 0L;
        this.f44110n = 0L;
        this.f44112p = null;
        this.f44108l = null;
        this.f44100d.m28674h();
        this.f44101e.set(2);
        this.f44104h.sendEmptyMessage(101);
        this.f44105i.sendEmptyMessage(201);
    }

    /* renamed from: b */
    public synchronized void m28665b() {
        TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", "stop");
        if (this.f44101e.get() == 1) {
            TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", "stop(), mCurrentState in stop, ignore");
            return;
        }
        this.f44101e.set(1);
        this.f44104h.sendEmptyMessage(103);
        this.f44105i.sendEmptyMessage(203);
    }

    /* renamed from: c */
    public synchronized void m28662c() {
        if (this.f44101e.get() == 1) {
            TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", "getNextVideoFrame, current state is init, ignore");
        } else {
            this.f44104h.sendEmptyMessage(102);
        }
    }

    /* renamed from: a */
    public void m28666a(boolean z) {
        this.f44111o = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.g.l$a */
    /* loaded from: classes5.dex */
    public class HandlerC12711a extends Handler {
        public HandlerC12711a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 201:
                    C12710l.this.m28660d();
                    C12710l.this.f44105i.sendEmptyMessage(202);
                    return;
                case 202:
                    C12710l.this.m28656f();
                    return;
                case 203:
                    C12710l.this.f44105i.removeMessages(202);
                    C12710l.this.m28658e();
                    return;
                case 204:
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m28660d() {
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "startAudioDecoder");
        List<C12707i> a = this.f44100d.m28682a();
        for (int i = 0; i < a.size(); i++) {
            C12707i iVar = a.get(i);
            iVar.m28699d();
            iVar.m28690m();
        }
        this.f44107k = this.f44100d.m28679c();
        this.f44114r = this.f44107k.m28693j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m28658e() {
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "stopAudioDecoder");
        List<C12707i> a = this.f44100d.m28682a();
        for (int i = 0; i < a.size(); i++) {
            a.get(i).m28689n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.g.l$b */
    /* loaded from: classes5.dex */
    public class HandlerC12712b extends Handler {
        public HandlerC12712b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 101:
                    C12710l.this.m28648k();
                    C12710l.this.f44104h.sendEmptyMessage(102);
                    return;
                case 102:
                    C12710l.this.m28652h();
                    return;
                case 103:
                    C12710l.this.f44104h.removeMessages(102);
                    C12710l.this.m28647l();
                    return;
                case 104:
                    C12710l.this.f44104h.removeMessages(102);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m28656f() {
        if (!this.f44111o) {
            this.f44105i.sendEmptyMessageDelayed(202, 10L);
            return;
        }
        C12586e eVar = null;
        if (this.f44107k.m28697f() != null) {
            this.f44107k.m28685r();
            eVar = this.f44107k.m28683t();
            if (eVar == null) {
                this.f44105i.sendEmptyMessage(202);
                return;
            }
            eVar.m29345a(eVar.m29331e() + this.f44110n);
        } else if (Build.VERSION.SDK_INT >= 16) {
            eVar = m28654g();
        }
        if (!eVar.m29311p()) {
            this.f44112p = eVar;
            m28671a(eVar);
            this.f44105i.sendEmptyMessage(202);
        } else if (this.f44100d.m28675g()) {
            if (this.f44100d.m28676f() && this.f44106j.m28688o()) {
                TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "throw last audio");
                m28671a(eVar);
            }
            this.f44105i.sendEmptyMessage(203);
        } else {
            long j = 1024000000 / this.f44112p.m29321j();
            this.f44110n = this.f44112p.m29331e() + j;
            TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "mEOFAudioFrameUs:" + this.f44110n + ",mCurrentAudioDuration:" + this.f44114r);
            long j2 = this.f44110n;
            long j3 = this.f44114r;
            if (j2 < j3) {
                int i = (int) ((j3 - j2) / j);
                TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "count:" + i);
                for (int i2 = 0; i2 < i; i2++) {
                    m28672a(j);
                }
                this.f44110n = this.f44114r;
            }
            m28650i();
            this.f44105i.sendEmptyMessage(202);
        }
    }

    /* renamed from: g */
    private C12586e m28654g() {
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
        C12586e eVar2 = this.f44112p;
        if (eVar2 != null) {
            j2 = eVar2.m29331e() + j;
        }
        if (j2 >= this.f44114r) {
            eVar.m29336c(4);
        }
        eVar.m29345a(j2);
        return eVar;
    }

    /* renamed from: a */
    public void m28672a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(this.f44112p.m29327g());
        Log.i("lyj", "mCurrentAudioFrame.getLength():" + this.f44112p.m29327g());
        this.f44112p.m29343a(allocate);
        C12586e eVar = new C12586e(this.f44112p.m29348a(), this.f44112p.m29340b(), this.f44112p.m29312o());
        eVar.m29346a(this.f44112p.m29337c());
        eVar.m29339b(this.f44112p.m29334d());
        eVar.m29326g(this.f44112p.m29321j());
        long e = this.f44112p.m29331e() + j;
        eVar.m29345a(e);
        eVar.m29338b(e);
        eVar.m29335c(e);
        eVar.m29336c(this.f44112p.m29329f());
        this.f44112p = eVar;
        m28671a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m28652h() {
        this.f44106j.m28686q();
        C12586e s = this.f44106j.m28684s();
        if (s == null) {
            this.f44104h.sendEmptyMessage(102);
            return;
        }
        if (this.f44109m != 0) {
            TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "before:" + s.m29331e() + ",after:" + (s.m29331e() + this.f44109m));
        }
        s.m29345a(s.m29331e() + this.f44109m);
        if (s.m29311p()) {
            if (this.f44100d.m28676f()) {
                if (this.f44100d.m28675g() && this.f44107k.m28687p()) {
                    TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "throw last video");
                    m28664b(s);
                }
                this.f44104h.sendEmptyMessage(103);
                return;
            }
            this.f44109m = this.f44108l.m29331e();
            TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "mEOFVideoFrameUs:" + this.f44109m + ",mCurrentVideoDuration:" + this.f44113q);
            long j = this.f44109m;
            long j2 = this.f44113q;
            if (j != j2) {
                this.f44109m = j2;
            }
            m28649j();
            this.f44104h.sendEmptyMessage(102);
        } else if (s.m29331e() > this.f44113q) {
            TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "dropOne");
            m28662c();
        } else {
            this.f44108l = s;
            m28664b(s);
        }
    }

    /* renamed from: i */
    private void m28650i() {
        if (!this.f44100d.m28677e()) {
            TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", "nextAudioExtractorConfig isAllReadEOF");
            return;
        }
        this.f44107k = this.f44100d.m28679c();
        this.f44114r += this.f44107k.m28693j();
    }

    /* renamed from: j */
    private void m28649j() {
        if (!this.f44100d.m28678d()) {
            TXCLog.m29916e("VideoJoinDecAndDemuxGenerate", "nextVideoExtractorConfig isAllReadEOF");
            return;
        }
        this.f44106j = this.f44100d.m28680b();
        this.f44113q += this.f44106j.m28693j();
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "Duration :" + this.f44107k.m28693j());
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "AudioDuration :" + this.f44106j.m28694i() + ", VideoDuration:" + this.f44106j.m28695h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m28648k() {
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "startVideoDecoder");
        List<C12707i> a = this.f44100d.m28682a();
        for (int i = 0; i < a.size(); i++) {
            C12707i iVar = a.get(i);
            iVar.m28700c();
            iVar.m28692k();
        }
        this.f44106j = this.f44100d.m28680b();
        this.f44113q = this.f44106j.m28693j();
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "Duration :" + this.f44106j.m28693j());
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "AudioDuration :" + this.f44106j.m28694i() + ", VideoDuration:" + this.f44106j.m28695h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m28647l() {
        TXCLog.m29915i("VideoJoinDecAndDemuxGenerate", "stopVideoDecoder");
        List<C12707i> a = this.f44100d.m28682a();
        for (int i = 0; i < a.size(); i++) {
            a.get(i).m28691l();
        }
    }

    /* renamed from: a */
    private void m28671a(C12586e eVar) {
        AbstractC12699a aVar = this.f44099c;
        if (aVar != null) {
            aVar.mo28495a(eVar, this.f44107k);
        }
    }

    /* renamed from: b */
    private void m28664b(C12586e eVar) {
        AbstractC12701c cVar = this.f44098b;
        if (cVar != null) {
            cVar.mo28496a(eVar, this.f44106j);
        }
    }
}
