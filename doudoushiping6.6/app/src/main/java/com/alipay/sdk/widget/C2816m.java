package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.C2812j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.m */
/* loaded from: classes2.dex */
public class C2816m extends C2812j.AbstractanimationAnimation$AnimationListenerC2813a {

    /* renamed from: b */
    final /* synthetic */ C2819p f5836b;

    /* renamed from: c */
    final /* synthetic */ String f5837c;

    /* renamed from: d */
    final /* synthetic */ C2812j f5838d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2816m(C2812j jVar, C2819p pVar, String str) {
        super(jVar, null);
        this.f5838d = jVar;
        this.f5836b = pVar;
        this.f5837c = str;
    }

    @Override // com.alipay.sdk.widget.C2812j.AbstractanimationAnimation$AnimationListenerC2813a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        C2819p pVar;
        this.f5838d.removeView(this.f5836b);
        pVar = this.f5838d.f5830x;
        pVar.m66463a(this.f5837c);
        this.f5838d.f5828v = false;
    }
}
