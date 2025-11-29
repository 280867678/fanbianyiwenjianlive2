package d.b.a.q.r.e;

import a.b.a.g0;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d.b.a.q.p.q;
import d.b.a.q.p.u;
import d.b.a.q.r.g.c;
import d.b.a.w.j;

/* compiled from: DrawableResource.java */
/* loaded from: classes.dex */
public abstract class b<T extends Drawable> implements u<T>, q {

    /* renamed from: a  reason: collision with root package name */
    protected final T f7021a;

    public b(T t) {
        this.f7021a = (T) ((Drawable) j.a(t));
    }

    public void initialize() {
        T t = this.f7021a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof c) {
            ((c) t).d().prepareToDraw();
        }
    }

    @Override // d.b.a.q.p.u
    @g0
    public final T get() {
        Drawable.ConstantState constantState = this.f7021a.getConstantState();
        if (constantState == null) {
            return this.f7021a;
        }
        return (T) constantState.newDrawable();
    }
}
