package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.C2812j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.l */
/* loaded from: classes2.dex */
public class C2815l extends C2812j.AbstractanimationAnimation$AnimationListenerC2813a {

    /* renamed from: b */
    final /* synthetic */ C2819p f5834b;

    /* renamed from: c */
    final /* synthetic */ C2812j f5835c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2815l(C2812j jVar, C2819p pVar) {
        super(jVar, null);
        this.f5835c = jVar;
        this.f5834b = pVar;
    }

    @Override // com.alipay.sdk.widget.C2812j.AbstractanimationAnimation$AnimationListenerC2813a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f5834b.m66468a();
        this.f5835c.f5828v = false;
    }
}
