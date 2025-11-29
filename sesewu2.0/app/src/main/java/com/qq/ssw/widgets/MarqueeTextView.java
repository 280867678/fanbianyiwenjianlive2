package com.qq.ssw.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* renamed from: com.qq.ssw.widgets.MarqueeTextView */
/* loaded from: classes.dex */
public class MarqueeTextView extends AppCompatTextView {

    /* renamed from: f */
    public boolean f3206f = false;

    public MarqueeTextView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.f3206f) {
            return super.isFocused();
        }
        return true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f3206f = true;
        super.onDetachedFromWindow();
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
