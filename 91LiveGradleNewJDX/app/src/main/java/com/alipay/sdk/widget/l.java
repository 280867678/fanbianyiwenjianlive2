package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class l extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f403a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ j f404b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, p pVar) {
        super(jVar, null);
        this.f404b = jVar;
        this.f403a = pVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f403a.a();
        this.f404b.v = false;
    }
}
