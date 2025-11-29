package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.List;

/* loaded from: classes.dex */
public abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: d */
    public final Rect f22236d = new Rect();

    /* renamed from: e */
    public final Rect f22237e = new Rect();

    /* renamed from: f */
    public int f22238f = 0;

    /* renamed from: g */
    public int f22239g;

    public HeaderScrollingViewBehavior() {
    }

    /* renamed from: b */
    public static int m21702b(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    @Nullable
    /* renamed from: a */
    public abstract View mo21703a(List<View> list);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo21704a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i, int i2, int i3, int i4) {
        View a;
        WindowInsetsCompat lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (a = mo21703a(coordinatorLayout.m40420b(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (ViewCompat.m39594o(a) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m39481j() + lastWindowInsets.m39484g();
        }
        int c = size + mo21698c(a);
        int measuredHeight = a.getMeasuredHeight();
        if (m21696e()) {
            view.setTranslationY(-measuredHeight);
        } else {
            c -= measuredHeight;
        }
        coordinatorLayout.m40432a(view, i, i2, View.MeasureSpec.makeMeasureSpec(c, i5 == -1 ? InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE : Integer.MIN_VALUE), i4);
        return true;
    }

    /* renamed from: b */
    public float mo21701b(View view) {
        return 1.0f;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    /* renamed from: b */
    public void mo21688b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i) {
        View a = mo21703a(coordinatorLayout.m40420b(view));
        if (a != null) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
            Rect rect = this.f22236d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, a.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((coordinatorLayout.getHeight() + a.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.m39594o(coordinatorLayout) && !ViewCompat.m39594o(view)) {
                rect.left += lastWindowInsets.m39483h();
                rect.right -= lastWindowInsets.m39482i();
            }
            Rect rect2 = this.f22237e;
            GravityCompat.m39733a(m21702b(layoutParams.f2940c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int a2 = m21705a(a);
            view.layout(rect2.left, rect2.top - a2, rect2.right, rect2.bottom - a2);
            this.f22238f = rect2.top - a.getBottom();
            return;
        }
        super.mo21688b(coordinatorLayout, (CoordinatorLayout) view, i);
        this.f22238f = 0;
    }

    /* renamed from: c */
    public int mo21698c(@NonNull View view) {
        return view.getMeasuredHeight();
    }

    /* renamed from: d */
    public final int m21697d() {
        return this.f22238f;
    }

    /* renamed from: e */
    public boolean m21696e() {
        return false;
    }

    /* renamed from: c */
    public final void m21699c(int i) {
        this.f22239g = i;
    }

    /* renamed from: c */
    public final int m21700c() {
        return this.f22239g;
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public final int m21705a(View view) {
        if (this.f22239g == 0) {
            return 0;
        }
        float b = mo21701b(view);
        int i = this.f22239g;
        return MathUtils.m39902a((int) (b * i), 0, i);
    }
}
