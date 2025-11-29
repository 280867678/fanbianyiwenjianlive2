package com.tencent.liteav.p374e;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.view.Surface;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.p372c.C12567c;
import com.tencent.liteav.p372c.C12569e;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p372c.C12574j;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p375f.C12680b;
import com.tencent.liteav.p375f.C12686g;
import com.tencent.liteav.p375f.C12689j;
import com.tencent.liteav.p375f.C12690k;
import com.tencent.liteav.p379j.C12780b;
import com.tencent.liteav.p379j.C12783e;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13025b;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.tencent.liteav.e.e */
/* loaded from: classes5.dex */
public abstract class AbstractC12628e {

    /* renamed from: a */
    protected Context f43635a;

    /* renamed from: b */
    protected boolean f43636b;

    /* renamed from: c */
    protected AbstractC12625d f43637c;

    /* renamed from: d */
    protected C12651p f43638d;

    /* renamed from: f */
    protected C12690k f43640f;

    /* renamed from: g */
    protected C12680b f43641g;

    /* renamed from: h */
    protected C13025b f43642h;

    /* renamed from: i */
    protected C12833c f43643i;

    /* renamed from: o */
    private C12640f f43649o;

    /* renamed from: p */
    private Surface f43650p;

    /* renamed from: q */
    private C12593a f43651q;

    /* renamed from: t */
    private C12586e f43654t;

    /* renamed from: u */
    private C12586e f43655u;

    /* renamed from: n */
    private final String f43648n = "BasicVideoGenerate";

    /* renamed from: r */
    private boolean f43652r = false;

    /* renamed from: v */
    private Object f43656v = new Object();

    /* renamed from: w */
    private AbstractC12650o f43657w = new AbstractC12650o() { // from class: com.tencent.liteav.e.e.1
        @Override // com.tencent.liteav.p374e.AbstractC12650o
        /* renamed from: a */
        public void mo28534a(EGLContext eGLContext) {
            TXCLog.m29917d("BasicVideoGenerate", "OnContextListener onContext");
            if (AbstractC12628e.this.f43650p != null) {
                synchronized (AbstractC12628e.this.f43656v) {
                    if (AbstractC12628e.this.f43642h != null) {
                        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
                        tXSVideoEncoderParam.width = AbstractC12628e.this.f43646l.f43358h.f43455a;
                        tXSVideoEncoderParam.height = AbstractC12628e.this.f43646l.f43358h.f43456b;
                        tXSVideoEncoderParam.fps = AbstractC12628e.this.f43646l.m29437j();
                        tXSVideoEncoderParam.glContext = eGLContext;
                        tXSVideoEncoderParam.enableEGL14 = true;
                        tXSVideoEncoderParam.enableBlackList = false;
                        tXSVideoEncoderParam.appendSpsPps = false;
                        tXSVideoEncoderParam.annexb = true;
                        tXSVideoEncoderParam.fullIFrame = AbstractC12628e.this.f43646l.f43363m;
                        tXSVideoEncoderParam.gop = AbstractC12628e.this.f43646l.m29436k();
                        if (AbstractC12628e.this.f43636b) {
                            tXSVideoEncoderParam.encoderMode = 1;
                            tXSVideoEncoderParam.encoderProfile = 3;
                            tXSVideoEncoderParam.record = true;
                        } else {
                            tXSVideoEncoderParam.encoderMode = 3;
                            tXSVideoEncoderParam.encoderProfile = 1;
                        }
                        AbstractC12628e.this.f43642h.m27435a(AbstractC12628e.this.f43646l.m29439i());
                        AbstractC12628e.this.f43642h.m27421a(AbstractC12628e.this.f43632D);
                        AbstractC12628e.this.f43642h.m27429a(tXSVideoEncoderParam);
                    }
                }
                if (AbstractC12628e.this.f43646l.m29435l()) {
                    AbstractC12628e.this.f43651q = new C12593a();
                    AbstractC12628e.this.f43651q.m29288a(AbstractC12628e.this.f43634F);
                    AbstractC12628e.this.f43651q.m29286a(AbstractC12628e.this.f43633E);
                    C12653q qVar = new C12653q();
                    qVar.channelCount = AbstractC12628e.this.f43646l.f43352b;
                    qVar.sampleRate = AbstractC12628e.this.f43646l.f43351a;
                    qVar.maxInputSize = AbstractC12628e.this.f43646l.f43353c;
                    qVar.audioBitrate = AbstractC12628e.this.f43646l.m29441h();
                    TXCLog.m29915i("BasicVideoGenerate", "AudioEncoder.start");
                    AbstractC12628e.this.f43651q.m29287a(qVar);
                    if (AbstractC12628e.this.f43641g != null) {
                        AbstractC12628e.this.f43641g.m28899e();
                    }
                }
                if (C12575k.m29418a().m29413d() == 1 && AbstractC12628e.this.f43637c != null) {
                    AbstractC12628e.this.f43637c.m29177a(AbstractC12628e.this.f43650p);
                    AbstractC12628e.this.f43637c.m29174a(AbstractC12628e.this.f43658x);
                    AbstractC12628e.this.f43637c.m29175a(AbstractC12628e.this.f43659y);
                    AbstractC12628e.this.f43637c.mo29046l();
                } else if (C12575k.m29418a().m29413d() == 2 && AbstractC12628e.this.f43638d != null) {
                    AbstractC12628e.this.f43638d.m29090a(AbstractC12628e.this.f43660z);
                    AbstractC12628e.this.f43638d.m29076d();
                }
                C12780b.m28434h();
                C12783e.m28431a().m28428b();
            }
        }
    };

