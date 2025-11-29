package com.slzhibo.library.ui.view.ijkplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.ISurfaceTextureHolder;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p067e.slzhibo.library.ui.view.ijkplayer.IRenderView;
import p067e.slzhibo.library.ui.view.ijkplayer.MeasureHelper;

/* renamed from: com.slzhibo.library.ui.view.ijkplayer.SurfaceRenderView */
/* loaded from: classes2.dex */
public class SurfaceRenderView extends SurfaceView implements IRenderView {

    /* renamed from: b */
    public MeasureHelper f8026b;

    /* renamed from: c */
    public SurfaceHolder$CallbackC2833b f8027c;

    /* renamed from: com.slzhibo.library.ui.view.ijkplayer.SurfaceRenderView$a */
    /* loaded from: classes2.dex */
    public static final class C2832a implements IRenderView.AbstractC5786b {

        /* renamed from: a */
        public SurfaceRenderView f8028a;

        /* renamed from: b */
        public SurfaceHolder f8029b;

        public C2832a(@NonNull SurfaceRenderView surfaceRenderView, @Nullable SurfaceHolder surfaceHolder) {
            this.f8028a = surfaceRenderView;
            this.f8029b = surfaceHolder;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView.AbstractC5786b
        public void bindToMediaPlayer(IMediaPlayer iMediaPlayer) {
            if (iMediaPlayer != null) {
                if (Build.VERSION.SDK_INT >= 16 && (iMediaPlayer instanceof ISurfaceTextureHolder)) {
                    ((ISurfaceTextureHolder) iMediaPlayer).setSurfaceTexture(null);
                }
                iMediaPlayer.setDisplay(this.f8029b);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView.AbstractC5786b
        @NonNull
        public IRenderView getRenderView() {
            return this.f8028a;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.ijkplayer.SurfaceRenderView$b */
    /* loaded from: classes2.dex */
    public static final class SurfaceHolder$CallbackC2833b implements SurfaceHolder.Callback {

        /* renamed from: b */
        public SurfaceHolder f8030b;

        /* renamed from: c */
        public boolean f8031c;

        /* renamed from: d */
        public int f8032d;

        /* renamed from: e */
        public int f8033e;

        /* renamed from: f */
        public int f8034f;

        /* renamed from: g */
        public WeakReference<SurfaceRenderView> f8035g;

        /* renamed from: h */
        public Map<IRenderView.AbstractC5785a, Object> f8036h = new ConcurrentHashMap();

        public SurfaceHolder$CallbackC2833b(@NonNull SurfaceRenderView surfaceRenderView) {
            this.f8035g = new WeakReference<>(surfaceRenderView);
        }

        /* renamed from: a */
        public void m14417a(@NonNull IRenderView.AbstractC5785a aVar) {
            C2832a aVar2;
            this.f8036h.put(aVar, aVar);
            if (this.f8030b != null) {
                aVar2 = new C2832a(this.f8035g.get(), this.f8030b);
                aVar.mo3187a(aVar2, this.f8033e, this.f8034f);
            } else {
                aVar2 = null;
            }
            if (this.f8031c) {
                if (aVar2 == null) {
                    aVar2 = new C2832a(this.f8035g.get(), this.f8030b);
                }
                aVar.mo3186a(aVar2, this.f8032d, this.f8033e, this.f8034f);
            }
        }

        /* renamed from: b */
        public void m14416b(@NonNull IRenderView.AbstractC5785a aVar) {
            this.f8036h.remove(aVar);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            this.f8030b = surfaceHolder;
            this.f8031c = true;
            this.f8032d = i;
            this.f8033e = i2;
            this.f8034f = i3;
            C2832a aVar = new C2832a(this.f8035g.get(), this.f8030b);
            for (IRenderView.AbstractC5785a aVar2 : this.f8036h.keySet()) {
                aVar2.mo3186a(aVar, i, i2, i3);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            this.f8030b = surfaceHolder;
            this.f8031c = false;
            this.f8032d = 0;
            this.f8033e = 0;
            this.f8034f = 0;
            C2832a aVar = new C2832a(this.f8035g.get(), this.f8030b);
            for (IRenderView.AbstractC5785a aVar2 : this.f8036h.keySet()) {
                aVar2.mo3187a(aVar, 0, 0);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.f8030b = null;
            this.f8031c = false;
            this.f8032d = 0;
            this.f8033e = 0;
            this.f8034f = 0;
            C2832a aVar = new C2832a(this.f8035g.get(), this.f8030b);
            for (IRenderView.AbstractC5785a aVar2 : this.f8036h.keySet()) {
                aVar2.mo3188a(aVar);
            }
        }
    }

    public SurfaceRenderView(Context context) {
        super(context);
        m14418a(context);
    }

    /* renamed from: a */
    public final void m14418a(Context context) {
        this.f8026b = new MeasureHelper(this);
        this.f8027c = new SurfaceHolder$CallbackC2833b(this);
        getHolder().addCallback(this.f8027c);
        getHolder().setType(0);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    /* renamed from: b */
    public void mo3189b(IRenderView.AbstractC5785a aVar) {
        this.f8027c.m14416b(aVar);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(SurfaceRenderView.class.getName());
    }

    @Override // android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT >= 14) {
            accessibilityNodeInfo.setClassName(SurfaceRenderView.class.getName());
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        this.f8026b.m3183a(i, i2);
        setMeasuredDimension(this.f8026b.m3182b(), this.f8026b.m3185a());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setAspectRatio(int i) {
        this.f8026b.m3184a(i);
        requestLayout();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setVideoRotation(int i) {
        Log.e("", "SurfaceView doesn't support rotation (" + i + ")!\n");
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setVideoSampleAspectRatio(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f8026b.m3180b(i, i2);
            requestLayout();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f8026b.m3179c(i, i2);
            getHolder().setFixedSize(i, i2);
            requestLayout();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public boolean shouldWaitForResize() {
        return true;
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14418a(context);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14418a(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    /* renamed from: a */
    public void mo3190a(IRenderView.AbstractC5785a aVar) {
        this.f8027c.m14417a(aVar);
    }
}
