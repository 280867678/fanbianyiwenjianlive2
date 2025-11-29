package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class m extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f421a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f422b;
    final /* synthetic */ j c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j jVar, p pVar, String str) {
        super(jVar, null);
        this.c = jVar;
        this.f421a = pVar;
        this.f422b = str;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        p pVar;
        this.c.removeView(this.f421a);
        pVar = this.c.x;
        pVar.a(this.f422b);
        this.c.v = false;
    }
}
