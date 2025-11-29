package com.niming.weipa.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

/* loaded from: classes2.dex */
public class YEditText extends AppCompatEditText {

    /* renamed from: a */
    private String f33033a;

    public YEditText(Context context) {
        super(context);
        m6135a();
    }

    public YEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m6135a();
    }

    /* renamed from: a */
    private void m6135a() {
        this.f33033a = getHint().toString();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            setHint("");
        } else {
            setHint(this.f33033a);
        }
        super.onFocusChanged(z, i, rect);
    }
}
