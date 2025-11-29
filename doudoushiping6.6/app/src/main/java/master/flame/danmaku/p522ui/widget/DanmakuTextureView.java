package master.flame.danmaku.p522ui.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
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

@SuppressLint({"NewApi"})
/* renamed from: master.flame.danmaku.ui.widget.DanmakuTextureView */
/* loaded from: classes.dex */
public class DanmakuTextureView extends TextureView implements TextureView.SurfaceTextureListener, AbstractC19833f, AbstractC19835g {

    /* renamed from: e */
    public static final String f60995e = "DanmakuTextureView";

    /* renamed from: r */
    private static final int f60996r = 50;

    /* renamed from: s */
    private static final int f60997s = 1000;

    /* renamed from: g */
    private HandlerC19818c.AbstractC19822a f60999g;

    /* renamed from: h */
    private HandlerThread f61000h;

    /* renamed from: i */
    private HandlerC19818c f61001i;

    /* renamed from: j */
    private boolean f61002j;

    /* renamed from: l */
    private AbstractC19833f.AbstractC19834a f61004l;

    /* renamed from: m */
    private float f61005m;

    /* renamed from: n */
    private float f61006n;

    /* renamed from: o */
    private C19923a f61007o;

    /* renamed from: p */
    private boolean f61008p;

    /* renamed from: t */
    private LinkedList<Long> f61010t;

    /* renamed from: k */
    private boolean f61003k = true;

    /* renamed from: q */
    private boolean f61009q = true;

    /* renamed from: f */
    protected int f60998f = 0;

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

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public DanmakuTextureView(Context context) {
        super(context);
        m8796t();
    }

