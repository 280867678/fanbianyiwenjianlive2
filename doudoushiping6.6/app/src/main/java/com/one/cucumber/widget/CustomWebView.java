package com.one.cucumber.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* loaded from: classes4.dex */
public class CustomWebView extends AppThemeWebView {

    /* renamed from: a */
    private AbstractC10912a f37161a;

    /* renamed from: com.one.cucumber.widget.CustomWebView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10912a {
        /* renamed from: a */
        void m35458a();

        /* renamed from: b */
        void m35457b();
    }

    public CustomWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CustomWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomWebView(Context context) {
        super(context);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10912a aVar;
        AbstractC10912a aVar2;
        if (motionEvent.getAction() == 0 && (aVar2 = this.f37161a) != null) {
            aVar2.m35458a();
        }
        if (motionEvent.getAction() == 1 && (aVar = this.f37161a) != null) {
            aVar.m35457b();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTouchScreenListener(AbstractC10912a aVar) {
        this.f37161a = aVar;
    }
}
