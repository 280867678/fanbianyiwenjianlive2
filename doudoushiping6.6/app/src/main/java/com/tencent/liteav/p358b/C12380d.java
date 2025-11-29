package com.tencent.liteav.p358b;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.p358b.C12368a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p374e.AbstractC12642g;
import com.tencent.liteav.p374e.AbstractC12654r;
import com.tencent.liteav.p374e.C12593a;
import com.tencent.liteav.p374e.C12653q;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13025b;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.ugc.TXRecordCommon;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.tencent.liteav.b.d */
/* loaded from: classes5.dex */
public class C12380d {

    /* renamed from: b */
    protected C13025b f42210b;

    /* renamed from: c */
    protected C12833c f42211c;

    /* renamed from: e */
    private Context f42213e;

    /* renamed from: f */
    private C12593a f42214f;

    /* renamed from: k */
    private String f42219k;

    /* renamed from: m */
    private long f42221m;

    /* renamed from: o */
    private int f42223o;

    /* renamed from: p */
    private int f42224p;

    /* renamed from: r */
    private boolean f42226r;

    /* renamed from: s */
    private boolean f42227s;

    /* renamed from: t */
    private C12368a.AbstractC12370b f42228t;

    /* renamed from: d */
    private final String f42212d = "TXCombineEncAndMuxer";

    /* renamed from: a */
    protected boolean f42209a = false;

    /* renamed from: g */
    private int f42215g = 1;

    /* renamed from: h */
    private int f42216h = 98304;

    /* renamed from: i */
    private int f42217i = 10000;

    /* renamed from: j */
    private int f42218j = TXRecordCommon.AUDIO_SAMPLERATE_48000;

    /* renamed from: l */
    private boolean f42220l = false;

    /* renamed from: n */
    private int f42222n = 13000;

    /* renamed from: u */
    private AbstractC12642g f42229u = new AbstractC12642g() { // from class: com.tencent.liteav.b.d.1
        @Override // com.tencent.liteav.p374e.AbstractC12642g
        /* renamed from: a */
        public void mo28533a(int i) {
        }
    };

