package master.flame.danmaku.p522ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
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

/* renamed from: master.flame.danmaku.ui.widget.DanmakuSurfaceView */
/* loaded from: classes.dex */
public class DanmakuSurfaceView extends SurfaceView implements SurfaceHolder.Callback, AbstractC19833f, AbstractC19835g {

    /* renamed from: e */
    public static final String f60978e = "DanmakuSurfaceView";

    /* renamed from: s */
    private static final int f60979s = 50;

    /* renamed from: t */
    private static final int f60980t = 1000;

    /* renamed from: g */
    private HandlerC19818c.AbstractC19822a f60982g;

    /* renamed from: h */
    private SurfaceHolder f60983h;

    /* renamed from: i */
    private HandlerThread f60984i;

    /* renamed from: j */
    private HandlerC19818c f60985j;

    /* renamed from: k */
    private boolean f60986k;

    /* renamed from: m */
    private AbstractC19833f.AbstractC19834a f60988m;

    /* renamed from: n */
    private float f60989n;

    /* renamed from: o */
    private float f60990o;

    /* renamed from: p */
    private C19923a f60991p;

    /* renamed from: q */
    private boolean f60992q;

    /* renamed from: u */
    private LinkedList<Long> f60994u;

    /* renamed from: l */
    private boolean f60987l = true;

    /* renamed from: r */
    private boolean f60993r = true;

    /* renamed from: f */
    protected int f60981f = 0;

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public View getView() {
        return this;
    }

    @Override // android.view.View, master.flame.danmaku.p514a.AbstractC19833f, master.flame.danmaku.p514a.AbstractC19835g
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: o */
    public void mo8766o() {
    }

    public DanmakuSurfaceView(Context context) {
        super(context);
        m8802t();
    }

