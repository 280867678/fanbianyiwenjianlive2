package in.srain.cube.views.ptr.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Transformation;
import com.lody.virtual.remote.InstalledAppInfo;
import com.tencent.smtt.sdk.TbsListener;
import in.srain.cube.views.ptr.PtrFrameLayout;
import in.srain.cube.views.ptr.PtrUIHandler;
import in.srain.cube.views.ptr.indicator.PtrIndicator;
import in.srain.cube.views.ptr.util.PtrLocalDisplay;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class StoreHouseHeader extends View implements PtrUIHandler {

    /* renamed from: a */
    public ArrayList<StoreHouseBarItem> f35455a = new ArrayList<>();

    /* renamed from: b */
    public int f35456b = -1;

    /* renamed from: c */
    public float f35457c = 1.0f;

    /* renamed from: d */
    public int f35458d = -1;

    /* renamed from: e */
    public float f35459e = 0.7f;

    /* renamed from: f */
    public int f35460f = -1;

    /* renamed from: g */
    public float f35461g = 0.0f;

    /* renamed from: h */
    public int f35462h = 0;

    /* renamed from: i */
    public int f35463i = 0;

    /* renamed from: j */
    public int f35464j = 0;

    /* renamed from: k */
    public int f35465k = 0;

    /* renamed from: l */
    public float f35466l = 0.4f;

    /* renamed from: m */
    public float f35467m = 1.0f;

    /* renamed from: n */
    public float f35468n = 0.4f;

    /* renamed from: o */
    public int f35469o = 1000;

    /* renamed from: p */
    public int f35470p = 1000;

    /* renamed from: q */
    public int f35471q = TbsListener.ErrorCode.INFO_CODE_BASE;

    /* renamed from: r */
    public Transformation f35472r = new Transformation();

    /* renamed from: s */
    public boolean f35473s = false;

    /* renamed from: t */
    public AniController f35474t = new AniController();

    /* renamed from: u */
    public int f35475u = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AniController implements Runnable {

        /* renamed from: a */
        public int f35476a;

        /* renamed from: b */
        public int f35477b;

        /* renamed from: c */
        public int f35478c;

        /* renamed from: d */
        public int f35479d;

        /* renamed from: e */
        public boolean f35480e;

        public AniController() {
            this.f35476a = 0;
            this.f35477b = 0;
            this.f35478c = 0;
            this.f35479d = 0;
            this.f35480e = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f35476a % this.f35477b;
            for (int i2 = 0; i2 < this.f35478c; i2++) {
                int i3 = (this.f35477b * i2) + i;
                if (i3 <= this.f35476a) {
                    StoreHouseBarItem storeHouseBarItem = StoreHouseHeader.this.f35455a.get(i3 % StoreHouseHeader.this.f35455a.size());
                    storeHouseBarItem.setFillAfter(false);
                    storeHouseBarItem.setFillEnabled(true);
                    storeHouseBarItem.setFillBefore(false);
                    storeHouseBarItem.setDuration(StoreHouseHeader.this.f35471q);
                    storeHouseBarItem.m5825a(StoreHouseHeader.this.f35467m, StoreHouseHeader.this.f35468n);
                }
            }
            this.f35476a++;
            if (this.f35480e) {
                StoreHouseHeader.this.postDelayed(this, this.f35479d);
            }
        }

        /* renamed from: a */
        public final void m5809a() {
            this.f35480e = true;
            this.f35476a = 0;
            this.f35479d = StoreHouseHeader.this.f35469o / StoreHouseHeader.this.f35455a.size();
            this.f35477b = StoreHouseHeader.this.f35470p / this.f35479d;
            this.f35478c = (StoreHouseHeader.this.f35455a.size() / this.f35477b) + 1;
            run();
        }

        /* renamed from: b */
        public final void m5807b() {
            this.f35480e = false;
            StoreHouseHeader.this.removeCallbacks(this);
        }
    }

    public StoreHouseHeader(Context context) {
        super(context);
        m5818b();
    }

    private int getBottomOffset() {
        return getPaddingBottom() + PtrLocalDisplay.m5760a(10.0f);
    }

    private int getTopOffset() {
        return getPaddingTop() + PtrLocalDisplay.m5760a(10.0f);
    }

    private void setProgress(float f) {
        this.f35461g = f;
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: b */
    public void mo5817b(PtrFrameLayout ptrFrameLayout) {
    }

    public int getLoadingAniDuration() {
        return this.f35469o;
    }

    public float getScale() {
        return this.f35457c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.f35461g;
        int save = canvas.save();
        int size = this.f35455a.size();
        for (int i = 0; i < size; i++) {
            canvas.save();
            StoreHouseBarItem storeHouseBarItem = this.f35455a.get(i);
            PointF pointF = storeHouseBarItem.f35448a;
            float f2 = this.f35464j + pointF.x;
            float f3 = this.f35465k + pointF.y;
            if (this.f35473s) {
                storeHouseBarItem.getTransformation(getDrawingTime(), this.f35472r);
                canvas.translate(f2, f3);
            } else {
                float f4 = 0.0f;
                if (f == 0.0f) {
                    storeHouseBarItem.m5824a(this.f35460f);
                } else {
                    float f5 = this.f35459e;
                    float f6 = ((1.0f - f5) * i) / size;
                    float f7 = (1.0f - f5) - f6;
                    if (f == 1.0f || f >= 1.0f - f7) {
                        canvas.translate(f2, f3);
                        storeHouseBarItem.m5826a(this.f35466l);
                    } else {
                        if (f > f6) {
                            f4 = Math.min(1.0f, (f - f6) / f5);
                        }
                        float f8 = 1.0f - f4;
                        float f9 = f2 + (storeHouseBarItem.f35449b * f8);
                        float f10 = f3 + ((-this.f35458d) * f8);
                        Matrix matrix = new Matrix();
                        matrix.postRotate(360.0f * f4);
                        matrix.postScale(f4, f4);
                        matrix.postTranslate(f9, f10);
                        storeHouseBarItem.m5826a(this.f35466l * f4);
                        canvas.concat(matrix);
                    }
                }
            }
            storeHouseBarItem.m5823a(canvas);
            canvas.restore();
        }
        if (this.f35473s) {
            invalidate();
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getTopOffset() + this.f35463i + getBottomOffset(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
        this.f35464j = (getMeasuredWidth() - this.f35462h) / 2;
        this.f35465k = getTopOffset();
        this.f35458d = getTopOffset();
    }

    public void setLoadingAniDuration(int i) {
        this.f35469o = i;
        this.f35470p = i;
    }

    public void setScale(float f) {
        this.f35457c = f;
    }

    /* renamed from: a */
    public final void m5822a() {
        this.f35473s = true;
        this.f35474t.m5809a();
        invalidate();
    }

    /* renamed from: b */
    public final void m5818b() {
        PtrLocalDisplay.m5759a(getContext());
        this.f35456b = PtrLocalDisplay.m5760a(1.0f);
        this.f35458d = PtrLocalDisplay.m5760a(40.0f);
        this.f35460f = PtrLocalDisplay.f35503a / 2;
    }

    /* renamed from: c */
    public final void m5815c() {
        this.f35473s = false;
        this.f35474t.m5807b();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: d */
    public void mo5812d(PtrFrameLayout ptrFrameLayout) {
        m5815c();
        for (int i = 0; i < this.f35455a.size(); i++) {
            this.f35455a.get(i).m5824a(this.f35460f);
        }
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: c */
    public void mo5814c(PtrFrameLayout ptrFrameLayout) {
        m5822a();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5821a(PtrFrameLayout ptrFrameLayout) {
        m5815c();
    }

    @Override // in.srain.cube.views.ptr.PtrUIHandler
    /* renamed from: a */
    public void mo5820a(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator ptrIndicator) {
        setProgress(Math.min(1.0f, ptrIndicator.m5798b()));
        invalidate();
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m5818b();
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m5818b();
    }
}
