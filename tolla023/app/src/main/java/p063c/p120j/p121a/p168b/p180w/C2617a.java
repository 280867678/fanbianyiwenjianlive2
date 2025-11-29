package p063c.p120j.p121a.p168b.p180w;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.AbstractC0486b;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* renamed from: c.j.a.b.w.a */
/* loaded from: classes.dex */
public class C2617a extends Drawable implements AbstractC2654p, AbstractC0486b {

    /* renamed from: a */
    private C2619b f11852a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.b.w.a$b */
    /* loaded from: classes.dex */
    public static final class C2619b extends Drawable.ConstantState {

        /* renamed from: a */
        C2630h f11853a;

        /* renamed from: b */
        boolean f11854b;

        public C2619b(C2619b c2619b) {
            this.f11853a = (C2630h) c2619b.f11853a.getConstantState().newDrawable();
            this.f11854b = c2619b.f11854b;
        }

        public C2619b(C2630h c2630h) {
            this.f11853a = c2630h;
            this.f11854b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* renamed from: a */
        public C2617a newDrawable() {
            return new C2617a(new C2619b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }
    }

    private C2617a(C2619b c2619b) {
        this.f11852a = c2619b;
    }

    public C2617a(C2638m c2638m) {
        this(new C2619b(new C2630h(c2638m)));
    }

    @Override // android.graphics.drawable.Drawable
    /* renamed from: a */
    public C2617a mutate() {
        this.f11852a = new C2619b(this.f11852a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C2619b c2619b = this.f11852a;
        if (c2619b.f11854b) {
            c2619b.f11853a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11852a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f11852a.f11853a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11852a.f11853a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f11852a.f11853a.setState(iArr)) {
            onStateChange = true;
        }
        boolean m17624e = C2620b.m17624e(iArr);
        C2619b c2619b = this.f11852a;
        if (c2619b.f11854b != m17624e) {
            c2619b.f11854b = m17624e;
            return true;
        }
        return onStateChange;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11852a.f11853a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11852a.f11853a.setColorFilter(colorFilter);
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        this.f11852a.f11853a.setShapeAppearanceModel(c2638m);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTint(int i) {
        this.f11852a.f11853a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        this.f11852a.f11853a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f11852a.f11853a.setTintMode(mode);
    }
}
