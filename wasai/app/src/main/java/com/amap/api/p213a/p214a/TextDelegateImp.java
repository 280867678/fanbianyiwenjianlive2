package com.amap.api.p213a.p214a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.TextOptions;
import com.autonavi.amap.mapcore.FPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.Rectangle;
import com.autonavi.amap.mapcore.interfaces.IOverlayImage;
import com.autonavi.p231ae.gmap.GLMapState;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.cw */
/* loaded from: classes.dex */
public class TextDelegateImp implements AbstractC2003cn {

    /* renamed from: a */
    private static int f9135a;

    /* renamed from: A */
    private int f9136A;

    /* renamed from: g */
    private int f9147g;

    /* renamed from: h */
    private BitmapDescriptor f9148h;

    /* renamed from: i */
    private int f9149i;

    /* renamed from: j */
    private int f9150j;

    /* renamed from: k */
    private String f9151k;

    /* renamed from: l */
    private LatLng f9152l;

    /* renamed from: o */
    private boolean f9155o;

    /* renamed from: p */
    private MapOverlayImageView f9156p;

    /* renamed from: q */
    private Object f9157q;

    /* renamed from: r */
    private String f9158r;

    /* renamed from: s */
    private int f9159s;

    /* renamed from: t */
    private int f9160t;

    /* renamed from: u */
    private int f9161u;

    /* renamed from: v */
    private Typeface f9162v;

    /* renamed from: w */
    private float f9163w;

    /* renamed from: z */
    private int f9166z;

    /* renamed from: b */
    private float f9142b = 0.0f;

    /* renamed from: c */
    private float f9143c = 0.0f;

    /* renamed from: d */
    private int f9144d = 4;

    /* renamed from: e */
    private int f9145e = 32;

    /* renamed from: f */
    private FPoint f9146f = FPoint.obtain();

    /* renamed from: m */
    private float f9153m = 0.5f;

    /* renamed from: n */
    private float f9154n = 1.0f;

    /* renamed from: x */
    private Rect f9164x = new Rect();

    /* renamed from: y */
    private Paint f9165y = new Paint();

    /* renamed from: B */
    private boolean f9137B = false;

    /* renamed from: C */
    private List<OverlayTextureItem> f9138C = new ArrayList();

    /* renamed from: D */
    private boolean f9139D = false;

    /* renamed from: E */
    private boolean f9140E = false;

