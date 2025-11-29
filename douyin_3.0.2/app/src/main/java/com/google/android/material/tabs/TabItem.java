package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.C3846R;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: a */
    public final CharSequence f22598a;

    /* renamed from: b */
    public final Drawable f22599b;

    /* renamed from: c */
    public final int f22600c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m37788a(context, attributeSet, C3846R.styleable.TabItem);
        this.f22598a = a.m37778d(C3846R.styleable.TabItem_android_text);
        this.f22599b = a.m37797a(C3846R.styleable.TabItem_android_icon);
        this.f22600c = a.m37769g(C3846R.styleable.TabItem_android_layout, 0);
        a.m37776e();
    }
}
