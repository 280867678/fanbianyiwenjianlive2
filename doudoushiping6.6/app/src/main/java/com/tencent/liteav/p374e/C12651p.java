package com.tencent.liteav.p374e;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p379j.C12779a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.tencent.liteav.e.p */
/* loaded from: classes5.dex */
public class C12651p {

    /* renamed from: A */
    private int f43686A;

    /* renamed from: f */
    private AbstractC12645j f43693f;

    /* renamed from: h */
    private long f43695h;

    /* renamed from: l */
    private long f43699l;

    /* renamed from: m */
    private long f43700m;

    /* renamed from: n */
    private boolean f43701n;

    /* renamed from: o */
    private long f43702o;

    /* renamed from: p */
    private long f43703p;

    /* renamed from: u */
    private C12586e f43708u;

    /* renamed from: x */
    private long f43711x;

    /* renamed from: z */
    private int f43713z;

    /* renamed from: a */
    private final String f43688a = "PicDec";

    /* renamed from: b */
    private int f43689b = 1;

    /* renamed from: g */
    private int f43694g = 20;

    /* renamed from: j */
    private long f43697j = 1000;

    /* renamed from: k */
    private long f43698k = 500;

    /* renamed from: q */
    private long f43704q = -1;

    /* renamed from: r */
    private long f43705r = -1;

    /* renamed from: s */
    private long f43706s = -1;

    /* renamed from: t */
    private long f43707t = -1;

    /* renamed from: y */
    private int f43712y = 0;

    /* renamed from: B */
    private int f43687B = -1;

    /* renamed from: d */
    private HandlerThread f43691d = new HandlerThread("picDec_handler_thread");

    /* renamed from: c */
    private Handler f43690c = new HandlerC12652a(this.f43691d.getLooper());

    /* renamed from: e */
    private List<Bitmap> f43692e = new ArrayList();

    /* renamed from: i */
    private List<Long> f43696i = new ArrayList();

    /* renamed from: v */
    private AtomicBoolean f43709v = new AtomicBoolean(false);

    /* renamed from: w */
    private AtomicBoolean f43710w = new AtomicBoolean(false);

    public C12651p() {
        this.f43691d.start();
    }

    /* renamed from: a */
    public void m29085a(boolean z) {
        this.f43701n = z;
    }

    /* renamed from: a */
    public void m29086a(List<Bitmap> list, int i) {
        if (list == null || list.size() == 0) {
            TXCLog.m29916e("PicDec", "setBitmapList, bitmapList is empty");
            return;
        }
        if (i <= 0) {
            this.f43694g = 20;
        } else {
            this.f43694g = i;
        }
        m29087a(list);
        this.f43695h = 1000 / this.f43694g;
    }

    /* renamed from: a */
    public long m29095a(int i) {
        synchronized (this) {
            if (this.f43687B != i) {
                this.f43696i.clear();
            }
        }
        this.f43687B = i;
        this.f43697j = C12779a.m28448a(i);
        this.f43698k = C12779a.m28445b(i);
        if (i == 5 || i == 4) {
            this.f43699l = this.f43692e.size() * (this.f43697j + this.f43698k);
        } else {
            long j = this.f43697j;
            long j2 = this.f43698k;
            this.f43699l = (this.f43692e.size() * (j + j2)) - j2;
        }
        this.f43700m = this.f43695h * (((int) ((this.f43699l / 1000) * this.f43694g)) - 1);
        return this.f43700m;
    }

    /* renamed from: a */
    public void m29090a(AbstractC12645j jVar) {
        this.f43693f = jVar;
    }

    /* renamed from: j */
    private void m29066j() {
        this.f43704q = -1L;
        this.f43705r = -1L;
        this.f43706s = -1L;
        this.f43707t = -1L;
        this.f43709v.compareAndSet(true, false);
    }

    /* renamed from: a */
    public void m29093a(long j, long j2) {
        this.f43702o = j;
        this.f43703p = j2;
    }

    /* renamed from: a */
    public int m29096a() {
        if (this.f43692e.size() == 0) {
            return 0;
        }
        this.f43713z = 720;
        return this.f43713z;
    }

