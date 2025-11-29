package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.f0;
import com.google.android.material.R;

/* loaded from: classes.dex */
public class TabItem extends View {
    public final CharSequence o0;
    public final Drawable p0;
    public final int q0;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f0 a2 = f0.a(context, attributeSet, R.styleable.TabItem);
        this.o0 = a2.g(R.styleable.TabItem_android_text);
        this.p0 = a2.b(R.styleable.TabItem_android_icon);
        this.q0 = a2.g(R.styleable.TabItem_android_layout, 0);
        a2.g();
    }
}
