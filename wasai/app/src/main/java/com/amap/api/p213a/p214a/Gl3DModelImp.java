package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.RemoteException;
import android.view.animation.AnimationUtils;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.GL3DModelOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.animation.Animation;
import com.amap.api.p213a.p214a.GlShaderManager;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.animation.GLAnimation;
import com.autonavi.amap.mapcore.animation.GLAnimationSet;
import com.autonavi.amap.mapcore.animation.GLTransformation;
import com.autonavi.amap.mapcore.animation.GLTranslateAnimation;
import com.autonavi.amap.mapcore.interfaces.IglModel;
import com.autonavi.p231ae.gmap.GLMapState;
import java.util.List;

/* renamed from: com.amap.api.a.a.bz */
/* loaded from: classes.dex */
public class Gl3DModelImp extends BaseOverlayImp implements IglModel {

    /* renamed from: H */
    private String f8822H;

    /* renamed from: I */
    private String f8823I;

    /* renamed from: a */
    float[] f8825a;

    /* renamed from: b */
    float[] f8826b;

    /* renamed from: f */
    private String f8830f;

    /* renamed from: h */
    private GlModelCore f8832h;

    /* renamed from: i */
    private BitmapDescriptor f8833i;

    /* renamed from: j */
    private IAMapDelegate f8834j;

    /* renamed from: k */
    private int f8835k;

    /* renamed from: l */
    private int f8836l;

    /* renamed from: m */
    private LatLng f8837m;

    /* renamed from: n */
    private GLAnimation f8838n;

    /* renamed from: q */
    private Bitmap f8841q;

    /* renamed from: r */
    private GlShaderManager.C2013b f8842r;

    /* renamed from: s */
    private float f8843s;

    /* renamed from: t */
    private Object f8844t;

    /* renamed from: y */
    private Gl3dModelManager f8849y;

    /* renamed from: z */
    private int f8850z;

    /* renamed from: e */
    private boolean f8829e = true;

    /* renamed from: g */
    private float[] f8831g = new float[16];

    /* renamed from: o */
    private boolean f8839o = true;

    /* renamed from: p */
    private boolean f8840p = true;

    /* renamed from: u */
    private float f8845u = 18.0f;

    /* renamed from: v */
    private float f8846v = -1.0f;

    /* renamed from: w */
    private float f8847w = 0.0f;

    /* renamed from: x */
    private boolean f8848x = false;

    /* renamed from: A */
    private boolean f8815A = false;

    /* renamed from: B */
    private boolean f8816B = false;

    /* renamed from: C */
    private FPoint f8817C = FPoint.obtain();

    /* renamed from: c */
    Rect f8827c = new Rect(0, 0, 0, 0);

    /* renamed from: D */
    private int f8818D = 0;

    /* renamed from: E */
    private int f8819E = 0;

    /* renamed from: F */
    private float f8820F = 0.5f;

    /* renamed from: G */
    private float f8821G = 0.5f;

    /* renamed from: d */
    float f8828d = 1.0f;

