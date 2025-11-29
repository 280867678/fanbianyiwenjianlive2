package com.tencent.liteav.p376g;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.p372c.C12574j;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p374e.AbstractC12642g;
import com.tencent.liteav.p374e.AbstractC12644i;
import com.tencent.liteav.p374e.AbstractC12647l;
import com.tencent.liteav.p374e.AbstractC12650o;
import com.tencent.liteav.p374e.AbstractC12654r;
import com.tencent.liteav.p374e.C12593a;
import com.tencent.liteav.p374e.C12649n;
import com.tencent.liteav.p374e.C12653q;
import com.tencent.liteav.p375f.C12680b;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12775c;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13025b;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.tencent.liteav.g.p */
/* loaded from: classes5.dex */
public class C12727p {

    /* renamed from: b */
    private Context f44192b;

    /* renamed from: f */
    private C12739q f44196f;

    /* renamed from: i */
    private C12680b f44199i;

    /* renamed from: j */
    private C12775c.AbstractC12776a f44200j;

    /* renamed from: k */
    private C13025b f44201k;

    /* renamed from: l */
    private C12593a f44202l;

    /* renamed from: m */
    private C12833c f44203m;

    /* renamed from: n */
    private boolean f44204n;

    /* renamed from: o */
    private C12708j f44205o;

    /* renamed from: p */
    private AbstractC12650o f44206p = new AbstractC12650o() { // from class: com.tencent.liteav.g.p.1
        @Override // com.tencent.liteav.p374e.AbstractC12650o
        /* renamed from: a */
        public void mo28534a(EGLContext eGLContext) {
            TXCLog.m29917d("VideoJoinGenerate", "OnContextListener onContext");
            if (C12727p.this.f44201k != null) {
                TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
                tXSVideoEncoderParam.width = C12727p.this.f44198h.f43358h.f43455a;
                tXSVideoEncoderParam.height = C12727p.this.f44198h.f43358h.f43456b;
                tXSVideoEncoderParam.fps = C12727p.this.f44198h.m29437j();
                tXSVideoEncoderParam.glContext = eGLContext;
                tXSVideoEncoderParam.enableEGL14 = true;
                tXSVideoEncoderParam.enableBlackList = false;
                tXSVideoEncoderParam.appendSpsPps = false;
                tXSVideoEncoderParam.annexb = true;
                tXSVideoEncoderParam.fullIFrame = false;
                tXSVideoEncoderParam.gop = C12727p.this.f44198h.m29436k();
                if (C12727p.this.f44193c) {
                    tXSVideoEncoderParam.encoderMode = 1;
                    tXSVideoEncoderParam.encoderProfile = 3;
                    tXSVideoEncoderParam.record = true;
                } else {
                    tXSVideoEncoderParam.encoderMode = 3;
                    tXSVideoEncoderParam.encoderProfile = 1;
                }
                C12727p.this.f44201k.m27435a(C12727p.this.f44198h.m29439i());
                C12727p.this.f44201k.m27421a(C12727p.this.f44212v);
                C12727p.this.f44201k.m27429a(tXSVideoEncoderParam);
            }
            C12727p.this.f44202l = new C12593a();
            C12727p.this.f44202l.m29288a(C12727p.this.f44209s);
            C12727p.this.f44202l.m29286a(C12727p.this.f44211u);
            C12653q qVar = new C12653q();
            qVar.channelCount = C12727p.this.f44198h.f43352b;
            qVar.sampleRate = C12727p.this.f44198h.f43351a;
            qVar.maxInputSize = C12727p.this.f44198h.f43353c;
            qVar.audioBitrate = C12727p.this.f44198h.m29441h();
            C12727p.this.f44202l.m29287a(qVar);
            if (C12727p.this.f44194d != null) {
                C12727p.this.f44194d.m28668a(C12727p.this.f44205o);
                C12727p.this.f44194d.m28669a(C12727p.this.f44207q);
                C12727p.this.f44194d.m28670a(C12727p.this.f44208r);
                C12727p.this.f44194d.m28673a();
            }
        }
    };

