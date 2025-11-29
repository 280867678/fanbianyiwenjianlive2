package com.tencent.liteav.g;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.j;
import com.tencent.liteav.d.e;
import com.tencent.liteav.e.a;
import com.tencent.liteav.e.g;
import com.tencent.liteav.e.i;
import com.tencent.liteav.e.l;
import com.tencent.liteav.e.n;
import com.tencent.liteav.e.o;
import com.tencent.liteav.e.q;
import com.tencent.liteav.e.r;
import com.tencent.liteav.f.b;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.c;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.liteav.videoencoder.d;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: VideoJoinGenerate.java */
/* loaded from: classes3.dex */
public class p {

    /* renamed from: b  reason: collision with root package name */
    private Context f1164b;
    private q f;
    private b i;
    private c.a j;
    private com.tencent.liteav.videoencoder.b k;
    private a l;
    private com.tencent.liteav.muxer.c m;
    private boolean n;
    private j o;
    private o p = new o() { // from class: com.tencent.liteav.g.p.1
        @Override // com.tencent.liteav.e.o
        public void a(EGLContext eGLContext) {
            TXCLog.d("VideoJoinGenerate", "OnContextListener onContext");
            if (p.this.k != null) {
                TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
                tXSVideoEncoderParam.width = p.this.h.h.f1001a;
                tXSVideoEncoderParam.height = p.this.h.h.f1002b;
                tXSVideoEncoderParam.fps = p.this.h.j();
                tXSVideoEncoderParam.glContext = eGLContext;
                tXSVideoEncoderParam.enableEGL14 = true;
                tXSVideoEncoderParam.enableBlackList = false;
                tXSVideoEncoderParam.appendSpsPps = false;
                tXSVideoEncoderParam.annexb = true;
                tXSVideoEncoderParam.fullIFrame = false;
                tXSVideoEncoderParam.gop = p.this.h.k();
                if (p.this.c) {
                    tXSVideoEncoderParam.encoderMode = 1;
                    tXSVideoEncoderParam.encoderProfile = 3;
                    tXSVideoEncoderParam.record = true;
                } else {
                    tXSVideoEncoderParam.encoderMode = 3;
                    tXSVideoEncoderParam.encoderProfile = 1;
                }
                p.this.k.a(p.this.h.i());
                p.this.k.a(p.this.v);
                p.this.k.a(tXSVideoEncoderParam);
            }
            p.this.l = new a();
            p.this.l.a(p.this.s);
            p.this.l.a(p.this.u);
            q qVar = new q();
            qVar.channelCount = p.this.h.f975b;
            qVar.sampleRate = p.this.h.f974a;
            qVar.maxInputSize = p.this.h.c;
            qVar.audioBitrate = p.this.h.h();
            p.this.l.a(qVar);
            if (p.this.d != null) {
                p.this.d.a(p.this.o);
                p.this.d.a(p.this.q);
                p.this.d.a(p.this.r);
                p.this.d.a();
            }
        }
    };
    private c q = new c() { // from class: com.tencent.liteav.g.p.4
        @Override // com.tencent.liteav.g.c
        public void a(e eVar, i iVar) {
            try {
                p.this.f1163a.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (p.this.e != null) {
                p.this.e.a(eVar, iVar);
            }
        }
    };
    private a r = new a() { // from class: com.tencent.liteav.g.p.5
        @Override // com.tencent.liteav.g.a
        public void a(e eVar, i iVar) {
            if (p.this.i != null) {
                p.this.i.a(eVar);
            }
        }
    };
    private g s = new g() { // from class: com.tencent.liteav.g.p.6
        @Override // com.tencent.liteav.e.g
        public void a(int i) {
            p.this.d.a(i <= 5);
        }
    };
    private i t = new i() { // from class: com.tencent.liteav.g.p.7
        @Override // com.tencent.liteav.e.i
        public void a(e eVar) {
            if (eVar != null) {
                TXCLog.d("VideoJoinGenerate", "didAudioProcessFrame frame:" + eVar.e());
                if (!eVar.p() || p.this.k == null) {
                    if (p.this.l != null) {
                        p.this.l.a(eVar);
                    }
                    if (p.this.i != null) {
                        p.this.i.i();
                        return;
                    }
                    return;
                }
                p.this.k.b();
                TXCLog.d("VideoJoinGenerate", "signalEOSAndFlush");
            }
        }
    };
    private r u = new r() { // from class: com.tencent.liteav.g.p.8
        @Override // com.tencent.liteav.e.r
        public void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            if (p.this.m != null) {
                p.this.m.a(byteBuffer, bufferInfo);
            }
        }

        @Override // com.tencent.liteav.e.r
        public void a(MediaFormat mediaFormat) {
            TXCLog.i("VideoJoinGenerate", "Audio onEncodeFormat format:" + mediaFormat);
            if (p.this.m != null) {
                p.this.m.b(mediaFormat);
                if (p.this.m.c()) {
                    p.this.m.a();
                    p.this.n = true;
                }
            }
        }

        @Override // com.tencent.liteav.e.r
        public void a() {
            TXCLog.i("VideoJoinGenerate", "===Audio onEncodeComplete===");
            p.this.b();
            p.this.c();
        }
    };
    private d v = new d() { // from class: com.tencent.liteav.g.p.9
        @Override // com.tencent.liteav.videoencoder.d
        public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
            if (i != 0) {
                TXCLog.i("VideoJoinGenerate", "mVideoEncodeListener, errCode = " + i);
            } else if (bVar == null || bVar.nalData == null) {
                TXCLog.i("VideoJoinGenerate", "nal is null ===Video onEncodeComplete===");
                p.this.b();
                p.this.c();
            } else {
                e eVar = null;
                try {
                    eVar = (e) p.this.f1163a.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (eVar.p()) {
                    TXCLog.i("VideoJoinGenerate", "frame.isEnd===Video onEncodeComplete===:" + eVar.p() + ", nal:" + bVar);
                    p.this.b();
                    p.this.c();
                    return;
                }
                synchronized (this) {
                    if (!(p.this.m == null || bVar == null || bVar.nalData == null)) {
                        if (p.this.n) {
                            a(bVar, eVar);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a2 = com.tencent.liteav.basic.util.b.a(bVar.nalData, p.this.h.h.f1001a, p.this.h.h.f1002b);
                            if (a2 != null) {
                                p.this.m.a(a2);
                                p.this.m.a();
                                p.this.n = true;
                            }
                            a(bVar, eVar);
                        }
                    }
                }
                p.this.a(eVar.e());
            }
        }

        private void a(com.tencent.liteav.basic.g.b bVar, e eVar) {
            int i;
            MediaCodec.BufferInfo bufferInfo = bVar.info;
            if (bufferInfo == null) {
                i = bVar.nalType == 0 ? 1 : 0;
            } else {
                i = bufferInfo.flags;
            }
            if (p.this.m != null) {
                com.tencent.liteav.muxer.c cVar = p.this.m;
                byte[] bArr = bVar.nalData;
                cVar.b(bArr, 0, bArr.length, eVar.e(), i);
            }
        }

        @Override // com.tencent.liteav.videoencoder.d
        public void onEncodeFormat(MediaFormat mediaFormat) {
            TXCLog.i("VideoJoinGenerate", "Video onEncodeFormat format:" + mediaFormat);
            if (p.this.m != null) {
                p.this.m.a(mediaFormat);
                if (p.this.m.d()) {
                    TXCLog.i("VideoJoinGenerate", "Has Audio, Video Muxer start");
                    p.this.m.a();
                    p.this.n = true;
                }
            }
        }
    };
    private d w = new d() { // from class: com.tencent.liteav.g.p.10
        @Override // com.tencent.liteav.g.d
        public void a(List<Surface> list) {
            TXCLog.i("VideoJoinGenerate", "IVideoJoinRenderListener onSurfaceTextureAvailable");
            if (p.this.f != null) {
                p.this.f.a();
                p.this.f.b();
            }
        }

        @Override // com.tencent.liteav.g.d
        public void a(int i, int i2) {
            if (p.this.f != null) {
                com.tencent.liteav.d.g gVar = new com.tencent.liteav.d.g();
                int e = j.a().e();
                if (e == 90 || e == 270) {
                    gVar.f1001a = i2;
                    gVar.f1002b = i;
                } else {
                    gVar.f1001a = i;
                    gVar.f1002b = i2;
                }
                p.this.f.a(gVar);
            }
        }

        @Override // com.tencent.liteav.g.d
        public void b(List<Surface> list) {
            TXCLog.i("VideoJoinGenerate", "IVideoJoinRenderListener onSurfaceTextureDestroy");
            if (p.this.f != null) {
                p.this.f.c();
                p.this.f.d();
            }
        }

        @Override // com.tencent.liteav.g.d
        public int a(int i, float[] fArr, e eVar) {
            if (p.this.f == null) {
                return 0;
            }
            p.this.f.a(fArr);
            p.this.f.a(i, eVar);
            return 0;
        }
    };
    private l x = new l() { // from class: com.tencent.liteav.g.p.11
        @Override // com.tencent.liteav.e.l
        public int b(int i, e eVar) {
            return i;
        }

        @Override // com.tencent.liteav.e.l
        public void a(int i, e eVar) {
            TXCLog.i("VideoJoinGenerate", "didProcessFrame frame:" + eVar.e());
            if (!eVar.p() || p.this.k == null) {
                if (p.this.k != null) {
                    p.this.k.b(i, eVar.m(), eVar.n(), eVar.e() / 1000);
                }
                p.this.d.c();
                return;
            }
            p.this.k.b();
            TXCLog.d("VideoJoinGenerate", "signalEOSAndFlush");
        }
    };
    private Handler y = new Handler(Looper.getMainLooper());

