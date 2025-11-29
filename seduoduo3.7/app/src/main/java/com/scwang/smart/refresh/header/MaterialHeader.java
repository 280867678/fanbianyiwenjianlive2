package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import com.scwang.smart.refresh.header.material.C4609R;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.header.material.MaterialProgressDrawable;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import com.tencent.smtt.sdk.WebView;

/* loaded from: classes2.dex */
public class MaterialHeader extends SimpleComponent implements RefreshHeader {

    /* renamed from: d */
    public boolean f32655d;

    /* renamed from: e */
    public int f32656e;

    /* renamed from: f */
    public ImageView f32657f;

    /* renamed from: g */
    public MaterialProgressDrawable f32658g;

    /* renamed from: h */
    public int f32659h;

    /* renamed from: i */
    public int f32660i;

    /* renamed from: j */
    public Path f32661j;

    /* renamed from: k */
    public Paint f32662k;

    /* renamed from: l */
    public RefreshState f32663l;

    /* renamed from: m */
    public boolean f32664m;

    /* renamed from: n */
    public boolean f32665n;

    /* renamed from: com.scwang.smart.refresh.header.MaterialHeader$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C46031 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32666a = new int[RefreshState.values().length];

        static {
            try {
                f32666a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32666a[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32666a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32666a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public void mo8499a(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        if (!this.f32664m) {
            refreshKernel.mo8514a((RefreshComponent) this, false);
        }
        if (isInEditMode()) {
            int i3 = i / 2;
            this.f32660i = i3;
            this.f32659h = i3;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: b */
    public void mo8494b(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.f32658g.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f32664m) {
            this.f32661j.reset();
            this.f32661j.lineTo(0.0f, this.f32660i);
            this.f32661j.quadTo(getMeasuredWidth() / 2.0f, this.f32660i + (this.f32659h * 1.9f), getMeasuredWidth(), this.f32660i);
            this.f32661j.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.f32661j, this.f32662k);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (getChildCount() != 0) {
            ImageView imageView = this.f32657f;
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            if (!isInEditMode() || (i5 = this.f32660i) <= 0) {
                int i6 = measuredWidth / 2;
                int i7 = measuredWidth2 / 2;
                imageView.layout(i6 - i7, -measuredHeight, i6 + i7, 0);
                return;
            }
            int i8 = i5 - (measuredHeight / 2);
            int i9 = measuredWidth / 2;
            int i10 = measuredWidth2 / 2;
            imageView.layout(i9 - i10, i8, i9 + i10, measuredHeight + i8);
            this.f32658g.m8566a(true);
            this.f32658g.m8572a(0.0f, 0.8f);
            this.f32658g.m8573a(1.0f);
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.f32657f.measure(View.MeasureSpec.makeMeasureSpec(this.f32656e, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(this.f32656e, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f32662k.setColor(iArr[0]);
        }
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f32664m = false;
        this.f32665n = true;
        this.f32883b = SpinnerStyle.f32874e;
        setMinimumHeight(SmartUtil.m8480a(100.0f));
        this.f32658g = new MaterialProgressDrawable(this);
        this.f32658g.m8565a(-16737844, -48060, -10053376, -5609780, -30720);
        this.f32657f = new CircleImageView(context, -328966);
        this.f32657f.setImageDrawable(this.f32658g);
        this.f32657f.setAlpha(0.0f);
        addView(this.f32657f);
        this.f32656e = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.f32661j = new Path();
        this.f32662k = new Paint();
        this.f32662k.setAntiAlias(true);
        this.f32662k.setStyle(Paint.Style.FILL);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4609R.styleable.MaterialHeader);
        this.f32664m = obtainStyledAttributes.getBoolean(C4609R.styleable.MaterialHeader_srlShowBezierWave, this.f32664m);
        this.f32665n = obtainStyledAttributes.getBoolean(C4609R.styleable.MaterialHeader_srlScrollableWhenRefreshing, this.f32665n);
        this.f32662k.setColor(obtainStyledAttributes.getColor(C4609R.styleable.MaterialHeader_srlPrimaryColor, -15614977));
        if (obtainStyledAttributes.hasValue(C4609R.styleable.MaterialHeader_srlShadowRadius)) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C4609R.styleable.MaterialHeader_srlShadowRadius, 0);
            this.f32662k.setShadowLayer(dimensionPixelOffset, 0.0f, 0.0f, obtainStyledAttributes.getColor(C4609R.styleable.MaterialHeader_mhShadowColor, WebView.NIGHT_MODE_COLOR));
            setLayerType(1, null);
        }
        this.f32664m = obtainStyledAttributes.getBoolean(C4609R.styleable.MaterialHeader_mhShowBezierWave, this.f32664m);
        this.f32665n = obtainStyledAttributes.getBoolean(C4609R.styleable.MaterialHeader_mhScrollableWhenRefreshing, this.f32665n);
        if (obtainStyledAttributes.hasValue(C4609R.styleable.MaterialHeader_mhPrimaryColor)) {
            this.f32662k.setColor(obtainStyledAttributes.getColor(C4609R.styleable.MaterialHeader_mhPrimaryColor, -15614977));
        }
        if (obtainStyledAttributes.hasValue(C4609R.styleable.MaterialHeader_mhShadowRadius)) {
            int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(C4609R.styleable.MaterialHeader_mhShadowRadius, 0);
            this.f32662k.setShadowLayer(dimensionPixelOffset2, 0.0f, 0.0f, obtainStyledAttributes.getColor(C4609R.styleable.MaterialHeader_mhShadowColor, WebView.NIGHT_MODE_COLOR));
            setLayerType(1, null);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public MaterialHeader m8576b(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.m40149a(context, iArr[i]);
        }
        return m8577a(iArr2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public void mo8495a(boolean z, float f, int i, int i2, int i3) {
        if (this.f32663l != RefreshState.Refreshing) {
            if (this.f32664m) {
                this.f32660i = Math.min(i, i2);
                this.f32659h = Math.max(0, i - i2);
                postInvalidate();
            }
            if (z || (!this.f32658g.isRunning() && !this.f32655d)) {
                if (this.f32663l != RefreshState.Refreshing) {
                    float f2 = i2;
                    float max = (((float) Math.max(Math.min(1.0f, Math.abs((i * 1.0f) / f2)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                    double max2 = Math.max(0.0f, Math.min(Math.abs(i) - i2, f2 * 2.0f) / f2) / 4.0f;
                    this.f32658g.m8566a(true);
                    this.f32658g.m8572a(0.0f, Math.min(0.8f, max * 0.8f));
                    this.f32658g.m8573a(Math.min(1.0f, max));
                    this.f32658g.m8564b((((max * 0.4f) - 0.25f) + (((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f * 2.0f)) * 0.5f);
                }
                ImageView imageView = this.f32657f;
                float f3 = i;
                imageView.setTranslationY(Math.min(f3, (f3 / 2.0f) + (this.f32656e / 2.0f)));
                imageView.setAlpha(Math.min(1.0f, (f3 * 4.0f) / this.f32656e));
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.listener.OnStateChangedListener
    /* renamed from: a */
    public void mo8486a(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f32657f;
        this.f32663l = refreshState2;
        int i = C46031.f32666a[refreshState2.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i == 4) {
            this.f32655d = false;
            imageView.setVisibility(0);
            imageView.setTranslationY(0.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public int mo8497a(@NonNull RefreshLayout refreshLayout, boolean z) {
        ImageView imageView = this.f32657f;
        this.f32658g.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.f32655d = true;
        return 0;
    }

    /* renamed from: a */
    public MaterialHeader m8577a(@ColorInt int... iArr) {
        this.f32658g.m8565a(iArr);
        return this;
    }
}
