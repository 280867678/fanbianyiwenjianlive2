package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.C1065j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.m */
/* loaded from: classes.dex */
public class C1069m extends C1065j.AbstractanimationAnimation$AnimationListenerC1066a {

    /* renamed from: a */
    final /* synthetic */ C1072p f721a;

    /* renamed from: b */
    final /* synthetic */ String f722b;

    /* renamed from: c */
    final /* synthetic */ C1065j f723c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1069m(C1065j jVar, C1072p pVar, String str) {
        super(jVar, null);
        this.f723c = jVar;
        this.f721a = pVar;
        this.f722b = str;
    }

    @Override // com.alipay.sdk.widget.C1065j.AbstractanimationAnimation$AnimationListenerC1066a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        C1072p pVar;
        this.f723c.removeView(this.f721a);
        pVar = this.f723c.f715x;
        pVar.m1914a(this.f722b);
        this.f723c.f713v = false;
    }
}
