package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.GL3DModel;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.animation.GLAnimation;
import com.autonavi.amap.mapcore.animation.GLTransformation;
import com.autonavi.amap.mapcore.interfaces.IInfoWindowManager;
import com.autonavi.amap.mapcore.interfaces.IMarker;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import com.autonavi.p231ae.gmap.GLMapState;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* renamed from: com.amap.api.a.a.cv */
/* loaded from: classes.dex */
public class PopupOverlay implements IOverlayDelegate, IInfoWindowAction, IInfoWindowManager {

    /* renamed from: H */
    private GLAnimation f9100H;

    /* renamed from: I */
    private GLAnimation f9101I;

    /* renamed from: a */
    IAMapDelegate f9104a;

    /* renamed from: c */
    C2008a f9106c;

    /* renamed from: f */
    InfoWindowDelegate f9109f;

    /* renamed from: g */
    private Context f9110g;

    /* renamed from: h */
    private BaseOverlayImp f9111h;

    /* renamed from: n */
    private FPoint f9117n;

    /* renamed from: r */
    private FloatBuffer f9121r;

    /* renamed from: u */
    private boolean f9124u;

    /* renamed from: v */
    private Bitmap f9125v;

    /* renamed from: w */
    private Bitmap f9126w;

    /* renamed from: z */
    private int f9129z;

    /* renamed from: i */
    private boolean f9112i = false;

    /* renamed from: j */
    private int f9113j = 0;

    /* renamed from: k */
    private int f9114k = 0;

    /* renamed from: l */
    private int f9115l = 0;

    /* renamed from: m */
    private int f9116m = 0;

    /* renamed from: o */
    private FloatBuffer f9118o = null;

    /* renamed from: q */
    private boolean f9120q = true;

    /* renamed from: s */
    private float f9122s = 0.5f;

    /* renamed from: t */
    private float f9123t = 1.0f;

    /* renamed from: x */
    private Rect f9127x = new Rect();

    /* renamed from: y */
    private float f9128y = 0.0f;

    /* renamed from: A */
    private boolean f9093A = true;

    /* renamed from: B */
    private Bitmap f9094B = null;

    /* renamed from: C */
    private Bitmap f9095C = null;

    /* renamed from: D */
    private Bitmap f9096D = null;

    /* renamed from: E */
    private Bitmap f9097E = null;

    /* renamed from: F */
    private boolean f9098F = false;

    /* renamed from: G */
    private boolean f9099G = false;

    /* renamed from: b */
    float[] f9105b = new float[12];

    /* renamed from: d */
    float[] f9107d = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: e */
    long f9108e = 0;

    /* renamed from: J */
    private boolean f9102J = false;

    /* renamed from: K */
    private boolean f9103K = true;

    /* renamed from: p */
    private String f9119p = getId();

    /* renamed from: r */
    private void m15730r() {
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() {
        return 0.0f;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowAnimation(Animation animation, Animation.AnimationListener animationListener) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowBackColor(int i) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowBackEnable(boolean z) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowBackScale(float f, float f2) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowMovingAnimation(Animation animation) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void startAnimation() {
    }

    /* renamed from: d */
    public boolean m15748d() {
        return this.f9093A;
    }

    /* renamed from: a */
    public void m15757a(boolean z) {
        this.f9093A = z;
    }

    /* renamed from: a */
    public synchronized void m15763a(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                this.f9094B = bitmap;
            }
        }
    }

    /* renamed from: c */
    private synchronized void m15750c(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
    }

