package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.AbstractC4825c;
import com.google.android.material.circularreveal.C4823b;

/* loaded from: classes.dex */
public class CircularRevealCardView extends MaterialCardView implements AbstractC4825c {

    /* renamed from: s */
    private final C4823b f18664s;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18664s = new C4823b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    /* renamed from: a */
    public void mo10724a() {
        this.f18664s.m10749a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    /* renamed from: b */
    public void mo10723b() {
        this.f18664s.m10748b();
    }

    @Override // com.google.android.material.circularreveal.C4823b.AbstractC4824a
    /* renamed from: c */
    public void mo10722c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.C4823b.AbstractC4824a
    /* renamed from: d */
    public boolean mo10721d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        C4823b c4823b = this.f18664s;
        if (c4823b != null) {
            c4823b.m10747c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m10725x102e506c() {
        return this.f18664s.m10745e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public int getCircularRevealScrimColor() {
        return this.f18664s.m10744f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public AbstractC4825c.C4830e getRevealInfo() {
        return this.f18664s.m10742h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4823b c4823b = this.f18664s;
        return c4823b != null ? c4823b.m10740j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo10719x72714ee0(Drawable drawable) {
        this.f18664s.m10739k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public void setCircularRevealScrimColor(int i) {
        this.f18664s.m10738l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public void setRevealInfo(AbstractC4825c.C4830e c4830e) {
        this.f18664s.m10737m(c4830e);
    }
}
