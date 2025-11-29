package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class StandaloneActionMode extends ActionMode implements MenuBuilder.Callback {

    /* renamed from: c */
    public Context f504c;

    /* renamed from: d */
    public ActionBarContextView f505d;

    /* renamed from: e */
    public ActionMode.Callback f506e;

    /* renamed from: f */
    public WeakReference<View> f507f;

    /* renamed from: g */
    public boolean f508g;

    /* renamed from: h */
    public boolean f509h;

    /* renamed from: i */
    public MenuBuilder f510i;

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.Callback callback, boolean z) {
        this.f504c = context;
        this.f505d = actionBarContextView;
        this.f506e = callback;
        this.f510i = new MenuBuilder(actionBarContextView.getContext()).m42280d(1);
        this.f510i.mo42204a(this);
        this.f509h = z;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo42383a(CharSequence charSequence) {
        this.f505d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public void mo42379b(CharSequence charSequence) {
        this.f505d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: c */
    public Menu mo42378c() {
        return this.f510i;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: d */
    public MenuInflater mo42377d() {
        return new SupportMenuInflater(this.f505d.getContext());
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: e */
    public CharSequence mo42376e() {
        return this.f505d.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: g */
    public CharSequence mo42375g() {
        return this.f505d.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: i */
    public void mo42374i() {
        this.f506e.mo42367b(this, this.f510i);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: j */
    public boolean mo42373j() {
        return this.f505d.m42181d();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo42385a(int i) {
        mo42383a((CharSequence) this.f504c.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public void mo42380b(int i) {
        mo42379b(this.f504c.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo42382a(boolean z) {
        super.mo42382a(z);
        this.f505d.setTitleOptional(z);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public View mo42381b() {
        WeakReference<View> weakReference = this.f507f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo42384a(View view) {
        this.f505d.setCustomView(view);
        this.f507f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo42386a() {
        if (!this.f508g) {
            this.f508g = true;
            this.f505d.sendAccessibilityEvent(32);
            this.f506e.mo42371a(this);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* renamed from: a */
    public boolean mo20409a(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        return this.f506e.mo42369a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* renamed from: a */
    public void mo20410a(@NonNull MenuBuilder menuBuilder) {
        mo42374i();
        this.f505d.mo42185a();
    }
}
