package b.b.a.a.q;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public class f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f2234b;

    public f(d dVar) {
        this.f2234b = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        d dVar = this.f2234b;
        float rotation = dVar.s.getRotation();
        if (dVar.m == rotation) {
            return true;
        }
        dVar.m = rotation;
        dVar.s();
        return true;
    }
}
