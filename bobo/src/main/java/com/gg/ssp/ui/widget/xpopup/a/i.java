package com.gg.ssp.ui.widget.xpopup.a;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.gg.ssp.ui.widget.xpopup.a;

/* compiled from: ShadowBgAnimator */
public class i extends e {
    public ArgbEvaluator c = new ArgbEvaluator();
    public int d = 0;
    public boolean e = false;

    public i(View view) {
        super(view);
    }

    public i() {
    }

    @Override // com.gg.ssp.ui.widget.xpopup.a.e
    public void a() {
        this.a.setBackgroundColor(this.d);
    }

    @Override // com.gg.ssp.ui.widget.xpopup.a.e
    public void b() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.c, Integer.valueOf(this.d), Integer.valueOf(a.a()));
        ofObject.addUpdateListener(new j(this));
        ofObject.setInterpolator(new FastOutSlowInInterpolator());
        ofObject.setDuration(this.e ? 0 : (long) a.c()).start();
    }

    @Override // com.gg.ssp.ui.widget.xpopup.a.e
    public void c() {
        ValueAnimator ofObject = ValueAnimator.ofObject(this.c, Integer.valueOf(a.a()), Integer.valueOf(this.d));
        ofObject.addUpdateListener(new k(this));
        ofObject.setInterpolator(new FastOutSlowInInterpolator());
        ofObject.setDuration(this.e ? 0 : (long) a.c()).start();
    }
}
