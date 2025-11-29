package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.p019ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import java.util.LinkedList;
import java.util.Locale;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHelper;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuViewController;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.C5885b;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuTouchHelper;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView */
/* loaded from: classes2.dex */
public class DanmakuView extends View implements IDanmakuView, IDanmakuViewController {

    /* renamed from: b */
    public DrawHandler.AbstractC5847d f8490b;

    /* renamed from: c */
    public HandlerThread f8491c;

    /* renamed from: d */
    public volatile DrawHandler f8492d;

    /* renamed from: e */
    public boolean f8493e;

    /* renamed from: g */
    public IDanmakuView.AbstractC5855a f8495g;

    /* renamed from: h */
    public float f8496h;

    /* renamed from: i */
    public float f8497i;

    /* renamed from: j */
    public DanmakuTouchHelper f8498j;

    /* renamed from: k */
    public boolean f8499k;

    /* renamed from: q */
    public long f8505q;

    /* renamed from: r */
    public LinkedList<Long> f8506r;

    /* renamed from: s */
    public boolean f8507s;

    /* renamed from: f */
    public boolean f8494f = true;

    /* renamed from: l */
    public boolean f8500l = true;

    /* renamed from: m */
    public int f8501m = 0;

    /* renamed from: n */
    public Object f8502n = new Object();

    /* renamed from: o */
    public boolean f8503o = false;

    /* renamed from: p */
    public boolean f8504p = false;

    /* renamed from: t */
    public int f8508t = 0;

