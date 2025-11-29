package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.support.design.C0318R;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes4.dex */
class TabItem extends View {

    /* renamed from: a */
    final CharSequence f37613a;

    /* renamed from: b */
    final Drawable f37614b;

    /* renamed from: c */
    final int f37615c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.TabItem);
        this.f37613a = obtainStyledAttributes.getText(C0318R.styleable.TabItem_android_text);
        this.f37614b = obtainStyledAttributes.getDrawable(C0318R.styleable.TabItem_android_icon);
        this.f37615c = obtainStyledAttributes.getResourceId(C0318R.styleable.TabItem_android_layout, 0);
        obtainStyledAttributes.recycle();
    }
}