    /* renamed from: b */
    public int m29084b() {
        if (this.f43692e.size() == 0) {
            return 0;
        }
        this.f43686A = C10678bc.f36266a;
        return this.f43686A;
    }

    /* renamed from: c */
    public boolean m29079c() {
        return this.f43710w.get();
    }

    /* renamed from: d */
    public synchronized void m29076d() {
        if (this.f43689b == 2) {
            TXCLog.m29916e("PicDec", "start(), mState is play, ignore");
            return;
        }
        this.f43689b = 2;
        this.f43710w.compareAndSet(true, false);
        m29066j();
        this.f43690c.sendEmptyMessage(1);
    }

    /* renamed from: e */
    public synchronized void m29074e() {
        if (this.f43689b == 1) {
            TXCLog.m29916e("PicDec", "stop(), mState is init, ignore");
            return;
        }
        this.f43689b = 1;
        this.f43690c.sendEmptyMessage(4);
    }

    /* renamed from: f */
    public void m29072f() {
        int i = this.f43689b;
        if (i == 1 || i == 3) {
            TXCLog.m29916e("PicDec", "pause(), mState = " + this.f43689b + ", ignore");
            return;
        }
        this.f43689b = 3;
        this.f43690c.sendEmptyMessage(3);
    }

    /* renamed from: g */
    public void m29070g() {
        int i = this.f43689b;
        if (i == 1 || i == 2) {
            TXCLog.m29916e("PicDec", "resume(), mState = " + this.f43689b + ", ignore");
            return;
        }
        this.f43689b = 2;
        this.f43690c.sendEmptyMessage(2);
    }

    /* renamed from: a */
    public void m29094a(long j) {
        this.f43689b = 4;
        this.f43711x = j;
        this.f43690c.sendEmptyMessage(5);
    }

    /* renamed from: h */
    public synchronized void m29068h() {
        if (this.f43689b == 1) {
            TXCLog.m29916e("PicDec", "getNextBitmapFrame, current state is init, ignore");
        } else {
            this.f43690c.sendEmptyMessage(2);
        }
    }

