package b.b.a.a.f;

import a.h.j.m;
import a.h.j.w.d;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f2100a;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f2100a = swipeDismissBehavior;
    }

    @Override // a.h.j.w.d
    public boolean a(View view, d.a aVar) {
        boolean z = false;
        if (!this.f2100a.B(view)) {
            return false;
        }
        WeakHashMap<View, String> weakHashMap = m.f910a;
        boolean z2 = view.getLayoutDirection() == 1;
        int i = this.f2100a.f2707c;
        if ((i == 0 && z2) || (i == 1 && !z2)) {
            z = true;
        }
        int width = view.getWidth();
        if (z) {
            width = -width;
        }
        m.o(view, width);
        view.setAlpha(0.0f);
        this.f2100a.getClass();
        return true;
    }
}
