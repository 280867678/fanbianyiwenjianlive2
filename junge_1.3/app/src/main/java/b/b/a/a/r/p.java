package b.b.a.a.r;

import a.h.d.b;
import a.h.j.j;
import a.h.j.v;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes.dex */
public final class p implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f2295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f2296b;

    public p(r rVar, s sVar) {
        this.f2295a = rVar;
        this.f2296b = sVar;
    }

    @Override // a.h.j.j
    public v a(View view, v vVar) {
        b bVar;
        r rVar = this.f2295a;
        int i = this.f2296b.f2297a;
        b.b.a.a.h.b bVar2 = (b.b.a.a.h.b) rVar;
        BottomSheetBehavior bottomSheetBehavior = bVar2.f2117a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            bVar = b.a(((WindowInsets) vVar.f930a).getMandatorySystemGestureInsets());
        } else if (i2 >= 29) {
            bVar = b.a(((WindowInsets) vVar.f930a).getSystemWindowInsets());
        } else {
            int b2 = vVar.b();
            int d2 = vVar.d();
            int c2 = vVar.c();
            int a2 = vVar.a();
            bVar = (b2 == 0 && d2 == 0 && c2 == 0 && a2 == 0) ? b.f790e : new b(b2, d2, c2, a2);
        }
        bottomSheetBehavior.j = bVar.f794d;
        bVar2.f2117a.S(false);
        return vVar;
    }
}
