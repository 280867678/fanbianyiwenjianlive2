package com.niming.weipa.widget;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/* renamed from: com.niming.weipa.widget.a */
/* loaded from: classes2.dex */
public class LinkTouchMovementMethod extends LinkMovementMethod {

    /* renamed from: a */
    private ClickableSpan f33034a;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f33034a = m6133a(textView, spannable, motionEvent);
            ClickableSpan clickableSpan = this.f33034a;
            if (clickableSpan != null) {
                Selection.setSelection(spannable, spannable.getSpanStart(clickableSpan), spannable.getSpanEnd(this.f33034a));
            }
        } else if (motionEvent.getAction() == 2) {
            ClickableSpan a = m6133a(textView, spannable, motionEvent);
            ClickableSpan clickableSpan2 = this.f33034a;
            if (!(clickableSpan2 == null || a == clickableSpan2)) {
                this.f33034a = null;
                Selection.removeSelection(spannable);
            }
        } else {
            if (this.f33034a != null) {
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.f33034a = null;
            Selection.removeSelection(spannable);
        }
        return this.f33034a != null;
    }

    /* renamed from: a */
    private ClickableSpan m6133a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y + textView.getScrollY()), scrollX);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (clickableSpanArr.length > 0) {
            return clickableSpanArr[0];
        }
        return null;
    }

    /* renamed from: a */
    public boolean m6134a() {
        return this.f33034a != null;
    }
}
