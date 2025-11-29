package com.slzhibo.library.ui.view.ijkplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.ISurfaceTextureHolder;
import com.tomato.ijk.media.player.ISurfaceTextureHost;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p067e.slzhibo.library.ui.view.ijkplayer.IRenderView;
import p067e.slzhibo.library.ui.view.ijkplayer.MeasureHelper;

@TargetApi(14)
/* renamed from: com.slzhibo.library.ui.view.ijkplayer.TextureRenderView */
/* loaded from: classes2.dex */
public class TextureRenderView extends TextureView implements IRenderView {

    /* renamed from: b */
    public MeasureHelper f8037b;

    /* renamed from: c */
    public TextureView$SurfaceTextureListenerC2835b f8038c;

    /* renamed from: com.slzhibo.library.ui.view.ijkplayer.TextureRenderView$a */
    /* loaded from: classes2.dex */
    public static final class C2834a implements IRenderView.AbstractC5786b {

        /* renamed from: a */
        public TextureRenderView f8039a;

        /* renamed from: b */
        public SurfaceTexture f8040b;

        public C2834a(@NonNull TextureRenderView textureRenderView, @Nullable SurfaceTexture surfaceTexture, @NonNull ISurfaceTextureHost iSurfaceTextureHost) {
            this.f8039a = textureRenderView;
            this.f8040b = surfaceTexture;
        }

