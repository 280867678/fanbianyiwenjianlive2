package a.b.w.h;

import a.b.a.o0;
import a.b.w.h.b;
import android.content.Context;
import android.support.v7.view.menu.h;
import android.support.v7.view.menu.o;
import android.support.v7.view.menu.v;
import android.support.v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: StandaloneActionMode.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class e extends b implements h.a {

    /* renamed from: c  reason: collision with root package name */
    private Context f857c;

    /* renamed from: d  reason: collision with root package name */
    private ActionBarContextView f858d;

    /* renamed from: e  reason: collision with root package name */
    private b.a f859e;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<View> f860f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f861g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f862h;

    /* renamed from: i  reason: collision with root package name */
    private h f863i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z) {
        this.f857c = context;
        this.f858d = actionBarContextView;
        this.f859e = aVar;
        this.f863i = new h(actionBarContextView.getContext()).d(1);
        this.f863i.a(this);
        this.f862h = z;
    }

    public void a(h hVar, boolean z) {
    }

    public void a(v vVar) {
    }

    @Override // a.b.w.h.b
    public void a(CharSequence charSequence) {
        this.f858d.setSubtitle(charSequence);
    }

    @Override // a.b.w.h.b
    public void b(CharSequence charSequence) {
        this.f858d.setTitle(charSequence);
    }

    @Override // a.b.w.h.b
    public Menu c() {
        return this.f863i;
    }

    @Override // a.b.w.h.b
    public MenuInflater d() {
        return new g(this.f858d.getContext());
    }

    @Override // a.b.w.h.b
    public CharSequence e() {
        return this.f858d.getSubtitle();
    }

    @Override // a.b.w.h.b
    public CharSequence g() {
        return this.f858d.getTitle();
    }

    @Override // a.b.w.h.b
    public void i() {
        this.f859e.b(this, this.f863i);
    }

    @Override // a.b.w.h.b
    public boolean j() {
        return this.f858d.j();
    }

    @Override // a.b.w.h.b
    public boolean k() {
        return this.f862h;
    }

    @Override // a.b.w.h.b
    public void a(int i2) {
        a((CharSequence) this.f857c.getString(i2));
    }

    @Override // a.b.w.h.b
    public void b(int i2) {
        b(this.f857c.getString(i2));
    }

    @Override // a.b.w.h.b
    public void a(boolean z) {
        super.a(z);
        this.f858d.setTitleOptional(z);
    }

    @Override // a.b.w.h.b
    public View b() {
        WeakReference<View> weakReference = this.f860f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean b(v vVar) {
        if (!vVar.hasVisibleItems()) {
            return true;
        }
        new o(this.f858d.getContext(), vVar).f();
        return true;
    }

    @Override // a.b.w.h.b
    public void a(View view) {
        this.f858d.setCustomView(view);
        this.f860f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // a.b.w.h.b
    public void a() {
        if (!this.f861g) {
            this.f861g = true;
            this.f858d.sendAccessibilityEvent(32);
            this.f859e.a(this);
        }
    }

    public boolean a(h hVar, MenuItem menuItem) {
        return this.f859e.a(this, menuItem);
    }

    public void a(h hVar) {
        i();
        this.f858d.h();
    }
}
