package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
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
public class StandaloneActionMode extends ActionMode implements MenuBuilder.AbstractC0150a {

    /* renamed from: a */
    private Context f561a;

    /* renamed from: b */
    private ActionBarContextView f562b;

    /* renamed from: c */
    private ActionMode.AbstractC0137a f563c;

    /* renamed from: d */
    private WeakReference<View> f564d;

    /* renamed from: e */
    private boolean f565e;

    /* renamed from: f */
    private boolean f566f;

    /* renamed from: g */
    private MenuBuilder f567g;

    /* renamed from: a */
    public void m38398a(MenuBuilder fVar, boolean z) {
    }

    /* renamed from: b */
    public void m38392b(SubMenuBuilder rVar) {
    }

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.AbstractC0137a aVar, boolean z) {
        this.f561a = context;
        this.f562b = actionBarContextView;
        this.f563c = aVar;
        this.f567g = new MenuBuilder(actionBarContextView.getContext()).m38311a(1);
        this.f567g.mo38194a(this);
        this.f566f = z;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public void mo38391b(CharSequence charSequence) {
        this.f562b.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo38396a(CharSequence charSequence) {
        this.f562b.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo38400a(int i) {
        mo38391b(this.f561a.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public void mo38393b(int i) {
        mo38396a((CharSequence) this.f561a.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo38395a(boolean z) {
        super.mo38395a(z);
        this.f562b.setTitleOptional(z);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: h */
    public boolean mo38386h() {
        return this.f562b.m38179k();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public void mo38399a(View view) {
        this.f562b.setCustomView(view);
        this.f564d = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: d */
    public void mo38389d() {
        this.f563c.mo38378b(this, this.f567g);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: c */
    public void mo38390c() {
        if (!this.f565e) {
            this.f565e = true;
            this.f562b.sendAccessibilityEvent(32);
            this.f563c.mo38382a(this);
        }
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: b */
    public Menu mo38394b() {
        return this.f567g;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: f */
    public CharSequence mo38388f() {
        return this.f562b.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: g */
    public CharSequence mo38387g() {
        return this.f562b.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: i */
    public View mo38385i() {
        WeakReference<View> weakReference = this.f564d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: a */
    public MenuInflater mo38401a() {
        return new SupportMenuInflater(this.f562b.getContext());
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
    /* renamed from: a */
    public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
        return this.f563c.mo38380a(this, menuItem);
    }

    /* renamed from: a */
    public boolean m38397a(SubMenuBuilder rVar) {
        if (!rVar.hasVisibleItems()) {
            return true;
        }
        new MenuPopupHelper(this.f562b.getContext(), rVar).m38210c();
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
    /* renamed from: a */
    public void mo14617a(MenuBuilder fVar) {
        mo38389d();
        this.f562b.mo37828a();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* renamed from: l */
    public boolean mo38384l() {
        return this.f566f;
    }
}
