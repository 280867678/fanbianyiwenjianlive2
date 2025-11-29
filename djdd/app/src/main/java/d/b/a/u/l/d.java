package d.b.a.u.l;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import d.b.a.u.l.f;

/* compiled from: DrawableCrossFadeTransition.java */
/* loaded from: classes.dex */
public class d implements f<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f7237a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f7238b;

    public d(int i2, boolean z) {
        this.f7237a = i2;
        this.f7238b = z;
    }

    public boolean a(Drawable drawable, f.a aVar) {
        Drawable d2 = aVar.d();
        if (d2 == null) {
            d2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{d2, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f7238b);
        transitionDrawable.startTransition(this.f7237a);
        aVar.d(transitionDrawable);
        return true;
    }
}