    /* renamed from: v */
    private AbstractC13034d f42230v = new AbstractC13034d() { // from class: com.tencent.liteav.b.d.2
        @Override // com.tencent.liteav.videoencoder.AbstractC13034d
        public void onEncodeNAL(C12455b bVar, int i) {
            if (i != 0) {
                TXCLog.m29915i("TXCombineEncAndMuxer", "mVideoEncodeListener, errCode = " + i);
            } else if (bVar == null || bVar.nalData == null) {
                TXCLog.m29915i("TXCombineEncAndMuxer", "===Video onEncodeComplete===");
                C12380d.this.f42226r = true;
                if (C12380d.this.f42227s) {
                    TXCLog.m29915i("TXCombineEncAndMuxer", "===Video onEncodeComplete=== mAudioEncEnd is true");
                    C12380d.this.m30279a();
                    C12380d.this.m30267b();
                }
            } else {
                C12586e eVar = null;
                try {
                    TXCLog.m29915i("TXCombineEncAndMuxer", "onEncodeNAL, before take mVideoQueue size = " + C12380d.this.f42225q.size());
                    eVar = (C12586e) C12380d.this.f42225q.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (this) {
                    if (!(C12380d.this.f42211c == null || bVar == null || bVar.nalData == null)) {
                        if (C12380d.this.f42220l) {
                            m30254a(bVar, eVar);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a = C12462b.m29884a(bVar.nalData, C12380d.this.f42223o, C12380d.this.f42224p);
                            if (a != null) {
                                C12380d.this.f42211c.mo28234a(a);
                                C12380d.this.f42211c.mo28237a();
                                C12380d.this.f42220l = true;
                            }
                            m30254a(bVar, eVar);
                        }
                    }
                }
                C12380d.this.m30258d(eVar);
            }
        }

        /* renamed from: a */
        private void m30254a(C12455b bVar, C12586e eVar) {
            int i;
            long e = eVar.m29331e();
            TXCLog.m29915i("TXCombineEncAndMuxer", "Muxer writeVideoData :" + e);
            if (bVar.info == null) {
                i = bVar.nalType == 0 ? 1 : 0;
            } else {
                i = bVar.info.flags;
            }
            if (C12380d.this.f42211c != null) {
                C12380d.this.f42211c.mo28226b(bVar.nalData, 0, bVar.nalData.length, e, i);
            }
        }

        @Override // com.tencent.liteav.videoencoder.AbstractC13034d
        public void onEncodeFormat(MediaFormat mediaFormat) {
            TXCLog.m29915i("TXCombineEncAndMuxer", "Video onEncodeFormat format:" + mediaFormat);
            if (C12380d.this.f42211c != null) {
                C12380d.this.f42211c.mo28234a(mediaFormat);
                if (C12380d.this.f42211c.mo28223d()) {
                    TXCLog.m29915i("TXCombineEncAndMuxer", "Has Audio, Video Muxer start");
                    C12380d.this.f42211c.mo28237a();
                    C12380d.this.f42220l = true;
                }
            }
        }
    };

    /* renamed from: w */
    private AbstractC12654r f42231w = new AbstractC12654r() { // from class: com.tencent.liteav.b.d.3
        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28530a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            TXCLog.m29915i("TXCombineEncAndMuxer", "Audio onEncodeAAC");
            if (C12380d.this.f42211c != null) {
                TXCLog.m29915i("TXCombineEncAndMuxer", "Muxer writeAudioData :" + bufferInfo.presentationTimeUs);
                C12380d.this.f42211c.mo28232a(byteBuffer, bufferInfo);
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28531a(MediaFormat mediaFormat) {
            TXCLog.m29915i("TXCombineEncAndMuxer", "Audio onEncodeFormat format:" + mediaFormat);
            if (C12380d.this.f42211c != null) {
                C12380d.this.f42211c.mo28228b(mediaFormat);
                if (C12380d.this.f42211c.mo28225c()) {
                    C12380d.this.f42211c.mo28237a();
                    C12380d.this.f42220l = true;
                }
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12654r
        /* renamed from: a */
        public void mo28532a() {
            TXCLog.m29915i("TXCombineEncAndMuxer", "===Audio onEncodeComplete===");
            C12380d.this.f42227s = true;
            if (C12380d.this.f42226r) {
                TXCLog.m29915i("TXCombineEncAndMuxer", "===Audio onEncodeComplete=== mVideoEncEnd is true");
                C12380d.this.m30279a();
                C12380d.this.m30267b();
            }
        }
    };

    /* renamed from: q */
    private LinkedBlockingQueue<C12586e> f42225q = new LinkedBlockingQueue<>();

    public C12380d(Context context) {
        this.f42213e = context;
    }

    /* renamed from: a */
    public void m30273a(C12368a.AbstractC12370b bVar) {
        this.f42228t = bVar;
    }

    /* renamed from: a */
    public void m30277a(int i, int i2) {
        this.f42223o = i;
        this.f42224p = i2;
        int i3 = 0;
        this.f42226r = false;
        this.f42227s = false;
        int i4 = 1;
        this.f42209a = this.f42223o < 1280 && this.f42224p < 1280;
        if (this.f42209a) {
            i4 = 2;
        }
        this.f42210b = new C13025b(i4);
        Context context = this.f42213e;
        if (!this.f42209a) {
            i3 = 2;
        }
        this.f42211c = new C12833c(context, i3);
        if (!TextUtils.isEmpty(this.f42219k)) {
            this.f42211c.mo28233a(this.f42219k);
        }
    }

    /* renamed from: a */
    public void m30268a(String str) {
        this.f42219k = str;
        C12833c cVar = this.f42211c;
        if (cVar != null) {
            cVar.mo28233a(this.f42219k);
        }
    }

    /* renamed from: a */
    public void m30275a(long j) {
        this.f42221m = j;
    }

    /* renamed from: a */
    public void m30278a(int i) {
        this.f42217i = i;
    }

    /* renamed from: b */
    public void m30266b(int i) {
        this.f42218j = i;
    }

    /* renamed from: a */
    public void m30274a(EGLContext eGLContext) {
        TXCLog.m29917d("TXCombineEncAndMuxer", "OnContextListener onContext");
        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
        tXSVideoEncoderParam.width = this.f42223o;
        tXSVideoEncoderParam.height = this.f42224p;
        tXSVideoEncoderParam.fps = 20;
        tXSVideoEncoderParam.glContext = eGLContext;
        tXSVideoEncoderParam.enableEGL14 = true;
        tXSVideoEncoderParam.enableBlackList = false;
        tXSVideoEncoderParam.appendSpsPps = false;
        tXSVideoEncoderParam.annexb = true;
        tXSVideoEncoderParam.fullIFrame = false;
        tXSVideoEncoderParam.gop = 3;
        if (this.f42209a) {
            tXSVideoEncoderParam.encoderMode = 1;
            tXSVideoEncoderParam.encoderProfile = 3;
            tXSVideoEncoderParam.record = true;
        } else {
            tXSVideoEncoderParam.encoderMode = 3;
            tXSVideoEncoderParam.encoderProfile = 1;
        }
        this.f42210b.m27435a(this.f42222n);
        this.f42210b.m27421a(this.f42230v);
        this.f42210b.m27429a(tXSVideoEncoderParam);
        this.f42214f = new C12593a();
        this.f42214f.m29288a(this.f42229u);
        this.f42214f.m29286a(this.f42231w);
        C12653q qVar = new C12653q();
        qVar.channelCount = this.f42215g;
        qVar.sampleRate = this.f42218j;
        qVar.maxInputSize = this.f42217i;
        qVar.audioBitrate = this.f42216h;
        TXCLog.m29915i("TXCombineEncAndMuxer", "AudioEncoder.start");
        this.f42214f.m29287a(qVar);
    }

    /* renamed from: a */
    public void m30276a(int i, int i2, int i3, C12586e eVar) {
        if (this.f42210b != null) {
            this.f42225q.add(eVar);
            this.f42210b.m27416b(i, i2, i3, eVar.m29331e() / 1000);
        }
    }

    /* renamed from: a */
    public void m30269a(C12586e eVar) {
        C12593a aVar = this.f42214f;
        if (aVar != null) {
            aVar.m29292a(eVar);
        }
    }

    /* renamed from: b */
    public void m30263b(C12586e eVar) {
        this.f42225q.add(eVar);
        this.f42210b.m27417b();
    }

    /* renamed from: c */
    public void m30260c(C12586e eVar) {
        C12593a aVar = this.f42214f;
        if (aVar != null) {
            aVar.m29292a(eVar);
        }
    }

    /* renamed from: a */
    public void m30279a() {
        TXCLog.m29915i("TXCombineEncAndMuxer", "stopEncAndMuxer()");
        C13025b bVar = this.f42210b;
        if (bVar != null) {
            bVar.m27436a();
            this.f42210b = null;
        }
        C12593a aVar = this.f42214f;
        if (aVar != null) {
            aVar.m29294a();
            this.f42214f = null;
        }
        C12833c cVar = this.f42211c;
        if (cVar != null) {
            cVar.mo28229b();
            this.f42211c = null;
            this.f42220l = false;
        }
        this.f42219k = null;
        this.f42225q.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m30258d(C12586e eVar) {
        if (this.f42228t != null) {
            this.f42228t.mo30234a((((float) eVar.m29331e()) * 1.0f) / ((float) this.f42221m));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30267b() {
        C12368a.AbstractC12370b bVar = this.f42228t;
        if (bVar != null) {
            bVar.mo30233a(0, "");
        }
    }
}