    /* renamed from: J */
    private float f8824J = -1.0f;

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: c */
    public LatLng mo13873c() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: f */
    public int mo13872f() {
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: g */
    public int mo13871g() {
        return 0;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public float getRotateAngle() {
        return 0.0f;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    public boolean isInfoWindowEnable() {
        return true;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: j */
    public boolean mo13868j() {
        return false;
    }

    public Gl3DModelImp(Gl3dModelManager lhVar, GL3DModelOptions gL3DModelOptions, IAMapDelegate lmVar) {
        boolean z = true;
        this.f8825a = new float[16];
        this.f8826b = new float[16];
        if (gL3DModelOptions != null && lmVar != null) {
            this.f8849y = lhVar;
            this.f8834j = lmVar;
            this.f8833i = gL3DModelOptions.getBitmapDescriptor();
            List<Float> textrue = gL3DModelOptions.getTextrue();
            List<Float> vertext = gL3DModelOptions.getVertext();
            this.f8837m = gL3DModelOptions.getLatLng();
            this.f8843s = gL3DModelOptions.getAngle();
            setModelFixedLength(gL3DModelOptions.getModelFixedLength());
            if (this.f8837m != null) {
                IPoint obtain = IPoint.obtain();
                GLMapState.lonlat2Geo(this.f8837m.longitude, this.f8837m.latitude, obtain);
                this.f8835k = obtain.x;
                this.f8836l = obtain.y;
            }
            if (!(textrue == null || textrue.size() <= 0 || vertext == null)) {
                if ((vertext.size() > 0) && (this.f8833i == null ? false : z)) {
                    this.f8832h = new GlModelCore(vertext, textrue);
                    this.f8832h.m13994a(this.f8843s);
                }
            }
            this.f8825a = new float[16];
            this.f8826b = new float[4];
        }
    }

    /* renamed from: a */
    public void m15912a() {
        try {
            if (this.f8832h != null) {
                if (this.f8842r == null) {
                    this.f8842r = (GlShaderManager.C2013b) this.f8834j.mo13884u(5);
                }
                if (this.f8846v == -1.0f) {
                    this.f8846v = this.f8834j.mo13882v((int) this.f8845u);
                }
                if (this.f8829e) {
                    this.f8850z = m15911a(this.f8833i.getBitmap());
                    this.f8832h.m13993a(this.f8850z);
                    this.f8829e = false;
                }
                m15904o();
                float sx = this.f8835k - this.f8834j.getMapConfig().getSX();
                this.f8817C.x = sx;
                float sy = this.f8836l - this.f8834j.getMapConfig().getSY();
                this.f8817C.y = sy;
                Matrix.setIdentityM(this.f8831g, 0);
                Matrix.multiplyMM(this.f8831g, 0, this.f8834j.getProjectionMatrix(), 0, this.f8834j.getViewMatrix(), 0);
                Matrix.translateM(this.f8831g, 0, sx, sy, 0.0f);
                if (this.f8848x) {
                    this.f8828d = m15905n();
                } else {
                    this.f8828d = m15906m();
                }
                Matrix.scaleM(this.f8831g, 0, this.f8828d, this.f8828d, this.f8828d);
                this.f8832h.m13992a(this.f8842r, this.f8831g);
                if (this.f8816B) {
                    this.f8834j.mo13897j();
                    this.f8816B = false;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: m */
    private float m15906m() {
        float mapPerPixelUnitLength = this.f8834j.getMapConfig().getMapPerPixelUnitLength();
        if (this.f8834j.getMapConfig().getSZ() < this.f8845u) {
            return mapPerPixelUnitLength / this.f8846v;
        }
        this.f8824J = mapPerPixelUnitLength;
        return mapPerPixelUnitLength / this.f8824J;
    }

    /* renamed from: n */
    private float m15905n() {
        return (this.f8834j.getMapConfig().getMapPerPixelUnitLength() * this.f8847w) / this.f8832h.m13995a();
    }

    /* renamed from: a */
    private int m15911a(Bitmap bitmap) {
        if (bitmap != null) {
            this.f8841q = bitmap;
        }
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, this.f8841q, 0);
        return iArr[0];
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setPosition(LatLng latLng) {
        if (latLng != null) {
            this.f8837m = latLng;
            IPoint obtain = IPoint.obtain();
            GLMapState.lonlat2Geo(latLng.longitude, latLng.latitude, obtain);
            this.f8835k = obtain.x;
            this.f8836l = obtain.y;
            obtain.recycle();
        }
        this.f8816B = true;
        this.f8834j.requestRender();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setRotateAngle(float f) {
        this.f8843s = f;
        if (this.f8832h != null) {
            this.f8832h.m13994a(this.f8843s - this.f8834j.getMapConfig().getSR());
        }
        this.f8816B = true;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public LatLng getPosition() {
        return this.f8837m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setAnimation(Animation animation) {
        if (animation != null) {
            this.f8838n = animation.glAnimation;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean startAnimation() {
        GLAnimation gLAnimation = this.f8838n;
        if (gLAnimation != null) {
            if (gLAnimation instanceof GLAnimationSet) {
                GLAnimationSet gLAnimationSet = (GLAnimationSet) gLAnimation;
                for (GLAnimation gLAnimation2 : gLAnimationSet.getAnimations()) {
                    m15910a(gLAnimation2);
                    gLAnimation2.setDuration(gLAnimationSet.getDuration());
                }
            } else {
                m15910a(gLAnimation);
            }
            this.f8839o = false;
            this.f8838n.start();
        }
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean remove() {
        IAMapDelegate lmVar = this.f8834j;
        if (lmVar == null) {
            return true;
        }
        lmVar.mo13921b(this.f8830f);
        return true;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setVisible(boolean z) {
        this.f8840p = z;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public boolean isVisible() {
        return this.f8840p;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setObject(Object obj) {
        this.f8844t = obj;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public Object getObject() {
        return this.f8844t;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setZoomLimit(float f) {
        this.f8845u = f;
        this.f8846v = this.f8834j.mo13882v((int) this.f8845u);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void destroy() {
        Bitmap bitmap = this.f8841q;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f8849y.m14021a(this.f8850z);
        this.f8832h.m13990c();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setGeoPoint(IPoint iPoint) {
        if (iPoint != null) {
            this.f8835k = iPoint.x;
            this.f8836l = iPoint.y;
            DPoint obtain = DPoint.obtain();
            GLMapState.geo2LonLat(this.f8835k, this.f8836l, obtain);
            this.f8837m = new LatLng(obtain.f12348y, obtain.f12347x, false);
            obtain.recycle();
        }
        this.f8834j.requestRender();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void showInfoWindow() {
        try {
            this.f8834j.mo13940a(this);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m15910a(GLAnimation gLAnimation) {
        if (gLAnimation instanceof GLTranslateAnimation) {
            GLTranslateAnimation gLTranslateAnimation = (GLTranslateAnimation) gLAnimation;
            gLTranslateAnimation.mFromXDelta = this.f8835k;
            gLTranslateAnimation.mFromYDelta = this.f8836l;
            IPoint obtain = IPoint.obtain();
            GLMapState.lonlat2Geo(gLTranslateAnimation.mToXDelta, gLTranslateAnimation.mToYDelta, obtain);
            gLTranslateAnimation.mToXDelta = obtain.x;
            gLTranslateAnimation.mToYDelta = obtain.y;
            obtain.recycle();
        }
    }

    /* renamed from: o */
    private void m15904o() {
        GLAnimation gLAnimation;
        if (this.f8839o || (gLAnimation = this.f8838n) == null || gLAnimation.hasEnded()) {
            this.f8839o = true;
            return;
        }
        m15903p();
        GLTransformation gLTransformation = new GLTransformation();
        this.f8838n.getTransformation(AnimationUtils.currentAnimationTimeMillis(), gLTransformation);
        if (!Double.isNaN(gLTransformation.f12354x) && !Double.isNaN(gLTransformation.f12355y)) {
            double d = gLTransformation.f12354x;
            double d2 = gLTransformation.f12355y;
            this.f8835k = (int) d;
            this.f8836l = (int) d2;
        }
    }

    /* renamed from: p */
    private void m15903p() {
        IAMapDelegate lmVar = this.f8834j;
        if (lmVar != null) {
            lmVar.setRunLowFrame(false);
        }
    }

    /* renamed from: a */
    public void m15909a(String str) {
        this.f8830f = str;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: b */
    public FPoint mo13874b() {
        return this.f8817C;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: a */
    public void mo13875a(boolean z) {
        this.f8815A = z;
        this.f8816B = true;
    }

    /* renamed from: d */
    public int m15908d() {
        return (int) ((this.f8832h.m13991b() * this.f8828d) / this.f8834j.getMapConfig().getMapPerPixelUnitLength());
    }

    /* renamed from: e */
    public int m15907e() {
        return (int) ((this.f8832h.m13995a() * this.f8828d) / this.f8834j.getMapConfig().getMapPerPixelUnitLength());
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: h */
    public int mo13870h() {
        return this.f8818D;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: i */
    public int mo13869i() {
        return this.f8819E;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getId() {
        return this.f8830f;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: k */
    public boolean mo13867k() {
        return this.f8834j.getMapConfig().getGeoRectangle().contains(this.f8835k, this.f8836l);
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setTitle(String str) {
        this.f8823I = str;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setSnippet(String str) {
        this.f8822H = str;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IglModel
    public void setModelFixedLength(int i) {
        if (i > 0) {
            this.f8847w = i;
            this.f8848x = true;
            return;
        }
        this.f8847w = 0.0f;
        this.f8848x = false;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getTitle() {
        return this.f8823I;
    }

    @Override // com.amap.api.p213a.p214a.BaseOverlayImp, com.autonavi.amap.mapcore.interfaces.IglModel
    public String getSnippet() {
        return this.f8822H;
    }

    @Override // com.amap.api.p213a.p214a.InfoWindowCalculate
    /* renamed from: l */
    public Rect mo13866l() {
        try {
            GLMapState c = this.f8834j.mo13919c();
            int d = m15908d();
            int e = m15907e();
            FPoint obtain = FPoint.obtain();
            c.p20ToScreenPoint(this.f8835k, this.f8836l, obtain);
            Matrix.setIdentityM(this.f8825a, 0);
            Matrix.rotateM(this.f8825a, 0, -this.f8843s, 0.0f, 0.0f, 1.0f);
            Matrix.rotateM(this.f8825a, 0, this.f8834j.getMapConfig().getSC(), 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(this.f8825a, 0, this.f8834j.getMapConfig().getSR(), 0.0f, 0.0f, 1.0f);
            float[] fArr = new float[4];
            float f = -d;
            this.f8826b[0] = this.f8820F * f;
            float f2 = e;
            this.f8826b[1] = this.f8821G * f2;
            this.f8826b[2] = 0.0f;
            this.f8826b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8825a, 0, this.f8826b, 0);
            this.f8827c.set((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]), (int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            float f3 = d;
            this.f8826b[0] = (1.0f - this.f8820F) * f3;
            this.f8826b[1] = f2 * this.f8821G;
            this.f8826b[2] = 0.0f;
            this.f8826b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8825a, 0, this.f8826b, 0);
            this.f8827c.union((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            this.f8826b[0] = f3 * (1.0f - this.f8820F);
            float f4 = -e;
            this.f8826b[1] = (1.0f - this.f8821G) * f4;
            this.f8826b[2] = 0.0f;
            this.f8826b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8825a, 0, this.f8826b, 0);
            this.f8827c.union((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            this.f8826b[0] = f * this.f8820F;
            this.f8826b[1] = f4 * (1.0f - this.f8821G);
            this.f8826b[2] = 0.0f;
            this.f8826b[3] = 1.0f;
            Matrix.multiplyMV(fArr, 0, this.f8825a, 0, this.f8826b, 0);
            this.f8827c.union((int) (obtain.x + fArr[0]), (int) (obtain.y - fArr[1]));
            this.f8818D = this.f8827c.centerX() - ((int) obtain.x);
            this.f8819E = this.f8827c.top - ((int) obtain.y);
            obtain.recycle();
            return this.f8827c;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MarkerDelegateImp", "getRect");
            th.printStackTrace();
            return new Rect(0, 0, 0, 0);
        }
    }
}
