package com.tencent.liteav.f;

import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.one.tomato.entity.Ad;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.e.i;
import com.tencent.liteav.videoediter.audio.TXJNIAudioResampler;
import com.tencent.liteav.videoediter.audio.c;
import com.tencent.liteav.videoediter.audio.d;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: AudioPreprocessChain.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public e f1095a;
    private d c;
    private com.tencent.liteav.videoediter.audio.e d;
    private TXJNIAudioResampler e;
    private c f;
    private i g;
    private int h;
    private int i;
    private com.tencent.liteav.d.b o;
    private float p;
    private HandlerThread s;
    private a t;
    private long x;
    private double y;
    private double z;

    /* renamed from: b  reason: collision with root package name */
    private final String f1096b = "AudioPreprocessChain";
    private long k = -1;
    private long l = -1;
    private int m = 0;
    private Object w = new Object();
    private LinkedList<Long> j = new LinkedList<>();
    private com.tencent.liteav.c.b n = com.tencent.liteav.c.b.a();
    private g q = g.a();
    private AtomicBoolean u = new AtomicBoolean(false);
    private final AtomicBoolean v = new AtomicBoolean(false);
    private boolean r = true;

    public void a() {
        TXCLog.d("AudioPreprocessChain", "initFilter");
        this.e = new TXJNIAudioResampler();
        this.d = new com.tencent.liteav.videoediter.audio.e();
        synchronized (this.w) {
            this.f = new c();
        }
        this.c = new d();
        this.p = 1.0f;
        this.e.setSpeed(this.p);
    }

    public void b() {
        TXCLog.d("AudioPreprocessChain", "destroyFilter");
        this.k = -1L;
        this.l = -1L;
        this.m = 0;
        TXJNIAudioResampler tXJNIAudioResampler = this.e;
        if (tXJNIAudioResampler != null) {
            tXJNIAudioResampler.destroy();
            this.e = null;
        }
        synchronized (this.w) {
            if (this.f != null) {
                this.f.d();
                this.f = null;
            }
        }
        if (this.d != null) {
            this.d = null;
        }
        LinkedList<Long> linkedList = this.j;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public void a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.e("AudioPreprocessChain", "setAudioFormat audioFormat is null");
            return;
        }
        this.o = new com.tencent.liteav.d.b();
        if (Build.VERSION.SDK_INT >= 16) {
            this.o.f994b = mediaFormat.getInteger("sample-rate");
            this.o.f993a = mediaFormat.getInteger("channel-count");
            TXCLog.i("AudioPreprocessChain", "setAudioFormat sampleRate:" + this.o.f994b);
            TXCLog.i("AudioPreprocessChain", "setAudioFormat channelCount:" + this.o.f993a);
        }
        if (!(this.h == 0 || this.i == 0)) {
            this.e.setChannelCount(this.o.f993a);
            this.d.a(this.h, this.o.f993a);
            this.e.setSampleRate(this.i, this.o.f994b);
        }
        c cVar = this.f;
        if (cVar != null) {
            cVar.a(mediaFormat);
        }
    }

    public void c() {
        TXCLog.i("AudioPreprocessChain", Ad.TYPE_START);
        if (TextUtils.isEmpty(this.n.f960a)) {
            this.n.h = false;
            return;
        }
        this.n.h = true;
        this.u.set(true);
        a(this.n.f960a);
        com.tencent.liteav.c.b bVar = this.n;
        long j = bVar.f961b;
        if (j != -1) {
            long j2 = bVar.c;
            if (j2 != -1) {
                a(j, j2);
            }
        }
        a(this.n.e);
        a(this.n.f);
        b(this.n.g);
        a(this.n.d);
        this.y = 0.0d;
        if (this.n.j) {
            k();
        }
    }

    private void k() {
        com.tencent.liteav.c.b bVar = this.n;
        if (bVar.l > 0) {
            if (bVar.e) {
                this.z = this.x / 1000000.0d;
                TXCLog.i("AudioPreprocessChain", "getBgmEndTimePts, is loop, mBgmEndTimeSec = " + this.z);
                return;
            }
            long j = (bVar.c * 1000) - (bVar.f961b * 1000);
            long j2 = this.x;
            if (j2 > j) {
                j2 = j;
            }
            this.z = j2 / 1000000.0d;
            TXCLog.i("AudioPreprocessChain", "getBgmEndTimePts, not loop, mVideoDurationUs = " + this.x + ", bgmDurationUs = " + j + ", so mBgmEndTimeSec = " + this.z);
        }
    }

    public void d() {
        TXCLog.i("AudioPreprocessChain", "stop");
        if (!this.r) {
            a aVar = this.t;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
                this.s.quit();
            }
            this.v.set(true);
            this.s = null;
            this.t = null;
        }
    }

    public int e() {
        if (!this.r) {
            if (this.s == null) {
                this.s = new HandlerThread("bgm_handler_thread");
                this.s.start();
                this.t = new a(this.s.getLooper());
            }
            this.v.set(false);
            this.t.sendEmptyMessage(ConstantUtils.MAX_ITEM_NUM);
            return 0;
        }
        TXCLog.w("AudioPreprocessChain", "tryStartAddBgmForNoAudioTrack, this has audio track, ignore!");
        return -1;
    }

    public void f() {
        TXCLog.i("AudioPreprocessChain", "pause");
        this.u.set(false);
    }

    public void g() {
        TXCLog.i("AudioPreprocessChain", "resume");
        this.u.set(true);
    }

    public int a(String str) {
        int i;
        try {
            i = this.f.a(str);
        } catch (IOException e) {
            e.printStackTrace();
            i = -1;
        }
        this.f.a();
        if (!TextUtils.isEmpty(str)) {
            this.n.h = true;
        } else {
            this.n.h = false;
        }
        return i;
    }

    public void a(long j, long j2) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.a(j, j2);
        }
    }

    public void a(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    public void a(long j) {
        this.n.d = j;
    }

    public void a(float f) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.b(f);
        }
    }

    public void b(float f) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.a(f);
        }
    }

    public void b(long j) {
        this.x = j;
    }

    public MediaFormat h() {
        return this.f.e();
    }

    public void a(i iVar) {
        this.g = iVar;
    }

    public void a(e eVar) {
        if (eVar == null) {
            TXCLog.e("AudioPreprocessChain", "processFrame, frame is null");
        } else if (eVar.q() || eVar.r()) {
            TXCLog.i("AudioPreprocessChain", "processFrame, frame is isUnNormallFrame");
            i iVar = this.g;
            if (iVar != null) {
                iVar.a(eVar);
            }
        } else if (eVar.p()) {
            TXCLog.e("AudioPreprocessChain", "processFrame, frame is end");
            i iVar2 = this.g;
            if (iVar2 != null) {
                iVar2.a(eVar);
            }
        } else {
            if (this.q.c() || this.i != this.o.f994b) {
                this.p = this.q.a(eVar.e());
                this.e.setSpeed(this.p);
                if (this.k == -1) {
                    this.k = eVar.e();
                }
                this.j.add(l());
            } else {
                this.j.add(Long.valueOf(eVar.e()));
            }
            e a2 = a(eVar.b(), b(eVar));
            i iVar3 = this.g;
            if (iVar3 != null) {
                iVar3.a(a2);
            }
        }
    }

    public void i() {
        i iVar;
        TXJNIAudioResampler tXJNIAudioResampler = this.e;
        if (tXJNIAudioResampler != null) {
            short[] flushBuffer = tXJNIAudioResampler.flushBuffer();
            int i = this.i;
            com.tencent.liteav.d.b bVar = this.o;
            if (!(i == bVar.f994b || bVar.f993a != 2 || flushBuffer == null)) {
                this.d.a(1, 2);
                flushBuffer = this.d.a(flushBuffer);
            }
            e eVar = null;
            if (flushBuffer != null && flushBuffer.length > 0) {
                this.j.add(Long.valueOf(l().longValue()));
                eVar = a((ByteBuffer) null, flushBuffer);
            }
            if (eVar != null && (iVar = this.g) != null) {
                iVar.a(eVar);
            }
        }
    }

    private Long l() {
        long j;
        int i = this.m;
        if (i == 0) {
            j = this.k;
        } else {
            j = this.k + ((i * 1024000000) / this.o.f994b);
        }
        this.m++;
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(int i) {
        long j = this.l;
        if (j == -1) {
            j = this.k;
        }
        com.tencent.liteav.d.b bVar = this.o;
        this.l = ((i * 1000000) / ((bVar.f994b * bVar.f993a) * 2)) + j;
        return j;
    }

    private e a(ByteBuffer byteBuffer, short[] sArr) {
        short[] sArr2;
        if (!(sArr == null || sArr.length == 0)) {
            LinkedList<Long> linkedList = this.j;
            if (linkedList == null || linkedList.size() == 0) {
                TXCLog.e("AudioPreprocessChain", "doMixer mTimeQueue:" + this.j);
            } else {
                long longValue = this.j.pollFirst().longValue();
                com.tencent.liteav.c.b bVar = this.n;
                if (bVar.h) {
                    if (longValue >= bVar.d) {
                        this.f.a(b(sArr.length * 2));
                        sArr2 = this.f.a(sArr);
                    } else {
                        this.c.a(bVar.f);
                        sArr2 = this.c.a(sArr);
                    }
                    return a(byteBuffer, sArr2, longValue);
                }
                this.c.a(bVar.f);
                return a(byteBuffer, this.c.a(sArr), longValue);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float b(int i) {
        double d;
        double log10;
        double log102;
        com.tencent.liteav.c.b bVar = this.n;
        if (!bVar.j) {
            return bVar.g;
        }
        double d2 = this.y;
        double d3 = i;
        com.tencent.liteav.d.b bVar2 = this.o;
        this.y = d2 + (d3 / ((bVar2.f994b * bVar2.f993a) * 2.0d));
        long j = bVar.k;
        float f = ((float) j) / 1000.0f;
        float f2 = ((float) bVar.l) / 1000.0f;
        if (j > 0 && this.y <= f) {
            double pow = Math.pow(10.0d, Math.log10(f + 1.0f) / 1.0d);
            log10 = Math.log10(this.y + 1.0d);
            log102 = Math.log10(pow);
        } else if (this.n.l <= 0 || this.y < this.z - f2) {
            d = 1.0d;
            if (d >= 0.0d) {
                d = 0.0d;
            } else if (d > 1.0d) {
                d = 1.0d;
            }
            return (float) (this.n.g * d);
        } else {
            double pow2 = Math.pow(10.0d, Math.log10(f2 + 1.0f) / 1.0d);
            log10 = Math.log10((this.z + 1.0d) - this.y);
            log102 = Math.log10(pow2);
        }
        d = log10 / log102;
        if (d >= 0.0d) {
        }
        return (float) (this.n.g * d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(ByteBuffer byteBuffer, short[] sArr, long j) {
        ByteBuffer a2 = com.tencent.liteav.videoediter.audio.b.a(byteBuffer, sArr);
        e eVar = new e();
        eVar.d(sArr.length * 2);
        eVar.a(a2);
        eVar.h(this.o.f993a);
        eVar.g(this.o.f994b);
        eVar.b(j);
        eVar.a(j);
        return eVar;
    }

    private short[] b(e eVar) {
        c(eVar);
        short[] a2 = com.tencent.liteav.videoediter.audio.b.a(eVar.b(), eVar.g());
        int i = this.i;
        com.tencent.liteav.d.b bVar = this.o;
        if (i == bVar.f994b || bVar.f993a != 2) {
            if (this.h != this.o.f993a) {
                a2 = this.d.a(a2);
            }
            return (this.p == 1.0f && this.i == this.o.f994b) ? a2 : this.e.resample(a2);
        }
        if (this.h == 2) {
            this.d.a(2, 1);
            if (a2 != null) {
                a2 = this.d.a(a2);
            }
        }
        if (!(this.p == 1.0f && this.i == this.o.f994b)) {
            a2 = this.e.resample(a2);
        }
        if (a2 == null) {
            return a2;
        }
        this.d.a(1, 2);
        return this.d.a(a2);
    }

    private void c(e eVar) {
        if (this.h != eVar.k()) {
            this.h = eVar.k();
            TXCLog.i("AudioPreprocessChain", "setAudioFormat initResampler setChannelCount");
            this.e.setChannelCount(this.o.f993a);
            this.d.a(this.h, this.o.f993a);
        }
        if (this.i != eVar.j()) {
            this.i = eVar.j();
            TXCLog.i("AudioPreprocessChain", "setAudioFormat initResampler setSampleRate");
            this.e.setSampleRate(this.i, this.o.f994b);
        }
    }

    public void b(boolean z) {
        this.r = z;
    }

    public void c(boolean z) {
        this.u.set(z);
    }

    public boolean j() {
        return this.v.get();
    }

    /* compiled from: AudioPreprocessChain.java */
    /* loaded from: classes3.dex */
    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 10000) {
                a();
            }
        }

        private void a() {
            e c;
            boolean b2;
            b bVar;
            e eVar;
            if (!b.this.v.get()) {
                if (!b.this.u.get()) {
                    sendEmptyMessageDelayed(ConstantUtils.MAX_ITEM_NUM, 10L);
                    return;
                }
                synchronized (b.this.w) {
                    c = b.this.f.c();
                    b2 = b.this.f.b();
                }
                if (c == null && b2) {
                    b.this.v.set(true);
                    e b3 = b();
                    if (b.this.g != null) {
                        b.this.g.a(b3);
                        return;
                    }
                }
                if (!(c == null || c.b() == null)) {
                    float b4 = b.this.b(c.g());
                    TXCLog.i("AudioPreprocessChain", "BgmHandler, bgmVolume = " + b4);
                    if (b4 != 1.0f) {
                        b.this.c.a(b4);
                        c = b.this.a(c.b(), b.this.c.a(com.tencent.liteav.videoediter.audio.b.a(c.b(), c.g())), c.e());
                    }
                    long a2 = b.this.a(c.g());
                    if (a2 == -1) {
                        a2 = 0;
                    }
                    c.a(a2);
                    TXCLog.i("AudioPreprocessChain", "BgmHandler pts:" + a2 + ", duration:" + b.this.x);
                    if (b.this.x == 0 && (eVar = (bVar = b.this).f1095a) != null) {
                        bVar.x = eVar.e();
                    }
                    if (a2 >= b.this.x) {
                        b.this.v.set(true);
                        e b5 = b();
                        if (b.this.g != null) {
                            b.this.g.a(b5);
                            return;
                        }
                    }
                    c.a(a2);
                    if (b.this.g != null) {
                        b.this.g.a(c);
                    }
                }
                sendEmptyMessageDelayed(ConstantUtils.MAX_ITEM_NUM, 10L);
            }
        }

        private e b() {
            e eVar = new e();
            eVar.d(0);
            eVar.a(0L);
            eVar.c(4);
            return eVar;
        }
    }
}
