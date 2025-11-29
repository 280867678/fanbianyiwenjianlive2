package com.androidkun.xtablayout;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.design.C0318R;
import android.support.p022v7.widget.TintTypedArray;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public final class TabItem extends View {

    /* renamed from: a */
    final CharSequence f9443a;

    /* renamed from: b */
    final Drawable f9444b;

    /* renamed from: c */
    final int f9445c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0318R.styleable.TabItem);
        this.f9443a = obtainStyledAttributes.getText(C0318R.styleable.TabItem_android_text);
        this.f9444b = obtainStyledAttributes.getDrawable(C0318R.styleable.TabItem_android_icon);
        this.f9445c = obtainStyledAttributes.getResourceId(C0318R.styleable.TabItem_android_layout, 0);
        obtainStyledAttributes.recycle();
    }
}
