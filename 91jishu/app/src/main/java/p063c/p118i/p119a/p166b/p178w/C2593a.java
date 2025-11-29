package p063c.p118i.p119a.p166b.p178w;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.AbstractC0486b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* renamed from: c.i.a.b.w.a */
/* loaded from: classes.dex */
public class C2593a extends Drawable implements AbstractC2630p, AbstractC0486b {

    /* renamed from: a */
    private C2595b f11824a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.w.a$b */
    /* loaded from: classes.dex */
    public static final class C2595b extends Drawable.ConstantState {

        /* renamed from: a */
        C2606h f11825a;

        /* renamed from: b */
        boolean f11826b;

        public C2595b(C2595b c2595b) {
            this.f11825a = (C2606h) c2595b.f11825a.getConstantState().newDrawable();
            this.f11826b = c2595b.f11826b;
        }

        public C2595b(C2606h c2606h) {
            this.f11825a = c2606h;
            this.f11826b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a */
        public C2593a newDrawable() {
            return new C2593a(new C2595b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }
    }

    private C2593a(C2595b c2595b) {
        this.f11824a = c2595b;
    }

    public C2593a(C2614m c2614m) {
        this(new C2595b(new C2606h(c2614m)));
    }

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a */
    public C2593a mutate() {
        this.f11824a = new C2595b(this.f11824a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C2595b c2595b = this.f11824a;
        if (c2595b.f11826b) {
            c2595b.f11825a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11824a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f11824a.f11825a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11824a.f11825a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f11824a.f11825a.setState(iArr)) {
            onStateChange = true;
        }
        boolean m16617e = C2596b.m16617e(iArr);
        C2595b c2595b = this.f11824a;
        if (c2595b.f11826b != m16617e) {
            c2595b.f11826b = m16617e;
            return true;
        }
        return onStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11824a.f11825a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11824a.f11825a.setColorFilter(colorFilter);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        this.f11824a.f11825a.setShapeAppearanceModel(c2614m);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        this.f11824a.f11825a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        this.f11824a.f11825a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f11824a.f11825a.setTintMode(mode);
    }
}
