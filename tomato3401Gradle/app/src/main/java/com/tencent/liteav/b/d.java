package com.tencent.liteav.b;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.text.TextUtils;
import com.tencent.liteav.b.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.e.a;
import com.tencent.liteav.e.g;
import com.tencent.liteav.e.q;
import com.tencent.liteav.e.r;
import com.tencent.liteav.muxer.c;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.liteav.videoencoder.b;
import com.tencent.ugc.TXRecordCommon;
import com.tomatolive.library.utils.ConstantUtils;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: TXCombineEncAndMuxer.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    protected b f753b;
    protected c c;
    private Context e;
    private a f;
    private String k;
    private long m;
    private int o;
    private int p;
    private boolean r;
    private boolean s;
    private a.b t;
    private final String d = "TXCombineEncAndMuxer";

    /* renamed from: a  reason: collision with root package name */
    protected boolean f752a = false;
    private int g = 1;
    private int h = 98304;
    private int i = ConstantUtils.MAX_ITEM_NUM;
    private int j = TXRecordCommon.AUDIO_SAMPLERATE_48000;
    private boolean l = false;
    private int n = 13000;
    private g u = new g() { // from class: com.tencent.liteav.b.d.1
        @Override // com.tencent.liteav.e.g
        public void a(int i) {
        }
    };
    private com.tencent.liteav.videoencoder.d v = new com.tencent.liteav.videoencoder.d() { // from class: com.tencent.liteav.b.d.2
        @Override // com.tencent.liteav.videoencoder.d
        public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
            if (i != 0) {
                TXCLog.i("TXCombineEncAndMuxer", "mVideoEncodeListener, errCode = " + i);
            } else if (bVar == null || bVar.nalData == null) {
                TXCLog.i("TXCombineEncAndMuxer", "===Video onEncodeComplete===");
                d.this.r = true;
                if (d.this.s) {
                    TXCLog.i("TXCombineEncAndMuxer", "===Video onEncodeComplete=== mAudioEncEnd is true");
                    d.this.a();
                    d.this.b();
                }
            } else {
                e eVar = null;
                try {
                    TXCLog.i("TXCombineEncAndMuxer", "onEncodeNAL, before take mVideoQueue size = " + d.this.q.size());
                    eVar = (e) d.this.q.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                synchronized (this) {
                    if (!(d.this.c == null || bVar == null || bVar.nalData == null)) {
                        if (d.this.l) {
                            a(bVar, eVar);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a2 = com.tencent.liteav.basic.util.b.a(bVar.nalData, d.this.o, d.this.p);
                            if (a2 != null) {
                                d.this.c.a(a2);
                                d.this.c.a();
                                d.this.l = true;
                            }
                            a(bVar, eVar);
                        }
                    }
                }
                d.this.d(eVar);
            }
        }

        private void a(com.tencent.liteav.basic.g.b bVar, e eVar) {
            int i;
            long e = eVar.e();
            TXCLog.i("TXCombineEncAndMuxer", "Muxer writeVideoData :" + e);
            MediaCodec.BufferInfo bufferInfo = bVar.info;
            if (bufferInfo == null) {
                i = bVar.nalType == 0 ? 1 : 0;
            } else {
                i = bufferInfo.flags;
            }
            c cVar = d.this.c;
            if (cVar != null) {
                byte[] bArr = bVar.nalData;
                cVar.b(bArr, 0, bArr.length, e, i);
            }
        }

        @Override // com.tencent.liteav.videoencoder.d
        public void onEncodeFormat(MediaFormat mediaFormat) {
            TXCLog.i("TXCombineEncAndMuxer", "Video onEncodeFormat format:" + mediaFormat);
            c cVar = d.this.c;
            if (cVar != null) {
                cVar.a(mediaFormat);
                if (d.this.c.d()) {
                    TXCLog.i("TXCombineEncAndMuxer", "Has Audio, Video Muxer start");
                    d.this.c.a();
                    d.this.l = true;
                }
            }
        }
    };
    private r w = new r() { // from class: com.tencent.liteav.b.d.3
        @Override // com.tencent.liteav.e.r
        public void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            TXCLog.i("TXCombineEncAndMuxer", "Audio onEncodeAAC");
            if (d.this.c != null) {
                TXCLog.i("TXCombineEncAndMuxer", "Muxer writeAudioData :" + bufferInfo.presentationTimeUs);
                d.this.c.a(byteBuffer, bufferInfo);
            }
        }

        @Override // com.tencent.liteav.e.r
        public void a(MediaFormat mediaFormat) {
            TXCLog.i("TXCombineEncAndMuxer", "Audio onEncodeFormat format:" + mediaFormat);
            c cVar = d.this.c;
            if (cVar != null) {
                cVar.b(mediaFormat);
                if (d.this.c.c()) {
                    d.this.c.a();
                    d.this.l = true;
                }
            }
        }

        @Override // com.tencent.liteav.e.r
        public void a() {
            TXCLog.i("TXCombineEncAndMuxer", "===Audio onEncodeComplete===");
            d.this.s = true;
            if (d.this.r) {
                TXCLog.i("TXCombineEncAndMuxer", "===Audio onEncodeComplete=== mVideoEncEnd is true");
                d.this.a();
                d.this.b();
            }
        }
    };
    private LinkedBlockingQueue<e> q = new LinkedBlockingQueue<>();

    public d(Context context) {
        this.e = context;
    }

    public void a(a.b bVar) {
        this.t = bVar;
    }

    public void a(int i, int i2) {
        this.o = i;
        this.p = i2;
        int i3 = 0;
        this.r = false;
        this.s = false;
        int i4 = 1;
        this.f752a = this.o < 1280 && this.p < 1280;
        if (this.f752a) {
            i4 = 2;
        }
        this.f753b = new b(i4);
        Context context = this.e;
        if (!this.f752a) {
            i3 = 2;
        }
        this.c = new c(context, i3);
        if (!TextUtils.isEmpty(this.k)) {
            this.c.a(this.k);
        }
    }

    public void a(String str) {
        this.k = str;
        c cVar = this.c;
        if (cVar != null) {
            cVar.a(this.k);
        }
    }

    public void a(long j) {
        this.m = j;
    }

    public void a(int i) {
        this.i = i;
    }

    public void b(int i) {
        this.j = i;
    }

    public void a(EGLContext eGLContext) {
        TXCLog.d("TXCombineEncAndMuxer", "OnContextListener onContext");
        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
        tXSVideoEncoderParam.width = this.o;
        tXSVideoEncoderParam.height = this.p;
        tXSVideoEncoderParam.fps = 20;
        tXSVideoEncoderParam.glContext = eGLContext;
        tXSVideoEncoderParam.enableEGL14 = true;
        tXSVideoEncoderParam.enableBlackList = false;
        tXSVideoEncoderParam.appendSpsPps = false;
        tXSVideoEncoderParam.annexb = true;
        tXSVideoEncoderParam.fullIFrame = false;
        tXSVideoEncoderParam.gop = 3;
        if (this.f752a) {
            tXSVideoEncoderParam.encoderMode = 1;
            tXSVideoEncoderParam.encoderProfile = 3;
            tXSVideoEncoderParam.record = true;
        } else {
            tXSVideoEncoderParam.encoderMode = 3;
            tXSVideoEncoderParam.encoderProfile = 1;
        }
        this.f753b.a(this.n);
        this.f753b.a(this.v);
        this.f753b.a(tXSVideoEncoderParam);
        this.f = new com.tencent.liteav.e.a();
        this.f.a(this.u);
        this.f.a(this.w);
        q qVar = new q();
        qVar.channelCount = this.g;
        qVar.sampleRate = this.j;
        qVar.maxInputSize = this.i;
        qVar.audioBitrate = this.h;
        TXCLog.i("TXCombineEncAndMuxer", "AudioEncoder.start");
        this.f.a(qVar);
    }

    public void a(int i, int i2, int i3, e eVar) {
        if (this.f753b != null) {
            this.q.add(eVar);
            this.f753b.b(i, i2, i3, eVar.e() / 1000);
        }
    }

    public void a(e eVar) {
        com.tencent.liteav.e.a aVar = this.f;
        if (aVar != null) {
            aVar.a(eVar);
        }
    }

    public void b(e eVar) {
        this.q.add(eVar);
        this.f753b.b();
    }

    public void c(e eVar) {
        com.tencent.liteav.e.a aVar = this.f;
        if (aVar != null) {
            aVar.a(eVar);
        }
    }

    public void a() {
        TXCLog.i("TXCombineEncAndMuxer", "stopEncAndMuxer()");
        b bVar = this.f753b;
        if (bVar != null) {
            bVar.a();
            this.f753b = null;
        }
        com.tencent.liteav.e.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
            this.f = null;
        }
        c cVar = this.c;
        if (cVar != null) {
            cVar.b();
            this.c = null;
            this.l = false;
        }
        this.k = null;
        this.q.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(e eVar) {
        if (this.t != null) {
            this.t.a((((float) eVar.e()) * 1.0f) / ((float) this.m));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a.b bVar = this.t;
        if (bVar != null) {
            bVar.a(0, "");
        }
    }
}
