package master.flame.danmaku.ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.c.c;
import e.a.a.c.d;
import e.a.a.c.f;
import e.a.a.c.g;
import e.a.a.d.b.m;
import e.a.a.d.d.a;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes.dex */
public class DanmakuView extends View implements f, g {
    public static final String TAG = "DanmakuView";
    private static final int v = 50;
    private static final int w = 1000;

    /* renamed from: a  reason: collision with root package name */
    private c.d f12892a;

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f12893b;

    /* renamed from: c  reason: collision with root package name */
    protected volatile c f12894c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12895d;

    /* renamed from: f  reason: collision with root package name */
    private f.a f12897f;

    /* renamed from: g  reason: collision with root package name */
    private float f12898g;

    /* renamed from: h  reason: collision with root package name */
    private float f12899h;

    /* renamed from: i  reason: collision with root package name */
    private View.OnClickListener f12900i;

    /* renamed from: j  reason: collision with root package name */
    private master.flame.danmaku.ui.widget.a f12901j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12902k;
    private long q;
    private LinkedList<Long> r;
    protected boolean s;

    /* renamed from: e  reason: collision with root package name */
    private boolean f12896e = true;
    private boolean l = true;
    protected int m = 0;
    private Object n = new Object();
    private boolean o = false;
    protected boolean p = false;
    private int t = 0;
    private Runnable u = new a();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = DanmakuView.this.f12894c;
            if (cVar != null) {
                DanmakuView.b(DanmakuView.this);
                if (DanmakuView.this.t > 4 || DanmakuView.super.isShown()) {
                    cVar.n();
                } else {
                    cVar.postDelayed(this, DanmakuView.this.t * 100);
                }
            }
        }
    }

    public DanmakuView(Context context) {
        super(context);
        r();
    }

    static /* synthetic */ int b(DanmakuView danmakuView) {
        int i2 = danmakuView.t;
        danmakuView.t = i2 + 1;
        return i2;
    }

    private float q() {
        long a2 = e.a.a.d.e.c.a();
        this.r.addLast(Long.valueOf(a2));
        Long peekFirst = this.r.peekFirst();
        if (peekFirst == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float longValue = (float) (a2 - peekFirst.longValue());
        if (this.r.size() > 50) {
            this.r.removeFirst();
        }
        return longValue > CropImageView.DEFAULT_ASPECT_RATIO ? (this.r.size() * 1000) / longValue : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    private void r() {
        this.q = Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        d.a(true, false);
        this.f12901j = master.flame.danmaku.ui.widget.a.a(this);
    }

    private void s() {
        this.s = true;
        o();
    }

    @SuppressLint({"NewApi"})
    private void t() {
        this.p = true;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            postInvalidate();
        }
    }

    private void u() {
        if (this.f12894c == null) {
            this.f12894c = new c(a(this.m), this, this.l);
        }
    }

    private synchronized void v() {
        if (this.f12894c != null) {
            c cVar = this.f12894c;
            this.f12894c = null;
            w();
            if (cVar != null) {
                cVar.l();
            }
            HandlerThread handlerThread = this.f12893b;
            this.f12893b = null;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                handlerThread.quit();
            }
        }
    }

    private void w() {
        synchronized (this.n) {
            this.o = true;
            this.n.notifyAll();
        }
    }

    @Override // e.a.a.c.g
    public void clear() {
        if (k()) {
            if (!this.l || Thread.currentThread().getId() == this.q) {
                this.s = true;
                t();
                return;
            }
            s();
        }
    }

    @Override // e.a.a.c.f
    public void d() {
        if (this.f12894c != null) {
            this.f12894c.m();
        }
    }

    @Override // e.a.a.c.f, e.a.a.c.g
    public boolean e() {
        return this.f12896e;
    }

    @Override // e.a.a.c.f
    public boolean f() {
        return this.f12894c != null && this.f12894c.h();
    }

    @Override // e.a.a.c.f
    public long g() {
        this.l = false;
        if (this.f12894c == null) {
            return 0L;
        }
        return this.f12894c.b(true);
    }

    @Override // e.a.a.c.f
    public e.a.a.d.b.s.d getConfig() {
        if (this.f12894c == null) {
            return null;
        }
        return this.f12894c.c();
    }

    @Override // e.a.a.c.f
    public long getCurrentTime() {
        if (this.f12894c != null) {
            return this.f12894c.d();
        }
        return 0L;
    }

    @Override // e.a.a.c.f
    public m getCurrentVisibleDanmakus() {
        if (this.f12894c != null) {
            return this.f12894c.e();
        }
        return null;
    }

    @Override // e.a.a.c.f
    public f.a getOnDanmakuClickListener() {
        return this.f12897f;
    }

    @Override // e.a.a.c.f
    public View getView() {
        return this;
    }

    @Override // e.a.a.c.g
    public int getViewHeight() {
        return super.getHeight();
    }

    @Override // e.a.a.c.g
    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // e.a.a.c.f
    public float getXOff() {
        return this.f12898g;
    }

    @Override // e.a.a.c.f
    public float getYOff() {
        return this.f12899h;
    }

    @Override // e.a.a.c.g
    public long h() {
        if (!this.f12895d) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a2 = e.a.a.d.e.c.a();
        o();
        return e.a.a.d.e.c.a() - a2;
    }

    @Override // e.a.a.c.f
    public void i() {
        this.p = true;
        this.f12894c.b();
    }

    @Override // android.view.View, e.a.a.c.f, e.a.a.c.g
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        if (Build.VERSION.SDK_INT >= 11) {
            return super.isHardwareAccelerated();
        }
        return false;
    }

    @Override // android.view.View, e.a.a.c.f
    public boolean isShown() {
        return this.l && super.isShown();
    }

    @Override // e.a.a.c.f
    public void j() {
        if (this.f12894c != null) {
            this.f12894c.a();
        }
    }

    @Override // e.a.a.c.g
    public boolean k() {
        return this.f12895d;
    }

    @Override // e.a.a.c.f
    public void l() {
        this.l = false;
        if (this.f12894c != null) {
            this.f12894c.b(false);
        }
    }

    protected void o() {
        if (this.l) {
            t();
            synchronized (this.n) {
                while (!this.o && this.f12894c != null) {
                    try {
                        this.n.wait(200L);
                    } catch (InterruptedException unused) {
                        if (!this.l || this.f12894c == null || this.f12894c.i()) {
                            break;
                        }
                        Thread.currentThread().interrupt();
                    }
                }
                this.o = false;
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.l || this.p) {
            if (this.s) {
                d.a(canvas);
                this.s = false;
            } else if (this.f12894c != null) {
                a.c a2 = this.f12894c.a(canvas);
                if (this.f12902k) {
                    if (this.r == null) {
                        this.r = new LinkedList<>();
                    }
                    d.a(canvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(q()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a2.r), Long.valueOf(a2.s)));
                }
            }
            this.p = false;
            w();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f12894c != null) {
            this.f12894c.a(i4 - i2, i5 - i3);
        }
        this.f12895d = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.f12901j.a(motionEvent);
        return !a2 ? super.onTouchEvent(motionEvent) : a2;
    }

    public void p() {
        stop();
        start();
    }

    @Override // e.a.a.c.f
    public void pause() {
        if (this.f12894c != null) {
            this.f12894c.removeCallbacks(this.u);
            this.f12894c.j();
        }
    }

    @Override // e.a.a.c.f
    public void resume() {
        if (this.f12894c != null && this.f12894c.h()) {
            this.t = 0;
            this.f12894c.post(this.u);
        } else if (this.f12894c == null) {
            p();
        }
    }

    @Override // e.a.a.c.f
    public void setCallback(c.d dVar) {
        this.f12892a = dVar;
        if (this.f12894c != null) {
            this.f12894c.a(dVar);
        }
    }

    @Override // e.a.a.c.f
    public void setDrawingThreadType(int i2) {
        this.m = i2;
    }

    @Override // e.a.a.c.f
    public void setOnDanmakuClickListener(f.a aVar) {
        this.f12897f = aVar;
    }

    @Override // e.a.a.c.f
    public void start() {
        a(0L);
    }

    @Override // e.a.a.c.f
    public void stop() {
        v();
    }

    @Override // e.a.a.c.f
    public void toggle() {
        if (!this.f12895d) {
            return;
        }
        if (this.f12894c == null) {
            start();
        } else if (this.f12894c.i()) {
            resume();
        } else {
            pause();
        }
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.b.d dVar) {
        if (this.f12894c != null) {
            this.f12894c.a(dVar);
        }
    }

    @Override // e.a.a.c.f
    public void b(boolean z) {
        this.f12902k = z;
    }

    @Override // e.a.a.c.f
    public boolean c() {
        if (this.f12894c != null) {
            return this.f12894c.i();
        }
        return false;
    }

    @Override // e.a.a.c.f
    public void setOnDanmakuClickListener(f.a aVar, float f2, float f3) {
        this.f12897f = aVar;
        this.f12898g = f2;
        this.f12899h = f3;
    }

    @Override // e.a.a.c.f
    public void b() {
        b((Long) null);
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.b.d dVar, boolean z) {
        if (this.f12894c != null) {
            this.f12894c.a(dVar, z);
        }
    }

    @Override // e.a.a.c.f
    public void b(Long l) {
        this.l = true;
        this.s = false;
        if (this.f12894c != null) {
            this.f12894c.b(l);
        }
    }

    @Override // e.a.a.c.f
    public void c(boolean z) {
        this.f12896e = z;
    }

    @Override // e.a.a.c.f
    public void a(boolean z) {
        if (this.f12894c != null) {
            this.f12894c.c(z);
        }
    }

    @Override // e.a.a.c.f
    public void a() {
        stop();
        LinkedList<Long> linkedList = this.r;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    protected synchronized Looper a(int i2) {
        if (this.f12893b != null) {
            this.f12893b.quit();
            this.f12893b = null;
        }
        if (i2 != 1) {
            int i3 = i2 != 2 ? i2 != 3 ? 0 : 19 : -8;
            this.f12893b = new HandlerThread("DFM Handler Thread #" + i3, i3);
            this.f12893b.start();
            return this.f12893b.getLooper();
        }
        return Looper.getMainLooper();
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        r();
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.c.a aVar, e.a.a.d.b.s.d dVar) {
        u();
        this.f12894c.a(dVar);
        this.f12894c.a(aVar);
        this.f12894c.a(this.f12892a);
        this.f12894c.k();
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        r();
    }

    @Override // e.a.a.c.f
    public void a(long j2) {
        c cVar = this.f12894c;
        if (cVar == null) {
            u();
            cVar = this.f12894c;
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        if (cVar != null) {
            cVar.obtainMessage(1, Long.valueOf(j2)).sendToTarget();
        }
    }

    @Override // e.a.a.c.f
    public void a(Long l) {
        if (this.f12894c != null) {
            this.f12894c.a(l);
        }
    }
}
