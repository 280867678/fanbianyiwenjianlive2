package com.gg.ssp.ui.widget.xpopup.a;

import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import com.gg.ssp.ui.widget.xpopup.b.a;

/* compiled from: TranslateAnimator */
public class l extends e {
    private float c;
    private float d;
    private int e;
    private int f;
    private float g;
    private float h;
    private boolean i = false;

    public l(View view, a aVar) {
        super(view, aVar);
    }

    @Override // com.gg.ssp.ui.widget.xpopup.a.e
    public void a() {
        if (!this.i) {
            this.g = this.a.getTranslationX();
            this.h = this.a.getTranslationY();
            this.i = true;
        }
        d();
        this.c = this.a.getTranslationX();
        this.d = this.a.getTranslationY();
        this.e = this.a.getMeasuredWidth();
        this.f = this.a.getMeasuredHeight();
    }

    private void d() {
        int i2 = m.a[this.b.ordinal()];
        if (i2 == 1) {
            this.a.setTranslationX((float) (-this.a.getRight()));
        } else if (i2 == 2) {
            this.a.setTranslationY((float) (-this.a.getBottom()));
        } else if (i2 == 3) {
            this.a.setTranslationX((float) (((View) this.a.getParent()).getMeasuredWidth() - this.a.getLeft()));
        } else if (i2 == 4) {
            this.a.setTranslationY((float) (((View) this.a.getParent()).getMeasuredHeight() - this.a.getTop()));
        }
    }

    @Override // com.gg.ssp.ui.widget.xpopup.a.e
    public void b() {
        this.a.animate().translationX(this.g).translationY(this.h).setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) com.gg.ssp.ui.widget.xpopup.a.b()).start();
    }

    @Override // com.gg.ssp.ui.widget.xpopup.a.e
    public void c() {
        int i2 = m.a[this.b.ordinal()];
        if (i2 == 1) {
            this.c -= (float) (this.a.getMeasuredWidth() - this.e);
        } else if (i2 == 2) {
            this.d -= (float) (this.a.getMeasuredHeight() - this.f);
        } else if (i2 == 3) {
            this.c += (float) (this.a.getMeasuredWidth() - this.e);
        } else if (i2 == 4) {
            this.d += (float) (this.a.getMeasuredHeight() - this.f);
        }
        this.a.animate().translationX(this.c).translationY(this.d).setInterpolator(new FastOutSlowInInterpolator()).setDuration((long) com.gg.ssp.ui.widget.xpopup.a.b()).start();
    }
}
