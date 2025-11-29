package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.C4209R;

/* loaded from: classes2.dex */
public class TabItem extends View {

    /* renamed from: a */
    public final CharSequence f24624a;

    /* renamed from: b */
    public final Drawable f24625b;

    /* renamed from: c */
    public final int f24626c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray a = TintTypedArray.m42709a(context, attributeSet, C4209R.styleable.TabItem);
        this.f24624a = a.m42699d(C4209R.styleable.TabItem_android_text);
        this.f24625b = a.m42718a(C4209R.styleable.TabItem_android_icon);
        this.f24626c = a.m42689g(C4209R.styleable.TabItem_android_layout, 0);
        a.m42694f();
    }
}
