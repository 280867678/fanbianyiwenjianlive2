package com.niming.weipa.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;

/* loaded from: classes2.dex */
public class YEditText extends AppCompatEditText {
    private String r0;

    public YEditText(Context context) {
        super(context);
        a();
    }

    private void a() {
        this.r0 = getHint().toString();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            setHint("");
        } else {
            setHint(this.r0);
        }
        super.onFocusChanged(z, i, rect);
    }

    public YEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