    /* renamed from: a  reason: collision with root package name */
    private LinkedBlockingQueue<e> f1163a = new LinkedBlockingQueue<>();
    private n e = new n();
    private l d = new l();
    private t g = t.a();
    private s h = s.r();
    private boolean c = com.tencent.liteav.basic.util.b.g();

    public p(Context context) {
        this.f1164b = context;
        this.f = new q(context);
        this.f.a(this.x);
    }

    public void a(c.a aVar) {
        this.j = aVar;
    }

    public void a() {
        TXCLog.i("VideoJoinGenerate", Ad.TYPE_START);
        this.h.g();
        this.f1163a.clear();
        this.h.k = this.g.m();
        this.i = new b();
        this.i.a();
        this.i.a(this.t);
        MediaFormat g = this.g.g();
        if (g != null) {
            this.h.d(g);
            this.i.a(g);
        }
        com.tencent.liteav.d.g a2 = this.h.a(this.g.h());
        this.h.h = a2;
        this.f.a(a2);
        List<i> c = t.a().c();
        this.o = new j();
        this.o.a(c);
        this.e.a(this.o);
        this.e.a(a2);
        this.e.a(this.p);
        this.e.a(this.w);
        this.e.a();
        TXCLog.i("VideoJoinGenerate", "mUseSWEncoder:" + this.c);
        int i = 2;
        if (this.k == null) {
            this.k = new com.tencent.liteav.videoencoder.b(this.c ? 2 : 1);
        }
        Context context = this.f1164b;
        if (this.c) {
            i = 0;
        }
        this.m = new com.tencent.liteav.muxer.c(context, i);
        this.m.a(this.h.i);
    }

