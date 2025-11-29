package android.support.design.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.design.C0318R;
import android.support.p022v7.widget.TintTypedArray;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
public final class TabItem extends View {

    /* renamed from: a */
    final CharSequence f1382a;

    /* renamed from: b */
    final Drawable f1383b;

    /* renamed from: c */
    final int f1384c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, C0318R.styleable.TabItem);
        this.f1382a = obtainStyledAttributes.getText(C0318R.styleable.TabItem_android_text);
        this.f1383b = obtainStyledAttributes.getDrawable(C0318R.styleable.TabItem_android_icon);
        this.f1384c = obtainStyledAttributes.getResourceId(C0318R.styleable.TabItem_android_layout, 0);
        obtainStyledAttributes.recycle();
    }
}
