package com.tencent.liteav.videoediter.audio;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p376g.C12703e;
import com.tencent.liteav.p376g.C12704f;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@TargetApi(18)
/* renamed from: com.tencent.liteav.videoediter.audio.c */
/* loaded from: classes5.dex */
public class C13000c {

    /* renamed from: a */
    public static String[] f45477a = {C6828n.f22589r, "audio/mpeg"};

    /* renamed from: b */
    private static final String f45478b = "c";

    /* renamed from: d */
    private MediaFormat f45481d;

    /* renamed from: e */
    private C12703e f45482e;

    /* renamed from: f */
    private MediaFormat f45483f;

    /* renamed from: g */
    private String f45484g;

    /* renamed from: j */
    private int f45487j;

    /* renamed from: k */
    private int f45488k;

    /* renamed from: l */
    private int f45489l;

    /* renamed from: m */
    private int f45490m;

    /* renamed from: n */
    private List<C12586e> f45491n;

    /* renamed from: o */
    private C13001a f45492o;

    /* renamed from: p */
    private C12704f f45493p;

    /* renamed from: v */
    private C13004e f45499v;

    /* renamed from: w */
    private TXSkpResample f45500w;

    /* renamed from: y */
    private C12586e f45502y;

    /* renamed from: h */
    private volatile long f45485h = -1;

    /* renamed from: i */
    private volatile long f45486i = -1;

    /* renamed from: z */
    private Handler f45503z = new Handler(Looper.getMainLooper());

    /* renamed from: A */
    private boolean f45479A = true;

    /* renamed from: q */
    private AtomicBoolean f45494q = new AtomicBoolean(false);

    /* renamed from: r */
    private AtomicBoolean f45495r = new AtomicBoolean(false);

    /* renamed from: c */
    private AtomicInteger f45480c = new AtomicInteger(-1);

    /* renamed from: s */
    private ReentrantLock f45496s = new ReentrantLock();

    /* renamed from: t */
    private Condition f45497t = this.f45496s.newCondition();

    /* renamed from: u */
    private Condition f45498u = this.f45496s.newCondition();

    /* renamed from: x */
    private C13005f f45501x = new C13005f();

    public C13000c() {
        this.f45501x.m27505a(1.0f);
    }

    /* renamed from: a */
    public void m27549a(float f) {
        this.f45501x.m27505a(f);
    }

    /* renamed from: a */
    public int m27543a(String str) throws IOException {
        String str2 = this.f45484g;
        if (str2 != null && !str2.equals(str)) {
            this.f45485h = -1L;
            this.f45486i = -1L;
        }
        if (TextUtils.isEmpty(str)) {
            m27532d();
            this.f45483f = null;
            return 0;
        }
        if (this.f45480c.get() == 0 || this.f45480c.get() == 1) {
            m27532d();
        }
        this.f45484g = str;
        return m27527g();
    }

    /* renamed from: a */
    public void m27547a(long j, long j2) {
        this.f45485h = j * 1000;
        this.f45486i = j2 * 1000;
        C12703e eVar = this.f45482e;
        if (eVar != null) {
            eVar.m28741c(this.f45485h);
        }
        String str = f45478b;
        Log.d(str, "bgm startTime :" + this.f45485h + ",bgm endTime:" + this.f45486i);
    }

    /* renamed from: b */
    public void m27538b(float f) {
        this.f45501x.m27502b(f);
    }