    /* renamed from: d */
    private synchronized void m15747d(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                m15750c(this.f9095C);
                this.f9095C = bitmap;
            }
        }
    }

    /* renamed from: e */
    private synchronized void m15745e(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                m15750c(this.f9096D);
                this.f9096D = bitmap;
            }
        }
    }

    /* renamed from: f */
    private synchronized void m15743f(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                m15750c(this.f9097E);
                this.f9097E = bitmap;
            }
        }
    }

    /* renamed from: k */
    private synchronized Bitmap m15737k() {
        return this.f9094B;
    }

    /* renamed from: l */
    private synchronized Bitmap m15736l() {
        return this.f9096D;
    }

    public PopupOverlay(IAMapDelegate lmVar, Context context) {
        this.f9104a = null;
        this.f9110g = context;
        this.f9104a = lmVar;
    }

    /* renamed from: e */
    public int m15746e() {
        try {
            synchronized (this) {
                if (this.f9125v == null || this.f9125v.isRecycled()) {
                    return 0;
                }
                return this.f9125v.getWidth();
            }
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: f */
    public int m15744f() {
        try {
            if (this.f9125v == null || this.f9125v.isRecycled()) {
                return 0;
            }
            return this.f9125v.getHeight();
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() {
        if (this.f9119p == null) {
            this.f9119p = "PopupOverlay";
        }
        return this.f9119p;
    }

    /* renamed from: b */
    public synchronized void m15755b(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                if (this.f9125v == null || this.f9125v.hashCode() != bitmap.hashCode()) {
                    if (this.f9125v != null) {
                        if (this.f9094B == null && this.f9095C == null && this.f9096D == null && this.f9097E == null) {
                            m15750c(this.f9126w);
                            this.f9126w = this.f9125v;
                        } else if (!m15741g(this.f9125v)) {
                            m15750c(this.f9126w);
                            this.f9126w = this.f9125v;
                        }
                    }
                    this.f9099G = false;
                    this.f9125v = bitmap;
                }
            }
        }
    }

    /* renamed from: g */
    private boolean m15741g(Bitmap bitmap) {
        if (this.f9094B != null && bitmap.hashCode() == this.f9094B.hashCode()) {
            return true;
        }
        if (this.f9096D != null && bitmap.hashCode() == this.f9096D.hashCode()) {
            return true;
        }
        if (this.f9095C == null || bitmap.hashCode() != this.f9095C.hashCode()) {
            return this.f9097E != null && bitmap.hashCode() == this.f9097E.hashCode();
        }
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) {
        if (!this.f9120q && z) {
            this.f9124u = true;
        }
        this.f9120q = z;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() {
        return this.f9120q;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return equals(iOverlay) || iOverlay.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() {
        return super.hashCode();
    }

    /* renamed from: a */
    public boolean m15765a(int i, int i2) {
        Bitmap bitmap;
        GLMapState c = this.f9104a.mo13919c();
        if (this.f9117n == null || c == null) {
            return false;
        }
        IPoint obtain = IPoint.obtain();
        MapConfig mapConfig = this.f9104a.getMapConfig();
        if (!(mapConfig == null || c == null)) {
            FPoint obtain2 = FPoint.obtain();
            c.p20ToScreenPoint(mapConfig.getSX() + ((int) this.f9117n.x), mapConfig.getSY() + ((int) this.f9117n.y), obtain2);
            obtain.x = (int) obtain2.x;
            obtain.y = (int) obtain2.y;
            obtain2.recycle();
        }
        int e = m15746e();
        int f = m15744f();
        int i3 = (int) ((obtain.x + this.f9113j) - (e * this.f9122s));
        int i4 = (int) (obtain.y + this.f9114k + (f * (1.0f - this.f9123t)));
        obtain.recycle();
        if (i3 - e > i || i3 < (-e) * 2 || i4 < (-f) * 2 || i4 - f > i2 || (bitmap = this.f9125v) == null) {
            return false;
        }
        int width = bitmap.getWidth();
        int height = this.f9125v.getHeight();
        if (this.f9121r == null) {
            this.f9121r = C2044en.m15400a(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f});
        }
        int i5 = (int) ((1.0f - this.f9128y) * 0.5d * width);
        float[] fArr = this.f9105b;
        int i6 = i3 + i5;
        float f2 = i6;
        fArr[0] = f2;
        Rect rect = this.f9127x;
        rect.left = i6;
        int i7 = i2 - i4;
        float f3 = i7;
        fArr[1] = f3;
        fArr[2] = 0.0f;
        int i8 = i3 + width;
        float f4 = i8 - i5;
        fArr[3] = f4;
        fArr[4] = f3;
        rect.top = i4 - height;
        fArr[5] = 0.0f;
        fArr[6] = f4;
        rect.right = i8;
        float f5 = i7 + height;
        fArr[7] = f5;
        rect.bottom = i4;
        fArr[8] = 0.0f;
        fArr[9] = f2;
        fArr[10] = f5;
        fArr[11] = 0.0f;
        FloatBuffer floatBuffer = this.f9118o;
        if (floatBuffer == null) {
            this.f9118o = C2044en.m15400a(fArr);
        } else {
            this.f9118o = C2044en.m15399a(fArr, floatBuffer);
        }
        return true;
    }

    /* renamed from: g */
    public void m15742g() {
        this.f9106c = new C2008a("texture.glsl");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PopupOverlay.java */
    /* renamed from: com.amap.api.a.a.cv$a */
    /* loaded from: classes.dex */
    public static class C2008a extends GlShader {

        /* renamed from: a */
        int f9132a;

        /* renamed from: b */
        int f9133b;

        /* renamed from: c */
        int f9134c;

        C2008a(String str) {
            if (m15683a(str)) {
                this.f9132a = m15677c("aMVP");
                this.f9133b = m15680b("aVertex");
                this.f9134c = m15680b("aTextureCoord");
            }
        }
    }

    /* renamed from: a */
    private void m15764a(int i, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (floatBuffer != null && floatBuffer2 != null && i != 0) {
            if (this.f9106c == null) {
                m15742g();
            }
            this.f9106c.m15685a();
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            GLES20.glBlendColor(1.0f, 1.0f, 1.0f, 1.0f);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glEnableVertexAttribArray(this.f9106c.f9133b);
            GLES20.glVertexAttribPointer(this.f9106c.f9133b, 3, 5126, false, 12, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.f9106c.f9134c);
            GLES20.glVertexAttribPointer(this.f9106c.f9134c, 2, 5126, false, 8, (Buffer) floatBuffer2);
            GLES20.glUniformMatrix4fv(this.f9106c.f9132a, 1, false, this.f9107d, 0);
            GLES20.glDrawArrays(6, 0, 4);
            GLES20.glDisableVertexAttribArray(this.f9106c.f9133b);
            GLES20.glDisableVertexAttribArray(this.f9106c.f9134c);
            GLES20.glBindTexture(3553, 0);
            GLES20.glUseProgram(0);
            GLES20.glDisable(3042);
        }
    }

    /* renamed from: b */
    public void m15756b(int i, int i2) {
        if (this.f9120q && this.f9117n != null && this.f9125v != null) {
            m15740h();
            this.f9125v.isRecycled();
            if (!this.f9099G && !this.f9125v.isRecycled()) {
                try {
                    if (this.f9129z != 0) {
                        GLES20.glDeleteTextures(1, new int[]{this.f9129z}, 0);
                    } else {
                        this.f9129z = m15734n();
                    }
                    if (this.f9125v != null && !this.f9125v.isRecycled()) {
                        C2044en.m15390b(this.f9129z, this.f9125v, false);
                        this.f9099G = true;
                    }
                } catch (Throwable th) {
                    SDKLogHandler.m14807c(th, "PopupOverlay", "drawMarker");
                    th.printStackTrace();
                    return;
                }
            }
            m15735m();
            if (m15765a(i, i2)) {
                Matrix.setIdentityM(this.f9107d, 0);
                Matrix.orthoM(this.f9107d, 0, 0.0f, i, 0.0f, i2, 1.0f, -1.0f);
                m15764a(this.f9129z, this.f9118o, this.f9121r);
                if (this.f9124u) {
                    this.f9124u = false;
                    m15730r();
                }
            }
        }
    }

    /* renamed from: h */
    protected void m15740h() {
        long j;
        long j2;
        synchronized (this) {
            j = 100;
            if (this.f9109f != null) {
                if (this.f9111h instanceof MarkerDelegateImp) {
                    j2 = this.f9109f.m13723c((BasePointOverlay) new Marker((IMarker) this.f9111h));
                } else {
                    j2 = this.f9109f.m13723c(new GL3DModel((Gl3DModelImp) this.f9111h));
                }
                if (j2 <= 0) {
                    j = Long.MAX_VALUE;
                } else if (j2 > 100) {
                    j = j2;
                }
            } else {
                j = 0;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j3 = this.f9108e;
        if (currentTimeMillis - j3 > j) {
            if (j3 != 0) {
                try {
                    mo13748a(this.f9111h);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            this.f9108e = currentTimeMillis;
        }
    }

    /* renamed from: m */
    private void m15735m() {
        GLAnimation gLAnimation;
        if (this.f9103K || (gLAnimation = this.f9101I) == null || gLAnimation.hasEnded()) {
            GLAnimation gLAnimation2 = this.f9100H;
            if (gLAnimation2 == null || gLAnimation2.hasEnded()) {
                this.f9128y = 1.0f;
                this.f9102J = false;
                return;
            }
            this.f9103K = false;
            this.f9102J = true;
            this.f9113j = this.f9115l;
            this.f9114k = this.f9116m;
            GLTransformation gLTransformation = new GLTransformation();
            this.f9100H.getTransformation(AnimationUtils.currentAnimationTimeMillis(), gLTransformation);
            if (!Double.isNaN(gLTransformation.scaleX) && !Double.isNaN(gLTransformation.scaleY)) {
                this.f9128y = (float) gLTransformation.scaleX;
                return;
            }
            return;
        }
        this.f9102J = true;
        GLTransformation gLTransformation2 = new GLTransformation();
        this.f9101I.getTransformation(AnimationUtils.currentAnimationTimeMillis(), gLTransformation2);
        if (!Double.isNaN(gLTransformation2.scaleX) && !Double.isNaN(gLTransformation2.scaleY)) {
            this.f9128y = (float) gLTransformation2.scaleX;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowAppearAnimation(Animation animation) {
        GLAnimation gLAnimation = this.f9101I;
        if (gLAnimation == null || !gLAnimation.equals(animation.glAnimation)) {
            this.f9100H = animation.glAnimation;
            return;
        }
        try {
            this.f9100H = animation.glAnimation.clone();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PopupOverlay", "setInfoWindowDisappearAnimation");
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IInfoWindowManager
    public void setInfoWindowDisappearAnimation(Animation animation) {
        GLAnimation gLAnimation = this.f9100H;
        if (gLAnimation == null || !gLAnimation.equals(animation.glAnimation)) {
            this.f9101I = animation.glAnimation;
            return;
        }
        try {
            this.f9101I = animation.glAnimation.clone();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PopupOverlay", "setInfoWindowDisappearAnimation");
        }
    }

    /* renamed from: n */
    private int m15734n() {
        int[] iArr = {0};
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    /* renamed from: c */
    public void m15751c(int i, int i2) throws RemoteException {
        if (this.f9102J) {
            this.f9115l = i;
            this.f9116m = i2;
            return;
        }
        this.f9113j = i;
        this.f9114k = i2;
        this.f9115l = i;
        this.f9116m = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m15753b(boolean z) {
        if (z) {
            m15755b(m15737k());
        } else {
            m15755b(m15736l());
        }
    }

    /* renamed from: c */
    private void m15749c(final boolean z) {
        GLAnimation gLAnimation = this.f9101I;
        if (gLAnimation != null) {
            this.f9103K = false;
            this.f9102J = true;
            gLAnimation.startNow();
            this.f9101I.setAnimationListener(new Animation.AnimationListener() { // from class: com.amap.api.a.a.cv.1
                @Override // com.amap.api.maps.model.animation.Animation.AnimationListener
                public void onAnimationStart() {
                }

                @Override // com.amap.api.maps.model.animation.Animation.AnimationListener
                public void onAnimationEnd() {
                    if (PopupOverlay.this.f9100H != null) {
                        PopupOverlay.this.f9102J = true;
                        PopupOverlay.this.f9100H.startNow();
                        PopupOverlay.this.m15753b(z);
                    }
                }
            });
            return;
        }
        GLAnimation gLAnimation2 = this.f9100H;
        if (gLAnimation2 != null) {
            this.f9102J = true;
            gLAnimation2.startNow();
            m15753b(z);
            return;
        }
        m15753b(z);
    }

    /* renamed from: o */
    private void m15733o() {
        if (!this.f9093A || this.f9125v == null) {
            m15755b(m15736l());
        } else {
            m15749c(false);
        }
        m15757a(false);
    }

    /* renamed from: p */
    private void m15732p() {
        if (this.f9093A || this.f9125v == null) {
            m15755b(m15737k());
        } else {
            m15749c(true);
        }
        m15757a(true);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        if (this.f9112i) {
            try {
                remove();
                m15731q();
                if (this.f9121r != null) {
                    this.f9121r.clear();
                    this.f9121r = null;
                }
                if (this.f9118o != null) {
                    this.f9118o.clear();
                    this.f9118o = null;
                }
                this.f9117n = null;
                this.f9129z = 0;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "PopupOverlay", "realDestroy");
                th.printStackTrace();
            }
        }
    }

    /* renamed from: q */
    private synchronized void m15731q() {
        Bitmap bitmap;
        if (!(this.f9125v == null || (bitmap = this.f9125v) == null)) {
            bitmap.recycle();
            this.f9125v = null;
        }
        if (this.f9126w != null && !this.f9126w.isRecycled()) {
            this.f9126w.recycle();
            this.f9126w = null;
        }
        if (this.f9094B != null && !this.f9094B.isRecycled()) {
            this.f9094B.recycle();
        }
        if (this.f9095C != null && !this.f9095C.isRecycled()) {
            this.f9095C.recycle();
        }
        if (this.f9096D != null && !this.f9096D.isRecycled()) {
            this.f9096D.recycle();
        }
        if (this.f9097E != null && !this.f9097E.isRecycled()) {
            this.f9097E.recycle();
        }
    }

    /* renamed from: a */
    public void m15759a(FPoint fPoint) {
        this.f9117n = fPoint;
    }

    /* renamed from: i */
    public boolean m15739i() {
        return this.f9102J;
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: a */
    public synchronized void mo13748a(BaseOverlayImp klVar) throws RemoteException {
        if (klVar != null) {
            if (klVar.isInfoWindowEnable()) {
                if (this.f9111h != null && !this.f9111h.getId().equals(klVar.getId())) {
                    mo13745c_();
                }
                if (this.f9109f != null) {
                    this.f9111h = klVar;
                    klVar.mo13875a(true);
                    setVisible(true);
                    m15738j();
                }
                this.f9098F = true;
            }
        }
    }

    /* renamed from: j */
    protected void m15738j() {
        View b;
        View b2;
        try {
            if (this.f9111h instanceof MarkerDelegateImp) {
                Marker marker = new Marker((IMarker) this.f9111h);
                if (this.f9109f != null) {
                    Bitmap a = m15762a(this.f9109f.m13734a((BasePointOverlay) marker));
                    if (a == null && (b2 = this.f9109f.m13727b((BasePointOverlay) marker)) != null) {
                        if (b2.getBackground() == null) {
                            b2.setBackground(this.f9109f.m13718f());
                        }
                        a = m15762a(b2);
                    }
                    m15763a(a);
                    m15747d(m15762a(this.f9109f.m13733a(marker)));
                    m15745e(m15762a(this.f9109f.m13726b(marker)));
                    m15743f(m15762a(this.f9109f.m13722c(marker)));
                }
            } else if (this.f9109f != null) {
                GL3DModel gL3DModel = new GL3DModel((Gl3DModelImp) this.f9111h);
                Bitmap a2 = m15762a(this.f9109f.m13734a(gL3DModel));
                if (a2 == null && (b = this.f9109f.m13727b(gL3DModel)) != null) {
                    if (b.getBackground() == null) {
                        b.setBackground(this.f9109f.m13718f());
                    }
                    a2 = m15762a(b);
                }
                m15763a(a2);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "PopupOverlay", "getInfoWindow");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private Bitmap m15762a(View view) {
        Context context;
        if (view == null) {
            return null;
        }
        if ((view instanceof RelativeLayout) && (context = this.f9110g) != null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.addView(view);
            view = linearLayout;
        }
        view.setDrawingCacheEnabled(true);
        view.setDrawingCacheQuality(0);
        return C2044en.m15426a(view);
    }

    /* renamed from: s */
    private Rect m15729s() {
        return new Rect(this.f9127x.left, this.f9127x.top, this.f9127x.right, this.f9127x.top + m15727u());
    }

    /* renamed from: t */
    private Rect m15728t() {
        return new Rect(this.f9127x.left, this.f9127x.top, this.f9127x.right, this.f9127x.top + m15726v());
    }

    /* renamed from: u */
    private int m15727u() {
        Bitmap bitmap = this.f9094B;
        if (bitmap == null || bitmap.isRecycled()) {
            return 0;
        }
        return this.f9094B.getHeight();
    }

    /* renamed from: v */
    private int m15726v() {
        Bitmap bitmap = this.f9096D;
        if (bitmap == null || bitmap.isRecycled()) {
            return 0;
        }
        return this.f9096D.getHeight();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ba, code lost:
        r4 = (((r10.f9111h.mo13869i() + r10.f9111h.mo13871g()) + 2) + r2.height()) + r7.height();
        m15733o();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056 A[Catch: all -> 0x00f9, TryCatch #2 {Throwable -> 0x0135, blocks: (B:2:0x0000, B:10:0x0012, B:12:0x003d, B:54:0x00fc, B:56:0x0102, B:58:0x0106, B:60:0x010a, B:62:0x010e, B:64:0x0116, B:66:0x011a, B:3:0x0001, B:5:0x0006, B:8:0x0010, B:67:0x012d, B:68:0x0130, B:13:0x003e, B:15:0x0044, B:17:0x0048, B:19:0x004c, B:25:0x0056, B:27:0x0060, B:29:0x0066, B:30:0x0069, B:32:0x006b, B:34:0x0070, B:36:0x0076, B:38:0x0084, B:39:0x0093, B:40:0x00a2, B:48:0x00ba, B:49:0x00d8, B:50:0x00db, B:51:0x00e8, B:52:0x00f7), top: B:73:0x0000 }] */
    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo13746b() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.PopupOverlay.mo13746b():void");
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: a */
    public boolean mo13749a(MotionEvent motionEvent) {
        return this.f9120q && this.f9111h != null && this.f9098F && C2044en.m15428a(this.f9127x, (int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: c_ */
    public synchronized void mo13745c_() {
        setVisible(false);
        m15731q();
        this.f9098F = false;
    }

    @Override // com.amap.api.p213a.p214a.IInfoWindowAction
    /* renamed from: a */
    public void mo13747a(InfoWindowDelegate yVar) {
        synchronized (this) {
            this.f9109f = yVar;
        }
    }
}