    /* renamed from: F */
    private float[] f9141F = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: a */
    public boolean mo15725a() {
        return true;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate, com.autonavi.amap.mapcore.interfaces.IMarker
    public boolean isInfoWindowShown() {
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: l */
    public Rect mo15708l() {
        return null;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setAnchor(float f, float f2) {
    }

    /* renamed from: a */
    private static String m15721a(String str) {
        f9135a++;
        return str + f9135a;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setRotateAngle(float f) {
        this.f9143c = f;
        this.f9142b = (((-f) % 360.0f) + 360.0f) % 360.0f;
        m15713f();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void destroy(boolean z) {
        try {
            this.f9139D = true;
            if (z) {
                remove();
            }
            if (this.f9138C != null && this.f9138C.size() > 0) {
                for (int i = 0; i < this.f9138C.size(); i++) {
                    OverlayTextureItem dVar = this.f9138C.get(i);
                    if (!(dVar == null || this.f9156p == null)) {
                        this.f9156p.m13855a(dVar);
                        if (this.f9156p.m13842d() != null) {
                            this.f9156p.m13842d().mo13916c(dVar.m15652j());
                        }
                    }
                }
                this.f9138C.clear();
            }
            if (this.f9148h != null) {
                this.f9148h.recycle();
                this.f9148h = null;
            }
            this.f9152l = null;
            this.f9157q = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TextDelegateImp", "destroy");
            th.printStackTrace();
            Log.d("destroy erro", "TextDelegateImp destroy");
        }
    }

    public TextDelegateImp(TextOptions textOptions, MapOverlayImageView lsVar) throws RemoteException {
        this.f9155o = true;
        this.f9156p = lsVar;
        if (textOptions.getPosition() != null) {
            this.f9152l = textOptions.getPosition();
        }
        setAlign(textOptions.getAlignX(), textOptions.getAlignY());
        this.f9155o = textOptions.isVisible();
        this.f9158r = textOptions.getText();
        this.f9159s = textOptions.getBackgroundColor();
        this.f9160t = textOptions.getFontColor();
        this.f9161u = textOptions.getFontSize();
        this.f9157q = textOptions.getObject();
        this.f9163w = textOptions.getZIndex();
        this.f9162v = textOptions.getTypeface();
        this.f9151k = getId();
        setRotateAngle(textOptions.getRotate());
        m15716c();
        m15719b();
    }

    /* renamed from: c */
    private void m15716c() {
        String str = this.f9158r;
        if (str != null && str.trim().length() > 0) {
            try {
                this.f9165y.setTypeface(this.f9162v);
                this.f9165y.setSubpixelText(true);
                this.f9165y.setAntiAlias(true);
                this.f9165y.setStrokeWidth(5.0f);
                this.f9165y.setStrokeCap(Paint.Cap.ROUND);
                this.f9165y.setTextSize(this.f9161u);
                this.f9165y.setTextAlign(Paint.Align.CENTER);
                this.f9165y.setColor(this.f9160t);
                Paint.FontMetrics fontMetrics = this.f9165y.getFontMetrics();
                int i = (int) (fontMetrics.descent - fontMetrics.ascent);
                int i2 = (int) (((i - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
                this.f9165y.getTextBounds(this.f9158r, 0, this.f9158r.length(), this.f9164x);
                Bitmap createBitmap = Bitmap.createBitmap(this.f9164x.width() + 6, i, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(this.f9159s);
                canvas.drawText(this.f9158r, this.f9164x.centerX() + 3, i2, this.f9165y);
                this.f9148h = BitmapDescriptorFactory.fromBitmap(createBitmap);
                this.f9149i = this.f9148h.getWidth();
                this.f9150j = this.f9148h.getHeight();
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "TextDelegateImp", "initBitmap");
            }
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public synchronized boolean remove() {
        m15713f();
        this.f9155o = false;
        return this.f9156p.m13856a(this);
    }

    /* renamed from: f */
    private void m15713f() {
        if (this.f9156p.m13842d() != null) {
            this.f9156p.m13842d().setRunLowFrame(false);
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public LatLng getPosition() {
        return this.f9152l;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public String getId() {
        if (this.f9151k == null) {
            this.f9151k = m15721a("Text");
        }
        return this.f9151k;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setPosition(LatLng latLng) {
        this.f9152l = latLng;
        m15719b();
        m15713f();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setVisible(boolean z) {
        if (this.f9155o != z) {
            this.f9155o = z;
            m15713f();
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean isVisible() {
        return this.f9155o;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setZIndex(float f) {
        this.f9163w = f;
        this.f9156p.m13838g();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getZIndex() {
        return this.f9163w;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorU() {
        return this.f9153m;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getAnchorV() {
        return this.f9154n;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public boolean equalsRemote(IOverlayImage iOverlayImage) throws RemoteException {
        return equals(iOverlayImage) || iOverlayImage.getId().equals(getId());
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public int hashCodeRemote() {
        return super.hashCode();
    }

    /* renamed from: b */
    public boolean m15719b() {
        if (this.f9152l == null) {
            return false;
        }
        IPoint obtain = IPoint.obtain();
        GLMapState.lonlat2Geo(this.f9152l.longitude, this.f9152l.latitude, obtain);
        this.f9166z = obtain.x;
        this.f9136A = obtain.y;
        this.f9156p.m13842d().mo13955a(this.f9152l.latitude, this.f9152l.longitude, this.f9146f);
        obtain.recycle();
        return true;
    }

    /* renamed from: b */
    private void m15718b(IAMapDelegate lmVar, float[] fArr, int i, float f) throws RemoteException {
        float f2 = this.f9149i * f;
        float f3 = f * this.f9150j;
        float f4 = this.f9146f.x;
        float f5 = this.f9146f.y;
        float sc = lmVar.getMapConfig().getSC();
        float[] fArr2 = this.f9141F;
        float f6 = this.f9153m;
        fArr2[0] = f4 - (f2 * f6);
        float f7 = this.f9154n;
        fArr2[1] = ((1.0f - f7) * f3) + f5;
        fArr2[2] = f4;
        fArr2[3] = f5;
        float f8 = this.f9142b;
        fArr2[6] = f8;
        fArr2[7] = sc;
        fArr2[9] = ((1.0f - f6) * f2) + f4;
        fArr2[10] = ((1.0f - f7) * f3) + f5;
        fArr2[11] = f4;
        fArr2[12] = f5;
        fArr2[15] = f8;
        fArr2[16] = sc;
        fArr2[18] = ((1.0f - f6) * f2) + f4;
        fArr2[19] = f5 - (f3 * f7);
        fArr2[20] = f4;
        fArr2[21] = f5;
        fArr2[24] = f8;
        fArr2[25] = sc;
        fArr2[27] = f4 - (f2 * f6);
        fArr2[28] = f5 - (f3 * f7);
        fArr2[29] = f4;
        fArr2[30] = f5;
        fArr2[33] = f8;
        fArr2[34] = sc;
        System.arraycopy(fArr2, 0, fArr, i, fArr2.length);
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: a */
    public void mo15722a(IAMapDelegate lmVar, float[] fArr, int i, float f) {
        if (this.f9155o && !this.f9139D && this.f9152l != null && this.f9148h != null) {
            this.f9146f.x = this.f9166z - lmVar.getMapConfig().getSX();
            this.f9146f.y = this.f9136A - lmVar.getMapConfig().getSY();
            try {
                m15718b(lmVar, fArr, i, f);
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "TextDelegateImp", "drawMarker");
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: a */
    public void mo15723a(IAMapDelegate lmVar) {
        if (!this.f9140E) {
            try {
                this.f9147g = m15720a(Build.VERSION.SDK_INT >= 12, this.f9148h);
                this.f9140E = true;
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "TextDelegateImp", "loadtexture");
                th.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    private void m15712g() {
        MapOverlayImageView lsVar;
        List<OverlayTextureItem> list = this.f9138C;
        if (list != null) {
            for (OverlayTextureItem dVar : list) {
                if (!(dVar == null || (lsVar = this.f9156p) == null)) {
                    lsVar.m13855a(dVar);
                }
            }
            this.f9138C.clear();
        }
    }

    /* renamed from: a */
    private void m15724a(OverlayTextureItem dVar) {
        if (dVar != null) {
            this.f9138C.add(dVar);
            dVar.m15655g();
        }
    }

    /* renamed from: a */
    private int m15720a(boolean z, BitmapDescriptor bitmapDescriptor) {
        OverlayTextureItem dVar;
        m15712g();
        if (z) {
            dVar = this.f9156p.m13842d().mo13939a(bitmapDescriptor);
            if (dVar != null) {
                int f = dVar.m15656f();
                m15724a(dVar);
                return f;
            }
        } else {
            dVar = null;
        }
        int i = 0;
        if (dVar == null) {
            dVar = new OverlayTextureItem(bitmapDescriptor, 0);
        }
        Bitmap bitmap = bitmapDescriptor.getBitmap();
        if (bitmap != null && !bitmap.isRecycled()) {
            i = m15711h();
            dVar.m15664a(i);
            if (z) {
                this.f9156p.m13842d().mo13941a(dVar);
            }
            m15724a(dVar);
            C2044en.m15390b(i, bitmap, true);
        }
        return i;
    }

    /* renamed from: h */
    private int m15711h() {
        int[] iArr = {0};
        GLES20.glGenTextures(1, iArr, 0);
        return iArr[0];
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public void setObject(Object obj) {
        this.f9157q = obj;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public Object getObject() {
        return this.f9157q;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: d */
    public int mo15715d() {
        try {
            return this.f9147g;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlayImage
    public float getRotateAngle() {
        return this.f9143c;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public void setText(String str) throws RemoteException {
        this.f9158r = str;
        m15710i();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public String getText() throws RemoteException {
        return this.f9158r;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public void setBackgroundColor(int i) throws RemoteException {
        this.f9159s = i;
        m15710i();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public int getBackgroundColor() throws RemoteException {
        return this.f9159s;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public void setFontColor(int i) throws RemoteException {
        this.f9160t = i;
        m15710i();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public int getFontColor() throws RemoteException {
        return this.f9160t;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public void setFontSize(int i) throws RemoteException {
        this.f9161u = i;
        m15710i();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public int getFontSize() throws RemoteException {
        return this.f9161u;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public void setTypeface(Typeface typeface) throws RemoteException {
        this.f9162v = typeface;
        m15710i();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public Typeface getTypeface() throws RemoteException {
        return this.f9162v;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public void setAlign(int i, int i2) throws RemoteException {
        this.f9144d = i;
        if (i != 4) {
            switch (i) {
                case 1:
                    this.f9153m = 0.0f;
                    break;
                case 2:
                    this.f9153m = 1.0f;
                    break;
                default:
                    this.f9153m = 0.5f;
                    break;
            }
        } else {
            this.f9153m = 0.5f;
        }
        this.f9145e = i2;
        if (i2 == 8) {
            this.f9154n = 0.0f;
        } else if (i2 == 16) {
            this.f9154n = 1.0f;
        } else if (i2 != 32) {
            this.f9154n = 0.5f;
        } else {
            this.f9154n = 0.5f;
        }
        m15713f();
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public int getAlignX() throws RemoteException {
        return this.f9144d;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IText
    public int getAlignY() {
        return this.f9145e;
    }

    /* renamed from: i */
    private synchronized void m15710i() {
        m15716c();
        this.f9140E = false;
        m15713f();
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: k */
    public boolean mo15709k() {
        Rectangle geoRectangle = this.f9156p.m13842d().getMapConfig().getGeoRectangle();
        return geoRectangle != null && geoRectangle.contains(this.f9166z, this.f9136A);
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: b */
    public void mo15717b(boolean z) {
        this.f9137B = z;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayImageDelegate
    /* renamed from: e */
    public boolean mo15714e() {
        return this.f9137B;
    }
}
