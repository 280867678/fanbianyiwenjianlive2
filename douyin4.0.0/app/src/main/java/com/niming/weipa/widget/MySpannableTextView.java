package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public class MySpannableTextView extends AppCompatTextView {

    /* renamed from: a */
    private LinkTouchMovementMethod f32872a;

    public MySpannableTextView(Context context) {
        super(context);
    }

    public MySpannableTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MySpannableTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        LinkTouchMovementMethod aVar = this.f32872a;
        return aVar != null ? aVar.m6134a() : onTouchEvent;
    }

    public void setLinkTouchMovementMethod(LinkTouchMovementMethod aVar) {
        this.f32872a = aVar;
    }
}