    /* renamed from: a */
    public void m27546a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.m29916e(f45478b, "target media format can't be null");
            return;
        }
        this.f45481d = mediaFormat;
        this.f45488k = this.f45481d.getInteger("channel-count");
        this.f45487j = this.f45481d.getInteger("sample-rate");
        m27519o();
    }

    /* renamed from: g */
    private int m27527g() throws IOException {
        boolean z;
        this.f45480c.getAndSet(0);
        m27518p();
        String string = this.f45483f.getString("mime");
        String[] strArr = f45477a;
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
            this.f45480c.getAndSet(2);
            return -1;
        }
        m27526h();
        m27517q();
        m27519o();
        return 0;
    }

    /* renamed from: h */
    private void m27526h() throws IOException {
        this.f45493p = new C12704f();
        this.f45493p.mo27470a(this.f45482e.m28729m());
        this.f45493p.mo27469a(this.f45482e.m28729m(), (Surface) null);
        this.f45493p.mo27471a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m27525i() {
        try {
            m27543a(this.f45484g);
            m27550a();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m27550a() {
        if (this.f45480c.get() == -1 || this.f45480c.get() == 2) {
            TXCLog.m29916e(f45478b, "you should set bgm info first");
        } else if (this.f45480c.get() == 1) {
            TXCLog.m29916e(f45478b, "decode have been started");
        } else {
            this.f45480c.getAndSet(1);
            m27524j();
        }
    }

    /* renamed from: a */
    public short[] m27541a(short[] sArr) {
        if (this.f45480c.get() != 1) {
            TXCLog.m29916e(f45478b, "you should start first");
            return sArr;
        }
        return this.f45501x.m27503a(sArr, m27548a(sArr.length));
    }

    /* renamed from: a */
    private short[] m27548a(int i) {
        short[] a;
        C12586e c = m27534c();
        if (c == null || (a = m27545a(c)) == null) {
            return null;
        }
        short[] copyOf = Arrays.copyOf(a, i);
        int length = a.length;
        if (length < i) {
            while (length < i) {
                C12586e c2 = m27534c();
                if (c2 == null) {
                    return null;
                }
                short[] a2 = m27545a(c2);
                if (a2.length + length > i) {
                    short[] a3 = m27540a(copyOf, length, a2);
                    if (a3 != null) {
                        length += a2.length - a3.length;
                        this.f45502y = m27535b(a3);
                    }
                } else {
                    m27540a(copyOf, length, a2);
                    length += a2.length;
                    this.f45502y = null;
                }
            }
            return copyOf;
        } else if (length > i) {
            this.f45502y = m27535b(Arrays.copyOfRange(a, i, a.length));
            return copyOf;
        } else if (length != i) {
            return copyOf;
        } else {
            short[] a4 = m27545a(c);
            this.f45502y = null;
            return a4;
        }
    }

    /* renamed from: a */
    private short[] m27545a(C12586e eVar) {
        if (eVar instanceof C12998a) {
            return ((C12998a) eVar).m27554z();
        }
        return C12999b.m27553a(eVar.m29340b(), eVar.m29327g());
    }

    /* renamed from: a */
    private short[] m27540a(short[] sArr, int i, short[] sArr2) {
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

    /* renamed from: b */
    public boolean m27539b() {
        return !this.f45479A && this.f45495r.get();
    }

    /* renamed from: c */
    public C12586e m27534c() {
        C12586e eVar = this.f45502y;
        C12586e eVar2 = null;
        if (eVar != null) {
            this.f45502y = null;
            return eVar;
        } else if (!this.f45479A && this.f45495r.get()) {
            return null;
        } else {
            while (true) {
                List<C12586e> list = this.f45491n;
                if (list == null || list.size() != 0) {
                    break;
                }
                this.f45496s.lock();
                try {
                    try {
                        this.f45498u.await();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } finally {
                    this.f45496s.unlock();
                }
            }
            List<C12586e> list2 = this.f45491n;
            if (list2 != null && list2.size() <= 10) {
                this.f45496s.lock();
                this.f45497t.signal();
            }
            while (true) {
                if (eVar2 != null && eVar2.m29327g() != 0) {
                    break;
                }
                List<C12586e> list3 = this.f45491n;
                if (list3 == null || list3.size() == 0) {
                    break;
                }
                eVar2 = this.f45491n.remove(0);
            }
            return eVar2;
        }
    }

    /* renamed from: d */
    public void m27532d() {
        if (this.f45480c.get() != -1) {
            this.f45480c.getAndSet(2);
            TXCLog.m29915i(f45478b, "============================start cancel mix task=============================");
            m27513u();
            m27515s();
            m27516r();
            m27514t();
            this.f45503z.removeCallbacksAndMessages(null);
            TXCLog.m29915i(f45478b, "============================cancel finish =============================");
        }
    }

    /* renamed from: j */
    private void m27524j() {
        m27523k();
        this.f45492o = new C13001a();
        this.f45492o.start();
    }

    /* renamed from: k */
    private void m27523k() {
        C13001a aVar = this.f45492o;
        if (aVar != null && aVar.isAlive() && !this.f45492o.isInterrupted()) {
            this.f45492o.interrupt();
            this.f45492o = null;
        }
        m27516r();
        m27517q();
        this.f45494q.getAndSet(false);
        this.f45495r.getAndSet(false);
    }

    /* renamed from: e */
    public MediaFormat m27530e() {
        return this.f45483f;
    }

    /* renamed from: a */
    public void m27542a(boolean z) {
        this.f45479A = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.videoediter.audio.c$a */
    /* loaded from: classes5.dex */
    public class C13001a extends Thread {
        public C13001a() {
            super("Mixer-BGM-Decoder-Thread");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            TXCLog.m29917d(C13000c.f45478b, "================= start thread===================");
            try {
                C13000c.this.m27522l();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (C13000c.this.f45479A && C13000c.this.f45480c.get() == 1) {
                C13000c.this.f45503z.post(new Runnable() { // from class: com.tencent.liteav.videoediter.audio.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C13000c.this.m27525i();
                    }
                });
            }
            TXCLog.m29917d(C13000c.f45478b, "================= finish thread===================");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m27522l() throws Exception {
        C12586e eVar;
        C12586e b;
        TXCLog.m29917d(f45478b, "================= start decode===================");
        while (true) {
            if (this.f45480c.get() != 1 || Thread.currentThread().isInterrupted()) {
                break;
            } else if (this.f45495r.get()) {
                TXCLog.m29917d(f45478b, "=================解码完毕===================");
                break;
            } else {
                try {
                    m27521m();
                    eVar = m27520n();
                } catch (Exception unused) {
                    eVar = null;
                }
                if (!(eVar == null || (b = m27537b(eVar)) == null)) {
                    List<C12586e> list = this.f45491n;
                    if (list != null && list.size() == 20) {
                        this.f45496s.lock();
                        try {
                            try {
                                this.f45497t.await();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            this.f45496s.unlock();
                        } finally {
                            this.f45496s.unlock();
                        }
                    }
                    List<C12586e> list2 = this.f45491n;
                    if (list2 == null || list2.size() != 0) {
                        List<C12586e> list3 = this.f45491n;
                        if (!(list3 == null || b == null)) {
                            list3.add(b);
                        }
                    } else {
                        if (b != null) {
                            this.f45491n.add(b);
                        }
                        this.f45496s.lock();
                        this.f45498u.signal();
                    }
                }
            }
        }
        TXCLog.m29917d(f45478b, "=================decode finish===================");
    }

    /* renamed from: m */
    private void m27521m() throws InterruptedException {
        C12586e c;
        if (!this.f45494q.get() && (c = this.f45493p.mo27463c()) != null) {
            C12586e b = this.f45482e.m28743b(c);
            if (this.f45482e.m28738d(b)) {
                this.f45494q.getAndSet(true);
                String str = f45478b;
                TXCLog.m29917d(str, "audio endOfFile:" + this.f45494q.get());
                TXCLog.m29917d(f45478b, "read audio end");
            }
            this.f45493p.mo27468a(b);
        }
    }

    /* renamed from: n */
    private C12586e m27520n() {
        C12586e d;
        if (this.f45480c.get() != 1 || (d = this.f45493p.mo27462d()) == null || d.m29312o() == null) {
            return null;
        }
        if (d.m29331e() < this.f45485h && (d.m29312o().flags & 4) == 0) {
            return null;
        }
        if (d.m29331e() > this.f45486i) {
            this.f45495r.getAndSet(true);
            return null;
        }
        if ((d.m29312o().flags & 4) != 0) {
            TXCLog.m29917d(f45478b, "==================generate decode Audio END==========================");
            this.f45495r.getAndSet(true);
        }
        return d;
    }

    /* renamed from: b */
    private C12586e m27537b(C12586e eVar) throws InterruptedException {
        short[] a;
        C13004e eVar2;
        if (eVar.m29312o().flags == 2) {
            return eVar;
        }
        if ((this.f45488k == this.f45490m && this.f45487j == this.f45489l) || (a = C12999b.m27553a(eVar.m29340b(), eVar.m29327g())) == null || a.length == 0 || (eVar2 = this.f45499v) == null || this.f45500w == null) {
            return eVar;
        }
        if (this.f45488k != this.f45490m) {
            a = eVar2.m27508a(a);
        }
        if (this.f45487j == this.f45489l || ((a = this.f45500w.doResample(a)) != null && a.length != 0)) {
            return m27535b(a);
        }
        return null;
    }

    /* renamed from: b */
    private C12586e m27535b(short[] sArr) {
        if (sArr == null || sArr.length == 0) {
            return null;
        }
        C12998a aVar = new C12998a();
        aVar.m27555a(sArr);
        aVar.m29333d(sArr.length * 2);
        aVar.m29324h(this.f45488k);
        aVar.m29326g(this.f45487j);
        return aVar;
    }

    @TargetApi(16)
    /* renamed from: o */
    private void m27519o() {
        if (this.f45483f != null && this.f45481d != null) {
            if (this.f45499v == null) {
                this.f45499v = new C13004e();
            }
            this.f45499v.m27509a(this.f45490m, this.f45488k);
            if (this.f45500w == null) {
                this.f45500w = new TXSkpResample();
            }
            this.f45500w.init(this.f45489l, this.f45487j);
            TXCLog.m29915i(f45478b, "TXChannelResample and TXSkpResample have been created!!!");
        }
    }

    /* renamed from: p */
    private void m27518p() throws IOException {
        this.f45482e = new C12703e(true);
        this.f45482e.m28746a(this.f45484g);
        this.f45483f = this.f45482e.m28729m();
        this.f45490m = this.f45483f.getInteger("channel-count");
        this.f45489l = this.f45483f.getInteger("sample-rate");
        if (this.f45485h == -1 && this.f45486i == -1) {
            this.f45485h = 0L;
            this.f45486i = this.f45483f.getLong("durationUs") * 1000;
        }
        this.f45482e.m28741c(this.f45485h);
    }

    /* renamed from: q */
    private void m27517q() {
        this.f45491n = new LinkedList();
        this.f45491n = Collections.synchronizedList(this.f45491n);
    }

    /* renamed from: r */
    private void m27516r() {
        if (this.f45491n != null) {
            TXCLog.m29915i(f45478b, "clean audio frame queue");
            this.f45491n.clear();
            this.f45491n = null;
        }
    }

    /* renamed from: s */
    private void m27515s() {
        if (this.f45482e != null) {
            TXCLog.m29915i(f45478b, "release media extractor");
            this.f45482e.m28727o();
            this.f45482e = null;
        }
    }

    /* renamed from: t */
    private void m27514t() {
        if (this.f45499v != null) {
            this.f45499v = null;
            TXCLog.m29915i(f45478b, "release chanel resample ");
        }
        if (this.f45500w != null) {
            TXCLog.m29915i(f45478b, "release skp resample ");
            this.f45500w.destroy();
            this.f45500w = null;
        }
    }

    /* renamed from: u */
    private void m27513u() {
        C13001a aVar = this.f45492o;
        if (aVar != null && aVar.isAlive() && !this.f45492o.isInterrupted()) {
            TXCLog.m29915i(f45478b, "interrupt the decode thread");
            this.f45492o.interrupt();
            this.f45492o = null;
        }
        if (this.f45493p != null) {
            TXCLog.m29915i(f45478b, "stop audio decode");
            this.f45493p.mo27465b();
            this.f45493p = null;
        }
    }
}
