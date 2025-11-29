package com.alipay.sdk.widget;

import android.view.animation.Animation;
import com.alipay.sdk.widget.j;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class m extends j.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ p f405a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f406b;
    final /* synthetic */ j c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j jVar, p pVar, String str) {
        super(jVar, null);
        this.c = jVar;
        this.f405a = pVar;
        this.f406b = str;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        p pVar;
        this.c.removeView(this.f405a);
        pVar = this.c.x;
        pVar.a(this.f406b);
        this.c.v = false;
    }
}
