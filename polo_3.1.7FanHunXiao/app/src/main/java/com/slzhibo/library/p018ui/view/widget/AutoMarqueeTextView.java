package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.p004v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.util.AttributeSet;

/* renamed from: com.slzhibo.library.ui.view.widget.AutoMarqueeTextView */
/* loaded from: classes2.dex */
public class AutoMarqueeTextView extends AppCompatTextView {
    public AutoMarqueeTextView(Context context) {
        super(context);
        m14381a();
    }

    /* renamed from: a */
    public final void m14381a() {
        setFocusable(true);
        setFocusableInTouchMode(true);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setMarqueeRepeatLimit(-1);
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            super.onFocusChanged(z, i, rect);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            super.onWindowFocusChanged(z);
        }
    }

    public AutoMarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14381a();
    }

    public AutoMarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14381a();
    }
}
