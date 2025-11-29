package com.qq.ssw.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: com.qq.ssw.widgets.BaseView */
/* loaded from: classes.dex */
public abstract class BaseView extends View {
    public BaseView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public abstract void mo11356a();

    public BaseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo11356a();
    }
}
