package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RelativeCornerSize;

/* loaded from: classes.dex */
public class RadialViewGroup extends ConstraintLayout {

    /* renamed from: A */
    public MaterialShapeDrawable f23944A;

    /* renamed from: y */
    public final Runnable f23945y;

    /* renamed from: z */
    public int f23946z;

    public RadialViewGroup(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static boolean m19476b(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.m39627b());
        }
        m19471h();
    }

    /* renamed from: d */
    public void mo19475d(@Dimension int i) {
        this.f23946z = i;
        m19472g();
    }

    /* renamed from: e */
    public final Drawable m19474e() {
        this.f23944A = new MaterialShapeDrawable();
        this.f23944A.m20191a(new RelativeCornerSize(0.5f));
        this.f23944A.m20200a(ColorStateList.valueOf(-1));
        return this.f23944A;
    }

    @Dimension
    /* renamed from: f */
    public int m19473f() {
        return this.f23946z;
    }

    /* renamed from: g */
    public void m19472g() {
        int childCount = getChildCount();
        int i = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (m19476b(getChildAt(i2))) {
                i++;
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m40476c(this);
        float f = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != C3162R.C3166id.circle_center && !m19476b(childAt)) {
                constraintSet.m40497a(childAt.getId(), C3162R.C3166id.circle_center, this.f23946z, f);
                f += 360.0f / (childCount - i);
            }
        }
        constraintSet.m40479b(this);
    }

    /* renamed from: h */
    public final void m19471h() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f23945y);
            handler.post(this.f23945y);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m19472g();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m19471h();
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i) {
        this.f23944A.m20200a(ColorStateList.valueOf(i));
    }

    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C3162R.C3168layout.material_radial_view_group, this);
        ViewCompat.m39644a(this, m19474e());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.RadialViewGroup, i, 0);
        this.f23946z = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.RadialViewGroup_materialCircleRadius, 0);
        this.f23945y = new Runnable() { // from class: com.google.android.material.timepicker.RadialViewGroup.1
            @Override // java.lang.Runnable
            public void run() {
                RadialViewGroup.this.m19472g();
            }
        };
        obtainStyledAttributes.recycle();
    }
}
