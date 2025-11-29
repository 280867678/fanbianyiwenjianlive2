package com.alipay.sdk.widget;

import android.view.animation.Animation;

class l extends a {
    final /* synthetic */ p a;
    final /* synthetic */ j b;

    l(j jVar, p pVar) {
        this.b = jVar;
        this.a = pVar;
        super();
    }

    public void onAnimationEnd(Animation animation) {
        this.a.a();
        this.b.v = false;
    }
}
