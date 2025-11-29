package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import tencent.p179f0.ContextCompat;
import tencent.p422mq.C3311c;
import tencent.p422mq.C3313d;
import tencent.p453nq.RefreshHeader;
import tencent.p453nq.RefreshKernel;
import tencent.p453nq.RefreshLayout;
import tencent.p484oq.RefreshState;
import tencent.p484oq.SpinnerStyle;
import tencent.p608sq.SmartUtil;

/* loaded from: classes.dex */
public class MaterialHeader extends SimpleComponent implements RefreshHeader {

    /* renamed from: d */
    public boolean f3250d;

    /* renamed from: e */
    public int f3251e;

    /* renamed from: f */
    public ImageView f3252f;

    /* renamed from: g */
    public C3311c f3253g;

    /* renamed from: h */
    public int f3254h;

    /* renamed from: i */
    public int f3255i;

    /* renamed from: j */
    public Path f3256j;

    /* renamed from: k */
    public Paint f3257k;

    /* renamed from: l */
    public RefreshState f3258l;

    /* renamed from: m */
    public boolean f3259m;

    /* renamed from: n */
    public boolean f3260n;

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: a */
    public void mo6711a(RefreshLayout fVar, int i, int i2) {
        this.f3253g.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: d */
    public int mo6709d(RefreshLayout fVar, boolean z) {
        ImageView imageView = this.f3252f;
        this.f3253g.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.f3250d = true;
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f3259m) {
            this.f3256j.reset();
            this.f3256j.lineTo(0.0f, this.f3255i);
            this.f3256j.quadTo(getMeasuredWidth() / 2.0f, (this.f3254h * 1.9f) + this.f3255i, getMeasuredWidth(), this.f3255i);
            this.f3256j.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.f3256j, this.f3257k);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: e */
    public void mo6708e(boolean z, float f, int i, int i2, int i3) {
        RefreshState bVar = this.f3258l;
        RefreshState bVar2 = RefreshState.Refreshing;
        if (bVar != bVar2) {
            if (this.f3259m) {
                this.f3255i = Math.min(i, i2);
                this.f3254h = Math.max(0, i - i2);
                postInvalidate();
            }
            if (z || (!this.f3253g.isRunning() && !this.f3250d)) {
                if (this.f3258l != bVar2) {
                    float f2 = i2;
                    float max = (((float) Math.max(Math.min(1.0f, Math.abs((i * 1.0f) / f2)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                    double max2 = Math.max(0.0f, Math.min(Math.abs(i) - i2, f2 * 2.0f) / f2) / 4.0f;
                    float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
                    this.f3253g.m6987e(true);
                    this.f3253g.m6988d(0.0f, Math.min(0.8f, max * 0.8f));
                    C3311c cVar = this.f3253g;
                    float min = Math.min(1.0f, max);
                    C3311c.C3312a aVar = cVar.f13961b;
                    if (aVar.f13984p != min) {
                        aVar.f13984p = min;
                        cVar.invalidateSelf();
                    }
                    this.f3253g.m6990b(((pow * 2.0f) + ((max * 0.4f) - 0.25f)) * 0.5f);
                }
                ImageView imageView = this.f3252f;
                float f3 = i;
                imageView.setTranslationY(Math.min(f3, (this.f3251e / 2.0f) + (f3 / 2.0f)));
                imageView.setAlpha(Math.min(1.0f, (f3 * 4.0f) / this.f3251e));
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: f */
    public void mo6707f(RefreshKernel eVar, int i, int i2) {
        if (!this.f3259m) {
            SmartRefreshLayout.C0561l lVar = (SmartRefreshLayout.C0561l) eVar;
            if (equals(SmartRefreshLayout.this.f3271C0)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.f3317j0) {
                    smartRefreshLayout.f3317j0 = true;
                    smartRefreshLayout.f3286P = false;
                }
            } else if (equals(SmartRefreshLayout.this.f3273D0)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.f3319k0) {
                    smartRefreshLayout2.f3319k0 = true;
                    smartRefreshLayout2.f3288Q = false;
                }
            }
        }
        if (isInEditMode()) {
            int i3 = i / 2;
            this.f3255i = i3;
            this.f3254h = i3;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p546qq.OnStateChangedListener
    /* renamed from: h */
    public void mo4476h(RefreshLayout fVar, RefreshState bVar, RefreshState bVar2) {
        ImageView imageView = this.f3252f;
        this.f3258l = bVar2;
        if (bVar2.ordinal() == 1) {
            this.f3250d = false;
            imageView.setVisibility(0);
            imageView.setTranslationY(0.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        }
    }

    /* renamed from: j */
    public MaterialHeader m11342j(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            Object obj = ContextCompat.f8603a;
            iArr2[i] = context.getColor(i2);
        }
        C3311c.C3312a aVar = this.f3253g.f13961b;
        aVar.f13977i = iArr2;
        aVar.m6985a(0);
        return this;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (getChildCount() != 0) {
            ImageView imageView = this.f3252f;
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            if (!isInEditMode() || (i5 = this.f3255i) <= 0) {
                int i6 = measuredWidth / 2;
                int i7 = measuredWidth2 / 2;
                imageView.layout(i6 - i7, -measuredHeight, i6 + i7, 0);
                return;
            }
            int i8 = i5 - (measuredHeight / 2);
            int i9 = measuredWidth / 2;
            int i10 = measuredWidth2 / 2;
            imageView.layout(i9 - i10, i8, i9 + i10, measuredHeight + i8);
            this.f3253g.m6987e(true);
            this.f3253g.m6988d(0.0f, 0.8f);
            C3311c cVar = this.f3253g;
            C3311c.C3312a aVar = cVar.f13961b;
            if (aVar.f13984p != 1.0f) {
                aVar.f13984p = 1.0f;
                cVar.invalidateSelf();
            }
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.f3252f.measure(View.MeasureSpec.makeMeasureSpec(this.f3251e, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3251e, 1073741824));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            this.f3257k.setColor(iArr[0]);
        }
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3259m = false;
        this.f3260n = true;
        this.f3376b = SpinnerStyle.f16584h;
        setMinimumHeight(SmartUtil.m3442c(100.0f));
        C3311c cVar = new C3311c(this);
        this.f3253g = cVar;
        C3311c.C3312a aVar = cVar.f13961b;
        aVar.f13977i = new int[]{-16737844, -48060, -10053376, -5609780, -30720};
        aVar.m6985a(0);
        CircleImageView circleImageView = new CircleImageView(context, -328966);
        this.f3252f = circleImageView;
        circleImageView.setImageDrawable(this.f3253g);
        this.f3252f.setAlpha(0.0f);
        addView(this.f3252f);
        this.f3251e = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.f3256j = new Path();
        Paint paint = new Paint();
        this.f3257k = paint;
        paint.setAntiAlias(true);
        this.f3257k.setStyle(Paint.Style.FILL);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3313d.f13989a);
        this.f3259m = obtainStyledAttributes.getBoolean(9, this.f3259m);
        this.f3260n = obtainStyledAttributes.getBoolean(6, this.f3260n);
        this.f3257k.setColor(obtainStyledAttributes.getColor(5, -15614977));
        if (obtainStyledAttributes.hasValue(8)) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(8, 0);
            this.f3257k.setShadowLayer(dimensionPixelOffset, 0.0f, 0.0f, obtainStyledAttributes.getColor(2, -16777216));
            setLayerType(1, null);
        }
        this.f3259m = obtainStyledAttributes.getBoolean(4, this.f3259m);
        this.f3260n = obtainStyledAttributes.getBoolean(1, this.f3260n);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f3257k.setColor(obtainStyledAttributes.getColor(0, -15614977));
        }
        if (obtainStyledAttributes.hasValue(3)) {
            int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
            this.f3257k.setShadowLayer(dimensionPixelOffset2, 0.0f, 0.0f, obtainStyledAttributes.getColor(2, -16777216));
            setLayerType(1, null);
        }
        obtainStyledAttributes.recycle();
    }
}
