package in.srain.cube.views.ptr.header;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Transformation;
import in.srain.cube.views.ptr.PtrFrameLayout;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;
import tencent.p485or.C4209e;
import tencent.p485or.PtrUIHandler;
import tencent.p516pr.StoreHouseBarItem;
import tencent.p547qr.PtrIndicator;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class StoreHouseHeader extends View implements PtrUIHandler {

    /* renamed from: a */
    public ArrayList<StoreHouseBarItem> f4917a = new ArrayList<>();

    /* renamed from: b */
    public float f4918b = 1.0f;

    /* renamed from: c */
    public int f4919c = -1;

    /* renamed from: d */
    public float f4920d = 0.7f;

    /* renamed from: e */
    public int f4921e = -1;

    /* renamed from: f */
    public float f4922f = 0.0f;

    /* renamed from: g */
    public int f4923g = 0;

    /* renamed from: h */
    public int f4924h = 0;

    /* renamed from: i */
    public float f4925i = 0.4f;

    /* renamed from: j */
    public float f4926j = 1.0f;

    /* renamed from: k */
    public float f4927k = 0.4f;

    /* renamed from: l */
    public int f4928l = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: m */
    public int f4929m = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: n */
    public int f4930n = 400;

    /* renamed from: o */
    public Transformation f4931o = new Transformation();

    /* renamed from: p */
    public boolean f4932p = false;

    /* renamed from: q */
    public RunnableC0791b f4933q = new RunnableC0791b(null);

    /* renamed from: in.srain.cube.views.ptr.header.StoreHouseHeader$b */
    /* loaded from: classes.dex */
    public class RunnableC0791b implements Runnable {

        /* renamed from: a */
        public int f4934a = 0;

        /* renamed from: b */
        public int f4935b = 0;

        /* renamed from: c */
        public int f4936c = 0;

        /* renamed from: d */
        public int f4937d = 0;

        /* renamed from: e */
        public boolean f4938e = true;

        public RunnableC0791b(C0790a aVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f4934a % this.f4935b;
            for (int i2 = 0; i2 < this.f4936c; i2++) {
                int i3 = (this.f4935b * i2) + i;
                if (i3 <= this.f4934a) {
                    StoreHouseBarItem fVar = StoreHouseHeader.this.f4917a.get(i3 % StoreHouseHeader.this.f4917a.size());
                    fVar.setFillAfter(false);
                    fVar.setFillEnabled(true);
                    fVar.setFillBefore(false);
                    fVar.setDuration(StoreHouseHeader.this.f4930n);
                    StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
                    float f = storeHouseHeader.f4926j;
                    float f2 = storeHouseHeader.f4927k;
                    fVar.f17375b = f;
                    fVar.f17376c = f2;
                    fVar.start();
                }
            }
            this.f4934a++;
            if (this.f4938e) {
                StoreHouseHeader.this.postDelayed(this, this.f4937d);
            }
        }
    }

    public StoreHouseHeader(Context context) {
        super(context);
        m9985f();
    }

    private int getBottomOffset() {
        return C4209e.m5277b(10.0f) + getPaddingBottom();
    }

    private int getTopOffset() {
        return C4209e.m5277b(10.0f) + getPaddingTop();
    }

    private void setProgress(float f) {
        this.f4922f = f;
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: a */
    public void mo5284a(PtrFrameLayout ptrFrameLayout) {
        this.f4932p = false;
        RunnableC0791b bVar = this.f4933q;
        bVar.f4938e = false;
        StoreHouseHeader.this.removeCallbacks(bVar);
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: b */
    public void mo5283b(PtrFrameLayout ptrFrameLayout) {
        this.f4932p = false;
        RunnableC0791b bVar = this.f4933q;
        bVar.f4938e = false;
        StoreHouseHeader.this.removeCallbacks(bVar);
        for (int i = 0; i < this.f4917a.size(); i++) {
            StoreHouseBarItem fVar = this.f4917a.get(i);
            int i2 = this.f4921e;
            Objects.requireNonNull(fVar);
            fVar.f17374a = (-new Random().nextInt(i2)) + i2;
        }
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: c */
    public void mo5282c(PtrFrameLayout ptrFrameLayout, boolean z, byte b, PtrIndicator aVar) {
        setProgress(Math.min(1.0f, aVar.m4475a()));
        invalidate();
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: d */
    public void mo5281d(PtrFrameLayout ptrFrameLayout) {
    }

    @Override // tencent.p485or.PtrUIHandler
    /* renamed from: e */
    public void mo5280e(PtrFrameLayout ptrFrameLayout) {
        this.f4932p = true;
        RunnableC0791b bVar = this.f4933q;
        bVar.f4938e = true;
        bVar.f4934a = 0;
        StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
        int size = storeHouseHeader.f4928l / storeHouseHeader.f4917a.size();
        bVar.f4937d = size;
        StoreHouseHeader storeHouseHeader2 = StoreHouseHeader.this;
        bVar.f4935b = storeHouseHeader2.f4929m / size;
        bVar.f4936c = (storeHouseHeader2.f4917a.size() / bVar.f4935b) + 1;
        bVar.run();
        invalidate();
    }

    /* renamed from: f */
    public final void m9985f() {
        C4209e.m5275d(getContext());
        this.f4919c = C4209e.m5277b(40.0f);
        this.f4921e = C4209e.f16593a / 2;
    }

    public int getLoadingAniDuration() {
        return this.f4928l;
    }

    public float getScale() {
        return this.f4918b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        if (this.f4917a.size() <= 0) {
            if (this.f4932p) {
                invalidate();
            }
            canvas.restoreToCount(save);
            return;
        }
        canvas.save();
        Objects.requireNonNull(this.f4917a.get(0));
        throw null;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getTopOffset() + 0 + getBottomOffset(), 1073741824));
        this.f4923g = (getMeasuredWidth() + 0) / 2;
        this.f4924h = getTopOffset();
        this.f4919c = getTopOffset();
    }

    public void setLoadingAniDuration(int i) {
        this.f4928l = i;
        this.f4929m = i;
    }

    public void setScale(float f) {
        this.f4918b = f;
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9985f();
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9985f();
    }
}
