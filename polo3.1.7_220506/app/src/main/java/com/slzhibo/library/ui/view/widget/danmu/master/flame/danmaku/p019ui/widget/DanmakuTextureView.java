package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.p019ui.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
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

@SuppressLint({"NewApi"})
/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuTextureView */
/* loaded from: classes2.dex */
public class DanmakuTextureView extends TextureView implements IDanmakuView, IDanmakuViewController, TextureView.SurfaceTextureListener {

    /* renamed from: b */
    public DrawHandler f8480b;

    /* renamed from: c */
    public boolean f8481c;

    /* renamed from: e */
    public IDanmakuView.AbstractC5855a f8483e;

    /* renamed from: f */
    public float f8484f;

    /* renamed from: g */
    public float f8485g;

    /* renamed from: h */
    public DanmakuTouchHelper f8486h;

    /* renamed from: i */
    public boolean f8487i;

    /* renamed from: k */
    public LinkedList<Long> f8489k;

    /* renamed from: d */
    public boolean f8482d = true;

    /* renamed from: j */
    public boolean f8488j = true;

    public DanmakuTextureView(Context context) {
        super(context);
        m14108e();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: a */
    public synchronized long mo2501a() {
        if (!this.f8481c) {
            return 0L;
        }
        long a = C5885b.m2236a();
        if (!isShown()) {
            return -1L;
        }
        Canvas lockCanvas = lockCanvas();
        if (lockCanvas != null) {
            if (this.f8480b != null) {
                IRenderer.C5872b a2 = this.f8480b.m2579a(lockCanvas);
                if (this.f8487i) {
                    if (this.f8489k == null) {
                        this.f8489k = new LinkedList<>();
                    }
                    C5885b.m2236a();
                    DrawHelper.m2520a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m14109d()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a2.f19524r), Long.valueOf(a2.f19525s)));
                }
            }
            if (this.f8481c) {
                unlockCanvasAndPost(lockCanvas);
            }
        }
        return C5885b.m2236a() - a;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: b */
    public boolean mo2500b() {
        return this.f8481c;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    /* renamed from: c */
    public boolean mo2499c() {
        return this.f8482d;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public synchronized void clear() {
        if (mo2500b()) {
            Canvas lockCanvas = lockCanvas();
            if (lockCanvas != null) {
                DrawHelper.m2523a(lockCanvas);
                unlockCanvasAndPost(lockCanvas);
            }
        }
    }

    /* renamed from: d */
    public final float m14109d() {
        long a = C5885b.m2236a();
        this.f8489k.addLast(Long.valueOf(a));
        Long peekFirst = this.f8489k.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a - peekFirst.longValue());
        if (this.f8489k.size() > 50) {
            this.f8489k.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.f8489k.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    @TargetApi(11)
    /* renamed from: e */
    public final void m14108e() {
        setLayerType(2, null);
        setOpaque(false);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        setSurfaceTextureListener(this);
        DrawHelper.m2519a(true, true);
        this.f8486h = DanmakuTouchHelper.m2231a(this);
    }

    public DanmakuContext getConfig() {
        DrawHandler cVar = this.f8480b;
        if (cVar == null) {
            return null;
        }
        return cVar.m2561c();
    }

    public long getCurrentTime() {
        DrawHandler cVar = this.f8480b;
        if (cVar != null) {
            return cVar.m2557d();
        }
        return 0L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public IDanmakus getCurrentVisibleDanmakus() {
        DrawHandler cVar = this.f8480b;
        if (cVar != null) {
            return cVar.m2555e();
        }
        return null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public IDanmakuView.AbstractC5855a getOnDanmakuClickListener() {
        return this.f8483e;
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
        return this.f8484f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public float getYOff() {
        return this.f8485g;
    }

    @Override // android.view.View, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuViewController
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.f8488j && super.isShown();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f8481c = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f8481c = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        DrawHandler cVar = this.f8480b;
        if (cVar != null) {
            cVar.m2581a(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a = this.f8486h.m2232a(motionEvent);
        return !a ? super.onTouchEvent(motionEvent) : a;
    }

    public void setCallback(DrawHandler.AbstractC5847d dVar) {
        DrawHandler cVar = this.f8480b;
        if (cVar != null) {
            cVar.m2577a(dVar);
        }
    }

    public void setDrawingThreadType(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a.IDanmakuView
    public void setOnDanmakuClickListener(IDanmakuView.AbstractC5855a aVar) {
        this.f8483e = aVar;
    }

    public void setOnDanmakuClickListener(IDanmakuView.AbstractC5855a aVar, float f, float f2) {
        this.f8483e = aVar;
        this.f8484f = f;
        this.f8485g = f2;
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14108e();
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14108e();
    }
}
