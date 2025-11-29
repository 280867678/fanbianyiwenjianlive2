package com.lxj.xpopup.core;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ImageLoadingView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0014J\u0006\u0010\u001b\u001a\u00020\u0015J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m3940d2 = {"Lcom/lxj/xpopup/core/ImageLoadingView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBorderRadius", "mPadding", "mPaint", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "setMPaint", "(Landroid/graphics/Paint;)V", "mProgress", "dp2px", "dp", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "reset", "setProgress", NotificationCompat.f4168al, "xpoplibrary_release"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class ImageLoadingView extends View {

    /* renamed from: a */
    private int f27877a;

    /* renamed from: b */
    private int f27878b;

    /* renamed from: c */
    private int f27879c;
    @Nullable

    /* renamed from: d */
    private Paint f27880d;

    /* renamed from: e */
    private HashMap f27881e;

    @JvmOverloads
    public ImageLoadingView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public ImageLoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: b */
    public View m13045b(int i) {
        if (this.f27881e == null) {
            this.f27881e = new HashMap();
        }
        View view = (View) this.f27881e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27881e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m13046b() {
        HashMap hashMap = this.f27881e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ ImageLoadingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageLoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f27877a = m13047a(15);
        this.f27878b = m13047a(2);
        this.f27880d = new Paint();
        Paint paint = this.f27880d;
        if (paint != null) {
            paint.setAntiAlias(true);
        }
        Paint paint2 = this.f27880d;
        if (paint2 != null) {
            paint2.setColor(-1);
        }
        Paint paint3 = this.f27880d;
        if (paint3 != null) {
            paint3.setStrokeWidth(m13047a(2));
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3 = this.f27877a;
        int i4 = this.f27878b;
        setMeasuredDimension((i3 + i4) * 2, (i3 + i4) * 2);
    }

    @Nullable
    public final Paint getMPaint() {
        return this.f27880d;
    }

    public final void setMPaint(@Nullable Paint paint) {
        this.f27880d = paint;
    }

    @Override // android.view.View
    protected void onDraw(@Nullable Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.f27880d;
        if (paint != null && canvas != null) {
            if (paint == null) {
                Intrinsics.throwNpe();
            }
            paint.setStyle(Paint.Style.STROKE);
            int i = this.f27877a;
            int i2 = this.f27878b;
            float f = i + i2;
            float f2 = i2 + i;
            float f3 = i;
            Paint paint2 = this.f27880d;
            if (paint2 == null) {
                Intrinsics.throwNpe();
            }
            canvas.drawCircle(f, f2, f3, paint2);
            Paint paint3 = this.f27880d;
            if (paint3 == null) {
                Intrinsics.throwNpe();
            }
            paint3.setStyle(Paint.Style.FILL);
            int i3 = this.f27878b;
            float f4 = 2;
            float f5 = i3 * f4;
            float f6 = i3 * f4;
            int i4 = this.f27877a;
            float f7 = i4 * 2;
            float f8 = i4 * 2;
            float f9 = this.f27879c * 3.6f;
            Paint paint4 = this.f27880d;
            if (paint4 == null) {
                Intrinsics.throwNpe();
            }
            canvas.drawArc(f5, f6, f7, f8, 0.0f, f9, true, paint4);
        }
    }

    public final void setProgress(int i) {
        this.f27879c = i;
        invalidate();
    }

    /* renamed from: a */
    public final int m13047a(int i) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        return (int) TypedValue.applyDimension(1, i, resources.getDisplayMetrics());
    }

    /* renamed from: a */
    public final void m13048a() {
        this.f27879c = 0;
        setVisibility(0);
    }
}
