package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.e */
/* loaded from: classes.dex */
public class StandaloneActionMode extends ActionMode implements MenuBuilder.AbstractC0154a {

    /* renamed from: a */
    private Context f559a;

    /* renamed from: b */
    private ActionBarContextView f560b;

    /* renamed from: c */
    private ActionMode.AbstractC0141a f561c;

    /* renamed from: d */
    private WeakReference<View> f562d;

    /* renamed from: e */
    private boolean f563e;

    /* renamed from: f */
    private boolean f564f;

    /* renamed from: g */
    private MenuBuilder f565g;

    /* renamed from: a */
    public void m43322a(MenuBuilder fVar, boolean z) {
    }

    /* renamed from: b */
    public void m43316b(SubMenuBuilder rVar) {
    }

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.AbstractC0141a aVar, boolean z) {
        this.f559a = context;
        this.f560b = actionBarContextView;
        this.f561c = aVar;
        this.f565g = new MenuBuilder(actionBarContextView.getContext()).m43235a(1);
        this.f565g.mo43118a(this);
        this.f564f = z;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public void mo43315b(CharSequence charSequence) {
        this.f560b.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo43320a(CharSequence charSequence) {
        this.f560b.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo43324a(int i) {
        mo43315b(this.f559a.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public void mo43317b(int i) {
        mo43320a((CharSequence) this.f559a.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo43319a(boolean z) {
        super.mo43319a(z);
        this.f560b.setTitleOptional(z);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: h */
    public boolean mo43310h() {
        return this.f560b.m43103k();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo43323a(View view) {
        this.f560b.setCustomView(view);
        this.f562d = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: d */
    public void mo43313d() {
        this.f561c.mo43302b(this, this.f565g);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: c */
    public void mo43314c() {
        if (!this.f563e) {
            this.f563e = true;
            this.f560b.sendAccessibilityEvent(32);
            this.f561c.mo43306a(this);
        }
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public Menu mo43318b() {
        return this.f565g;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: f */
    public CharSequence mo43312f() {
        return this.f560b.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: g */
    public CharSequence mo43311g() {
        return this.f560b.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: i */
    public View mo43309i() {
        WeakReference<View> weakReference = this.f562d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public MenuInflater mo43325a() {
        return new SupportMenuInflater(this.f560b.getContext());
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
    /* renamed from: a */
    public boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
        return this.f561c.mo43304a(this, menuItem);
    }

    /* renamed from: a */
    public boolean m43321a(SubMenuBuilder rVar) {
        if (!rVar.hasVisibleItems()) {
            return true;
        }
        new MenuPopupHelper(this.f560b.getContext(), rVar).m43134c();
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
    /* renamed from: a */
    public void mo17202a(@NonNull MenuBuilder fVar) {
        mo43313d();
        this.f560b.mo42750a();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: l */
    public boolean mo43308l() {
        return this.f564f;
    }
}
