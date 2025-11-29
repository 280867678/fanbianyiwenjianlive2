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
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: P */
    public static final int f22240P = C3162R.C3169style.Widget_MaterialComponents_Toolbar;
    @Nullable

    /* renamed from: Q */
    public Integer f22241Q;

    /* renamed from: R */
    public boolean f22242R;

    /* renamed from: S */
    public boolean f22243S;

    public MaterialToolbar(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final Pair<Integer, Integer> m21692a(@Nullable TextView textView, @Nullable TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt.getVisibility() == 8 || childAt == textView || childAt == textView2)) {
                if (childAt.getRight() < i && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20143a(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m21691s();
    }

    /* renamed from: s */
    public final void m21691s() {
        if (this.f22242R || this.f22243S) {
            TextView c = ToolbarUtils.m20491c(this);
            TextView b = ToolbarUtils.m20492b(this);
            if (c != null || b != null) {
                Pair<Integer, Integer> a = m21692a(c, b);
                if (this.f22242R && c != null) {
                    m21693a(c, a);
                }
                if (this.f22243S && b != null) {
                    m21693a(b, a);
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        MaterialShapeUtils.m20142a(this, f);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m21694a(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i) {
        this.f22241Q = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.f22243S != z) {
            this.f22243S = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f22242R != z) {
            this.f22242R = z;
            requestLayout();
        }
    }

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.toolbarStyle);
    }

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22240P), attributeSet, i);
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.MaterialToolbar, i, f22240P, new int[0]);
        if (c.hasValue(C3162R.styleable.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(c.getColor(C3162R.styleable.MaterialToolbar_navigationIconTint, -1));
        }
        this.f22242R = c.getBoolean(C3162R.styleable.MaterialToolbar_titleCentered, false);
        this.f22243S = c.getBoolean(C3162R.styleable.MaterialToolbar_subtitleCentered, false);
        c.recycle();
        m21695a(context2);
    }

    /* renamed from: a */
    public final void m21693a(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i2 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    /* renamed from: a */
    public final void m21695a(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m20200a(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            materialShapeDrawable.m20202a(context);
            materialShapeDrawable.m20185b(ViewCompat.m39596m(this));
            ViewCompat.m39644a(this, materialShapeDrawable);
        }
    }

    @Nullable
    /* renamed from: a */
    public final Drawable m21694a(@Nullable Drawable drawable) {
        if (drawable == null || this.f22241Q == null) {
            return drawable;
        }
        Drawable i = DrawableCompat.m39953i(drawable);
        DrawableCompat.m39960b(i, this.f22241Q.intValue());
        return i;
    }
}
