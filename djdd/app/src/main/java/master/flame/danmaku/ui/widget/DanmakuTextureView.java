package master.flame.danmaku.ui.widget;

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
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.c.c;
import e.a.a.c.d;
import e.a.a.c.f;
import e.a.a.c.g;
import e.a.a.d.b.m;
import e.a.a.d.d.a;
import java.util.LinkedList;
import java.util.Locale;

@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class DanmakuTextureView extends TextureView implements f, g, TextureView.SurfaceTextureListener {
    public static final String TAG = "DanmakuTextureView";
    private static final int n = 50;
    private static final int o = 1000;

    /* renamed from: a  reason: collision with root package name */
    private c.d f12881a;

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f12882b;

    /* renamed from: c  reason: collision with root package name */
    private c f12883c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12884d;

    /* renamed from: f  reason: collision with root package name */
    private f.a f12886f;

    /* renamed from: g  reason: collision with root package name */
    private float f12887g;

    /* renamed from: h  reason: collision with root package name */
    private float f12888h;

    /* renamed from: i  reason: collision with root package name */
    private a f12889i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f12890j;
    private LinkedList<Long> m;

    /* renamed from: e  reason: collision with root package name */
    private boolean f12885e = true;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12891k = true;
    protected int l = 0;

    public DanmakuTextureView(Context context) {
        super(context);
        o();
    }

    private float n() {
        long a2 = e.a.a.d.e.c.a();
        this.m.addLast(Long.valueOf(a2));
        Long peekFirst = this.m.peekFirst();
        if (peekFirst == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float longValue = (float) (a2 - peekFirst.longValue());
        if (this.m.size() > 50) {
            this.m.removeFirst();
        }
        return longValue > CropImageView.DEFAULT_ASPECT_RATIO ? (this.m.size() * 1000) / longValue : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @TargetApi(11)
    private void o() {
        setLayerType(2, null);
        setOpaque(false);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        setSurfaceTextureListener(this);
        d.a(true, true);
        this.f12889i = a.a(this);
    }

    private void p() {
        if (this.f12883c == null) {
            this.f12883c = new c(a(this.l), this, this.f12891k);
        }
    }

    private synchronized void q() {
        if (this.f12883c != null) {
            this.f12883c.l();
            this.f12883c = null;
        }
        HandlerThread handlerThread = this.f12882b;
        this.f12882b = null;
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
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.a(dVar);
        }
    }

    @Override // e.a.a.c.f
    public void b(boolean z) {
        this.f12890j = z;
    }

    @Override // e.a.a.c.f
    public boolean c() {
        c cVar = this.f12883c;
        if (cVar != null) {
            return cVar.i();
        }
        return false;
    }

    @Override // e.a.a.c.g
    public synchronized void clear() {
        if (k()) {
            Canvas lockCanvas = lockCanvas();
            if (lockCanvas != null) {
                d.a(lockCanvas);
                unlockCanvasAndPost(lockCanvas);
            }
        }
    }

    @Override // e.a.a.c.f
    public void d() {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.m();
        }
    }

    @Override // e.a.a.c.f, e.a.a.c.g
    public boolean e() {
        return this.f12885e;
    }

    @Override // e.a.a.c.f
    public boolean f() {
        c cVar = this.f12883c;
        return cVar != null && cVar.h();
    }

    @Override // e.a.a.c.f
    public long g() {
        this.f12891k = false;
        c cVar = this.f12883c;
        if (cVar == null) {
            return 0L;
        }
        return cVar.b(true);
    }

    @Override // e.a.a.c.f
    public e.a.a.d.b.s.d getConfig() {
        c cVar = this.f12883c;
        if (cVar == null) {
            return null;
        }
        return cVar.c();
    }

    @Override // e.a.a.c.f
    public long getCurrentTime() {
        c cVar = this.f12883c;
        if (cVar != null) {
            return cVar.d();
        }
        return 0L;
    }

    @Override // e.a.a.c.f
    public m getCurrentVisibleDanmakus() {
        c cVar = this.f12883c;
        if (cVar != null) {
            return cVar.e();
        }
        return null;
    }

    @Override // e.a.a.c.f
    public f.a getOnDanmakuClickListener() {
        return this.f12886f;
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
        return this.f12887g;
    }

    @Override // e.a.a.c.f
    public float getYOff() {
        return this.f12888h;
    }

    @Override // e.a.a.c.g
    public synchronized long h() {
        if (!this.f12884d) {
            return 0L;
        }
        long a2 = e.a.a.d.e.c.a();
        if (!isShown()) {
            return -1L;
        }
        Canvas lockCanvas = lockCanvas();
        if (lockCanvas != null) {
            if (this.f12883c != null) {
                a.c a3 = this.f12883c.a(lockCanvas);
                if (this.f12890j) {
                    if (this.m == null) {
                        this.m = new LinkedList<>();
                    }
                    e.a.a.d.e.c.a();
                    d.a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(n()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a3.r), Long.valueOf(a3.s)));
                }
            }
            if (this.f12884d) {
                unlockCanvasAndPost(lockCanvas);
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
        return this.f12891k && super.isShown();
    }

    @Override // e.a.a.c.f
    public void j() {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // e.a.a.c.g
    public boolean k() {
        return this.f12884d;
    }

    @Override // e.a.a.c.f
    public void l() {
        this.f12891k = false;
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.b(false);
        }
    }

    public void m() {
        stop();
        start();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f12884d = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f12884d = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.a(i2, i3);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.f12889i.a(motionEvent);
        return !a2 ? super.onTouchEvent(motionEvent) : a2;
    }

    @Override // e.a.a.c.f
    public void pause() {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.j();
        }
    }

    @Override // e.a.a.c.f
    public void resume() {
        c cVar = this.f12883c;
        if (cVar != null && cVar.h()) {
            this.f12883c.n();
        } else if (this.f12883c == null) {
            m();
        }
    }

    @Override // e.a.a.c.f
    public void setCallback(c.d dVar) {
        this.f12881a = dVar;
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.a(dVar);
        }
    }

    @Override // e.a.a.c.f
    public void setDrawingThreadType(int i2) {
        this.l = i2;
    }

    @Override // e.a.a.c.f
    public void setOnDanmakuClickListener(f.a aVar) {
        this.f12886f = aVar;
    }

    @Override // e.a.a.c.f
    public void start() {
        a(0L);
    }

    @Override // e.a.a.c.f
    public void stop() {
        q();
    }

    @Override // e.a.a.c.f
    public void toggle() {
        if (this.f12884d) {
            c cVar = this.f12883c;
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
        this.f12886f = aVar;
        this.f12887g = f2;
        this.f12888h = f3;
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.b.d dVar, boolean z) {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.a(dVar, z);
        }
    }

    @Override // e.a.a.c.f
    public void b(Long l) {
        this.f12891k = true;
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.b(l);
        }
    }

    @Override // e.a.a.c.f
    public void c(boolean z) {
        this.f12885e = z;
    }

    @Override // e.a.a.c.f
    public void a(boolean z) {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o();
    }

    @Override // e.a.a.c.f
    public void a() {
        stop();
        LinkedList<Long> linkedList = this.m;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    protected synchronized Looper a(int i2) {
        if (this.f12882b != null) {
            this.f12882b.quit();
            this.f12882b = null;
        }
        if (i2 != 1) {
            int i3 = i2 != 2 ? i2 != 3 ? 0 : 19 : -8;
            this.f12882b = new HandlerThread("DFM Handler Thread #" + i3, i3);
            this.f12882b.start();
            return this.f12882b.getLooper();
        }
        return Looper.getMainLooper();
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        o();
    }

    @Override // e.a.a.c.f
    public void a(e.a.a.d.c.a aVar, e.a.a.d.b.s.d dVar) {
        p();
        this.f12883c.a(dVar);
        this.f12883c.a(aVar);
        this.f12883c.a(this.f12881a);
        this.f12883c.k();
    }

    @Override // e.a.a.c.f
    public void a(long j2) {
        c cVar = this.f12883c;
        if (cVar == null) {
            p();
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        this.f12883c.obtainMessage(1, Long.valueOf(j2)).sendToTarget();
    }

    @Override // e.a.a.c.f
    public void a(Long l) {
        c cVar = this.f12883c;
        if (cVar != null) {
            cVar.a(l);
        }
    }
}