    /* renamed from: q */
    private AbstractC12701c f44207q = new AbstractC12701c() { // from class: com.tencent.liteav.g.p.4
        @Override // com.tencent.liteav.p376g.AbstractC12701c
        /* renamed from: a */
        public void mo28496a(C12586e eVar, C12707i iVar) {
            try {
                C12727p.this.f44191a.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (C12727p.this.f44195e != null) {
                C12727p.this.f44195e.m28608a(eVar, iVar);
            }
        }
    };

    /* renamed from: r */
    private AbstractC12699a f44208r = new AbstractC12699a() { // from class: com.tencent.liteav.g.p.5
        @Override // com.tencent.liteav.p376g.AbstractC12699a
        /* renamed from: a */
        public void mo28495a(C12586e eVar, C12707i iVar) {
            if (C12727p.this.f44199i != null) {
                C12727p.this.f44199i.m28923a(eVar);
            }
        }
    };

    /* renamed from: s */
    private AbstractC12642g f44209s = new AbstractC12642g() { // from class: com.tencent.liteav.g.p.6
        @Override // com.tencent.liteav.p374e.AbstractC12642g
        /* renamed from: a */
        public void mo28533a(int i) {
            C12727p.this.f44194d.m28666a(i <= 5);
        }
    };

    /* renamed from: t */
    private AbstractC12644i f44210t = new AbstractC12644i() { // from class: com.tencent.liteav.g.p.7
        @Override // com.tencent.liteav.p374e.AbstractC12644i
        /* renamed from: a */
        public void mo28488a(C12586e eVar) {
            if (eVar != null) {
                TXCLog.m29917d("VideoJoinGenerate", "didAudioProcessFrame frame:" + eVar.m29331e());
                if (!eVar.m29311p() || C12727p.this.f44201k == null) {
                    if (C12727p.this.f44202l != null) {
                        C12727p.this.f44202l.m29292a(eVar);
                    }
                    if (C12727p.this.f44199i != null) {
                        C12727p.this.f44199i.m28892i();
                        return;
                    }
                    return;
                }
                C12727p.this.f44201k.m27417b();
                TXCLog.m29917d("VideoJoinGenerate", "signalEOSAndFlush");
            }
        }
    };

    /* renamed from: u */
    private AbstractC12654r f44211u = new AbstractC12654r() { // from class: com.tencent.liteav.g.p.8
        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28530a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            if (C12727p.this.f44203m != null) {
                C12727p.this.f44203m.mo28232a(byteBuffer, bufferInfo);
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28531a(MediaFormat mediaFormat) {
            TXCLog.m29915i("VideoJoinGenerate", "Audio onEncodeFormat format:" + mediaFormat);
            if (C12727p.this.f44203m != null) {
                C12727p.this.f44203m.mo28228b(mediaFormat);
                if (C12727p.this.f44203m.mo28225c()) {
                    C12727p.this.f44203m.mo28237a();
                    C12727p.this.f44204n = true;
                }
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28532a() {
            TXCLog.m29915i("VideoJoinGenerate", "===Audio onEncodeComplete===");
            C12727p.this.m28554b();
            C12727p.this.m28552c();
        }
    };

    /* renamed from: v */
    private AbstractC13034d f44212v = new AbstractC13034d() { // from class: com.tencent.liteav.g.p.9
        @Override // com.tencent.liteav.videoencoder.AbstractC13034d
        public void onEncodeNAL(C12455b bVar, int i) {
            if (i != 0) {
                TXCLog.m29915i("VideoJoinGenerate", "mVideoEncodeListener, errCode = " + i);
            } else if (bVar == null || bVar.nalData == null) {
                TXCLog.m29915i("VideoJoinGenerate", "nal is null ===Video onEncodeComplete===");
                C12727p.this.m28554b();
                C12727p.this.m28552c();
            } else {
                C12586e eVar = null;
                try {
                    eVar = (C12586e) C12727p.this.f44191a.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (eVar.m29311p()) {
                    TXCLog.m29915i("VideoJoinGenerate", "frame.isEnd===Video onEncodeComplete===:" + eVar.m29311p() + ", nal:" + bVar);
                    C12727p.this.m28554b();
                    C12727p.this.m28552c();
                    return;
                }
                synchronized (this) {
                    if (!(C12727p.this.f44203m == null || bVar == null || bVar.nalData == null)) {
                        if (C12727p.this.f44204n) {
                            m28529a(bVar, eVar);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a = C12462b.m29884a(bVar.nalData, C12727p.this.f44198h.f43358h.f43455a, C12727p.this.f44198h.f43358h.f43456b);
                            if (a != null) {
                                C12727p.this.f44203m.mo28234a(a);
                                C12727p.this.f44203m.mo28237a();
                                C12727p.this.f44204n = true;
                            }
                            m28529a(bVar, eVar);
                        }
                    }
                }
                C12727p.this.m28560a(eVar.m29331e());
            }
        }

        /* renamed from: a */
        private void m28529a(C12455b bVar, C12586e eVar) {
            int i;
            if (bVar.info == null) {
                i = bVar.nalType == 0 ? 1 : 0;
            } else {
                i = bVar.info.flags;
            }
            if (C12727p.this.f44203m != null) {
                C12727p.this.f44203m.mo28226b(bVar.nalData, 0, bVar.nalData.length, eVar.m29331e(), i);
            }
        }

        @Override // com.tencent.liteav.videoencoder.AbstractC13034d
        public void onEncodeFormat(MediaFormat mediaFormat) {
            TXCLog.m29915i("VideoJoinGenerate", "Video onEncodeFormat format:" + mediaFormat);
            if (C12727p.this.f44203m != null) {
                C12727p.this.f44203m.mo28234a(mediaFormat);
                if (C12727p.this.f44203m.mo28223d()) {
                    TXCLog.m29915i("VideoJoinGenerate", "Has Audio, Video Muxer start");
                    C12727p.this.f44203m.mo28237a();
                    C12727p.this.f44204n = true;
                }
            }
        }
    };

    /* renamed from: w */
    private AbstractC12702d f44213w = new AbstractC12702d() { // from class: com.tencent.liteav.g.p.10
        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: a */
        public void mo28492a(List<Surface> list) {
            TXCLog.m29915i("VideoJoinGenerate", "IVideoJoinRenderListener onSurfaceTextureAvailable");
            if (C12727p.this.f44196f != null) {
                C12727p.this.f44196f.m28528a();
                C12727p.this.f44196f.m28522b();
            }
        }

        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: a */
        public void mo28494a(int i, int i2) {
            if (C12727p.this.f44196f != null) {
                C12588g gVar = new C12588g();
                int e = C12574j.m29429a().m29421e();
                if (e == 90 || e == 270) {
                    gVar.f43455a = i2;
                    gVar.f43456b = i;
                } else {
                    gVar.f43455a = i;
                    gVar.f43456b = i2;
                }
                C12727p.this.f44196f.m28525a(gVar);
            }
        }

        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: b */
        public void mo28491b(List<Surface> list) {
            TXCLog.m29915i("VideoJoinGenerate", "IVideoJoinRenderListener onSurfaceTextureDestroy");
            if (C12727p.this.f44196f != null) {
                C12727p.this.f44196f.m28520c();
                C12727p.this.f44196f.m28518d();
            }
        }

        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: a */
        public int mo28493a(int i, float[] fArr, C12586e eVar) {
            if (C12727p.this.f44196f == null) {
                return 0;
            }
            C12727p.this.f44196f.m28523a(fArr);
            C12727p.this.f44196f.m28527a(i, eVar);
            return 0;
        }
    };

    /* renamed from: x */
    private AbstractC12647l f44214x = new AbstractC12647l() { // from class: com.tencent.liteav.g.p.11
        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: b */
        public int mo28489b(int i, C12586e eVar) {
            return i;
        }

        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: a */
        public void mo28490a(int i, C12586e eVar) {
            TXCLog.m29915i("VideoJoinGenerate", "didProcessFrame frame:" + eVar.m29331e());
            if (!eVar.m29311p() || C12727p.this.f44201k == null) {
                if (C12727p.this.f44201k != null) {
                    C12727p.this.f44201k.m27416b(i, eVar.m29315m(), eVar.m29313n(), eVar.m29331e() / 1000);
                }
                C12727p.this.f44194d.m28662c();
                return;
            }
            C12727p.this.f44201k.m27417b();
            TXCLog.m29917d("VideoJoinGenerate", "signalEOSAndFlush");
        }
    };

    /* renamed from: y */
    private Handler f44215y = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private LinkedBlockingQueue<C12586e> f44191a = new LinkedBlockingQueue<>();

    /* renamed from: e */
    private C12716n f44195e = new C12716n();

    /* renamed from: d */
    private C12710l f44194d = new C12710l();

    /* renamed from: g */
    private C12750t f44197g = C12750t.m28482a();

    /* renamed from: h */
    private C12749s f44198h = C12749s.m28483r();

    /* renamed from: c */
    private boolean f44193c = C12462b.m29873g();

    public C12727p(Context context) {
        this.f44192b = context;
        this.f44196f = new C12739q(context);
        this.f44196f.m28524a(this.f44214x);
    }

    /* renamed from: a */
    public void m28555a(C12775c.AbstractC12776a aVar) {
        this.f44200j = aVar;
    }

    /* renamed from: a */
    public void m28561a() {
        TXCLog.m29915i("VideoJoinGenerate", C6639b.f21503L);
        this.f44198h.m29443g();
        this.f44191a.clear();
        this.f44198h.f43361k = this.f44197g.m28469m();
        this.f44199i = new C12680b();
        this.f44199i.m28929a();
        this.f44199i.m28922a(this.f44210t);
        MediaFormat g = this.f44197g.m28475g();
        if (g != null) {
            this.f44198h.m28485d(g);
            this.f44199i.m28924a(g);
        }
        C12588g a = this.f44198h.m28486a(this.f44197g.m28474h());
        this.f44198h.f43358h = a;
        this.f44196f.m28525a(a);
        List<C12707i> c = C12750t.m28482a().m28479c();
        this.f44205o = new C12708j();
        this.f44205o.m28681a(c);
        this.f44195e.m28604a(this.f44205o);
        this.f44195e.m28607a(a);
        this.f44195e.m28606a(this.f44206p);
        this.f44195e.m28605a(this.f44213w);
        this.f44195e.m28609a();
        TXCLog.m29915i("VideoJoinGenerate", "mUseSWEncoder:" + this.f44193c);
        int i = 2;
        if (this.f44201k == null) {
            this.f44201k = new C13025b(this.f44193c ? 2 : 1);
        }
        Context context = this.f44192b;
        if (this.f44193c) {
            i = 0;
        }
        this.f44203m = new C12833c(context, i);
        this.f44203m.mo28233a(this.f44198h.f43359i);
    }

    /* renamed from: b */
    public void m28554b() {
        TXCLog.m29915i("VideoJoinGenerate", "stop");
        C12710l lVar = this.f44194d;
        if (lVar != null) {
            lVar.m28669a((AbstractC12701c) null);
            this.f44194d.m28670a((AbstractC12699a) null);
            this.f44194d.m28665b();
        }
        C12716n nVar = this.f44195e;
        if (nVar != null) {
            nVar.m28606a((AbstractC12650o) null);
            this.f44195e.m28605a((AbstractC12702d) null);
            this.f44195e.m28601b();
        }
        C12680b bVar = this.f44199i;
        if (bVar != null) {
            bVar.m28901d();
            this.f44199i.m28922a((AbstractC12644i) null);
            this.f44199i.m28913b();
            this.f44199i = null;
        }
        C13025b bVar2 = this.f44201k;
        if (bVar2 != null) {
            bVar2.m27421a((AbstractC13034d) null);
            this.f44201k.m27436a();
        }
        C12593a aVar = this.f44202l;
        if (aVar != null) {
            aVar.m29286a((AbstractC12654r) null);
            this.f44202l.m29288a((AbstractC12642g) null);
            this.f44202l.m29294a();
        }
        TXCLog.m29915i("VideoJoinGenerate", "stop muxer :" + this.f44204n);
        this.f44204n = false;
        C12833c cVar = this.f44203m;
        if (cVar != null) {
            cVar.mo28229b();
            this.f44203m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m28552c() {
        C12649n.m29098a().m29097b();
        this.f44215y.post(new Runnable() { // from class: com.tencent.liteav.g.p.2
            @Override // java.lang.Runnable
            public void run() {
                if (C12727p.this.f44200j != null) {
                    C12757a.C12761d dVar = new C12757a.C12761d();
                    dVar.f44360a = 0;
                    dVar.f44361b = "Join Complete";
                    TXCLog.m29917d("VideoJoinGenerate", "===onJoinComplete===");
                    C12727p.this.f44200j.mo26400a(dVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28560a(final long j) {
        this.f44215y.post(new Runnable() { // from class: com.tencent.liteav.g.p.3
            @Override // java.lang.Runnable
            public void run() {
                if (C12727p.this.f44200j != null) {
                    long j2 = C12727p.this.f44198h.f43361k;
                    if (j2 > 0) {
                        float f = (((float) j) * 1.0f) / ((float) j2);
                        TXCLog.m29917d("VideoJoinGenerate", "onJoinProgress timestamp:" + j + ",progress:" + f + ",duration:" + j2);
                        C12727p.this.f44200j.mo26401a(f);
                    }
                }
            }
        });
    }
}
