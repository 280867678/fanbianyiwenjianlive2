package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.p019ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import java.util.LinkedList;
import java.util.Locale;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHelper;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuViewController;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.C5885b;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuTouchHelper;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuSurfaceView */
/* loaded from: classes2.dex */
public class DanmakuSurfaceView extends SurfaceView implements IDanmakuView, IDanmakuViewController, SurfaceHolder.Callback {

    /* renamed from: b */
    public SurfaceHolder f8469b;

    /* renamed from: c */
    public DrawHandler f8470c;

    /* renamed from: d */
    public boolean f8471d;

    /* renamed from: f */
    public IDanmakuView.AbstractC5855a f8473f;

    /* renamed from: g */
    public float f8474g;

    /* renamed from: h */
    public float f8475h;

    /* renamed from: i */
    public DanmakuTouchHelper f8476i;

    /* renamed from: j */
    public boolean f8477j;

    /* renamed from: l */
    public LinkedList<Long> f8479l;

    /* renamed from: e */
    public boolean f8472e = true;

    /* renamed from: k */
    public boolean f8478k = true;

    public DanmakuSurfaceView(Context context) {
        super(context);
        m14110e();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: a */
    public long mo2501a() {
        if (!this.f8471d) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a = C5885b.m2236a();
        Canvas lockCanvas = this.f8469b.lockCanvas();
        if (lockCanvas != null) {
            DrawHandler cVar = this.f8470c;
            if (cVar != null) {
                IRenderer.C5872b a2 = cVar.m2579a(lockCanvas);
                if (this.f8477j) {
                    if (this.f8479l == null) {
                        this.f8479l = new LinkedList<>();
                    }
                    C5885b.m2236a();
                    DrawHelper.m2520a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m14111d()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a2.f19524r), Long.valueOf(a2.f19525s)));
                }
            }
            if (this.f8471d) {
                this.f8469b.unlockCanvasAndPost(lockCanvas);
            }
        }
        return C5885b.m2236a() - a;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: b */
    public boolean mo2500b() {
        return this.f8471d;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: c */
    public boolean mo2499c() {
        return this.f8472e;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public void clear() {
        Canvas lockCanvas;
        if (mo2500b() && (lockCanvas = this.f8469b.lockCanvas()) != null) {
            DrawHelper.m2523a(lockCanvas);
            this.f8469b.unlockCanvasAndPost(lockCanvas);
        }
    }

    /* renamed from: d */
    public final float m14111d() {
        long a = C5885b.m2236a();
        this.f8479l.addLast(Long.valueOf(a));
        Long peekFirst = this.f8479l.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a - peekFirst.longValue());
        if (this.f8479l.size() > 50) {
            this.f8479l.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.f8479l.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    /* renamed from: e */
    public final void m14110e() {
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        this.f8469b = getHolder();
        this.f8469b.addCallback(this);
        this.f8469b.setFormat(-2);
        DrawHelper.m2519a(true, true);
        this.f8476i = DanmakuTouchHelper.m2231a(this);
    }

    public DanmakuContext getConfig() {
        DrawHandler cVar = this.f8470c;
        if (cVar == null) {
            return null;
        }
        return cVar.m2561c();
    }

    public long getCurrentTime() {
        DrawHandler cVar = this.f8470c;
        if (cVar != null) {
            return cVar.m2557d();
        }
        return 0L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public IDanmakus getCurrentVisibleDanmakus() {
        DrawHandler cVar = this.f8470c;
        if (cVar != null) {
            return cVar.m2555e();
        }
        return null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public IDanmakuView.AbstractC5855a getOnDanmakuClickListener() {
        return this.f8473f;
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
        return this.f8474g;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public float getYOff() {
        return this.f8475h;
    }

    @Override // android.view.View, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.f8478k && super.isShown();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f8476i.m2232a(motionEvent);
        return !a ? super.onTouchEvent(motionEvent) : a;
    }

    public void setCallback(DrawHandler.AbstractC5847d dVar) {
        DrawHandler cVar = this.f8470c;
        if (cVar != null) {
            cVar.m2577a(dVar);
        }
    }

    public void setDrawingThreadType(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public void setOnDanmakuClickListener(IDanmakuView.AbstractC5855a aVar) {
        this.f8473f = aVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        DrawHandler cVar = this.f8470c;
        if (cVar != null) {
            cVar.m2581a(i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f8471d = true;
        Canvas lockCanvas = surfaceHolder.lockCanvas();
        if (lockCanvas != null) {
            DrawHelper.m2523a(lockCanvas);
            surfaceHolder.unlockCanvasAndPost(lockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f8471d = false;
    }

    public void setOnDanmakuClickListener(IDanmakuView.AbstractC5855a aVar, float f, float f2) {
        this.f8473f = aVar;
        this.f8474g = f;
        this.f8475h = f2;
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14110e();
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14110e();
    }
}
