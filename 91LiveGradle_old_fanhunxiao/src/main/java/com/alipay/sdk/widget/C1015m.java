package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.C1011j;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.m */
public class C1015m extends C1011j.AbstractanimationAnimation$AnimationListenerC1012a {

    /* renamed from: a */
    final /* synthetic */ C1018p f1109a;

    /* renamed from: b */
    final /* synthetic */ String f1110b;

    /* renamed from: c */
    final /* synthetic */ C1011j f1111c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C1015m(C1011j jVar, C1018p pVar, String str) {
        super(jVar, null);
        this.f1111c = jVar;
        this.f1109a = pVar;
        this.f1110b = str;
    }

    public void onAnimationEnd(Animation animation) {
        this.f1111c.removeView(this.f1109a);
        this.f1111c.f1104x.mo12775a(this.f1110b);
        this.f1111c.f1102v = false;
    }
}
