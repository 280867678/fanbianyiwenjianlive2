package master.flame.danmaku.p522ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.LinkedList;
import java.util.Locale;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p515a.AbstractC19840a;
import master.flame.danmaku.danmaku.p517b.AbstractC19845a;
import master.flame.danmaku.danmaku.p519c.C19865c;
import master.flame.danmaku.p514a.AbstractC19833f;
import master.flame.danmaku.p514a.AbstractC19835g;
import master.flame.danmaku.p514a.C19824d;
import master.flame.danmaku.p514a.HandlerC19818c;

/* renamed from: master.flame.danmaku.ui.widget.DanmakuView */
/* loaded from: classes.dex */
public class DanmakuView extends View implements AbstractC19833f, AbstractC19835g {

    /* renamed from: e */
    public static final String f61011e = "DanmakuView";

    /* renamed from: x */
    private static final int f61012x = 50;

    /* renamed from: y */
    private static final int f61013y = 1000;

    /* renamed from: f */
    protected volatile HandlerC19818c f61016f;

    /* renamed from: i */
    protected boolean f61019i;

    /* renamed from: j */
    private HandlerC19818c.AbstractC19822a f61020j;

    /* renamed from: k */
    private HandlerThread f61021k;

    /* renamed from: l */
    private boolean f61022l;

    /* renamed from: n */
    private AbstractC19833f.AbstractC19834a f61024n;

    /* renamed from: o */
    private float f61025o;

    /* renamed from: p */
    private float f61026p;

    /* renamed from: q */
    private View.OnClickListener f61027q;

    /* renamed from: r */
    private C19923a f61028r;

    /* renamed from: s */
    private boolean f61029s;

    /* renamed from: w */
    private long f61033w;

    /* renamed from: z */
    private LinkedList<Long> f61034z;

    /* renamed from: m */
    private boolean f61023m = true;

    /* renamed from: t */
    private boolean f61030t = true;

    /* renamed from: g */
    protected int f61017g = 0;

    /* renamed from: u */
    private Object f61031u = new Object();

    /* renamed from: v */
    private boolean f61032v = false;

    /* renamed from: h */
    protected boolean f61018h = false;

    /* renamed from: A */
    private int f61014A = 0;

    /* renamed from: B */
    private Runnable f61015B = new Runnable() { // from class: master.flame.danmaku.ui.widget.DanmakuView.1
        @Override // java.lang.Runnable
        public void run() {
            HandlerC19818c cVar = DanmakuView.this.f61016f;
            if (cVar != null) {
                DanmakuView.m8785a(DanmakuView.this);
                if (DanmakuView.this.f61014A > 4 || DanmakuView.super.isShown()) {
                    cVar.m9239d();
                } else {
                    cVar.postDelayed(this, DanmakuView.this.f61014A * 100);
                }
            }
        }
    };

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public View getView() {
        return this;
    }

    /* renamed from: a */
    static /* synthetic */ int m8785a(DanmakuView danmakuView) {
        int i = danmakuView.f61014A;
        danmakuView.f61014A = i + 1;
        return i;
    }

    public DanmakuView(Context context) {
        super(context);
        m8762u();
    }