    /* renamed from: u */
    public Runnable f8509u = new RunnableC2884a();

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView$a */
    /* loaded from: classes2.dex */
    public class RunnableC2884a implements Runnable {
        public RunnableC2884a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DrawHandler cVar = DanmakuView.this.f8492d;
            if (cVar != null) {
                DanmakuView.m14103b(DanmakuView.this);
                if (DanmakuView.this.f8508t > 4 || DanmakuView.super.isShown()) {
                    cVar.m2533p();
                } else {
                    cVar.postDelayed(this, DanmakuView.this.f8508t * 100);
                }
            }
        }
    }

    public DanmakuView(Context context) {
        super(context);
        m14097h();
    }

    /* renamed from: b */
    public static /* synthetic */ int m14103b(DanmakuView danmakuView) {
        int i = danmakuView.f8508t;
        danmakuView.f8508t = i + 1;
        return i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public void clear() {
        if (mo2500b()) {
            if (!this.f8500l || Thread.currentThread().getId() == this.f8505q) {
                this.f8507s = true;
                m14091n();
                return;
            }
            m14093l();
        }
    }

    /* renamed from: f */
    public void m14099f() {
        if (this.f8492d != null) {
            this.f8492d.m2582a();
        }
    }

    /* renamed from: g */
    public final float m14098g() {
        long a = C5885b.m2236a();
        this.f8506r.addLast(Long.valueOf(a));
        Long peekFirst = this.f8506r.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a - peekFirst.longValue());
        if (this.f8506r.size() > 50) {
            this.f8506r.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.f8506r.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    public DanmakuContext getConfig() {
        if (this.f8492d == null) {
            return null;
        }
        return this.f8492d.m2561c();
    }

    public long getCurrentTime() {
        if (this.f8492d != null) {
            return this.f8492d.m2557d();
        }
        return 0L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public IDanmakus getCurrentVisibleDanmakus() {
        if (this.f8492d != null) {
            return this.f8492d.m2555e();
        }
        return null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public IDanmakuView.AbstractC5855a getOnDanmakuClickListener() {
        return this.f8495g;
    }

    public View getView() {
        return this;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public int getViewHeight() {
        return super.getHeight();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public float getXOff() {
        return this.f8496h;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public float getYOff() {
        return this.f8497i;
    }

    /* renamed from: h */
    public final void m14097h() {
        this.f8505q = Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        DrawHelper.m2519a(true, false);
        this.f8498j = DanmakuTouchHelper.m2231a(this);
    }

    /* renamed from: i */
    public boolean m14096i() {
        if (this.f8492d != null) {
            return this.f8492d.m2549h();
        }
        return false;
    }

    @Override // android.view.View, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        if (Build.VERSION.SDK_INT >= 11) {
            return super.isHardwareAccelerated();
        }
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.f8500l && super.isShown();
    }

    /* renamed from: j */
    public boolean m14095j() {
        return this.f8492d != null && this.f8492d.m2551g();
    }

    /* renamed from: k */
    public void m14094k() {
        if (this.f8500l) {
            m14091n();
            synchronized (this.f8502n) {
                while (!this.f8503o && this.f8492d != null) {
                    try {
                        this.f8502n.wait(200L);
                    } catch (InterruptedException unused) {
                        if (!this.f8500l || this.f8492d == null || this.f8492d.m2549h()) {
                            break;
                        }
                        Thread.currentThread().interrupt();
                    }
                }
                this.f8503o = false;
            }
        }
    }

    /* renamed from: l */
    public final void m14093l() {
        this.f8507s = true;
        m14094k();
    }

    /* renamed from: m */
    public void m14092m() {
        if (this.f8492d != null) {
            this.f8492d.removeCallbacks(this.f8509u);
            this.f8492d.m2545j();
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: n */
    public final void m14091n() {
        this.f8504p = true;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            postInvalidate();
        }
    }

    /* renamed from: o */
    public final void m14090o() {
        if (this.f8492d == null) {
            this.f8492d = new DrawHandler(m14107a(this.f8501m), this, this.f8500l);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f8500l || this.f8504p) {
            if (this.f8507s) {
                DrawHelper.m2523a(canvas);
                this.f8507s = false;
            } else if (this.f8492d != null) {
                IRenderer.C5872b a = this.f8492d.m2579a(canvas);
                if (this.f8499k) {
                    if (this.f8506r == null) {
                        this.f8506r = new LinkedList<>();
                    }
                    DrawHelper.m2520a(canvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m14098g()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a.f19524r), Long.valueOf(a.f19525s)));
                }
            }
            this.f8504p = false;
            m14084v();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f8492d != null) {
            this.f8492d.m2581a(i3 - i, i4 - i2);
        }
        this.f8493e = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f8498j.m2232a(motionEvent);
        return !a ? super.onTouchEvent(motionEvent) : a;
    }

    /* renamed from: p */
    public void mo14082p() {
        m14086t();
        LinkedList<Long> linkedList = this.f8506r;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    /* renamed from: q */
    public void m14089q() {
        m14086t();
        m14087s();
    }

    /* renamed from: r */
    public void m14088r() {
        if (this.f8492d != null && this.f8492d.m2551g()) {
            this.f8508t = 0;
            this.f8492d.post(this.f8509u);
        } else if (this.f8492d == null) {
            m14089q();
        }
    }

    /* renamed from: s */
    public void m14087s() {
        m14106a(0L);
    }

    public void setCallback(DrawHandler.AbstractC5847d dVar) {
        this.f8490b = dVar;
        if (this.f8492d != null) {
            this.f8492d.m2577a(dVar);
        }
    }

    public void setDrawingThreadType(int i) {
        this.f8501m = i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public void setOnDanmakuClickListener(IDanmakuView.AbstractC5855a aVar) {
        this.f8495g = aVar;
    }

    /* renamed from: t */
    public void m14086t() {
        m14085u();
    }

    /* renamed from: u */
    public final synchronized void m14085u() {
        if (this.f8492d != null) {
            DrawHandler cVar = this.f8492d;
            this.f8492d = null;
            m14084v();
            if (cVar != null) {
                cVar.m2541l();
            }
            HandlerThread handlerThread = this.f8491c;
            this.f8491c = null;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                handlerThread.quit();
            }
        }
    }

    /* renamed from: v */
    public final void m14084v() {
        synchronized (this.f8502n) {
            this.f8503o = true;
            this.f8502n.notifyAll();
        }
    }

    /* renamed from: a */
    public synchronized Looper m14107a(int i) {
        if (this.f8491c != null) {
            this.f8491c.quit();
            this.f8491c = null;
        }
        if (i != 1) {
            int i2 = i != 2 ? i != 3 ? 0 : 19 : -8;
            this.f8491c = new HandlerThread("DFM Handler Thread #" + i2, i2);
            this.f8491c.start();
            return this.f8491c.getLooper();
        }
        return Looper.getMainLooper();
    }

    /* renamed from: b */
    public void m14102b(BaseDanmaku dVar) {
        if (this.f8492d != null) {
            this.f8492d.m2572a(dVar);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: c */
    public boolean mo2499c() {
        return this.f8494f;
    }

    public void setOnDanmakuClickListener(IDanmakuView.AbstractC5855a aVar, float f, float f2) {
        this.f8495g = aVar;
        this.f8496h = f;
        this.f8497i = f2;
    }

    /* renamed from: b */
    public void m14101b(boolean z) {
        this.f8499k = z;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: b */
    public boolean mo2500b() {
        return this.f8493e;
    }

    /* renamed from: a */
    public void mo14083a(BaseDanmakuParser aVar, DanmakuContext danmakuContext) {
        m14090o();
        this.f8492d.m2578a(danmakuContext);
        this.f8492d.m2571a(aVar);
        this.f8492d.m2577a(this.f8490b);
        this.f8492d.m2543k();
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14097h();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: a */
    public long mo2501a() {
        if (!this.f8493e) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a = C5885b.m2236a();
        m14094k();
        return C5885b.m2236a() - a;
    }

    /* renamed from: a */
    public void m14106a(long j) {
        DrawHandler cVar = this.f8492d;
        if (cVar == null) {
            m14090o();
            cVar = this.f8492d;
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        if (cVar != null) {
            cVar.obtainMessage(1, Long.valueOf(j)).sendToTarget();
        }
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14097h();
    }

    /* renamed from: a */
    public void m14104a(boolean z) {
        this.f8494f = z;
    }
}
