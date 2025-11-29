package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: a */
    public final CharSequence f23631a;

    /* renamed from: b */
    public final Drawable f23632b;

    /* renamed from: c */
    public final int f23633c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m41680a(context, attributeSet, C3162R.styleable.TabItem);
        this.f23631a = a.m41670e(C3162R.styleable.TabItem_android_text);
        this.f23632b = a.m41677b(C3162R.styleable.TabItem_android_icon);
        this.f23633c = a.m41665g(C3162R.styleable.TabItem_android_layout, 0);
        a.m41678b();
    }
}
