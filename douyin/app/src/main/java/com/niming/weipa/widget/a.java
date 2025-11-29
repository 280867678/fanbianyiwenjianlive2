package com.niming.weipa.widget;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: LinkTouchMovementMethod.java */
/* loaded from: classes2.dex */
public class a extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    private ClickableSpan f9369a;

    private ClickableSpan a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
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

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f9369a = a(textView, spannable, motionEvent);
            ClickableSpan clickableSpan = this.f9369a;
            if (clickableSpan != null) {
                Selection.setSelection(spannable, spannable.getSpanStart(clickableSpan), spannable.getSpanEnd(this.f9369a));
            }
        } else if (motionEvent.getAction() == 2) {
            ClickableSpan a2 = a(textView, spannable, motionEvent);
            ClickableSpan clickableSpan2 = this.f9369a;
            if (!(clickableSpan2 == null || a2 == clickableSpan2)) {
                this.f9369a = null;
                Selection.removeSelection(spannable);
            }
        } else {
            if (this.f9369a != null) {
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.f9369a = null;
            Selection.removeSelection(spannable);
        }
        return this.f9369a != null;
    }

    public boolean a() {
        return this.f9369a != null;
    }
}
