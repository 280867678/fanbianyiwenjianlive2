package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.i;
import com.tencent.liteav.c.j;
import com.tencent.liteav.d.g;
import com.tencent.liteav.f.b;
import com.tencent.liteav.f.k;
import com.tencent.liteav.muxer.c;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.liteav.videoencoder.d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: BasicVideoGenerate.java */
/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    protected Context f1053a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f1054b;
    protected d c;
    protected p d;
    protected k f;
    protected b g;
    protected com.tencent.liteav.videoencoder.b h;
    protected c i;
    private f o;
    private Surface p;
    private a q;
    private com.tencent.liteav.d.e t;
    private com.tencent.liteav.d.e u;
    private final String n = "BasicVideoGenerate";
    private boolean r = false;
    private Object v = new Object();
    private o w = new o() { // from class: com.tencent.liteav.e.e.1
        @Override // com.tencent.liteav.e.o
        public void a(EGLContext eGLContext) {
            e eVar;
            p pVar;
            e eVar2;
            d dVar;
            TXCLog.d("BasicVideoGenerate", "OnContextListener onContext");
            if (e.this.p != null) {
                synchronized (e.this.v) {
                    if (e.this.h != null) {
                        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
                        tXSVideoEncoderParam.width = e.this.l.h.f1001a;
                        tXSVideoEncoderParam.height = e.this.l.h.f1002b;
                        tXSVideoEncoderParam.fps = e.this.l.j();
                        tXSVideoEncoderParam.glContext = eGLContext;
                        tXSVideoEncoderParam.enableEGL14 = true;
                        tXSVideoEncoderParam.enableBlackList = false;
                        tXSVideoEncoderParam.appendSpsPps = false;
                        tXSVideoEncoderParam.annexb = true;
                        tXSVideoEncoderParam.fullIFrame = e.this.l.m;
                        tXSVideoEncoderParam.gop = e.this.l.k();
                        if (e.this.f1054b) {
                            tXSVideoEncoderParam.encoderMode = 1;
                            tXSVideoEncoderParam.encoderProfile = 3;
                            tXSVideoEncoderParam.record = true;
                        } else {
                            tXSVideoEncoderParam.encoderMode = 3;
                            tXSVideoEncoderParam.encoderProfile = 1;
                        }
                        e.this.h.a(e.this.l.i());
                        e.this.h.a(e.this.D);
                        e.this.h.a(tXSVideoEncoderParam);
                    }
                }
                if (e.this.l.l()) {
                    e.this.q = new a();
                    e.this.q.a(e.this.F);
                    e.this.q.a(e.this.E);
                    q qVar = new q();
                    i iVar = e.this.l;
                    qVar.channelCount = iVar.f975b;
                    qVar.sampleRate = iVar.f974a;
                    qVar.maxInputSize = iVar.c;
                    qVar.audioBitrate = iVar.h();
                    TXCLog.i("BasicVideoGenerate", "AudioEncoder.start");
                    e.this.q.a(qVar);
                    b bVar = e.this.g;
                    if (bVar != null) {
                        bVar.e();
                    }
                }
                if (com.tencent.liteav.c.k.a().d() == 1 && (dVar = (eVar2 = e.this).c) != null) {
                    dVar.a(eVar2.p);
                    e eVar3 = e.this;
                    eVar3.c.a(eVar3.x);
                    e eVar4 = e.this;
                    eVar4.c.a(eVar4.y);
                    e.this.c.l();
                } else if (com.tencent.liteav.c.k.a().d() == 2 && (pVar = (eVar = e.this).d) != null) {
                    pVar.a(eVar.z);
                    e.this.d.d();
                }
                com.tencent.liteav.j.b.h();
                com.tencent.liteav.j.e.a().b();
            }
        }
    };
    private k x = new k() { // from class: com.tencent.liteav.e.e.4
        @Override // com.tencent.liteav.e.k
        public void a(com.tencent.liteav.d.e eVar) {
            com.tencent.liteav.j.b.a();
            com.tencent.liteav.j.e.a().b(eVar.e());
            try {
                e.this.s.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            aa aaVar = e.this.e;
            if (aaVar != null) {
                aaVar.a(eVar);
            }
        }
    };
    private h y = new h() { // from class: com.tencent.liteav.e.e.5
        @Override // com.tencent.liteav.e.h
        public void a(com.tencent.liteav.d.e eVar) {
            com.tencent.liteav.j.b.b();
            com.tencent.liteav.j.e.a().a(eVar.e());
            b bVar = e.this.g;
            if (bVar != null) {
                bVar.a(eVar);
            }
        }
    };
    private j z = new j() { // from class: com.tencent.liteav.e.e.6
        @Override // com.tencent.liteav.e.j
        public void a(com.tencent.liteav.d.e eVar) {
            TXCLog.d("BasicVideoGenerate", "mPicDecListener, onDecodeBitmapFrame  frame:" + eVar.e() + ", flag : " + eVar.f());
            try {
                e.this.s.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            aa aaVar = e.this.e;
            if (aaVar != null) {
                aaVar.b(eVar);
            }
        }
    };
    protected t m = new t() { // from class: com.tencent.liteav.e.e.7
        @Override // com.tencent.liteav.e.t
        public void a(com.tencent.liteav.d.e eVar) {
            b bVar = e.this.g;
            if (bVar != null) {
                bVar.a(eVar);
            }
        }

        @Override // com.tencent.liteav.e.t
        public void b(com.tencent.liteav.d.e eVar) {
            TXCLog.d("BasicVideoGenerate", "TailWaterMarkListener onDecodeVideoFrame  frame:" + eVar.e() + ", flag : " + eVar.f() + ", reverse time = " + eVar.u());
            try {
                e.this.s.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            aa aaVar = e.this.e;
            if (aaVar != null) {
                aaVar.a(eVar);
            }
        }
    };
    private m A = new m() { // from class: com.tencent.liteav.e.e.8
        @Override // com.tencent.liteav.e.m
        public void a(boolean z) {
        }

        @Override // com.tencent.liteav.e.m
        public void a(Surface surface) {
            TXCLog.i("BasicVideoGenerate", "IVideoRenderListener onSurfaceTextureAvailable");
            e.this.p = surface;
            k kVar = e.this.f;
            if (kVar != null) {
                kVar.a();
                e.this.f.b();
            }
        }

        @Override // com.tencent.liteav.e.m
        public void a(int i, int i2) {
            if (e.this.f != null) {
                g gVar = new g();
                int e = j.a().e();
                if (e == 90 || e == 270) {
                    gVar.f1001a = i2;
                    gVar.f1002b = i;
                } else {
                    gVar.f1001a = i;
                    gVar.f1002b = i2;
                }
                e.this.f.a(gVar);
            }
        }

        @Override // com.tencent.liteav.e.m
        public void b(Surface surface) {
            TXCLog.i("BasicVideoGenerate", "IVideoRenderListener onSurfaceTextureDestroy");
            e.this.e();
            e.this.p = null;
            k kVar = e.this.f;
            if (kVar != null) {
                kVar.c();
                e.this.f.d();
            }
            if (e.this.o != null) {
                e.this.o.a();
            }
        }

        @Override // com.tencent.liteav.e.m
        public int a(int i, float[] fArr, com.tencent.liteav.d.e eVar) {
            com.tencent.liteav.j.b.e();
            if (e.this.o != null) {
                i = e.this.o.a(eVar, com.tencent.liteav.c.e.a().b(), eVar.r());
                eVar.l(i);
                eVar.m(0);
            }
            k kVar = e.this.f;
            if (kVar != null) {
                kVar.a(fArr);
                e.this.f.a(i, eVar);
            }
            return 0;
        }
    };
    private l B = new l() { // from class: com.tencent.liteav.e.e.9
        @Override // com.tencent.liteav.e.l
        public void a(int i, com.tencent.liteav.d.e eVar) {
            b bVar;
            b bVar2;
            com.tencent.liteav.j.b.c();
            long a2 = com.tencent.liteav.j.e.a(eVar);
            com.tencent.liteav.j.e.a().d(a2);
            if (eVar.p()) {
                if (!e.this.k.b()) {
                    if (!e.this.l.l() || ((com.tencent.liteav.c.k.a().d() != 2 && (com.tencent.liteav.c.k.a().d() != 1 || e.this.c.h())) || ((bVar2 = e.this.g) != null && bVar2.j()))) {
                        synchronized (e.this.v) {
                            if (e.this.h != null) {
                                e.this.h.b();
                                TXCLog.d("BasicVideoGenerate", "signalEOSAndFlush");
                                return;
                            }
                        }
                    } else {
                        TXCLog.w("BasicVideoGenerate", "Encount EOF Video Has No Audio Append BGM,BGM is not end");
                        return;
                    }
                } else if (e.this.k.j()) {
                    synchronized (e.this.v) {
                        if (e.this.h != null) {
                            e.this.h.b();
                            TXCLog.d("BasicVideoGenerate", "TailWaterMarkListener signalEOSAndFlush");
                            return;
                        }
                    }
                } else {
                    if (e.this.s != null) {
                        e.this.s.remove(eVar);
                    }
                    if (!e.this.l.l() || ((com.tencent.liteav.c.k.a().d() != 2 && (com.tencent.liteav.c.k.a().d() != 1 || e.this.c.h())) || ((bVar = e.this.g) != null && bVar.j()))) {
                        TXCLog.i("BasicVideoGenerate", "Encount EOF Video didProcessFrame appendTailWaterMark, mLastVideoFrame = " + e.this.u);
                        e eVar2 = e.this;
                        eVar2.k.f1108a = eVar2.u;
                        e eVar3 = e.this;
                        eVar3.k.f1109b = eVar3.t;
                        e.this.k.d();
                        TXCLog.i("BasicVideoGenerate", "mLastVideoFrame width, height = " + e.this.u.m() + ", " + e.this.u.n());
                        return;
                    }
                    TXCLog.w("BasicVideoGenerate", "Encount EOF Video Has No Audio Append BGM,BGM is not end");
                    return;
                }
            }
            synchronized (e.this.v) {
                if (e.this.h != null) {
                    e.this.h.b(i, eVar.m(), eVar.n(), a2 / 1000);
                }
            }
            if (e.this.l.e()) {
                try {
                    e.this.s.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (com.tencent.liteav.c.k.a().d() == 1) {
                    e.this.c.p();
                }
            } else if (com.tencent.liteav.c.k.a().d() == 1) {
                if (!e.this.c.o()) {
                    e.this.c.p();
                } else if (e.this.k.b()) {
                    e.this.k.f();
                }
            } else if (com.tencent.liteav.c.k.a().d() == 2) {
                if (!e.this.d.c()) {
                    e.this.d.h();
                } else if (e.this.k.b()) {
                    e.this.k.f();
                }
            }
            e.this.u = eVar;
        }

        @Override // com.tencent.liteav.e.l
        public int b(int i, com.tencent.liteav.d.e eVar) {
            return e.this.a(i, eVar.m(), eVar.n(), eVar.e());
        }
    };
    private i C = new i() { // from class: com.tencent.liteav.e.e.10
        @Override // com.tencent.liteav.e.i
        public void a(com.tencent.liteav.d.e eVar) {
            p pVar;
            d dVar;
            if (eVar != null) {
                com.tencent.liteav.j.b.d();
                com.tencent.liteav.j.e.a().c(eVar.e());
                if (eVar.p()) {
                    if (!e.this.k.b()) {
                        if ((com.tencent.liteav.c.k.a().d() == 2 || (com.tencent.liteav.c.k.a().d() == 1 && !e.this.c.h())) && (((pVar = e.this.d) != null && pVar.c()) || ((dVar = e.this.c) != null && dVar.o()))) {
                            synchronized (e.this.v) {
                                if (e.this.h != null) {
                                    e.this.h.b();
                                    TXCLog.d("BasicVideoGenerate", "signalEOSAndFlush");
                                    return;
                                }
                            }
                        }
                    } else if (e.this.k.j()) {
                        synchronized (e.this.v) {
                            if (e.this.h != null) {
                                e.this.h.b();
                                TXCLog.d("BasicVideoGenerate", "Encount EOF TailWaterMarkListener signalEOSAndFlush");
                                return;
                            }
                        }
                    } else if (!e.this.l.l() || ((com.tencent.liteav.c.k.a().d() != 2 || e.this.d.c()) && (com.tencent.liteav.c.k.a().d() != 1 || e.this.c.h() || e.this.c.o()))) {
                        TXCLog.i("BasicVideoGenerate", "Encount EOF Audio didProcessFrame appendTailWaterMark");
                        e eVar2 = e.this;
                        eVar2.k.f1108a = eVar2.u;
                        e eVar3 = e.this;
                        eVar3.k.f1109b = eVar3.t;
                        e.this.k.d();
                        return;
                    } else {
                        TXCLog.w("BasicVideoGenerate", "Encount EOF Video Has No Audio Append BGM,Video is not end");
                        return;
                    }
                }
                if (e.this.q != null) {
                    e.this.q.a(eVar);
                }
                b bVar = e.this.g;
                if (bVar != null) {
                    bVar.i();
                }
                e.this.t = eVar;
            }
        }
    };
    private d D = new d() { // from class: com.tencent.liteav.e.e.11
        @Override // com.tencent.liteav.videoencoder.d
        public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
            if (i != 0) {
                TXCLog.i("BasicVideoGenerate", "mVideoEncodeListener, errCode = " + i);
                return;
            }
            com.tencent.liteav.j.b.f();
            if (e.this.l.e()) {
                TXCLog.i("BasicVideoGenerate", "mVideoEncodeListener, input is full, output is full");
            } else if (bVar == null || bVar.nalData == null) {
                TXCLog.i("BasicVideoGenerate", "===Video onEncodeComplete===");
                e.this.b();
                e.this.d();
            } else {
                com.tencent.liteav.d.e eVar = null;
                try {
                    eVar = (com.tencent.liteav.d.e) e.this.s.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (eVar.p()) {
                    TXCLog.i("BasicVideoGenerate", "===Video onEncodeComplete===:" + eVar.p() + ", nal:" + bVar);
                    e.this.b();
                    e.this.d();
                    return;
                }
                synchronized (this) {
                    if (!(e.this.i == null || bVar == null || bVar.nalData == null)) {
                        if (e.this.r) {
                            a(bVar, eVar);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a2 = com.tencent.liteav.basic.util.b.a(bVar.nalData, e.this.l.h.f1001a, e.this.l.h.f1002b);
                            if (a2 != null) {
                                e.this.i.a(a2);
                                e.this.i.a();
                                e.this.r = true;
                            }
                            a(bVar, eVar);
                        }
                    }
                }
                e.this.a(eVar.t());
            }
        }

        private void a(com.tencent.liteav.basic.g.b bVar, com.tencent.liteav.d.e eVar) {
            int i;
            long a2 = com.tencent.liteav.j.e.a(eVar);
            com.tencent.liteav.j.e.a().f(a2);
            MediaCodec.BufferInfo bufferInfo = bVar.info;
            if (bufferInfo == null) {
                i = bVar.nalType == 0 ? 1 : 0;
            } else {
                i = bufferInfo.flags;
            }
            c cVar = e.this.i;
            if (cVar != null) {
                byte[] bArr = bVar.nalData;
                cVar.b(bArr, 0, bArr.length, a2, i);
            }
        }

        @Override // com.tencent.liteav.videoencoder.d
        public void onEncodeFormat(MediaFormat mediaFormat) {
            c cVar;
            TXCLog.i("BasicVideoGenerate", "Video onEncodeFormat format:" + mediaFormat);
            if (!e.this.l.e() && (cVar = e.this.i) != null) {
                cVar.a(mediaFormat);
                if (!e.this.l.l()) {
                    TXCLog.i("muxer", "No Audio, Video Muxer start");
                    e.this.i.a();
                    e.this.r = true;
                } else if (e.this.i.d()) {
                    TXCLog.i("BasicVideoGenerate", "Has Audio, Video Muxer start");
                    e.this.i.a();
                    e.this.r = true;
                }
            }
        }
    };
    private r E = new r() { // from class: com.tencent.liteav.e.e.2
        @Override // com.tencent.liteav.e.r
        public void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            com.tencent.liteav.j.b.g();
            com.tencent.liteav.j.e.a().e(bufferInfo.presentationTimeUs);
            c cVar = e.this.i;
            if (cVar != null) {
                cVar.a(byteBuffer, bufferInfo);
            }
        }

        @Override // com.tencent.liteav.e.r
        public void a(MediaFormat mediaFormat) {
            c cVar;
            TXCLog.i("BasicVideoGenerate", "Audio onEncodeFormat format:" + mediaFormat);
            if (!e.this.l.e() && (cVar = e.this.i) != null) {
                cVar.b(mediaFormat);
                if ((com.tencent.liteav.c.k.a().d() == 2 || e.this.c.i()) && e.this.i.c()) {
                    e.this.i.a();
                    e.this.r = true;
                }
            }
        }

        @Override // com.tencent.liteav.e.r
        public void a() {
            TXCLog.i("BasicVideoGenerate", "===Audio onEncodeComplete===");
            e.this.b();
            e.this.d();
        }
    };
    private g F = new g() { // from class: com.tencent.liteav.e.e.3
        @Override // com.tencent.liteav.e.g
        public void a(int i) {
            boolean z = false;
            if (com.tencent.liteav.c.k.a().d() != 1 || !e.this.c.h()) {
                b bVar = e.this.g;
                if (bVar != null) {
                    if (i <= 5) {
                        z = true;
                    }
                    bVar.c(z);
                    return;
                }
                return;
            }
            d dVar = e.this.c;
            if (i <= 5) {
                z = true;
            }
            dVar.b(z);
        }
    };
    protected aa e = new aa();
    private LinkedBlockingQueue<com.tencent.liteav.d.e> s = new LinkedBlockingQueue<>();
    protected i l = i.a();
    protected com.tencent.liteav.c.c j = com.tencent.liteav.c.c.a();
    protected com.tencent.liteav.f.j k = com.tencent.liteav.f.j.a();

    protected abstract int a(int i, int i2, int i3, long j);

    protected abstract void a(long j);

    protected abstract void d();

    protected abstract void e();

    public e(Context context) {
        this.f1054b = false;
        this.f1053a = context;
        this.f = new k(context);
        this.f.a(this.B);
        this.f1054b = com.tencent.liteav.basic.util.b.g();
    }

    public void a(String str) {
        TXCLog.i("BasicVideoGenerate", "setVideoPath videoPath:" + str);
        try {
            if (this.c == null) {
                this.c = new v();
            }
            this.c.a(str);
            if (this.c.h()) {
                this.l.a(this.c.f());
            }
            this.l.b(this.c.g());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(List<Bitmap> list, int i) {
        this.d = new p();
        this.d.a(false);
        this.d.a(list, i);
        this.o = new f(this.f1053a, this.d.a(), this.d.b());
    }

    public void a() {
        c cVar;
        TXCLog.i("BasicVideoGenerate", Ad.TYPE_START);
        this.s.clear();
        f();
        if (this.l.l()) {
            this.g = new b();
            this.g.a();
            this.g.a(this.C);
            this.g.b(this.l.l);
            if (com.tencent.liteav.c.k.a().d() == 1) {
                this.g.b(this.c.h());
            } else {
                this.g.b(false);
            }
            this.g.c();
            MediaFormat n = this.l.n();
            if (n != null) {
                this.g.a(n);
            }
            if ((com.tencent.liteav.c.k.a().d() == 2 || !this.c.h()) && (cVar = this.i) != null) {
                cVar.b(n);
            }
        }
        g gVar = new g();
        if (com.tencent.liteav.c.k.a().d() == 1) {
            gVar.f1001a = this.c.d();
            gVar.f1002b = this.c.e();
            gVar.c = this.c.n();
        } else if (com.tencent.liteav.c.k.a().d() == 2) {
            gVar.f1001a = this.d.a();
            gVar.f1002b = this.d.b();
        }
        g a2 = this.l.a(gVar);
        i iVar = this.l;
        iVar.h = a2;
        k kVar = this.f;
        if (kVar != null) {
            kVar.a(iVar.h);
        }
        this.e.a(a2);
        this.e.a(this.w);
        this.e.a(this.A);
        this.e.a();
    }

    public void b() {
        b bVar;
        d dVar = this.c;
        if (dVar != null) {
            dVar.a((k) null);
            this.c.a((h) null);
            this.c.m();
        }
        p pVar = this.d;
        if (pVar != null) {
            pVar.a((j) null);
            this.d.e();
        }
        aa aaVar = this.e;
        if (aaVar != null) {
            aaVar.a((o) null);
            this.e.a((m) null);
            this.e.b();
        }
        if (this.l.l() && (bVar = this.g) != null) {
            bVar.d();
            this.g.a((i) null);
            this.g.b();
            this.g = null;
        }
        com.tencent.liteav.videoencoder.b bVar2 = this.h;
        if (bVar2 != null) {
            bVar2.a((d) null);
            this.h.a();
        }
        a aVar = this.q;
        if (aVar != null) {
            aVar.a((r) null);
            this.q.a((g) null);
            this.q.a();
        }
        TXCLog.i("BasicVideoGenerate", "stop muxer :" + this.r);
        this.r = false;
        c cVar = this.i;
        if (cVar != null) {
            cVar.b();
            this.i = null;
        }
    }

    public void c() {
        d dVar = this.c;
        if (dVar != null) {
            dVar.k();
        }
        this.c = null;
        p pVar = this.d;
        if (pVar != null) {
            pVar.i();
        }
        this.d = null;
        aa aaVar = this.e;
        if (aaVar != null) {
            aaVar.c();
        }
        this.e = null;
        k kVar = this.f;
        if (kVar != null) {
            kVar.a((l) null);
        }
        this.f = null;
        synchronized (this.v) {
            this.h = null;
        }
        a aVar = this.q;
        if (aVar != null) {
            aVar.b();
        }
        this.q = null;
        this.E = null;
        this.C = null;
        this.E = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.F = null;
        this.z = null;
        this.m = null;
        this.B = null;
        this.D = null;
        this.A = null;
    }

    private void f() {
        long j;
        if (com.tencent.liteav.c.k.a().d() == 1) {
            j = this.c.c();
        } else {
            j = com.tencent.liteav.c.k.a().d() == 2 ? this.d.a(com.tencent.liteav.c.e.a().b()) * 1000 : 0L;
        }
        TXCLog.d("BasicVideoGenerate", "calculateDuration durationUs:" + j);
        long b2 = this.j.b();
        long c = this.j.c();
        long j2 = c - b2;
        if (j2 > 0) {
            TXCLog.d("BasicVideoGenerate", "calculateDuration Cut durationUs:" + j2);
            if (com.tencent.liteav.c.k.a().d() == 1) {
                this.c.a(b2, c);
            } else if (com.tencent.liteav.c.k.a().d() == 2) {
                this.d.a(b2 / 1000, c / 1000);
            }
        } else {
            if (com.tencent.liteav.c.k.a().d() == 1) {
                this.c.a(0L, j);
            } else if (com.tencent.liteav.c.k.a().d() == 2) {
                this.d.a(0L, j / 1000);
            }
            j2 = j;
        }
        i iVar = this.l;
        iVar.k = j2;
        iVar.l = j2;
        if (com.tencent.liteav.f.g.a().c()) {
            this.l.k = com.tencent.liteav.f.g.a().b(this.l.k);
            i iVar2 = this.l;
            iVar2.l = iVar2.k;
            TXCLog.d("BasicVideoGenerate", "calculateDuration Speed durationUs:" + this.l.k);
        }
        if (this.k.b()) {
            this.l.k += this.k.c();
            TXCLog.d("BasicVideoGenerate", "calculateDuration AddTailWaterMark durationUs:" + this.l.k);
        }
    }

    public void a(boolean z) {
        k kVar = this.f;
        if (kVar != null) {
            kVar.b(z);
        }
    }
}
