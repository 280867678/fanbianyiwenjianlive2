package com.tencent.liteav.videoediter.audio;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.g.e;
import com.tencent.liteav.g.f;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: TXAudioMixer.java */
@TargetApi(18)
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String[] f1509a = {"audio/mp4a-latm", "audio/mpeg"};

    /* renamed from: b  reason: collision with root package name */
    private static final String f1510b = "c";
    private MediaFormat d;
    private e e;
    private MediaFormat f;
    private String g;
    private int j;
    private int k;
    private int l;
    private int m;
    private List<com.tencent.liteav.d.e> n;
    private a o;
    private f p;
    private e v;
    private TXSkpResample w;
    private com.tencent.liteav.d.e y;
    private volatile long h = -1;
    private volatile long i = -1;
    private Handler z = new Handler(Looper.getMainLooper());
    private boolean A = true;
    private AtomicBoolean q = new AtomicBoolean(false);
    private AtomicBoolean r = new AtomicBoolean(false);
    private AtomicInteger c = new AtomicInteger(-1);
    private ReentrantLock s = new ReentrantLock();
    private Condition t = this.s.newCondition();
    private Condition u = this.s.newCondition();
    private f x = new f();

    public c() {
        this.x.a(1.0f);
    }

    public void a(float f) {
        this.x.a(f);
    }

    public int a(String str) throws IOException {
        String str2 = this.g;
        if (str2 != null && !str2.equals(str)) {
            this.h = -1L;
            this.i = -1L;
        }
        if (TextUtils.isEmpty(str)) {
            d();
            this.f = null;
            return 0;
        }
        if (this.c.get() == 0 || this.c.get() == 1) {
            d();
        }
        this.g = str;
        return g();
    }

    public void a(long j, long j2) {
        this.h = j * 1000;
        this.i = j2 * 1000;
        e eVar = this.e;
        if (eVar != null) {
            eVar.c(this.h);
        }
        String str = f1510b;
        Log.d(str, "bgm startTime :" + this.h + ",bgm endTime:" + this.i);
    }

    public void b(float f) {
        this.x.b(f);
    }

    public void a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.e(f1510b, "target media format can't be null");
            return;
        }
        this.d = mediaFormat;
        this.k = this.d.getInteger("channel-count");
        this.j = this.d.getInteger("sample-rate");
        o();
    }

    private int g() throws IOException {
        boolean z;
        this.c.getAndSet(0);
        p();
        String string = this.f.getString("mime");
        String[] strArr = f1509a;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            String str = strArr[i];
            if (string != null && string.equals(str)) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            this.c.getAndSet(2);
            return -1;
        }
        h();
        q();
        o();
        return 0;
    }

    private void h() throws IOException {
        this.p = new f();
        this.p.a(this.e.m());
        this.p.a(this.e.m(), (Surface) null);
        this.p.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            a(this.g);
            a();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a() {
        if (this.c.get() == -1 || this.c.get() == 2) {
            TXCLog.e(f1510b, "you should set bgm info first");
        } else if (this.c.get() == 1) {
            TXCLog.e(f1510b, "decode have been started");
        } else {
            this.c.getAndSet(1);
            j();
        }
    }

    public short[] a(short[] sArr) {
        if (this.c.get() != 1) {
            TXCLog.e(f1510b, "you should start first");
            return sArr;
        }
        return this.x.a(sArr, a(sArr.length));
    }

    private short[] a(int i) {
        short[] a2;
        com.tencent.liteav.d.e c = c();
        if (c == null || (a2 = a(c)) == null) {
            return null;
        }
        short[] copyOf = Arrays.copyOf(a2, i);
        int length = a2.length;
        if (length < i) {
            while (length < i) {
                com.tencent.liteav.d.e c2 = c();
                if (c2 == null) {
                    return null;
                }
                short[] a3 = a(c2);
                if (a3.length + length > i) {
                    short[] a4 = a(copyOf, length, a3);
                    if (a4 != null) {
                        length += a3.length - a4.length;
                        this.y = b(a4);
                    }
                } else {
                    a(copyOf, length, a3);
                    length += a3.length;
                    this.y = null;
                }
            }
            return copyOf;
        } else if (length > i) {
            this.y = b(Arrays.copyOfRange(a2, i, a2.length));
            return copyOf;
        } else if (length != i) {
            return copyOf;
        } else {
            short[] a5 = a(c);
            this.y = null;
            return a5;
        }
    }

    private short[] a(com.tencent.liteav.d.e eVar) {
        if (eVar instanceof com.tencent.liteav.videoediter.audio.a) {
            return ((com.tencent.liteav.videoediter.audio.a) eVar).z();
        }
        return b.a(eVar.b(), eVar.g());
    }

    private short[] a(short[] sArr, int i, short[] sArr2) {
        int i2 = 0;
        while (i2 < sArr2.length && i < sArr.length) {
            sArr[i] = sArr2[i2];
            i++;
            i2++;
        }
        if ((sArr2.length - i2) + 1 > 0) {
            return Arrays.copyOfRange(sArr2, i2, sArr2.length);
        }
        return null;
    }

    public boolean b() {
        return !this.A && this.r.get();
    }

    public com.tencent.liteav.d.e c() {
        com.tencent.liteav.d.e eVar = this.y;
        com.tencent.liteav.d.e eVar2 = null;
        if (eVar != null) {
            this.y = null;
            return eVar;
        } else if (!this.A && this.r.get()) {
            return null;
        } else {
            while (true) {
                List<com.tencent.liteav.d.e> list = this.n;
                if (list == null || list.size() != 0) {
                    break;
                }
                this.s.lock();
                try {
                    try {
                        this.u.await();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } finally {
                    this.s.unlock();
                }
            }
            List<com.tencent.liteav.d.e> list2 = this.n;
            if (list2 != null && list2.size() <= 10) {
                this.s.lock();
                this.t.signal();
            }
            while (true) {
                if (eVar2 != null && eVar2.g() != 0) {
                    break;
                }
                List<com.tencent.liteav.d.e> list3 = this.n;
                if (list3 == null || list3.size() == 0) {
                    break;
                }
                eVar2 = this.n.remove(0);
            }
            return eVar2;
        }
    }

    public void d() {
        if (this.c.get() != -1) {
            this.c.getAndSet(2);
            TXCLog.i(f1510b, "============================start cancel mix task=============================");
            u();
            s();
            r();
            t();
            this.z.removeCallbacksAndMessages(null);
            TXCLog.i(f1510b, "============================cancel finish =============================");
        }
    }

    private void j() {
        k();
        this.o = new a();
        this.o.start();
    }

    private void k() {
        a aVar = this.o;
        if (aVar != null && aVar.isAlive() && !this.o.isInterrupted()) {
            this.o.interrupt();
            this.o = null;
        }
        r();
        q();
        this.q.getAndSet(false);
        this.r.getAndSet(false);
    }

    public MediaFormat e() {
        return this.f;
    }

    public void a(boolean z) {
        this.A = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXAudioMixer.java */
    /* loaded from: classes3.dex */
    public class a extends Thread {
        public a() {
            super("Mixer-BGM-Decoder-Thread");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            TXCLog.d(c.f1510b, "================= start thread===================");
            try {
                c.this.l();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (c.this.A && c.this.c.get() == 1) {
                c.this.z.post(new Runnable() { // from class: com.tencent.liteav.videoediter.audio.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.i();
                    }
                });
            }
            TXCLog.d(c.f1510b, "================= finish thread===================");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() throws Exception {
        com.tencent.liteav.d.e eVar;
        com.tencent.liteav.d.e b2;
        TXCLog.d(f1510b, "================= start decode===================");
        while (true) {
            if (this.c.get() != 1 || Thread.currentThread().isInterrupted()) {
                break;
            } else if (this.r.get()) {
                TXCLog.d(f1510b, "=================解码完毕===================");
                break;
            } else {
                try {
                    m();
                    eVar = n();
                } catch (Exception unused) {
                    eVar = null;
                }
                if (!(eVar == null || (b2 = b(eVar)) == null)) {
                    List<com.tencent.liteav.d.e> list = this.n;
                    if (list != null && list.size() == 20) {
                        this.s.lock();
                        try {
                            try {
                                this.t.await();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            this.s.unlock();
                        } finally {
                            this.s.unlock();
                        }
                    }
                    List<com.tencent.liteav.d.e> list2 = this.n;
                    if (list2 == null || list2.size() != 0) {
                        List<com.tencent.liteav.d.e> list3 = this.n;
                        if (!(list3 == null || b2 == null)) {
                            list3.add(b2);
                        }
                    } else {
                        if (b2 != null) {
                            this.n.add(b2);
                        }
                        this.s.lock();
                        this.u.signal();
                    }
                }
            }
        }
        TXCLog.d(f1510b, "=================decode finish===================");
    }

    private void m() throws InterruptedException {
        com.tencent.liteav.d.e c;
        if (!this.q.get() && (c = this.p.c()) != null) {
            com.tencent.liteav.d.e b2 = this.e.b(c);
            if (this.e.d(b2)) {
                this.q.getAndSet(true);
                String str = f1510b;
                TXCLog.d(str, "audio endOfFile:" + this.q.get());
                TXCLog.d(f1510b, "read audio end");
            }
            this.p.a(b2);
        }
    }

    private com.tencent.liteav.d.e n() {
        com.tencent.liteav.d.e d;
        if (this.c.get() != 1 || (d = this.p.d()) == null || d.o() == null) {
            return null;
        }
        if (d.e() < this.h && (d.o().flags & 4) == 0) {
            return null;
        }
        if (d.e() > this.i) {
            this.r.getAndSet(true);
            return null;
        }
        if ((d.o().flags & 4) != 0) {
            TXCLog.d(f1510b, "==================generate decode Audio END==========================");
            this.r.getAndSet(true);
        }
        return d;
    }

    private com.tencent.liteav.d.e b(com.tencent.liteav.d.e eVar) throws InterruptedException {
        short[] a2;
        e eVar2;
        if (eVar.o().flags == 2) {
            return eVar;
        }
        if ((this.k == this.m && this.j == this.l) || (a2 = b.a(eVar.b(), eVar.g())) == null || a2.length == 0 || (eVar2 = this.v) == null || this.w == null) {
            return eVar;
        }
        if (this.k != this.m) {
            a2 = eVar2.a(a2);
        }
        if (this.j == this.l || ((a2 = this.w.doResample(a2)) != null && a2.length != 0)) {
            return b(a2);
        }
        return null;
    }

    private com.tencent.liteav.d.e b(short[] sArr) {
        if (sArr == null || sArr.length == 0) {
            return null;
        }
        com.tencent.liteav.videoediter.audio.a aVar = new com.tencent.liteav.videoediter.audio.a();
        aVar.a(sArr);
        aVar.d(sArr.length * 2);
        aVar.h(this.k);
        aVar.g(this.j);
        return aVar;
    }

    @TargetApi(16)
    private void o() {
        if (this.f != null && this.d != null) {
            if (this.v == null) {
                this.v = new e();
            }
            this.v.a(this.m, this.k);
            if (this.w == null) {
                this.w = new TXSkpResample();
            }
            this.w.init(this.l, this.j);
            TXCLog.i(f1510b, "TXChannelResample and TXSkpResample have been created!!!");
        }
    }

    private void p() throws IOException {
        this.e = new e(true);
        this.e.a(this.g);
        this.f = this.e.m();
        this.m = this.f.getInteger("channel-count");
        this.l = this.f.getInteger("sample-rate");
        if (this.h == -1 && this.i == -1) {
            this.h = 0L;
            this.i = this.f.getLong("durationUs") * 1000;
        }
        this.e.c(this.h);
    }

    private void q() {
        this.n = new LinkedList();
        this.n = Collections.synchronizedList(this.n);
    }

    private void r() {
        if (this.n != null) {
            TXCLog.i(f1510b, "clean audio frame queue");
            this.n.clear();
            this.n = null;
        }
    }

    private void s() {
        if (this.e != null) {
            TXCLog.i(f1510b, "release media extractor");
            this.e.o();
            this.e = null;
        }
    }

    private void t() {
        if (this.v != null) {
            this.v = null;
            TXCLog.i(f1510b, "release chanel resample ");
        }
        if (this.w != null) {
            TXCLog.i(f1510b, "release skp resample ");
            this.w.destroy();
            this.w = null;
        }
    }

    private void u() {
        a aVar = this.o;
        if (aVar != null && aVar.isAlive() && !this.o.isInterrupted()) {
            TXCLog.i(f1510b, "interrupt the decode thread");
            this.o.interrupt();
            this.o = null;
        }
        if (this.p != null) {
            TXCLog.i(f1510b, "stop audio decode");
            this.p.b();
            this.p = null;
        }
    }
}
