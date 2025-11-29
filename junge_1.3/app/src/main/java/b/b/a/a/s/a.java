package b.b.a.a.s;

import a.b.h.i.g;
import android.view.MenuItem;
import com.google.android.material.navigation.NavigationView;

/* loaded from: classes.dex */
public class a implements g.a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NavigationView f2302b;

    public a(NavigationView navigationView) {
        this.f2302b = navigationView;
    }

    @Override // a.b.h.i.g.a
    public boolean a(g gVar, MenuItem menuItem) {
        NavigationView.a aVar = this.f2302b.i;
        return aVar != null && aVar.a(menuItem);
    }

    @Override // a.b.h.i.g.a
    public void b(g gVar) {
    }
}