    @TargetApi(11)
    /* renamed from: t */
    private void m8796t() {
        setLayerType(2, null);
        setOpaque(false);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        setSurfaceTextureListener(this);
        C19824d.m9200a(true, true);
        this.f61007o = C19923a.m8732a(this);
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m8796t();
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m8796t();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8787a(AbstractC19894d dVar) {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9253a(dVar);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8786a(AbstractC19894d dVar, boolean z) {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9252a(dVar, z);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: c */
    public void mo8777c(boolean z) {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9237d(z);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: d */
    public void mo8776d() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9226j();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public AbstractC19903m getCurrentVisibleDanmakus() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            return cVar.m9224k();
        }
        return null;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setCallback(HandlerC19818c.AbstractC19822a aVar) {
        this.f60999g = aVar;
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9260a(aVar);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f61002j = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f61002j = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9265a(i, i2);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: i */
    public void mo8753i() {
        mo8774f();
        LinkedList<Long> linkedList = this.f61010t;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: f */
    public void mo8774f() {
        m8795u();
    }

    /* renamed from: u */
    private synchronized void m8795u() {
        if (this.f61001i != null) {
            this.f61001i.m9266a();
            this.f61001i = null;
        }
        HandlerThread handlerThread = this.f61000h;
        this.f61000h = null;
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
    protected synchronized Looper m8798a(int i) {
        if (this.f61000h != null) {
            this.f61000h.quit();
            this.f61000h = null;
        }
        if (i != 1) {
            int i2 = i != 2 ? i != 3 ? 0 : 19 : -8;
            this.f61000h = new HandlerThread("DFM Handler Thread #" + i2, i2);
            this.f61000h.start();
            return this.f61000h.getLooper();
        }
        return Looper.getMainLooper();
    }

    /* renamed from: v */
    private void m8794v() {
        if (this.f61001i == null) {
            this.f61001i = new HandlerC19818c(m8798a(this.f60998f), this, this.f61009q);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8755a(AbstractC19840a aVar, DanmakuContext danmakuContext) {
        m8794v();
        this.f61001i.m9254a(danmakuContext);
        this.f61001i.m9255a(aVar);
        this.f61001i.m9260a(this.f60999g);
        this.f61001i.m9236e();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public boolean mo8791a() {
        HandlerC19818c cVar = this.f61001i;
        return cVar != null && cVar.m9243c();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public DanmakuContext getConfig() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar == null) {
            return null;
        }
        return cVar.m9218n();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public void mo8780b(boolean z) {
        this.f61008p = z;
    }

    /* renamed from: w */
    private float m8793w() {
        long a = C19865c.m9098a();
        this.f61010t.addLast(Long.valueOf(a));
        Long peekFirst = this.f61010t.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a - peekFirst.longValue());
        if (this.f61010t.size() > 50) {
            this.f61010t.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.f61010t.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: q */
    public synchronized long mo8751q() {
        if (!this.f61002j) {
            return 0L;
        }
        long a = C19865c.m9098a();
        if (!isShown()) {
            return -1L;
        }
        Canvas lockCanvas = lockCanvas();
        if (lockCanvas != null) {
            if (this.f61001i != null) {
                AbstractC19845a.C19848c a2 = this.f61001i.m9263a(lockCanvas);
                if (this.f61008p) {
                    if (this.f61010t == null) {
                        this.f61010t = new LinkedList<>();
                    }
                    C19865c.m9098a();
                    C19824d.m9201a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m8793w()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a2.f60647s), Long.valueOf(a2.f60648t)));
                }
            }
            if (this.f61002j) {
                unlockCanvasAndPost(lockCanvas);
            }
        }
        return C19865c.m9098a() - a;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: j */
    public void mo8771j() {
        if (this.f61002j) {
            HandlerC19818c cVar = this.f61001i;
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
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9234f();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: h */
    public void mo8772h() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null && cVar.m9243c()) {
            this.f61001i.m9239d();
        } else if (this.f61001i == null) {
            m8797s();
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: b */
    public boolean mo8783b() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            return cVar.m9249b();
        }
        return false;
    }

    /* renamed from: s */
    public void m8797s() {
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
        HandlerC19818c cVar = this.f61001i;
        if (cVar == null) {
            m8794v();
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        this.f61001i.obtainMessage(1, Long.valueOf(j)).sendToTarget();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f61007o.m8733a(motionEvent);
        return !a ? super.onTouchEvent(motionEvent) : a;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8788a(Long l) {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9262a(l);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: a */
    public void mo8784a(boolean z) {
        this.f61003k = z;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f, master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: c */
    public boolean mo8779c() {
        return this.f61003k;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: p */
    public boolean mo8752p() {
        return this.f61002j;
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
        this.f61009q = true;
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9247b(l);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: l */
    public void mo8769l() {
        this.f61009q = false;
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9240c(false);
        }
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: m */
    public long mo8768m() {
        this.f61009q = false;
        HandlerC19818c cVar = this.f61001i;
        if (cVar == null) {
            return 0L;
        }
        return cVar.m9240c(true);
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setOnDanmakuClickListener(AbstractC19833f.AbstractC19834a aVar) {
        this.f61004l = aVar;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setOnDanmakuClickListener(AbstractC19833f.AbstractC19834a aVar, float f, float f2) {
        this.f61004l = aVar;
        this.f61005m = f;
        this.f61006n = f2;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public AbstractC19833f.AbstractC19834a getOnDanmakuClickListener() {
        return this.f61004l;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public float getXOff() {
        return this.f61005m;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public float getYOff() {
        return this.f61006n;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19835g
    /* renamed from: r */
    public synchronized void mo8765r() {
        if (mo8752p()) {
            Canvas lockCanvas = lockCanvas();
            if (lockCanvas != null) {
                C19824d.m9204a(lockCanvas);
                unlockCanvasAndPost(lockCanvas);
            }
        }
    }

    @Override // android.view.View, master.flame.danmaku.p514a.AbstractC19833f
    public boolean isShown() {
        return this.f61009q && super.isShown();
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public void setDrawingThreadType(int i) {
        this.f60998f = i;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    public long getCurrentTime() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            return cVar.m9222l();
        }
        return 0L;
    }

    @Override // master.flame.danmaku.p514a.AbstractC19833f
    /* renamed from: n */
    public void mo8767n() {
        HandlerC19818c cVar = this.f61001i;
        if (cVar != null) {
            cVar.m9220m();
        }
    }
}
