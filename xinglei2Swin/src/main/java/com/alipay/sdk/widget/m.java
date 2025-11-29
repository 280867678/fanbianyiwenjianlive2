package com.alipay.sdk.widget;

import android.view.animation.Animation;

class m extends a {
    final /* synthetic */ p a;
    final /* synthetic */ String b;
    final /* synthetic */ j c;

    m(j jVar, p pVar, String str) {
        this.c = jVar;
        this.a = pVar;
        this.b = str;
        super();
    }

    public void onAnimationEnd(Animation animation) {
        this.c.removeView(this.a);
        this.c.x.a(this.b);
        this.c.v = false;
    }
}
