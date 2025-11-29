package a.b.h;

import a.b.h.a;
import a.b.h.i.g;
import a.b.i.c;
import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class d extends a implements g.a {

    /* renamed from: d  reason: collision with root package name */
    public Context f162d;

    /* renamed from: e  reason: collision with root package name */
    public ActionBarContextView f163e;

    /* renamed from: f  reason: collision with root package name */
    public a.AbstractC0005a f164f;

    /* renamed from: g  reason: collision with root package name */
    public WeakReference<View> f165g;
    public boolean h;
    public g i;

    public d(Context context, ActionBarContextView actionBarContextView, a.AbstractC0005a aVar, boolean z) {
        this.f162d = context;
        this.f163e = actionBarContextView;
        this.f164f = aVar;
        g gVar = new g(actionBarContextView.getContext());
        gVar.l = 1;
        this.i = gVar;
        gVar.f247e = this;
    }

    @Override // a.b.h.i.g.a
    public boolean a(g gVar, MenuItem menuItem) {
        return this.f164f.b(this, menuItem);
    }

    @Override // a.b.h.i.g.a
    public void b(g gVar) {
        i();
        c cVar = this.f163e.f292e;
        if (cVar != null) {
            cVar.q();
        }
    }

    @Override // a.b.h.a
    public void c() {
        if (!this.h) {
            this.h = true;
            this.f163e.sendAccessibilityEvent(32);
            this.f164f.d(this);
        }
    }

    @Override // a.b.h.a
    public View d() {
        WeakReference<View> weakReference = this.f165g;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // a.b.h.a
    public Menu e() {
        return this.i;
    }

    @Override // a.b.h.a
    public MenuInflater f() {
        return new f(this.f163e.getContext());
    }

    @Override // a.b.h.a
    public CharSequence g() {
        return this.f163e.getSubtitle();
    }

    @Override // a.b.h.a
    public CharSequence h() {
        return this.f163e.getTitle();
    }

    @Override // a.b.h.a
    public void i() {
        this.f164f.a(this, this.i);
    }

    @Override // a.b.h.a
    public boolean j() {
        return this.f163e.s;
    }

    @Override // a.b.h.a
    public void k(View view) {
        this.f163e.setCustomView(view);
        this.f165g = view != null ? new WeakReference<>(view) : null;
    }

    @Override // a.b.h.a
    public void l(int i) {
        this.f163e.setSubtitle(this.f162d.getString(i));
    }

    @Override // a.b.h.a
    public void m(CharSequence charSequence) {
        this.f163e.setSubtitle(charSequence);
    }

    @Override // a.b.h.a
    public void n(int i) {
        this.f163e.setTitle(this.f162d.getString(i));
    }

    @Override // a.b.h.a
    public void o(CharSequence charSequence) {
        this.f163e.setTitle(charSequence);
    }

    @Override // a.b.h.a
    public void p(boolean z) {
        this.f157c = z;
        this.f163e.setTitleOptional(z);
    }
}
