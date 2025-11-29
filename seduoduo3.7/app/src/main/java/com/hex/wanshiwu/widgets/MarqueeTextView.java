package com.hex.wanshiwu.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public class MarqueeTextView extends AppCompatTextView {

    /* renamed from: f */
    public boolean f32422f = false;

    public MarqueeTextView(Context context) {
        super(context);
    }

    /* renamed from: e */
    public void m8771e() {
        this.f32422f = true;
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.f32422f) {
            return super.isFocused();
        }
        return true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        m8771e();
        super.onDetachedFromWindow();
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