    /* renamed from: u */
    private void m8762u() {
        this.f61033w = Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        C19824d.m9200a(true, false);
        this.f61028r = C19923a.m8732a(this);
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m8762u();
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m8762u();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8787a(AbstractC19894d dVar) {
        if (this.f61016f != null) {
            this.f61016f.m9253a(dVar);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8786a(AbstractC19894d dVar, boolean z) {
        if (this.f61016f != null) {
            this.f61016f.m9252a(dVar, z);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: c */
    public void mo8777c(boolean z) {
        if (this.f61016f != null) {
            this.f61016f.m9237d(z);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: d */
    public void mo8776d() {
        if (this.f61016f != null) {
            this.f61016f.m9226j();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public AbstractC19903m getCurrentVisibleDanmakus() {
        if (this.f61016f != null) {
            return this.f61016f.m9224k();
        }
        return null;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setCallback(HandlerC19818c.AbstractC19822a aVar) {
        this.f61020j = aVar;
        if (this.f61016f != null) {
            this.f61016f.m9260a(aVar);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: i */
    public void mo8753i() {
        mo8774f();
        LinkedList<Long> linkedList = this.f61034z;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: f */
    public void mo8774f() {
        m8761v();
    }

    /* renamed from: v */
    private synchronized void m8761v() {
        if (this.f61016f != null) {
            HandlerC19818c cVar = this.f61016f;
            this.f61016f = null;
            m8792A();
            if (cVar != null) {
                cVar.m9266a();
            }
            HandlerThread handlerThread = this.f61021k;
            this.f61021k = null;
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

    /* renamed from: a */
    protected synchronized Looper m8790a(int i) {
        if (this.f61021k != null) {
            this.f61021k.quit();
            this.f61021k = null;
        }
        if (i != 1) {
            int i2 = i != 2 ? i != 3 ? 0 : 19 : -8;
            this.f61021k = new HandlerThread("DFM Handler Thread #" + i2, i2);
            this.f61021k.start();
            return this.f61021k.getLooper();
        }
        return Looper.getMainLooper();
    }

    /* renamed from: w */
    private void m8760w() {
        if (this.f61016f == null) {
            this.f61016f = new HandlerC19818c(m8790a(this.f61017g), this, this.f61030t);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8755a(AbstractC19840a aVar, DanmakuContext danmakuContext) {
        m8760w();
        this.f61016f.m9254a(danmakuContext);
        this.f61016f.m9255a(aVar);
        this.f61016f.m9260a(this.f61020j);
        this.f61016f.m9236e();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public boolean mo8791a() {
        return this.f61016f != null && this.f61016f.m9243c();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public DanmakuContext getConfig() {
        if (this.f61016f == null) {
            return null;
        }
        return this.f61016f.m9218n();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public void mo8780b(boolean z) {
        this.f61029s = z;
    }

    /* renamed from: x */
    private float m8759x() {
        long a = C19865c.m9098a();
        this.f61034z.addLast(Long.valueOf(a));
        Long peekFirst = this.f61034z.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a - peekFirst.longValue());
        if (this.f61034z.size() > 50) {
            this.f61034z.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.f61034z.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: q */
    public long mo8751q() {
        if (!this.f61022l) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a = C19865c.m9098a();
        m8764s();
        return C19865c.m9098a() - a;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: y */
    private void m8758y() {
        this.f61018h = true;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            postInvalidate();
        }
    }

    /* renamed from: s */
    protected void m8764s() {
        if (this.f61030t) {
            m8758y();
            synchronized (this.f61031u) {
                while (!this.f61032v && this.f61016f != null) {
                    try {
                        this.f61031u.wait(200L);
                    } catch (InterruptedException unused) {
                        if (!this.f61030t || this.f61016f == null || this.f61016f.m9249b()) {
                            break;
                        }
                        Thread.currentThread().interrupt();
                    }
                }
                this.f61032v = false;
            }
        }
    }

    /* renamed from: z */
    private void m8757z() {
        this.f61019i = true;
        m8764s();
    }

    /* renamed from: A */
    private void m8792A() {
        synchronized (this.f61031u) {
            this.f61032v = true;
            this.f61031u.notifyAll();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f61030t || this.f61018h) {
            if (this.f61019i) {
                C19824d.m9204a(canvas);
                this.f61019i = false;
            } else if (this.f61016f != null) {
                AbstractC19845a.C19848c a = this.f61016f.m9263a(canvas);
                if (this.f61029s) {
                    if (this.f61034z == null) {
                        this.f61034z = new LinkedList<>();
                    }
                    C19824d.m9201a(canvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m8759x()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a.f60647s), Long.valueOf(a.f60648t)));
                }
            }
            this.f61018h = false;
            m8792A();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f61016f != null) {
            this.f61016f.m9265a(i3 - i, i4 - i2);
        }
        this.f61022l = true;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: j */
    public void mo8771j() {
        if (!this.f61022l) {
            return;
        }
        if (this.f61016f == null) {
            mo8775e();
        } else if (this.f61016f.m9249b()) {
            mo8772h();
        } else {
            mo8773g();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: g */
    public void mo8773g() {
        if (this.f61016f != null) {
            this.f61016f.removeCallbacks(this.f61015B);
            this.f61016f.m9234f();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: h */
    public void mo8772h() {
        if (this.f61016f != null && this.f61016f.m9243c()) {
            this.f61014A = 0;
            this.f61016f.post(this.f61015B);
        } else if (this.f61016f == null) {
            m8763t();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public boolean mo8783b() {
        if (this.f61016f != null) {
            return this.f61016f.m9249b();
        }
        return false;
    }

    /* renamed from: t */
    public void m8763t() {
        mo8774f();
        mo8775e();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: e */
    public void mo8775e() {
        mo8789a(0L);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8789a(long j) {
        HandlerC19818c cVar = this.f61016f;
        if (cVar == null) {
            m8760w();
            cVar = this.f61016f;
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        if (cVar != null) {
            cVar.obtainMessage(1, Long.valueOf(j)).sendToTarget();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f61028r.m8733a(motionEvent);
        return !a ? super.onTouchEvent(motionEvent) : a;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8788a(Long l) {
        if (this.f61016f != null) {
            this.f61016f.m9262a(l);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8784a(boolean z) {
        this.f61023m = z;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f, master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: c */
    public boolean mo8779c() {
        return this.f61023m;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: p */
    public boolean mo8752p() {
        return this.f61022l;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    public int getViewHeight() {
        return super.getHeight();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: k */
    public void mo8770k() {
        mo8782b((Long) null);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public void mo8782b(Long l) {
        this.f61030t = true;
        this.f61019i = false;
        if (this.f61016f != null) {
            this.f61016f.m9247b(l);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: l */
    public void mo8769l() {
        this.f61030t = false;
        if (this.f61016f != null) {
            this.f61016f.m9240c(false);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: m */
    public long mo8768m() {
        this.f61030t = false;
        if (this.f61016f == null) {
            return 0L;
        }
        return this.f61016f.m9240c(true);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: r */
    public void mo8765r() {
        if (mo8752p()) {
            if (!this.f61030t || Thread.currentThread().getId() == this.f61033w) {
                this.f61019i = true;
                m8758y();
                return;
            }
            m8757z();
        }
    }

    @Override // android.view.View, master.flame.danmaku.p514a.AbstractC19833f
    public boolean isShown() {
        return this.f61030t && super.isShown();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setDrawingThreadType(int i) {
        this.f61017g = i;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public long getCurrentTime() {
        if (this.f61016f != null) {
            return this.f61016f.m9222l();
        }
        return 0L;
    }

    @Override // android.view.View, master.flame.danmaku.p514a.AbstractC19833f, master.flame.danmaku.p514a.AbstractC19835g
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        if (Build.VERSION.SDK_INT >= 11) {
            return super.isHardwareAccelerated();
        }
        return false;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: n */
    public void mo8767n() {
        if (this.f61016f != null) {
            this.f61016f.m9220m();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setOnDanmakuClickListener(AbstractC19833f.AbstractC19834a aVar) {
        this.f61024n = aVar;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setOnDanmakuClickListener(AbstractC19833f.AbstractC19834a aVar, float f, float f2) {
        this.f61024n = aVar;
        this.f61025o = f;
        this.f61026p = f2;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public AbstractC19833f.AbstractC19834a getOnDanmakuClickListener() {
        return this.f61024n;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public float getXOff() {
        return this.f61025o;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public float getYOff() {
        return this.f61026p;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: o */
    public void mo8766o() {
        this.f61018h = true;
        this.f61016f.m9232g();
    }
}
