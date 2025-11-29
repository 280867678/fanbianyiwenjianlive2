package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.p416ut.device.AidConstants;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.qcloud.tim.uikit.component.video.JCameraView;

/* renamed from: com.amap.api.a.a.fb */
/* loaded from: classes.dex */
public class ScaleView extends View {

    /* renamed from: c */
    private IAMapDelegate f9573c;

    /* renamed from: h */
    private float f9578h;

    /* renamed from: a */
    private String f9571a = "";

    /* renamed from: b */
    private int f9572b = 0;

    /* renamed from: i */
    private final int[] f9579i = {10000000, 5000000, JCameraView.MEDIA_QUALITY_HIGH, 1000000, 500000, JCameraView.MEDIA_QUALITY_DESPAIR, BuglyStrategy.C3872a.MAX_USERDATA_VALUE_LENGTH, 50000, 30000, 20000, 10000, GLMapStaticValue.TMC_REFRESH_TIMELIMIT, 2000, AidConstants.EVENT_REQUEST_STARTED, 500, 200, 100, 50, 25, 10, 5};

    /* renamed from: d */
    private Paint f9574d = new Paint();

    /* renamed from: f */
    private Rect f9576f = new Rect();

    /* renamed from: e */
    private Paint f9575e = new Paint();

    /* renamed from: g */
    private IPoint f9577g = new IPoint();

    /* renamed from: a */
    public void m15209a() {
        this.f9574d = null;
        this.f9575e = null;
        this.f9576f = null;
        this.f9571a = null;
        this.f9577g = null;
    }

    public ScaleView(Context context, IAMapDelegate lmVar) {
        super(context);
        this.f9578h = 0.0f;
        this.f9573c = lmVar;
        this.f9574d.setAntiAlias(true);
        this.f9574d.setColor(-16777216);
        this.f9574d.setStrokeWidth(ConfigableConst.f10685a * 2.0f);
        this.f9574d.setStyle(Paint.Style.STROKE);
        this.f9575e.setAntiAlias(true);
        this.f9575e.setColor(-16777216);
        this.f9575e.setTextSize(ConfigableConst.f10685a * 20.0f);
        this.f9578h = ResourcesUtil.m15466a(context, 1.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Point l;
        String str = this.f9571a;
        if (str != null && !"".equals(str) && this.f9572b != 0 && (l = this.f9573c.mo13893l()) != null) {
            Paint paint = this.f9575e;
            String str2 = this.f9571a;
            paint.getTextBounds(str2, 0, str2.length(), this.f9576f);
            int i = l.x;
            int height = (l.y - this.f9576f.height()) + 5;
            canvas.drawText(this.f9571a, ((this.f9572b - this.f9576f.width()) / 2) + i, height, this.f9575e);
            float f = i;
            float height2 = height + (this.f9576f.height() - 5);
            canvas.drawLine(f, height2 - (this.f9578h * 2.0f), f, height2 + ConfigableConst.f10685a, this.f9574d);
            canvas.drawLine(f, height2, this.f9572b + i, height2, this.f9574d);
            int i2 = this.f9572b;
            canvas.drawLine(i + i2, height2 - (this.f9578h * 2.0f), i + i2, height2 + ConfigableConst.f10685a, this.f9574d);
        }
    }

    /* renamed from: a */
    public void m15207a(String str) {
        this.f9571a = str;
    }

    /* renamed from: a */
    public void m15208a(int i) {
        this.f9572b = i;
    }

    /* renamed from: a */
    public void m15206a(boolean z) {
        if (z) {
            setVisibility(0);
            m15205b();
            return;
        }
        m15207a("");
        m15208a(0);
        setVisibility(8);
    }

    /* renamed from: b */
    public void m15205b() {
        IAMapDelegate lmVar = this.f9573c;
        if (lmVar != null) {
            try {
                float a = lmVar.mo13952a(1);
                this.f9573c.mo13944a(1, this.f9577g);
                if (this.f9577g != null) {
                    DPoint pixelsToLatLong = VirtualEarthProjection.pixelsToLatLong(this.f9577g.x, this.f9577g.y, 20);
                    float t = this.f9573c.mo13885t();
                    int i = (int) a;
                    String a2 = C2044en.m15441a(this.f9579i[i]);
                    m15208a((int) (this.f9579i[i] / (((float) ((((Math.cos((pixelsToLatLong.f12348y * 3.141592653589793d) / 180.0d) * 2.0d) * 3.141592653589793d) * 6378137.0d) / (Math.pow(2.0d, a) * 256.0d))) * t)));
                    m15207a(a2);
                    pixelsToLatLong.recycle();
                    invalidate();
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "AMapDelegateImpGLSurfaceView", "changeScaleState");
                th.printStackTrace();
            }
        }
    }
}
