package b.b.a.a.v;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import b.b.a.a.x.g;
import b.b.a.a.x.j;
import b.b.a.a.x.n;

/* loaded from: classes.dex */
public class a extends Drawable implements n, a.h.d.l.a {

    /* renamed from: b  reason: collision with root package name */
    public b f2322b;

    /* loaded from: classes.dex */
    public static final class b extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public g f2323a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2324b;

        public b(b bVar) {
            this.f2323a = (g) bVar.f2323a.f2342b.newDrawable();
            this.f2324b = bVar.f2324b;
        }

        public b(g gVar) {
            this.f2323a = gVar;
            this.f2324b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(new b(this), null);
        }
    }

    public a(b bVar, C0047a aVar) {
        this.f2322b = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f2322b;
        if (bVar.f2324b) {
            bVar.f2323a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2322b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2322b.f2323a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2322b = new b(this.f2322b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2322b.f2323a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.f2322b.f2323a.setState(iArr)) {
            onStateChange = true;
        }
        boolean c2 = b.b.a.a.v.b.c(iArr);
        b bVar = this.f2322b;
        if (bVar.f2324b == c2) {
            return onStateChange;
        }
        bVar.f2324b = c2;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2322b.f2323a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2322b.f2323a.setColorFilter(colorFilter);
    }

    @Override // b.b.a.a.x.n
    public void setShapeAppearanceModel(j jVar) {
        g gVar = this.f2322b.f2323a;
        gVar.f2342b.f2349a = jVar;
        gVar.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTint(int i) {
        this.f2322b.f2323a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintList(ColorStateList colorStateList) {
        this.f2322b.f2323a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, a.h.d.l.a
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2322b.f2323a.setTintMode(mode);
    }

    public a(j jVar) {
        this.f2322b = new b(new g(jVar));
    }
}
