package com.seven.movie.commonres.widget.floatView.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 )2\u00020\u0001:\u0001)B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007J0\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0014J\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0014J\u0006\u0010&\u001a\u00020\u001bJ\u0006\u0010'\u001a\u00020\u001bJ\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, m104d2 = {"Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshViewLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "heightCanRefresh", "getHeightCanRefresh", "()I", "setHeightCanRefresh", "(I)V", "value", "Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshView;", "refreshInterface", "setRefreshInterface", "(Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshView;)V", "visibleHeight", "canRefresh", "", "getDampFactor", "", "range", "isRestore", "onContainerHeightReady", "", "height", "onLayout", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "reset", "restore", "updateVisibleHeight", "Companion", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class RefreshViewLayout extends FrameLayout {
    private static final float BASE_DAMP_FACTOR = 1.25f;
    public static final Companion Companion = new Companion(null);
    private static final float REFRESH_HEIGHT_RATIO_OF_CONTAINER = 0.125f;
    private HashMap _$_findViewCache;
    private int heightCanRefresh;
    private RefreshView refreshInterface;
    private int visibleHeight;

    @JvmOverloads
    public RefreshViewLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public RefreshViewLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ RefreshViewLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RefreshViewLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setRefreshInterface(RefreshView refreshView) {
        if (refreshView != null) {
            removeAllViews();
            addView(refreshView.getView());
            refreshView.updateVisibleHeight(this.visibleHeight);
            requestLayout();
            Unit unit = Unit.INSTANCE;
        } else {
            refreshView = null;
        }
        this.refreshInterface = refreshView;
    }

    public final int getHeightCanRefresh() {
        return this.heightCanRefresh;
    }

    public final void setHeightCanRefresh(int i) {
        this.heightCanRefresh = i;
    }

    public final float getDampFactor(int i) {
        int i2 = this.visibleHeight;
        return i2 > this.heightCanRefresh ? ((i2 * 6) / i) + BASE_DAMP_FACTOR : BASE_DAMP_FACTOR;
    }

    public final void updateVisibleHeight(int i) {
        float coerceIn;
        if (this.visibleHeight != i) {
            this.visibleHeight = i;
            RefreshView refreshView = this.refreshInterface;
            if (refreshView != null) {
                refreshView.updateVisibleHeight(i);
                requestLayout();
                float f = 1.0f;
                if (refreshView.canDrag()) {
                    coerceIn = RangesKt___RangesKt.coerceIn(this.visibleHeight / this.heightCanRefresh, 0.0f, 1.0f);
                    refreshView.updateDragging(coerceIn);
                } else if (refreshView.isLoading()) {
                    int i2 = this.visibleHeight;
                    int i3 = this.heightCanRefresh;
                    if (i2 < i3) {
                        f = Math.max(i2 - (i3 / 4), 0) / this.heightCanRefresh;
                    }
                    setAlpha(f);
                }
            }
        }
    }

    public final boolean canRefresh() {
        RefreshView refreshView = this.refreshInterface;
        if (refreshView != null) {
            boolean canRefresh = refreshView.canRefresh();
            if (canRefresh) {
                refreshView.startLoading();
            }
            if (canRefresh) {
                return true;
            }
        }
        return false;
    }

    public final void onContainerHeightReady(int i) {
        this.heightCanRefresh = (int) (i * REFRESH_HEIGHT_RATIO_OF_CONTAINER);
        getLayoutParams().height = i / 3;
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        View view;
        super.onMeasure(i, i2);
        RefreshView refreshView = this.refreshInterface;
        if (refreshView != null && (view = refreshView.getView()) != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(this.visibleHeight, 1073741824));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        RefreshView refreshView = this.refreshInterface;
        if (refreshView != null && (view = refreshView.getView()) != null) {
            view.layout(0, getMeasuredHeight() - this.visibleHeight, getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void restore() {
        RefreshView refreshView = this.refreshInterface;
        if (refreshView != null) {
            refreshView.restore();
        }
    }

    public final void reset() {
        RefreshView refreshView = this.refreshInterface;
        if (refreshView != null) {
            refreshView.reset();
        }
        setAlpha(1.0f);
    }

    public final boolean isRestore() {
        RefreshView refreshView = this.refreshInterface;
        return refreshView != null && refreshView.isRestore();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/commonres/widget/floatView/refresh/RefreshViewLayout$Companion;", "", "()V", "BASE_DAMP_FACTOR", "", "REFRESH_HEIGHT_RATIO_OF_CONTAINER", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
