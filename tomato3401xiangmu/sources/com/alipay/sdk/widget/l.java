package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.j;

/* loaded from: classes2.dex */
public class l extends j.a {

    /* renamed from: a */
    final /* synthetic */ p f419a;

    /* renamed from: b */
    final /* synthetic */ j f420b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, p pVar) {
        super(jVar, null);
        this.f420b = jVar;
        this.f419a = pVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f419a.a();
        this.f420b.v = false;
    }
}
