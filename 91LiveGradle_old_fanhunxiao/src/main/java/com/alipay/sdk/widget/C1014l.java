package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.C1011j;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.l */
public class C1014l extends C1011j.AbstractanimationAnimation$AnimationListenerC1012a {

    /* renamed from: a */
    final /* synthetic */ C1018p f1107a;

    /* renamed from: b */
    final /* synthetic */ C1011j f1108b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C1014l(C1011j jVar, C1018p pVar) {
        super(jVar, null);
        this.f1108b = jVar;
        this.f1107a = pVar;
    }

    public void onAnimationEnd(Animation animation) {
        this.f1107a.mo12773a();
        this.f1108b.f1102v = false;
    }
}
