package com.seven.movie.commonres.widget.floatView.slide;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.floatView.WidgetExtensionsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0014J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\t\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/commonres/widget/floatView/slide/MinVerticalMarginFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "minVerticalMargin", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "setMinVerticalMargin", "margin", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MinVerticalMarginFrameLayout extends FrameLayout {
    private HashMap _$_findViewCache;
    private int minVerticalMargin;

    @JvmOverloads
    public MinVerticalMarginFrameLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public MinVerticalMarginFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public /* synthetic */ MinVerticalMarginFrameLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != null) {
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        this(context, attributeSet, i);
    }

    @JvmOverloads
    public MinVerticalMarginFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
        context = R$styleable.WidgetMinVerticalMarginFrameLayout;
        Intrinsics.checkNotNullExpressionValue(context, "R.styleable.WidgetMinVerticalMarginFrameLayout");
        WidgetExtensionsKt.useAttrs(this, attributeSet, context, new Function1<TypedArray, Unit>() {
            public final void invoke(@NotNull TypedArray typedArray) {
                Intrinsics.checkNotNullParameter(typedArray, "$receiver");
                this.minVerticalMargin = typedArray.getDimensionPixelSize(R$styleable.WidgetMinVerticalMarginFrameLayout_widget_min_vertical_margin, 0);
            }
        });
    }

    protected void onMeasure(int i, int i2) {
        if (this.minVerticalMargin > 0) {
            super.onMeasure(i, MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(i2) - this.minVerticalMargin, MeasureSpec.getMode(i2)));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void setMinVerticalMargin(int i) {
        this.minVerticalMargin = i;
        requestLayout();
    }
}