    public void b() {
        TXCLog.i("VideoJoinGenerate", "stop");
        l lVar = this.d;
        if (lVar != null) {
            lVar.a((c) null);
            this.d.a((a) null);
            this.d.b();
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.a((o) null);
            this.e.a((d) null);
            this.e.b();
        }
        b bVar = this.i;
        if (bVar != null) {
            bVar.d();
            this.i.a((i) null);
            this.i.b();
            this.i = null;
        }
        com.tencent.liteav.videoencoder.b bVar2 = this.k;
        if (bVar2 != null) {
            bVar2.a((d) null);
            this.k.a();
        }
        a aVar = this.l;
        if (aVar != null) {
            aVar.a((r) null);
            this.l.a((g) null);
            this.l.a();
        }
        TXCLog.i("VideoJoinGenerate", "stop muxer :" + this.n);
        this.n = false;
        com.tencent.liteav.muxer.c cVar = this.m;
        if (cVar != null) {
            cVar.b();
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        n.a().b();
        this.y.post(new Runnable() { // from class: com.tencent.liteav.g.p.2
            @Override // java.lang.Runnable
            public void run() {
                if (p.this.j != null) {
                    a.d dVar = new a.d();
                    dVar.f1207a = 0;
                    dVar.f1208b = "Join Complete";
                    TXCLog.d("VideoJoinGenerate", "===onJoinComplete===");
                    p.this.j.a(dVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final long j) {
        this.y.post(new Runnable() { // from class: com.tencent.liteav.g.p.3
            @Override // java.lang.Runnable
            public void run() {
                if (p.this.j != null) {
                    long j2 = p.this.h.k;
                    if (j2 > 0) {
                        float f = (((float) j) * 1.0f) / ((float) j2);
                        TXCLog.d("VideoJoinGenerate", "onJoinProgress timestamp:" + j + ",progress:" + f + ",duration:" + j2);
                        p.this.j.a(f);
                    }
                }
            }
        });
    }
}
