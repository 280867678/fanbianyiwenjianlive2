package master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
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
public class DanmakuSurfaceView extends SurfaceView implements f, g, SurfaceHolder.Callback {
    public static final String TAG = "DanmakuSurfaceView";
    private static final int o = 50;
    private static final int p = 1000;

    /* renamed from: a  reason: collision with root package name */
    private c.d f12870a;

    /* renamed from: b  reason: collision with root package name */
    private SurfaceHolder f12871b;

    /* renamed from: c  reason: collision with root package name */
    private HandlerThread f12872c;

    /* renamed from: d  reason: collision with root package name */
    private c f12873d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f12874e;

    /* renamed from: g  reason: collision with root package name */
    private f.a f12876g;

    /* renamed from: h  reason: collision with root package name */
    private float f12877h;

    /* renamed from: i  reason: collision with root package name */
    private float f12878i;

    /* renamed from: j  reason: collision with root package name */
    private a f12879j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12880k;
    private LinkedList<Long> n;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12875f = true;
    private boolean l = true;
    protected int m = 0;

    public DanmakuSurfaceView(Context context) {
        super(context);
        o();
    }

    private float n() {
        long a2 = e.a.a.d.e.c.a();
        this.n.addLast(Long.valueOf(a2));
        Long peekFirst = this.n.peekFirst();
        if (peekFirst == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float longValue = (float) (a2 - peekFirst.longValue());
        if (this.n.size() > 50) {
            this.n.removeFirst();
        }
        return longValue > CropImageView.DEFAULT_ASPECT_RATIO ? (this.n.size() * 1000) / longValue : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    private void o() {
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        this.f12871b = getHolder();
        this.f12871b.addCallback(this);
        this.f12871b.setFormat(-2);
        d.a(true, true);
        this.f12879j = a.a(this);
    }

    private void p() {
        if (this.f12873d == null) {
            this.f12873d = new c(a(this.m), this, this.l);
        }
    }

    private synchronized void q() {
        if (this.f12873d != null) {
            this.f12873d.l();
            this.f12873d = null;
        }
        HandlerThread handlerThread = this.f12872c;
        this.f12872c = null;
        if (handlerThread != null) {
            try {
                handlerThread.join();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            handlerThread.quit();
        }
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.b.d dVar) {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.a(dVar);
        }
    }

    @Override // e.a.a.c.f
    public void b(boolean z) {
        this.f12880k = z;
    }

    @Override // e.a.a.c.f
    public boolean c() {
        c cVar = this.f12873d;
        if (cVar != null) {
            return cVar.i();
        }
        return false;
    }

    @Override // e.a.a.c.g
    public void clear() {
        Canvas lockCanvas;
        if (k() && (lockCanvas = this.f12871b.lockCanvas()) != null) {
            d.a(lockCanvas);
            this.f12871b.unlockCanvasAndPost(lockCanvas);
        }
    }

    @Override // e.a.a.c.f
    public void d() {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.m();
        }
    }

    @Override // e.a.a.c.f, e.a.a.c.g
    public boolean e() {
        return this.f12875f;
    }

    @Override // e.a.a.c.f
    public boolean f() {
        c cVar = this.f12873d;
        return cVar != null && cVar.h();
    }

    @Override // e.a.a.c.f
    public long g() {
        this.l = false;
        c cVar = this.f12873d;
        if (cVar == null) {
            return 0L;
        }
        return cVar.b(true);
    }

    @Override // e.a.a.c.f
    public e.a.a.d.b.s.d getConfig() {
        c cVar = this.f12873d;
        if (cVar == null) {
            return null;
        }
        return cVar.c();
    }

    @Override // e.a.a.c.f
    public long getCurrentTime() {
        c cVar = this.f12873d;
        if (cVar != null) {
            return cVar.d();
        }
        return 0L;
    }

    @Override // e.a.a.c.f
    public m getCurrentVisibleDanmakus() {
        c cVar = this.f12873d;
        if (cVar != null) {
            return cVar.e();
        }
        return null;
    }

    @Override // e.a.a.c.f
    public f.a getOnDanmakuClickListener() {
        return this.f12876g;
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
        return this.f12877h;
    }

    @Override // e.a.a.c.f
    public float getYOff() {
        return this.f12878i;
    }

    @Override // e.a.a.c.g
    public long h() {
        if (!this.f12874e) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a2 = e.a.a.d.e.c.a();
        Canvas lockCanvas = this.f12871b.lockCanvas();
        if (lockCanvas != null) {
            c cVar = this.f12873d;
            if (cVar != null) {
                a.c a3 = cVar.a(lockCanvas);
                if (this.f12880k) {
                    if (this.n == null) {
                        this.n = new LinkedList<>();
                    }
                    e.a.a.d.e.c.a();
                    d.a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(n()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a3.r), Long.valueOf(a3.s)));
                }
            }
            if (this.f12874e) {
                this.f12871b.unlockCanvasAndPost(lockCanvas);
            }
        }
        return e.a.a.d.e.c.a() - a2;
    }

    @Override // e.a.a.c.f
    public void i() {
    }

    @Override // android.view.View, e.a.a.c.f, e.a.a.c.g
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.view.View, e.a.a.c.f
    public boolean isShown() {
        return this.l && super.isShown();
    }

    @Override // e.a.a.c.f
    public void j() {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // e.a.a.c.g
    public boolean k() {
        return this.f12874e;
    }

    @Override // e.a.a.c.f
    public void l() {
        this.l = false;
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.b(false);
        }
    }

    public void m() {
        stop();
        start();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.f12879j.a(motionEvent);
        return !a2 ? super.onTouchEvent(motionEvent) : a2;
    }

    @Override // e.a.a.c.f
    public void pause() {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.j();
        }
    }

    @Override // e.a.a.c.f
    public void resume() {
        c cVar = this.f12873d;
        if (cVar != null && cVar.h()) {
            this.f12873d.n();
        } else if (this.f12873d == null) {
            m();
        }
    }

    @Override // e.a.a.c.f
    public void setCallback(c.d dVar) {
        this.f12870a = dVar;
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.a(dVar);
        }
    }

    @Override // e.a.a.c.f
    public void setDrawingThreadType(int i2) {
        this.m = i2;
    }

    @Override // e.a.a.c.f
    public void setOnDanmakuClickListener(f.a aVar) {
        this.f12876g = aVar;
    }

    @Override // e.a.a.c.f
    public void start() {
        a(0L);
    }

    @Override // e.a.a.c.f
    public void stop() {
        q();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.a(i3, i4);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f12874e = true;
        Canvas lockCanvas = surfaceHolder.lockCanvas();
        if (lockCanvas != null) {
            d.a(lockCanvas);
            surfaceHolder.unlockCanvasAndPost(lockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f12874e = false;
    }

    @Override // e.a.a.c.f
    public void toggle() {
        if (this.f12874e) {
            c cVar = this.f12873d;
            if (cVar == null) {
                start();
            } else if (cVar.i()) {
                resume();
            } else {
                pause();
            }
        }
    }

    @Override // e.a.a.c.f
    public void b() {
        b((Long) null);
    }

    @Override // e.a.a.c.f
    public void setOnDanmakuClickListener(f.a aVar, float f2, float f3) {
        this.f12876g = aVar;
        this.f12877h = f2;
        this.f12878i = f3;
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.b.d dVar, boolean z) {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.a(dVar, z);
        }
    }

    @Override // e.a.a.c.f
    public void b(Long l) {
        this.l = true;
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.b(l);
        }
    }

    @Override // e.a.a.c.f
    public void c(boolean z) {
        this.f12875f = z;
    }

    @Override // e.a.a.c.f
    public void a(boolean z) {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o();
    }

    @Override // e.a.a.c.f
    public void a() {
        stop();
        LinkedList<Long> linkedList = this.n;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    protected synchronized Looper a(int i2) {
        if (this.f12872c != null) {
            this.f12872c.quit();
            this.f12872c = null;
        }
        if (i2 != 1) {
            int i3 = i2 != 2 ? i2 != 3 ? 0 : 19 : -8;
            this.f12872c = new HandlerThread("DFM Handler Thread #" + i3, i3);
            this.f12872c.start();
            return this.f12872c.getLooper();
        }
        return Looper.getMainLooper();
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        o();
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.c.a aVar, e.a.a.d.b.s.d dVar) {
        p();
        this.f12873d.a(dVar);
        this.f12873d.a(aVar);
        this.f12873d.a(this.f12870a);
        this.f12873d.k();
    }

    @Override // e.a.a.c.f
    public void a(long j2) {
        c cVar = this.f12873d;
        if (cVar == null) {
            p();
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        this.f12873d.obtainMessage(1, Long.valueOf(j2)).sendToTarget();
    }

    @Override // e.a.a.c.f
    public void a(Long l) {
        c cVar = this.f12873d;
        if (cVar != null) {
            cVar.a(l);
        }
    }
}
