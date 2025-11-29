package p063c.p118i.p119a.p166b.p178w;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.AbstractC0475b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* renamed from: c.i.a.b.w.a */
/* loaded from: classes.dex */
public class C2575a extends Drawable implements AbstractC2612p, AbstractC0475b {

    /* renamed from: a */
    private C2577b f11818a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.b.w.a$b */
    /* loaded from: classes.dex */
    public static final class C2577b extends Drawable.ConstantState {

        /* renamed from: a */
        C2588h f11819a;

        /* renamed from: b */
        boolean f11820b;

        public C2577b(C2577b c2577b) {
            this.f11819a = (C2588h) c2577b.f11819a.getConstantState().newDrawable();
            this.f11820b = c2577b.f11820b;
        }

        public C2577b(C2588h c2588h) {
            this.f11819a = c2588h;
            this.f11820b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a */
        public C2575a newDrawable() {
            return new C2575a(new C2577b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }
    }

    private C2575a(C2577b c2577b) {
        this.f11818a = c2577b;
    }

    public C2575a(C2596m c2596m) {
        this(new C2577b(new C2588h(c2596m)));
    }

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a */
    public C2575a mutate() {
        this.f11818a = new C2577b(this.f11818a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C2577b c2577b = this.f11818a;
        if (c2577b.f11820b) {
            c2577b.f11819a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11818a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f11818a.f11819a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11818a.f11819a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f11818a.f11819a.setState(iArr)) {
            onStateChange = true;
        }
        boolean m12806e = C2578b.m12806e(iArr);
        C2577b c2577b = this.f11818a;
        if (c2577b.f11820b != m12806e) {
            c2577b.f11820b = m12806e;
            return true;
        }
        return onStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11818a.f11819a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11818a.f11819a.setColorFilter(colorFilter);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        this.f11818a.f11819a.setShapeAppearanceModel(c2596m);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTint(int i) {
        this.f11818a.f11819a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintList(ColorStateList colorStateList) {
        this.f11818a.f11819a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f11818a.f11819a.setTintMode(mode);
    }
}