        @Nullable
        /* renamed from: a */
        public Surface m14413a() {
            SurfaceTexture surfaceTexture = this.f8040b;
            if (surfaceTexture == null) {
                return null;
            }
            return new Surface(surfaceTexture);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView.AbstractC5786b
        @TargetApi(16)
        public void bindToMediaPlayer(IMediaPlayer iMediaPlayer) {
            if (iMediaPlayer != null) {
                if (Build.VERSION.SDK_INT < 16 || !(iMediaPlayer instanceof ISurfaceTextureHolder)) {
                    iMediaPlayer.setSurface(m14413a());
                    return;
                }
                ISurfaceTextureHolder iSurfaceTextureHolder = (ISurfaceTextureHolder) iMediaPlayer;
                this.f8039a.f8038c.m14409a(false);
                SurfaceTexture surfaceTexture = iSurfaceTextureHolder.getSurfaceTexture();
                if (surfaceTexture != null) {
                    this.f8039a.setSurfaceTexture(surfaceTexture);
                    return;
                }
                iSurfaceTextureHolder.setSurfaceTexture(this.f8040b);
                iSurfaceTextureHolder.setSurfaceTextureHost(this.f8039a.f8038c);
            }
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView.AbstractC5786b
        @NonNull
        public IRenderView getRenderView() {
            return this.f8039a;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.ijkplayer.TextureRenderView$b */
    /* loaded from: classes2.dex */
    public static final class TextureView$SurfaceTextureListenerC2835b implements TextureView.SurfaceTextureListener, ISurfaceTextureHost {

        /* renamed from: b */
        public SurfaceTexture f8041b;

        /* renamed from: c */
        public boolean f8042c;

        /* renamed from: d */
        public int f8043d;

        /* renamed from: e */
        public int f8044e;

        /* renamed from: i */
        public WeakReference<TextureRenderView> f8048i;

        /* renamed from: f */
        public boolean f8045f = true;

        /* renamed from: g */
        public boolean f8046g = false;

        /* renamed from: h */
        public boolean f8047h = false;

        /* renamed from: j */
        public Map<IRenderView.AbstractC5785a, Object> f8049j = new ConcurrentHashMap();

        public TextureView$SurfaceTextureListenerC2835b(@NonNull TextureRenderView textureRenderView) {
            this.f8048i = new WeakReference<>(textureRenderView);
        }

        /* renamed from: b */
        public void m14407b(@NonNull IRenderView.AbstractC5785a aVar) {
            this.f8049j.remove(aVar);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            this.f8041b = surfaceTexture;
            this.f8042c = false;
            this.f8043d = 0;
            this.f8044e = 0;
            C2834a aVar = new C2834a(this.f8048i.get(), surfaceTexture, this);
            for (IRenderView.AbstractC5785a aVar2 : this.f8049j.keySet()) {
                aVar2.mo3187a(aVar, 0, 0);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f8041b = surfaceTexture;
            this.f8042c = false;
            this.f8043d = 0;
            this.f8044e = 0;
            C2834a aVar = new C2834a(this.f8048i.get(), surfaceTexture, this);
            for (IRenderView.AbstractC5785a aVar2 : this.f8049j.keySet()) {
                aVar2.mo3188a(aVar);
            }
            Log.d("TextureRenderView", "onSurfaceTextureDestroyed: destroy: " + this.f8045f);
            return this.f8045f;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            this.f8041b = surfaceTexture;
            this.f8042c = true;
            this.f8043d = i;
            this.f8044e = i2;
            C2834a aVar = new C2834a(this.f8048i.get(), surfaceTexture, this);
            for (IRenderView.AbstractC5785a aVar2 : this.f8049j.keySet()) {
                aVar2.mo3186a(aVar, 0, i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.tomato.ijk.media.player.ISurfaceTextureHost
        public void releaseSurfaceTexture(SurfaceTexture surfaceTexture) {
            if (surfaceTexture == null) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: null");
            } else if (this.f8047h) {
                if (surfaceTexture != this.f8041b) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                } else if (!this.f8045f) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): release detached SurfaceTexture");
                    surfaceTexture.release();
                } else {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): already released by TextureView");
                }
            } else if (this.f8046g) {
                if (surfaceTexture != this.f8041b) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                } else if (!this.f8045f) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): re-attach SurfaceTexture to TextureView");
                    m14409a(true);
                } else {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): will released by TextureView");
                }
            } else if (surfaceTexture != this.f8041b) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: release different SurfaceTexture");
                surfaceTexture.release();
            } else if (!this.f8045f) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: re-attach SurfaceTexture to TextureView");
                m14409a(true);
            } else {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: will released by TextureView");
            }
        }

        /* renamed from: a */
        public void m14409a(boolean z) {
            this.f8045f = z;
        }

        /* renamed from: b */
        public void m14408b() {
            Log.d("TextureRenderView", "willDetachFromWindow()");
            this.f8046g = true;
        }

        /* renamed from: a */
        public void m14410a(@NonNull IRenderView.AbstractC5785a aVar) {
            C2834a aVar2;
            this.f8049j.put(aVar, aVar);
            if (this.f8041b != null) {
                aVar2 = new C2834a(this.f8048i.get(), this.f8041b, this);
                aVar.mo3187a(aVar2, this.f8043d, this.f8044e);
            } else {
                aVar2 = null;
            }
            if (this.f8042c) {
                if (aVar2 == null) {
                    aVar2 = new C2834a(this.f8048i.get(), this.f8041b, this);
                }
                aVar.mo3186a(aVar2, 0, this.f8043d, this.f8044e);
            }
        }

        /* renamed from: a */
        public void m14412a() {
            Log.d("TextureRenderView", "didDetachFromWindow()");
            this.f8047h = true;
        }
    }

    public TextureRenderView(Context context) {
        super(context);
        m14415a(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    /* renamed from: b */
    public void mo3189b(IRenderView.AbstractC5785a aVar) {
        this.f8038c.m14407b(aVar);
    }

    public IRenderView.AbstractC5786b getSurfaceHolder() {
        return new C2834a(this, this.f8038c.f8041b, this.f8038c);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f8038c.m14408b();
        super.onDetachedFromWindow();
        this.f8038c.m14412a();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(TextureRenderView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextureRenderView.class.getName());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f8037b.m3183a(i, i2);
        setMeasuredDimension(this.f8037b.m3182b(), this.f8037b.m3185a());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setAspectRatio(int i) {
        this.f8037b.m3184a(i);
        requestLayout();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setVideoRotation(int i) {
        this.f8037b.m3181b(i);
        setRotation(i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setVideoSampleAspectRatio(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f8037b.m3180b(i, i2);
            requestLayout();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f8037b.m3179c(i, i2);
            requestLayout();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    public boolean shouldWaitForResize() {
        return false;
    }

    /* renamed from: a */
    public final void m14415a(Context context) {
        this.f8037b = new MeasureHelper(this);
        this.f8038c = new TextureView$SurfaceTextureListenerC2835b(this);
        setSurfaceTextureListener(this.f8038c);
    }

    public TextureRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14415a(context);
    }

    public TextureRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14415a(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p340f.IRenderView
    /* renamed from: a */
    public void mo3190a(IRenderView.AbstractC5785a aVar) {
        this.f8038c.m14410a(aVar);
    }
}
