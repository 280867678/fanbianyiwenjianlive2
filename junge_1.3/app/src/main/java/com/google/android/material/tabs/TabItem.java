package com.google.android.material.tabs;

import a.b.d.a.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import b.b.a.a.b;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f2786b;

    /* renamed from: c  reason: collision with root package name */
    public final Drawable f2787c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2788d;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int resourceId;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.y);
        this.f2786b = obtainStyledAttributes.getText(2);
        this.f2787c = (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : a.b(context, resourceId);
        this.f2788d = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
    }
}