    /* renamed from: com.tencent.liteav.e.p$a */
    /* loaded from: classes5.dex */
    class HandlerC12652a extends Handler {
        public HandlerC12652a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C12651p.this.m29061o();
                C12651p pVar = C12651p.this;
                pVar.m29078c(pVar.f43702o);
                C12651p.this.f43690c.sendEmptyMessage(2);
            } else if (i == 2) {
                C12651p.this.m29063m();
            } else if (i == 3) {
                C12651p.this.m29065k();
            } else if (i == 4) {
                TXCLog.m29915i("PicDec", "stopDecode");
                C12651p.this.m29064l();
            } else if (i == 5) {
                C12651p pVar2 = C12651p.this;
                pVar2.m29083b(pVar2.f43711x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m29065k() {
        this.f43690c.removeMessages(2);
        m29066j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m29064l() {
        this.f43690c.removeMessages(2);
        m29066j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m29063m() {
        if (this.f43701n && this.f43706s >= 0) {
            if (this.f43709v.get()) {
                m29082b(this.f43708u);
            } else if (!m29062n()) {
                this.f43690c.sendEmptyMessageDelayed(2, 5L);
                return;
            } else {
                m29082b(this.f43708u);
            }
        }
        this.f43708u = new C12586e();
        synchronized (this) {
            if (this.f43696i.size() > 0) {
                long longValue = this.f43696i.get(this.f43712y).longValue();
                if (longValue > this.f43703p * 1000) {
                    longValue = -1;
                }
                if (longValue == -1) {
                    this.f43708u.m29336c(4);
                    this.f43708u.m29345a(0L);
                    this.f43708u.m29320j(m29096a());
                    this.f43708u.m29318k(m29084b());
                    this.f43708u.m29314m(0);
                    m29082b(this.f43708u);
                    this.f43690c.sendEmptyMessage(4);
                    this.f43710w.set(true);
                    return;
                }
                synchronized (this) {
                    this.f43712y++;
                }
                this.f43706s = longValue / 1000;
                this.f43708u.m29345a(longValue);
                this.f43708u.m29338b(longValue);
                this.f43708u.m29328f(this.f43694g);
                this.f43708u.m29314m(0);
                m29091a(this.f43708u);
                if (!this.f43701n) {
                    m29082b(this.f43708u);
                } else if (this.f43704q < 0) {
                    this.f43704q = this.f43706s;
                    this.f43709v.set(true);
                    this.f43706s = longValue;
                    this.f43705r = System.currentTimeMillis();
                    this.f43690c.sendEmptyMessage(2);
                } else {
                    this.f43709v.compareAndSet(true, false);
                    this.f43690c.sendEmptyMessageDelayed(2, 5L);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29083b(long j) {
        m29078c(j);
        this.f43708u = new C12586e();
        synchronized (this) {
            if (this.f43696i.size() > 0) {
                this.f43708u.m29345a(this.f43696i.get(this.f43712y).longValue());
                this.f43708u.m29314m(0);
                m29091a(this.f43708u);
                m29082b(this.f43708u);
            }
        }
    }

    /* renamed from: a */
    private void m29091a(C12586e eVar) {
        Bitmap bitmap;
        long e = eVar.m29331e() / 1000;
        int i = (int) (e / (this.f43697j + this.f43698k));
        TXCLog.m29915i("PicDec", "setBitmapsAndDisplayRatio, frameTimeMs = " + e + ", picIndex = " + i + ", loopTime = " + (this.f43697j + this.f43698k));
        if (i >= this.f43692e.size()) {
            List<Bitmap> list = this.f43692e;
            bitmap = list.get(list.size() - 1);
        } else {
            bitmap = this.f43692e.get(i);
        }
        Bitmap bitmap2 = null;
        if (i < this.f43692e.size() - 1) {
            bitmap2 = this.f43692e.get(i + 1);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(bitmap);
        if (bitmap2 != null) {
            arrayList.add(bitmap2);
        }
        eVar.m29342a(arrayList);
        eVar.m29320j(m29096a());
        eVar.m29318k(m29084b());
    }

    /* renamed from: n */
    private boolean m29062n() {
        this.f43707t = System.currentTimeMillis();
        this.f43706s = this.f43708u.m29331e() / 1000;
        return Math.abs(this.f43706s - this.f43704q) < this.f43707t - this.f43705r;
    }

    /* renamed from: b */
    private void m29082b(C12586e eVar) {
        AbstractC12645j jVar = this.f43693f;
        if (jVar != null) {
            jVar.mo28939a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized void m29078c(long j) {
        if (this.f43696i.size() > 0) {
            for (int i = 0; i < this.f43696i.size(); i++) {
                if (this.f43696i.get(i).longValue() / 1000 >= j) {
                    this.f43712y = i;
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m29087a(List<Bitmap> list) {
        for (int i = 0; i < list.size(); i++) {
            this.f43692e.add(m29092a(list.get(i), 720, C10678bc.f36266a));
        }
    }

    /* renamed from: a */
    public static Bitmap m29092a(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = width;
        float f2 = height;
        float f3 = i;
        float f4 = i2;
        float f5 = f / f2 >= f3 / f4 ? f3 / f : f4 / f2;
        Matrix matrix = new Matrix();
        matrix.postScale(f5, f5);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public synchronized void m29061o() {
        if (this.f43696i.size() <= 0) {
            int i = (int) ((this.f43699l / 1000) * this.f43694g);
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 == i - 1) {
                    this.f43696i.add(Long.valueOf(i2 * this.f43695h * 1000));
                    this.f43696i.add(-1L);
                } else {
                    this.f43696i.add(Long.valueOf(i2 * this.f43695h * 1000));
                }
            }
        }
    }

    /* renamed from: i */
    public void m29067i() {
        for (int i = 0; i < this.f43692e.size(); i++) {
            this.f43692e.get(i).recycle();
        }
        this.f43692e.clear();
        HandlerThread handlerThread = this.f43691d;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
