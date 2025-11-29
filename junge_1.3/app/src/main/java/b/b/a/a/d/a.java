package b.b.a.a.d;

import a.h.b.g;
import a.h.j.j;
import a.h.j.m;
import a.h.j.v;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class a implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f2051a;

    public a(AppBarLayout appBarLayout) {
        this.f2051a = appBarLayout;
    }

    @Override // a.h.j.j
    public v a(View view, v vVar) {
        AppBarLayout appBarLayout = this.f2051a;
        appBarLayout.getClass();
        WeakHashMap<View, String> weakHashMap = m.f910a;
        v vVar2 = appBarLayout.getFitsSystemWindows() ? vVar : null;
        if (!g.r(appBarLayout.h, vVar2)) {
            appBarLayout.h = vVar2;
            appBarLayout.f();
            appBarLayout.requestLayout();
        }
        return vVar;
    }
}