    /* renamed from: t */
    private void m8802t() {
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        this.f60983h = getHolder();
        this.f60983h.addCallback(this);
        this.f60983h.setFormat(-2);
        C19824d.m9200a(true, true);
        this.f60991p = C19923a.m8732a(this);
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m8802t();
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m8802t();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8787a(AbstractC19894d dVar) {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9253a(dVar);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8786a(AbstractC19894d dVar, boolean z) {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9252a(dVar, z);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: c */
    public void mo8777c(boolean z) {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9237d(z);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: d */
    public void mo8776d() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9226j();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public AbstractC19903m getCurrentVisibleDanmakus() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            return cVar.m9224k();
        }
        return null;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setCallback(HandlerC19818c.AbstractC19822a aVar) {
        this.f60982g = aVar;
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9260a(aVar);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f60986k = true;
        Canvas lockCanvas = surfaceHolder.lockCanvas();
        if (lockCanvas != null) {
            C19824d.m9204a(lockCanvas);
            surfaceHolder.unlockCanvasAndPost(lockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9265a(i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f60986k = false;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: i */
    public void mo8753i() {
        mo8774f();
        LinkedList<Long> linkedList = this.f60994u;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: f */
    public void mo8774f() {
        m8801u();
    }

    /* renamed from: u */
    private synchronized void m8801u() {
        if (this.f60985j != null) {
            this.f60985j.m9266a();
            this.f60985j = null;
        }
        HandlerThread handlerThread = this.f60984i;
        this.f60984i = null;
        if (handlerThread != null) {
            try {
                handlerThread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            handlerThread.quit();
        }
    }

    /* renamed from: a */
    protected synchronized Looper m8804a(int i) {
        if (this.f60984i != null) {
            this.f60984i.quit();
            this.f60984i = null;
        }
        if (i != 1) {
            int i2 = i != 2 ? i != 3 ? 0 : 19 : -8;
            this.f60984i = new HandlerThread("DFM Handler Thread #" + i2, i2);
            this.f60984i.start();
            return this.f60984i.getLooper();
        }
        return Looper.getMainLooper();
    }

    /* renamed from: v */
    private void m8800v() {
        if (this.f60985j == null) {
            this.f60985j = new HandlerC19818c(m8804a(this.f60981f), this, this.f60993r);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8755a(AbstractC19840a aVar, DanmakuContext danmakuContext) {
        m8800v();
        this.f60985j.m9254a(danmakuContext);
        this.f60985j.m9255a(aVar);
        this.f60985j.m9260a(this.f60982g);
        this.f60985j.m9236e();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public boolean mo8791a() {
        HandlerC19818c cVar = this.f60985j;
        return cVar != null && cVar.m9243c();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public DanmakuContext getConfig() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar == null) {
            return null;
        }
        return cVar.m9218n();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public void mo8780b(boolean z) {
        this.f60992q = z;
    }

    /* renamed from: w */
    private float m8799w() {
        long a = C19865c.m9098a();
        this.f60994u.addLast(Long.valueOf(a));
        Long peekFirst = this.f60994u.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a - peekFirst.longValue());
        if (this.f60994u.size() > 50) {
            this.f60994u.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.f60994u.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: q */
    public long mo8751q() {
        if (!this.f60986k) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a = C19865c.m9098a();
        Canvas lockCanvas = this.f60983h.lockCanvas();
        if (lockCanvas != null) {
            HandlerC19818c cVar = this.f60985j;
            if (cVar != null) {
                AbstractC19845a.C19848c a2 = cVar.m9263a(lockCanvas);
                if (this.f60992q) {
                    if (this.f60994u == null) {
                        this.f60994u = new LinkedList<>();
                    }
                    C19865c.m9098a();
                    C19824d.m9201a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m8799w()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a2.f60647s), Long.valueOf(a2.f60648t)));
                }
            }
            if (this.f60986k) {
                this.f60983h.unlockCanvasAndPost(lockCanvas);
            }
        }
        return C19865c.m9098a() - a;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: j */
    public void mo8771j() {
        if (this.f60986k) {
            HandlerC19818c cVar = this.f60985j;
            if (cVar == null) {
                mo8775e();
            } else if (cVar.m9249b()) {
                mo8772h();
            } else {
                mo8773g();
            }
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: g */
    public void mo8773g() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9234f();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: h */
    public void mo8772h() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null && cVar.m9243c()) {
            this.f60985j.m9239d();
        } else if (this.f60985j == null) {
            m8803s();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public boolean mo8783b() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            return cVar.m9249b();
        }
        return false;
    }

    /* renamed from: s */
    public void m8803s() {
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
        HandlerC19818c cVar = this.f60985j;
        if (cVar == null) {
            m8800v();
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        this.f60985j.obtainMessage(1, Long.valueOf(j)).sendToTarget();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f60991p.m8733a(motionEvent);
        return !a ? super.onTouchEvent(motionEvent) : a;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8788a(Long l) {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9262a(l);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8784a(boolean z) {
        this.f60987l = z;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f, master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: c */
    public boolean mo8779c() {
        return this.f60987l;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: p */
    public boolean mo8752p() {
        return this.f60986k;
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
        this.f60993r = true;
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9247b(l);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: l */
    public void mo8769l() {
        this.f60993r = false;
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9240c(false);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: m */
    public long mo8768m() {
        this.f60993r = false;
        HandlerC19818c cVar = this.f60985j;
        if (cVar == null) {
            return 0L;
        }
        return cVar.m9240c(true);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setOnDanmakuClickListener(AbstractC19833f.AbstractC19834a aVar) {
        this.f60988m = aVar;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setOnDanmakuClickListener(AbstractC19833f.AbstractC19834a aVar, float f, float f2) {
        this.f60988m = aVar;
        this.f60989n = f;
        this.f60990o = f2;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public AbstractC19833f.AbstractC19834a getOnDanmakuClickListener() {
        return this.f60988m;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public float getXOff() {
        return this.f60989n;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public float getYOff() {
        return this.f60990o;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: r */
    public void mo8765r() {
        Canvas lockCanvas;
        if (mo8752p() && (lockCanvas = this.f60983h.lockCanvas()) != null) {
            C19824d.m9204a(lockCanvas);
            this.f60983h.unlockCanvasAndPost(lockCanvas);
        }
    }

    @Override // android.view.View, master.flame.danmaku.p514a.AbstractC19833f
    public boolean isShown() {
        return this.f60993r && super.isShown();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setDrawingThreadType(int i) {
        this.f60981f = i;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public long getCurrentTime() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            return cVar.m9222l();
        }
        return 0L;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: n */
    public void mo8767n() {
        HandlerC19818c cVar = this.f60985j;
        if (cVar != null) {
            cVar.m9220m();
        }
    }
}
