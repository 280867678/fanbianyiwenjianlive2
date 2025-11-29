package android.support.p036v7.view;

import android.content.Context;
import android.support.p036v7.view.ActionMode;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: android.support.v7.view.e */
/* loaded from: classes.dex */
public class StandaloneActionMode extends ActionMode implements MenuBuilder.AbstractC0605a {

    /* renamed from: a */
    private Context f3043a;

    /* renamed from: b */
    private ActionBarContextView f3044b;

    /* renamed from: c */
    private ActionMode.AbstractC0592a f3045c;

    /* renamed from: d */
    private WeakReference<View> f3046d;

    /* renamed from: e */
    private boolean f3047e;

    /* renamed from: f */
    private boolean f3048f;

    /* renamed from: g */
    private MenuBuilder f3049g;

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.AbstractC0592a aVar, boolean z) {
        this.f3043a = context;
        this.f3044b = actionBarContextView;
        this.f3045c = aVar;
        this.f3049g = new MenuBuilder(actionBarContextView.getContext()).m23018a(1);
        this.f3049g.mo22893a(this);
        this.f3048f = z;
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: b */
    public void mo23090b(CharSequence charSequence) {
        this.f3044b.setTitle(charSequence);
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: a */
    public void mo23094a(CharSequence charSequence) {
        this.f3044b.setSubtitle(charSequence);
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: a */
    public void mo23096a(int i) {
        mo23090b(this.f3043a.getString(i));
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: b */
    public void mo23091b(int i) {
        mo23094a((CharSequence) this.f3043a.getString(i));
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: a */
    public void mo23093a(boolean z) {
        super.mo23093a(z);
        this.f3044b.setTitleOptional(z);
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: h */
    public boolean mo23085h() {
        return this.f3044b.m22878d();
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: a */
    public void mo23095a(View view) {
        this.f3044b.setCustomView(view);
        this.f3046d = view != null ? new WeakReference<>(view) : null;
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: d */
    public void mo23088d() {
        this.f3045c.mo23078b(this, this.f3049g);
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: c */
    public void mo23089c() {
        if (!this.f3047e) {
            this.f3047e = true;
            this.f3044b.sendAccessibilityEvent(32);
            this.f3045c.mo23083a(this);
        }
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: b */
    public Menu mo23092b() {
        return this.f3049g;
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: f */
    public CharSequence mo23087f() {
        return this.f3044b.getTitle();
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: g */
    public CharSequence mo23086g() {
        return this.f3044b.getSubtitle();
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: i */
    public View mo23084i() {
        WeakReference<View> weakReference = this.f3046d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.support.p036v7.view.ActionMode
    /* renamed from: a */
    public MenuInflater mo23097a() {
        return new SupportMenuInflater(this.f3044b.getContext());
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
    /* renamed from: a */
    public boolean mo22839a(MenuBuilder hVar, MenuItem menuItem) {
        return this.f3045c.mo23081a(this, menuItem);
    }

    @Override // android.support.p036v7.view.menu.MenuBuilder.AbstractC0605a
    /* renamed from: a */
    public void mo22840a(MenuBuilder hVar) {
        mo23088d();
        this.f3044b.mo22426a();
    }
}
