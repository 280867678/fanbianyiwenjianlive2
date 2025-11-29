package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* loaded from: classes.dex */
public final class CalendarItemStyle {
    @NonNull

    /* renamed from: a */
    public final Rect f22660a;

    /* renamed from: b */
    public final ColorStateList f22661b;

    /* renamed from: c */
    public final ColorStateList f22662c;

    /* renamed from: d */
    public final ColorStateList f22663d;

    /* renamed from: e */
    public final int f22664e;

    /* renamed from: f */
    public final ShapeAppearanceModel f22665f;

    public CalendarItemStyle(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, ShapeAppearanceModel shapeAppearanceModel, @NonNull Rect rect) {
        Preconditions.m39787a(rect.left);
        Preconditions.m39787a(rect.top);
        Preconditions.m39787a(rect.right);
        Preconditions.m39787a(rect.bottom);
        this.f22660a = rect;
        this.f22661b = colorStateList2;
        this.f22662c = colorStateList;
        this.f22663d = colorStateList3;
        this.f22664e = i;
        this.f22665f = shapeAppearanceModel;
    }

    @NonNull
    /* renamed from: a */
    public static CalendarItemStyle m21037a(@NonNull Context context, @StyleRes int i) {
        Preconditions.m39781a(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, C3162R.styleable.MaterialCalendarItem);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(C3162R.styleable.MaterialCalendarItem_android_insetLeft, 0), obtainStyledAttributes.getDimensionPixelOffset(C3162R.styleable.MaterialCalendarItem_android_insetTop, 0), obtainStyledAttributes.getDimensionPixelOffset(C3162R.styleable.MaterialCalendarItem_android_insetRight, 0), obtainStyledAttributes.getDimensionPixelOffset(C3162R.styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList a = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList a2 = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList a3 = MaterialResources.m20256a(context, obtainStyledAttributes, C3162R.styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        ShapeAppearanceModel a4 = ShapeAppearanceModel.m20134a(context, obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendarItem_itemShapeAppearance, 0), obtainStyledAttributes.getResourceId(C3162R.styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m20111a();
        obtainStyledAttributes.recycle();
        return new CalendarItemStyle(a, a2, a3, dimensionPixelSize, a4, rect);
    }

    /* renamed from: b */
    public int m21035b() {
        return this.f22660a.top;
    }

    /* renamed from: a */
    public void m21036a(@NonNull TextView textView) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable();
        materialShapeDrawable.setShapeAppearanceModel(this.f22665f);
        materialShapeDrawable2.setShapeAppearanceModel(this.f22665f);
        materialShapeDrawable.m20200a(this.f22662c);
        materialShapeDrawable.m20206a(this.f22664e, this.f22663d);
        textView.setTextColor(this.f22661b);
        Drawable rippleDrawable = Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(this.f22661b.withAlpha(30), materialShapeDrawable, materialShapeDrawable2) : materialShapeDrawable;
        Rect rect = this.f22660a;
        ViewCompat.m39644a(textView, new InsetDrawable(rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }

    /* renamed from: a */
    public int m21038a() {
        return this.f22660a.bottom;
    }
}