    /* renamed from: x */
    private AbstractC12646k f43658x = new AbstractC12646k() { // from class: com.tencent.liteav.e.e.4
        @Override // com.tencent.liteav.p374e.AbstractC12646k
        /* renamed from: a */
        public void mo28941a(C12586e eVar) {
            C12780b.m28441a();
            C12783e.m28431a().m28427b(eVar.m29331e());
            try {
                AbstractC12628e.this.f43653s.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (AbstractC12628e.this.f43639e != null) {
                AbstractC12628e.this.f43639e.m29267a(eVar);
            }
        }
    };

    /* renamed from: y */
    private AbstractC12643h f43659y = new AbstractC12643h() { // from class: com.tencent.liteav.e.e.5
        @Override // com.tencent.liteav.p374e.AbstractC12643h
        /* renamed from: a */
        public void mo28940a(C12586e eVar) {
            C12780b.m28440b();
            C12783e.m28431a().m28430a(eVar.m29331e());
            if (AbstractC12628e.this.f43641g != null) {
                AbstractC12628e.this.f43641g.m28923a(eVar);
            }
        }
    };

    /* renamed from: z */
    private AbstractC12645j f43660z = new AbstractC12645j() { // from class: com.tencent.liteav.e.e.6
        @Override // com.tencent.liteav.p374e.AbstractC12645j
        /* renamed from: a */
        public void mo28939a(C12586e eVar) {
            TXCLog.m29917d("BasicVideoGenerate", "mPicDecListener, onDecodeBitmapFrame  frame:" + eVar.m29331e() + ", flag : " + eVar.m29329f());
            try {
                AbstractC12628e.this.f43653s.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (AbstractC12628e.this.f43639e != null) {
                AbstractC12628e.this.f43639e.m29259b(eVar);
            }
        }
    };

    /* renamed from: m */
    protected AbstractC12656t f43647m = new AbstractC12656t() { // from class: com.tencent.liteav.e.e.7
        @Override // com.tencent.liteav.p374e.AbstractC12656t
        /* renamed from: a */
        public void mo29060a(C12586e eVar) {
            if (AbstractC12628e.this.f43641g != null) {
                AbstractC12628e.this.f43641g.m28923a(eVar);
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12656t
        /* renamed from: b */
        public void mo29059b(C12586e eVar) {
            TXCLog.m29917d("BasicVideoGenerate", "TailWaterMarkListener onDecodeVideoFrame  frame:" + eVar.m29331e() + ", flag : " + eVar.m29329f() + ", reverse time = " + eVar.m29306u());
            try {
                AbstractC12628e.this.f43653s.put(eVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (AbstractC12628e.this.f43639e != null) {
                AbstractC12628e.this.f43639e.m29267a(eVar);
            }
        }
    };

    /* renamed from: A */
    private AbstractC12648m f43629A = new AbstractC12648m() { // from class: com.tencent.liteav.e.e.8
        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28943a(boolean z) {
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28944a(Surface surface) {
            TXCLog.m29915i("BasicVideoGenerate", "IVideoRenderListener onSurfaceTextureAvailable");
            AbstractC12628e.this.f43650p = surface;
            if (AbstractC12628e.this.f43640f != null) {
                AbstractC12628e.this.f43640f.m28810a();
                AbstractC12628e.this.f43640f.m28801b();
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28946a(int i, int i2) {
            if (AbstractC12628e.this.f43640f != null) {
                C12588g gVar = new C12588g();
                int e = C12574j.m29429a().m29421e();
                if (e == 90 || e == 270) {
                    gVar.f43455a = i2;
                    gVar.f43456b = i;
                } else {
                    gVar.f43455a = i;
                    gVar.f43456b = i2;
                }
                AbstractC12628e.this.f43640f.m28806a(gVar);
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: b */
        public void mo28942b(Surface surface) {
            TXCLog.m29915i("BasicVideoGenerate", "IVideoRenderListener onSurfaceTextureDestroy");
            AbstractC12628e.this.mo28989e();
            AbstractC12628e.this.f43650p = null;
            if (AbstractC12628e.this.f43640f != null) {
                AbstractC12628e.this.f43640f.m28797c();
                AbstractC12628e.this.f43640f.m28794d();
            }
            if (AbstractC12628e.this.f43649o != null) {
                AbstractC12628e.this.f43649o.m29107a();
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public int mo28945a(int i, float[] fArr, C12586e eVar) {
            C12780b.m28437e();
            if (AbstractC12628e.this.f43649o != null) {
                i = AbstractC12628e.this.f43649o.m29103a(eVar, C12569e.m29487a().m29485b(), eVar.m29309r());
                eVar.m29316l(i);
                eVar.m29314m(0);
            }
            if (AbstractC12628e.this.f43640f != null) {
                AbstractC12628e.this.f43640f.m28802a(fArr);
                AbstractC12628e.this.f43640f.m28809a(i, eVar);
            }
            return 0;
        }
    };

    /* renamed from: B */
    private AbstractC12647l f43630B = new AbstractC12647l() { // from class: com.tencent.liteav.e.e.9
        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: a */
        public void mo28490a(int i, C12586e eVar) {
            C12780b.m28439c();
            long a = C12783e.m28429a(eVar);
            C12783e.m28431a().m28425d(a);
            if (eVar.m29311p()) {
                if (!AbstractC12628e.this.f43645k.m28821b()) {
                    if (!AbstractC12628e.this.f43646l.m29435l() || ((C12575k.m29418a().m29413d() != 2 && (C12575k.m29418a().m29413d() != 1 || AbstractC12628e.this.f43637c.m29166h())) || (AbstractC12628e.this.f43641g != null && AbstractC12628e.this.f43641g.m28891j()))) {
                        synchronized (AbstractC12628e.this.f43656v) {
                            if (AbstractC12628e.this.f43642h != null) {
                                AbstractC12628e.this.f43642h.m27417b();
                                TXCLog.m29917d("BasicVideoGenerate", "signalEOSAndFlush");
                                return;
                            }
                        }
                    } else {
                        TXCLog.m29913w("BasicVideoGenerate", "Encount EOF Video Has No Audio Append BGM,BGM is not end");
                        return;
                    }
                } else if (AbstractC12628e.this.f43645k.m28813j()) {
                    synchronized (AbstractC12628e.this.f43656v) {
                        if (AbstractC12628e.this.f43642h != null) {
                            AbstractC12628e.this.f43642h.m27417b();
                            TXCLog.m29917d("BasicVideoGenerate", "TailWaterMarkListener signalEOSAndFlush");
                            return;
                        }
                    }
                } else {
                    if (AbstractC12628e.this.f43653s != null) {
                        AbstractC12628e.this.f43653s.remove(eVar);
                    }
                    if (!AbstractC12628e.this.f43646l.m29435l() || ((C12575k.m29418a().m29413d() != 2 && (C12575k.m29418a().m29413d() != 1 || AbstractC12628e.this.f43637c.m29166h())) || (AbstractC12628e.this.f43641g != null && AbstractC12628e.this.f43641g.m28891j()))) {
                        TXCLog.m29915i("BasicVideoGenerate", "Encount EOF Video didProcessFrame appendTailWaterMark, mLastVideoFrame = " + AbstractC12628e.this.f43655u);
                        AbstractC12628e.this.f43645k.f43955a = AbstractC12628e.this.f43655u;
                        AbstractC12628e.this.f43645k.f43956b = AbstractC12628e.this.f43654t;
                        AbstractC12628e.this.f43645k.m28819d();
                        TXCLog.m29915i("BasicVideoGenerate", "mLastVideoFrame width, height = " + AbstractC12628e.this.f43655u.m29315m() + ", " + AbstractC12628e.this.f43655u.m29313n());
                        return;
                    }
                    TXCLog.m29913w("BasicVideoGenerate", "Encount EOF Video Has No Audio Append BGM,BGM is not end");
                    return;
                }
            }
            synchronized (AbstractC12628e.this.f43656v) {
                if (AbstractC12628e.this.f43642h != null) {
                    AbstractC12628e.this.f43642h.m27416b(i, eVar.m29315m(), eVar.m29313n(), a / 1000);
                }
            }
            if (AbstractC12628e.this.f43646l.m29447e()) {
                try {
                    AbstractC12628e.this.f43653s.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (C12575k.m29418a().m29413d() == 1) {
                    AbstractC12628e.this.f43637c.mo29044p();
                }
            } else if (C12575k.m29418a().m29413d() == 1) {
                if (!AbstractC12628e.this.f43637c.m29137o()) {
                    AbstractC12628e.this.f43637c.mo29044p();
                } else if (AbstractC12628e.this.f43645k.m28821b()) {
                    AbstractC12628e.this.f43645k.m28817f();
                }
            } else if (C12575k.m29418a().m29413d() == 2) {
                if (!AbstractC12628e.this.f43638d.m29079c()) {
                    AbstractC12628e.this.f43638d.m29068h();
                } else if (AbstractC12628e.this.f43645k.m28821b()) {
                    AbstractC12628e.this.f43645k.m28817f();
                }
            }
            AbstractC12628e.this.f43655u = eVar;
        }

        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: b */
        public int mo28489b(int i, C12586e eVar) {
            return AbstractC12628e.this.mo28996a(i, eVar.m29315m(), eVar.m29313n(), eVar.m29331e());
        }
    };

    /* renamed from: C */
    private AbstractC12644i f43631C = new AbstractC12644i() { // from class: com.tencent.liteav.e.e.10
        @Override // com.tencent.liteav.p374e.AbstractC12644i
        /* renamed from: a */
        public void mo28488a(C12586e eVar) {
            if (eVar != null) {
                C12780b.m28438d();
                C12783e.m28431a().m28426c(eVar.m29331e());
                if (eVar.m29311p()) {
                    if (!AbstractC12628e.this.f43645k.m28821b()) {
                        if ((C12575k.m29418a().m29413d() == 2 || (C12575k.m29418a().m29413d() == 1 && !AbstractC12628e.this.f43637c.m29166h())) && ((AbstractC12628e.this.f43638d != null && AbstractC12628e.this.f43638d.m29079c()) || (AbstractC12628e.this.f43637c != null && AbstractC12628e.this.f43637c.m29137o()))) {
                            synchronized (AbstractC12628e.this.f43656v) {
                                if (AbstractC12628e.this.f43642h != null) {
                                    AbstractC12628e.this.f43642h.m27417b();
                                    TXCLog.m29917d("BasicVideoGenerate", "signalEOSAndFlush");
                                    return;
                                }
                            }
                        }
                    } else if (AbstractC12628e.this.f43645k.m28813j()) {
                        synchronized (AbstractC12628e.this.f43656v) {
                            if (AbstractC12628e.this.f43642h != null) {
                                AbstractC12628e.this.f43642h.m27417b();
                                TXCLog.m29917d("BasicVideoGenerate", "Encount EOF TailWaterMarkListener signalEOSAndFlush");
                                return;
                            }
                        }
                    } else if (!AbstractC12628e.this.f43646l.m29435l() || ((C12575k.m29418a().m29413d() != 2 || AbstractC12628e.this.f43638d.m29079c()) && (C12575k.m29418a().m29413d() != 1 || AbstractC12628e.this.f43637c.m29166h() || AbstractC12628e.this.f43637c.m29137o()))) {
                        TXCLog.m29915i("BasicVideoGenerate", "Encount EOF Audio didProcessFrame appendTailWaterMark");
                        AbstractC12628e.this.f43645k.f43955a = AbstractC12628e.this.f43655u;
                        AbstractC12628e.this.f43645k.f43956b = AbstractC12628e.this.f43654t;
                        AbstractC12628e.this.f43645k.m28819d();
                        return;
                    } else {
                        TXCLog.m29913w("BasicVideoGenerate", "Encount EOF Video Has No Audio Append BGM,Video is not end");
                        return;
                    }
                }
                if (AbstractC12628e.this.f43651q != null) {
                    AbstractC12628e.this.f43651q.m29292a(eVar);
                }
                if (AbstractC12628e.this.f43641g != null) {
                    AbstractC12628e.this.f43641g.m28892i();
                }
                AbstractC12628e.this.f43654t = eVar;
            }
        }
    };

    /* renamed from: D */
    private AbstractC13034d f43632D = new AbstractC13034d() { // from class: com.tencent.liteav.e.e.11
        @Override // com.tencent.liteav.videoencoder.AbstractC13034d
        public void onEncodeNAL(C12455b bVar, int i) {
            if (i != 0) {
                TXCLog.m29915i("BasicVideoGenerate", "mVideoEncodeListener, errCode = " + i);
                return;
            }
            C12780b.m28436f();
            if (AbstractC12628e.this.f43646l.m29447e()) {
                TXCLog.m29915i("BasicVideoGenerate", "mVideoEncodeListener, input is full, output is full");
            } else if (bVar == null || bVar.nalData == null) {
                TXCLog.m29915i("BasicVideoGenerate", "===Video onEncodeComplete===");
                AbstractC12628e.this.mo28991b();
                AbstractC12628e.this.mo28990d();
            } else {
                C12586e eVar = null;
                try {
                    eVar = (C12586e) AbstractC12628e.this.f43653s.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (eVar.m29311p()) {
                    TXCLog.m29915i("BasicVideoGenerate", "===Video onEncodeComplete===:" + eVar.m29311p() + ", nal:" + bVar);
                    AbstractC12628e.this.mo28991b();
                    AbstractC12628e.this.mo28990d();
                    return;
                }
                synchronized (this) {
                    if (!(AbstractC12628e.this.f43643i == null || bVar == null || bVar.nalData == null)) {
                        if (AbstractC12628e.this.f43652r) {
                            m29108a(bVar, eVar);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a = C12462b.m29884a(bVar.nalData, AbstractC12628e.this.f43646l.f43358h.f43455a, AbstractC12628e.this.f43646l.f43358h.f43456b);
                            if (a != null) {
                                AbstractC12628e.this.f43643i.mo28234a(a);
                                AbstractC12628e.this.f43643i.mo28237a();
                                AbstractC12628e.this.f43652r = true;
                            }
                            m29108a(bVar, eVar);
                        }
                    }
                }
                AbstractC12628e.this.mo28995a(eVar.m29307t());
            }
        }

        /* renamed from: a */
        private void m29108a(C12455b bVar, C12586e eVar) {
            int i;
            long a = C12783e.m28429a(eVar);
            C12783e.m28431a().m28423f(a);
            if (bVar.info == null) {
                i = bVar.nalType == 0 ? 1 : 0;
            } else {
                i = bVar.info.flags;
            }
            if (AbstractC12628e.this.f43643i != null) {
                AbstractC12628e.this.f43643i.mo28226b(bVar.nalData, 0, bVar.nalData.length, a, i);
            }
        }

        @Override // com.tencent.liteav.videoencoder.AbstractC13034d
        public void onEncodeFormat(MediaFormat mediaFormat) {
            TXCLog.m29915i("BasicVideoGenerate", "Video onEncodeFormat format:" + mediaFormat);
            if (!AbstractC12628e.this.f43646l.m29447e() && AbstractC12628e.this.f43643i != null) {
                AbstractC12628e.this.f43643i.mo28234a(mediaFormat);
                if (!AbstractC12628e.this.f43646l.m29435l()) {
                    TXCLog.m29915i("muxer", "No Audio, Video Muxer start");
                    AbstractC12628e.this.f43643i.mo28237a();
                    AbstractC12628e.this.f43652r = true;
                } else if (AbstractC12628e.this.f43643i.mo28223d()) {
                    TXCLog.m29915i("BasicVideoGenerate", "Has Audio, Video Muxer start");
                    AbstractC12628e.this.f43643i.mo28237a();
                    AbstractC12628e.this.f43652r = true;
                }
            }
        }
    };

    /* renamed from: E */
    private AbstractC12654r f43633E = new AbstractC12654r() { // from class: com.tencent.liteav.e.e.2
        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28530a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            C12780b.m28435g();
            C12783e.m28431a().m28424e(bufferInfo.presentationTimeUs);
            if (AbstractC12628e.this.f43643i != null) {
                AbstractC12628e.this.f43643i.mo28232a(byteBuffer, bufferInfo);
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28531a(MediaFormat mediaFormat) {
            TXCLog.m29915i("BasicVideoGenerate", "Audio onEncodeFormat format:" + mediaFormat);
            if (!AbstractC12628e.this.f43646l.m29447e() && AbstractC12628e.this.f43643i != null) {
                AbstractC12628e.this.f43643i.mo28228b(mediaFormat);
                if ((C12575k.m29418a().m29413d() == 2 || AbstractC12628e.this.f43637c.m29165i()) && AbstractC12628e.this.f43643i.mo28225c()) {
                    AbstractC12628e.this.f43643i.mo28237a();
                    AbstractC12628e.this.f43652r = true;
                }
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28532a() {
            TXCLog.m29915i("BasicVideoGenerate", "===Audio onEncodeComplete===");
            AbstractC12628e.this.mo28991b();
            AbstractC12628e.this.mo28990d();
        }
    };

    /* renamed from: F */
    private AbstractC12642g f43634F = new AbstractC12642g() { // from class: com.tencent.liteav.e.e.3
        @Override // com.tencent.liteav.p374e.AbstractC12642g
        /* renamed from: a */
        public void mo28533a(int i) {
            boolean z = false;
            if (C12575k.m29418a().m29413d() == 1 && AbstractC12628e.this.f43637c.m29166h()) {
                AbstractC12625d dVar = AbstractC12628e.this.f43637c;
                if (i <= 5) {
                    z = true;
                }
                dVar.m29152b(z);
            } else if (AbstractC12628e.this.f43641g != null) {
                C12680b bVar = AbstractC12628e.this.f43641g;
                if (i <= 5) {
                    z = true;
                }
                bVar.m28902c(z);
            }
        }
    };

    /* renamed from: e */
    protected C12597aa f43639e = new C12597aa();

    /* renamed from: s */
    private LinkedBlockingQueue<C12586e> f43653s = new LinkedBlockingQueue<>();

    /* renamed from: l */
    protected C12573i f43646l = C12573i.m29459a();

    /* renamed from: j */
    protected C12567c f43644j = C12567c.m29503a();

    /* renamed from: k */
    protected C12689j f43645k = C12689j.m28824a();

    /* renamed from: a */
    protected abstract int mo28996a(int i, int i2, int i3, long j);

    /* renamed from: a */
    protected abstract void mo28995a(long j);

    /* renamed from: d */
    protected abstract void mo28990d();

    /* renamed from: e */
    protected abstract void mo28989e();

    public AbstractC12628e(Context context) {
        this.f43636b = false;
        this.f43635a = context;
        this.f43640f = new C12690k(context);
        this.f43640f.m28805a(this.f43630B);
        this.f43636b = C12462b.m29873g();
    }

    /* renamed from: a */
    public void m29126a(String str) {
        TXCLog.m29915i("BasicVideoGenerate", "setVideoPath videoPath:" + str);
        try {
            if (this.f43637c == null) {
                this.f43637c = new C12660v();
            }
            this.f43637c.m29173a(str);
            if (this.f43637c.m29166h()) {
                this.f43646l.m29457a(this.f43637c.m29168f());
            }
            this.f43646l.m29454b(this.f43637c.m29167g());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m29125a(List<Bitmap> list, int i) {
        this.f43638d = new C12651p();
        this.f43638d.m29085a(false);
        this.f43638d.m29086a(list, i);
        this.f43649o = new C12640f(this.f43635a, this.f43638d.m29096a(), this.f43638d.m29084b());
    }

    /* renamed from: a */
    public void mo28997a() {
        C12833c cVar;
        TXCLog.m29915i("BasicVideoGenerate", C6639b.f21503L);
        this.f43653s.clear();
        m29118f();
        if (this.f43646l.m29435l()) {
            this.f43641g = new C12680b();
            this.f43641g.m28929a();
            this.f43641g.m28922a(this.f43631C);
            this.f43641g.m28910b(this.f43646l.f43362l);
            if (C12575k.m29418a().m29413d() == 1) {
                this.f43641g.m28906b(this.f43637c.m29166h());
            } else {
                this.f43641g.m28906b(false);
            }
            this.f43641g.m28905c();
            MediaFormat n = this.f43646l.m29433n();
            if (n != null) {
                this.f43641g.m28924a(n);
            }
            if ((C12575k.m29418a().m29413d() == 2 || !this.f43637c.m29166h()) && (cVar = this.f43643i) != null) {
                cVar.mo28228b(n);
            }
        }
        C12588g gVar = new C12588g();
        if (C12575k.m29418a().m29413d() == 1) {
            gVar.f43455a = this.f43637c.m29170d();
            gVar.f43456b = this.f43637c.m29169e();
            gVar.f43457c = this.f43637c.m29138n();
        } else if (C12575k.m29418a().m29413d() == 2) {
            gVar.f43455a = this.f43638d.m29096a();
            gVar.f43456b = this.f43638d.m29084b();
        }
        C12588g a = this.f43646l.m29456a(gVar);
        C12573i iVar = this.f43646l;
        iVar.f43358h = a;
        C12690k kVar = this.f43640f;
        if (kVar != null) {
            kVar.m28806a(iVar.f43358h);
        }
        this.f43639e.m29266a(a);
        this.f43639e.m29261a(this.f43657w);
        this.f43639e.m29262a(this.f43629A);
        this.f43639e.m29268a();
    }

    /* renamed from: b */
    public void mo28991b() {
        C12680b bVar;
        AbstractC12625d dVar = this.f43637c;
        if (dVar != null) {
            dVar.m29174a((AbstractC12646k) null);
            this.f43637c.m29175a((AbstractC12643h) null);
            this.f43637c.mo29045m();
        }
        C12651p pVar = this.f43638d;
        if (pVar != null) {
            pVar.m29090a((AbstractC12645j) null);
            this.f43638d.m29074e();
        }
        C12597aa aaVar = this.f43639e;
        if (aaVar != null) {
            aaVar.m29261a((AbstractC12650o) null);
            this.f43639e.m29262a((AbstractC12648m) null);
            this.f43639e.m29260b();
        }
        if (this.f43646l.m29435l() && (bVar = this.f43641g) != null) {
            bVar.m28901d();
            this.f43641g.m28922a((AbstractC12644i) null);
            this.f43641g.m28913b();
            this.f43641g = null;
        }
        C13025b bVar2 = this.f43642h;
        if (bVar2 != null) {
            bVar2.m27421a((AbstractC13034d) null);
            this.f43642h.m27436a();
        }
        C12593a aVar = this.f43651q;
        if (aVar != null) {
            aVar.m29286a((AbstractC12654r) null);
            this.f43651q.m29288a((AbstractC12642g) null);
            this.f43651q.m29294a();
        }
        TXCLog.m29915i("BasicVideoGenerate", "stop muxer :" + this.f43652r);
        this.f43652r = false;
        C12833c cVar = this.f43643i;
        if (cVar != null) {
            cVar.mo28229b();
            this.f43643i = null;
        }
    }

    /* renamed from: c */
    public void mo29053c() {
        AbstractC12625d dVar = this.f43637c;
        if (dVar != null) {
            dVar.mo29019k();
        }
        this.f43637c = null;
        C12651p pVar = this.f43638d;
        if (pVar != null) {
            pVar.m29067i();
        }
        this.f43638d = null;
        C12597aa aaVar = this.f43639e;
        if (aaVar != null) {
            aaVar.m29256c();
        }
        this.f43639e = null;
        C12690k kVar = this.f43640f;
        if (kVar != null) {
            kVar.m28805a((AbstractC12647l) null);
        }
        this.f43640f = null;
        synchronized (this.f43656v) {
            this.f43642h = null;
        }
        C12593a aVar = this.f43651q;
        if (aVar != null) {
            aVar.m29282b();
        }
        this.f43651q = null;
        this.f43633E = null;
        this.f43631C = null;
        this.f43633E = null;
        this.f43657w = null;
        this.f43658x = null;
        this.f43659y = null;
        this.f43634F = null;
        this.f43660z = null;
        this.f43647m = null;
        this.f43630B = null;
        this.f43632D = null;
        this.f43629A = null;
    }

    /* renamed from: f */
    private void m29118f() {
        long j;
        if (C12575k.m29418a().m29413d() == 1) {
            j = this.f43637c.m29171c();
        } else {
            j = C12575k.m29418a().m29413d() == 2 ? this.f43638d.m29095a(C12569e.m29487a().m29485b()) * 1000 : 0L;
        }
        TXCLog.m29917d("BasicVideoGenerate", "calculateDuration durationUs:" + j);
        long b = this.f43644j.m29501b();
        long c = this.f43644j.m29499c();
        long j2 = c - b;
        if (j2 > 0) {
            TXCLog.m29917d("BasicVideoGenerate", "calculateDuration Cut durationUs:" + j2);
            if (C12575k.m29418a().m29413d() == 1) {
                this.f43637c.m29162a(b, c);
            } else if (C12575k.m29418a().m29413d() == 2) {
                this.f43638d.m29093a(b / 1000, c / 1000);
            }
        } else {
            if (C12575k.m29418a().m29413d() == 1) {
                this.f43637c.m29162a(0L, j);
            } else if (C12575k.m29418a().m29413d() == 2) {
                this.f43638d.m29093a(0L, j / 1000);
            }
            j2 = j;
        }
        C12573i iVar = this.f43646l;
        iVar.f43361k = j2;
        iVar.f43362l = j2;
        if (C12686g.m28851a().m28845c()) {
            this.f43646l.f43361k = C12686g.m28851a().m28846b(this.f43646l.f43361k);
            C12573i iVar2 = this.f43646l;
            iVar2.f43362l = iVar2.f43361k;
            TXCLog.m29917d("BasicVideoGenerate", "calculateDuration Speed durationUs:" + this.f43646l.f43361k);
        }
        if (this.f43645k.m28821b()) {
            this.f43646l.f43361k += this.f43645k.m28820c();
            TXCLog.m29917d("BasicVideoGenerate", "calculateDuration AddTailWaterMark durationUs:" + this.f43646l.f43361k);
        }
    }

    /* renamed from: a */
    public void m29124a(boolean z) {
        C12690k kVar = this.f43640f;
        if (kVar != null) {
            kVar.m28798b(z);
        }
    }
}
