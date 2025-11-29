package com.tencent.liteav.txcvodplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.ijk.media.player.IMediaPlayer;
import com.tencent.ijk.media.player.ISurfaceTextureHolder;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.txcvodplayer.AbstractC12975a;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class SurfaceRenderView extends SurfaceView implements AbstractC12975a {

    /* renamed from: a */
    private C12981b f45264a;

    /* renamed from: b */
    private SurfaceHolder$CallbackC12955b f45265b;

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public View getView() {
        return this;
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public boolean shouldWaitForResize() {
        return true;
    }

    public SurfaceRenderView(Context context) {
        super(context);
        m27757a(context);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m27757a(context);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m27757a(context);
    }

    /* renamed from: a */
    private void m27757a(Context context) {
        this.f45264a = new C12981b(this);
        this.f45265b = new SurfaceHolder$CallbackC12955b(this);
        getHolder().addCallback(this.f45265b);
        getHolder().setType(0);
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f45264a.m27646a(i, i2);
            getHolder().setFixedSize(i, i2);
            requestLayout();
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setVideoSampleAspectRatio(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f45264a.m27643b(i, i2);
            requestLayout();
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setVideoRotation(int i) {
        TXCLog.m29916e("", "SurfaceView doesn't support rotation (" + i + ")!\n");
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setAspectRatio(int i) {
        this.f45264a.m27644b(i);
        requestLayout();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f45264a.m27642c(i, i2);
        setMeasuredDimension(this.f45264a.m27648a(), this.f45264a.m27645b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.txcvodplayer.SurfaceRenderView$a */
    /* loaded from: classes5.dex */
    public static final class C12954a implements AbstractC12975a.AbstractC12977b {

        /* renamed from: a */
        private SurfaceRenderView f45266a;

        /* renamed from: b */
        private SurfaceHolder f45267b;

        public C12954a(@AbstractC0208af SurfaceRenderView surfaceRenderView, @AbstractC0209ag SurfaceHolder surfaceHolder) {
            this.f45266a = surfaceRenderView;
            this.f45267b = surfaceHolder;
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12977b
        /* renamed from: a */
        public void mo27670a(IMediaPlayer iMediaPlayer) {
            if (iMediaPlayer != null) {
                if (Build.VERSION.SDK_INT >= 16 && (iMediaPlayer instanceof ISurfaceTextureHolder)) {
                    ((ISurfaceTextureHolder) iMediaPlayer).setSurfaceTexture(null);
                }
                iMediaPlayer.setDisplay(this.f45267b);
            }
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12977b
        @AbstractC0208af
        /* renamed from: a */
        public AbstractC12975a mo27672a() {
            return this.f45266a;
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void addRenderCallback(AbstractC12975a.AbstractC12976a aVar) {
        this.f45265b.m27756a(aVar);
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void removeRenderCallback(AbstractC12975a.AbstractC12976a aVar) {
        this.f45265b.m27755b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.txcvodplayer.SurfaceRenderView$b */
    /* loaded from: classes5.dex */
    public static final class SurfaceHolder$CallbackC12955b implements SurfaceHolder.Callback {

        /* renamed from: a */
        private SurfaceHolder f45268a;

        /* renamed from: b */
        private boolean f45269b;

        /* renamed from: c */
        private int f45270c;

        /* renamed from: d */
        private int f45271d;

        /* renamed from: e */
        private int f45272e;

        /* renamed from: f */
        private WeakReference<SurfaceRenderView> f45273f;

        /* renamed from: g */
        private Map<AbstractC12975a.AbstractC12976a, Object> f45274g = new ConcurrentHashMap();

        public SurfaceHolder$CallbackC12955b(@AbstractC0208af SurfaceRenderView surfaceRenderView) {
            this.f45273f = new WeakReference<>(surfaceRenderView);
        }

        /* renamed from: a */
        public void m27756a(@AbstractC0208af AbstractC12975a.AbstractC12976a aVar) {
            C12954a aVar2;
            this.f45274g.put(aVar, aVar);
            if (this.f45268a != null) {
                aVar2 = new C12954a(this.f45273f.get(), this.f45268a);
                aVar.mo27678a(aVar2, this.f45271d, this.f45272e);
            } else {
                aVar2 = null;
            }
            if (this.f45269b) {
                if (aVar2 == null) {
                    aVar2 = new C12954a(this.f45273f.get(), this.f45268a);
                }
                aVar.mo27677a(aVar2, this.f45270c, this.f45271d, this.f45272e);
            }
        }

        /* renamed from: b */
        public void m27755b(@AbstractC0208af AbstractC12975a.AbstractC12976a aVar) {
            this.f45274g.remove(aVar);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            this.f45268a = surfaceHolder;
            this.f45269b = false;
            this.f45270c = 0;
            this.f45271d = 0;
            this.f45272e = 0;
            C12954a aVar = new C12954a(this.f45273f.get(), this.f45268a);
            for (AbstractC12975a.AbstractC12976a aVar2 : this.f45274g.keySet()) {
                aVar2.mo27678a(aVar, 0, 0);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.f45268a = null;
            this.f45269b = false;
            this.f45270c = 0;
            this.f45271d = 0;
            this.f45272e = 0;
            C12954a aVar = new C12954a(this.f45273f.get(), this.f45268a);
            for (AbstractC12975a.AbstractC12976a aVar2 : this.f45274g.keySet()) {
                aVar2.mo27679a(aVar);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            this.f45268a = surfaceHolder;
            this.f45269b = true;
            this.f45270c = i;
            this.f45271d = i2;
            this.f45272e = i3;
            C12954a aVar = new C12954a(this.f45273f.get(), this.f45268a);
            for (AbstractC12975a.AbstractC12976a aVar2 : this.f45274g.keySet()) {
                aVar2.mo27677a(aVar, i, i2, i3);
            }
        }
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
}
