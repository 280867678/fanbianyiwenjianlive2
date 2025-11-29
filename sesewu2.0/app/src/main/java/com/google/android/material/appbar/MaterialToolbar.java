package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: c0 */
    public Integer f1996c0;

    /* renamed from: d0 */
    public boolean f1997d0;

    /* renamed from: e0 */
    public boolean f1998e0;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            AnimatorSetCompat.m2321q0(this, (MaterialShapeDrawable) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f1997d0 || this.f1998e0) {
            TextView W = AnimatorSetCompat.m2358W(this, getTitle());
            TextView W2 = AnimatorSetCompat.m2358W(this, getSubtitle());
            if (!(W == null && W2 == null)) {
                int measuredWidth = getMeasuredWidth();
                int i5 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i6 = 0; i6 < getChildCount(); i6++) {
                    View childAt = getChildAt(i6);
                    if (!(childAt.getVisibility() == 8 || childAt == W || childAt == W2)) {
                        if (childAt.getRight() < i5 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i5 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f1997d0 && W != null) {
                    m11869w(W, pair);
                }
                if (this.f1998e0 && W2 != null) {
                    m11869w(W2, pair);
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        AnimatorSetCompat.m2323p0(this, f);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        Integer num;
        if (!(drawable == null || (num = this.f1996c0) == null)) {
            drawable.setTint(num.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.f1996c0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.f1998e0 != z) {
            this.f1998e0 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f1997d0 != z) {
            this.f1997d0 = z;
            requestLayout();
        }
    }

    /* renamed from: w */
    public final void m11869w(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i2 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755839), attributeSet, i);
        Context context2 = getContext();
        int i2 = 0;
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21219I, i, 2131755839, new int[0]);
        if (d.hasValue(0)) {
            setNavigationIconTint(d.getColor(0, -1));
        }
        this.f1997d0 = d.getBoolean(2, false);
        this.f1998e0 = d.getBoolean(1, false);
        d.recycle();
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            MaterialShapeDrawable hVar = new MaterialShapeDrawable();
            hVar.m3862q(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : i2));
            hVar.f19615a.f19638b = new ElevationOverlayProvider(context2);
            hVar.m3878B();
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            hVar.m3863p(getElevation());
            setBackground(hVar);
        }
    }
}
