package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.C1065j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.l */
/* loaded from: classes.dex */
public class C1068l extends C1065j.AbstractanimationAnimation$AnimationListenerC1066a {

    /* renamed from: a */
    final /* synthetic */ C1072p f719a;

    /* renamed from: b */
    final /* synthetic */ C1065j f720b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1068l(C1065j jVar, C1072p pVar) {
        super(jVar, null);
        this.f720b = jVar;
        this.f719a = pVar;
    }

    @Override // com.alipay.sdk.widget.C1065j.AbstractanimationAnimation$AnimationListenerC1066a, android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f719a.m1919a();
        this.f720b.f713v = false;
    }
}
