package com.tencent.liteav.txcvodplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.ijk.media.player.IMediaPlayer;
import com.tencent.ijk.media.player.ISurfaceTextureHolder;
import com.tencent.ijk.media.player.ISurfaceTextureHost;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.txcvodplayer.AbstractC12975a;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@TargetApi(14)
/* loaded from: classes5.dex */
public class TextureRenderView extends TextureView implements AbstractC12975a {
    private static final String TAG = "TextureRenderView";
    private C12981b mMeasureHelper;
    private TextureView$SurfaceTextureListenerC12974b mSurfaceCallback;

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public View getView() {
        return this;
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public boolean shouldWaitForResize() {
        return false;
    }

    public TextureRenderView(Context context) {
        super(context);
        initView(context);
    }

    public TextureRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public TextureRenderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    @TargetApi(21)
    public TextureRenderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initView(context);
    }

    private void initView(Context context) {
        this.mMeasureHelper = new C12981b(this);
        this.mSurfaceCallback = new TextureView$SurfaceTextureListenerC12974b(this);
        setSurfaceTextureListener(this.mSurfaceCallback);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        try {
            this.mSurfaceCallback.m27687a();
            super.onDetachedFromWindow();
            this.mSurfaceCallback.m27682b();
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mMeasureHelper.m27646a(i, i2);
            requestLayout();
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setVideoSampleAspectRatio(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.mMeasureHelper.m27643b(i, i2);
            requestLayout();
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setVideoRotation(int i) {
        this.mMeasureHelper.m27647a(i);
        setRotation(i);
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void setAspectRatio(int i) {
        this.mMeasureHelper.m27644b(i);
        requestLayout();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.mMeasureHelper.m27642c(i, i2);
        setMeasuredDimension(this.mMeasureHelper.m27648a(), this.mMeasureHelper.m27645b());
    }

    public AbstractC12975a.AbstractC12977b getSurfaceHolder() {
        return new C12973a(this, this.mSurfaceCallback.f45355a, this.mSurfaceCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.txcvodplayer.TextureRenderView$a */
    /* loaded from: classes5.dex */
    public static final class C12973a implements AbstractC12975a.AbstractC12977b {

        /* renamed from: a */
        private TextureRenderView f45351a;

        /* renamed from: b */
        private SurfaceTexture f45352b;

        /* renamed from: c */
        private ISurfaceTextureHost f45353c;

        /* renamed from: d */
        private Surface f45354d;

        public C12973a(@AbstractC0208af TextureRenderView textureRenderView, @AbstractC0209ag SurfaceTexture surfaceTexture, @AbstractC0208af ISurfaceTextureHost iSurfaceTextureHost) {
            this.f45351a = textureRenderView;
            this.f45352b = surfaceTexture;
            this.f45353c = iSurfaceTextureHost;
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12977b
        @TargetApi(16)
        /* renamed from: a */
        public void mo27670a(IMediaPlayer iMediaPlayer) {
            if (iMediaPlayer != null) {
                if (Build.VERSION.SDK_INT < 16 || !(iMediaPlayer instanceof ISurfaceTextureHolder)) {
                    this.f45354d = m27688b();
                    iMediaPlayer.setSurface(this.f45354d);
                    return;
                }
                ISurfaceTextureHolder iSurfaceTextureHolder = (ISurfaceTextureHolder) iMediaPlayer;
                this.f45351a.mSurfaceCallback.m27683a(false);
                if (this.f45351a.getSurfaceTexture() != null) {
                    this.f45352b = this.f45351a.getSurfaceTexture();
                }
                try {
                    SurfaceTexture surfaceTexture = iSurfaceTextureHolder.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        this.f45351a.setSurfaceTexture(surfaceTexture);
                        this.f45351a.mSurfaceCallback.m27686a(surfaceTexture);
                    } else {
                        if (this.f45354d != null) {
                            iMediaPlayer.setSurface(this.f45354d);
                        }
                        iSurfaceTextureHolder.setSurfaceTexture(this.f45352b);
                        iSurfaceTextureHolder.setSurfaceTextureHost(this.f45351a.mSurfaceCallback);
                    }
                    this.f45354d = iMediaPlayer.getSurface();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a.AbstractC12977b
        @AbstractC0208af
        /* renamed from: a */
        public AbstractC12975a mo27672a() {
            return this.f45351a;
        }

        @AbstractC0209ag
        /* renamed from: b */
        public Surface m27688b() {
            SurfaceTexture surfaceTexture = this.f45352b;
            if (surfaceTexture == null) {
                return null;
            }
            if (this.f45354d == null) {
                this.f45354d = new Surface(surfaceTexture);
            }
            return this.f45354d;
        }
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void addRenderCallback(AbstractC12975a.AbstractC12976a aVar) {
        this.mSurfaceCallback.m27684a(aVar);
    }

    @Override // com.tencent.liteav.txcvodplayer.AbstractC12975a
    public void removeRenderCallback(AbstractC12975a.AbstractC12976a aVar) {
        this.mSurfaceCallback.m27681b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.txcvodplayer.TextureRenderView$b */
    /* loaded from: classes5.dex */
    public static final class TextureView$SurfaceTextureListenerC12974b implements TextureView.SurfaceTextureListener, ISurfaceTextureHost {

        /* renamed from: a */
        private SurfaceTexture f45355a;

        /* renamed from: b */
        private boolean f45356b;

        /* renamed from: c */
        private int f45357c;

        /* renamed from: d */
        private int f45358d;

        /* renamed from: h */
        private WeakReference<TextureRenderView> f45362h;

        /* renamed from: e */
        private boolean f45359e = true;

        /* renamed from: f */
        private boolean f45360f = false;

        /* renamed from: g */
        private boolean f45361g = false;

        /* renamed from: i */
        private Map<AbstractC12975a.AbstractC12976a, Object> f45363i = new ConcurrentHashMap();

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        public TextureView$SurfaceTextureListenerC12974b(@AbstractC0208af TextureRenderView textureRenderView) {
            this.f45362h = new WeakReference<>(textureRenderView);
        }

        /* renamed from: a */
        public void m27683a(boolean z) {
            this.f45359e = z;
        }

        /* renamed from: a */
        public void m27686a(SurfaceTexture surfaceTexture) {
            this.f45355a = surfaceTexture;
        }

        /* renamed from: a */
        public void m27684a(@AbstractC0208af AbstractC12975a.AbstractC12976a aVar) {
            C12973a aVar2;
            this.f45363i.put(aVar, aVar);
            if (this.f45355a != null) {
                aVar2 = new C12973a(this.f45362h.get(), this.f45355a, this);
                aVar.mo27678a(aVar2, this.f45357c, this.f45358d);
            } else {
                aVar2 = null;
            }
            if (this.f45356b) {
                if (aVar2 == null) {
                    aVar2 = new C12973a(this.f45362h.get(), this.f45355a, this);
                }
                aVar.mo27677a(aVar2, 0, this.f45357c, this.f45358d);
            }
        }

        /* renamed from: b */
        public void m27681b(@AbstractC0208af AbstractC12975a.AbstractC12976a aVar) {
            this.f45363i.remove(aVar);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            this.f45355a = surfaceTexture;
            this.f45356b = false;
            this.f45357c = 0;
            this.f45358d = 0;
            C12973a aVar = new C12973a(this.f45362h.get(), surfaceTexture, this);
            for (AbstractC12975a.AbstractC12976a aVar2 : this.f45363i.keySet()) {
                aVar2.mo27678a(aVar, 0, 0);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            this.f45355a = surfaceTexture;
            this.f45356b = true;
            this.f45357c = i;
            this.f45358d = i2;
            C12973a aVar = new C12973a(this.f45362h.get(), surfaceTexture, this);
            for (AbstractC12975a.AbstractC12976a aVar2 : this.f45363i.keySet()) {
                aVar2.mo27677a(aVar, 0, i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f45355a = surfaceTexture;
            this.f45356b = false;
            this.f45357c = 0;
            this.f45358d = 0;
            C12973a aVar = new C12973a(this.f45362h.get(), surfaceTexture, this);
            for (AbstractC12975a.AbstractC12976a aVar2 : this.f45363i.keySet()) {
                aVar2.mo27679a(aVar);
            }
            TXCLog.m29917d(TextureRenderView.TAG, "onSurfaceTextureDestroyed: destroy: " + this.f45359e);
            return this.f45359e;
        }

        @Override // com.tencent.ijk.media.player.ISurfaceTextureHost
        public void releaseSurfaceTexture(SurfaceTexture surfaceTexture) {
            if (surfaceTexture == null) {
                TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: null");
            } else if (this.f45361g) {
                if (surfaceTexture != this.f45355a) {
                    TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: didDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                } else if (!this.f45359e) {
                    TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: didDetachFromWindow(): release detached SurfaceTexture");
                    surfaceTexture.release();
                } else {
                    TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: didDetachFromWindow(): already released by TextureView");
                }
            } else if (this.f45360f) {
                if (surfaceTexture != this.f45355a) {
                    TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: willDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                } else if (!this.f45359e) {
                    TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: willDetachFromWindow(): re-attach SurfaceTexture to TextureView");
                    m27683a(true);
                } else {
                    TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: willDetachFromWindow(): will released by TextureView");
                }
            } else if (surfaceTexture != this.f45355a) {
                TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: alive: release different SurfaceTexture");
                surfaceTexture.release();
            } else if (!this.f45359e) {
                TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: alive: re-attach SurfaceTexture to TextureView");
                m27683a(true);
            } else {
                TXCLog.m29917d(TextureRenderView.TAG, "releaseSurfaceTexture: alive: will released by TextureView");
            }
        }

        /* renamed from: a */
        public void m27687a() {
            TXCLog.m29917d(TextureRenderView.TAG, "willDetachFromWindow()");
            this.f45360f = true;
        }

        /* renamed from: b */
        public void m27682b() {
            TXCLog.m29917d(TextureRenderView.TAG, "didDetachFromWindow()");
            this.f45361g = true;
        }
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
}
