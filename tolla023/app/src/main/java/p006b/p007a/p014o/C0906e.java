package p006b.p007a.p014o;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p006b.p007a.p014o.AbstractC0902b;

/* renamed from: b.a.o.e */
/* loaded from: classes.dex */
public class C0906e extends AbstractC0902b implements C0126g.AbstractC0127a {

    /* renamed from: c */
    private Context f4764c;

    /* renamed from: d */
    private ActionBarContextView f4765d;

    /* renamed from: e */
    private AbstractC0902b.AbstractC0903a f4766e;

    /* renamed from: f */
    private WeakReference<View> f4767f;

    /* renamed from: g */
    private boolean f4768g;

    /* renamed from: h */
    private boolean f4769h;

    /* renamed from: i */
    private C0126g f4770i;

    public C0906e(Context context, ActionBarContextView actionBarContextView, AbstractC0902b.AbstractC0903a abstractC0903a, boolean z) {
        this.f4764c = context;
        this.f4765d = actionBarContextView;
        this.f4766e = abstractC0903a;
        C0126g m27212W = new C0126g(actionBarContextView.getContext()).m27212W(1);
        this.f4770i = m27212W;
        m27212W.mo27116V(this);
        this.f4769h = z;
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
    /* renamed from: a */
    public boolean mo10181a(C0126g c0126g, MenuItem menuItem) {
        return this.f4766e.mo23681d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
    /* renamed from: b */
    public void mo10180b(C0126g c0126g) {
        mo23692k();
        this.f4765d.m27103l();
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: c */
    public void mo23698c() {
        if (this.f4768g) {
            return;
        }
        this.f4768g = true;
        this.f4765d.sendAccessibilityEvent(32);
        this.f4766e.mo23684a(this);
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: d */
    public View mo23697d() {
        WeakReference<View> weakReference = this.f4767f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: e */
    public Menu mo23696e() {
        return this.f4770i;
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: f */
    public MenuInflater mo23695f() {
        return new C0909g(this.f4765d.getContext());
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: g */
    public CharSequence mo23694g() {
        return this.f4765d.getSubtitle();
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: i */
    public CharSequence mo23693i() {
        return this.f4765d.getTitle();
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: k */
    public void mo23692k() {
        this.f4766e.mo23682c(this, this.f4770i);
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: l */
    public boolean mo23691l() {
        return this.f4765d.m27105j();
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: m */
    public void mo23690m(View view) {
        this.f4765d.setCustomView(view);
        this.f4767f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: n */
    public void mo23689n(int i) {
        mo23688o(this.f4764c.getString(i));
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: o */
    public void mo23688o(CharSequence charSequence) {
        this.f4765d.setSubtitle(charSequence);
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: q */
    public void mo23687q(int i) {
        mo23686r(this.f4764c.getString(i));
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: r */
    public void mo23686r(CharSequence charSequence) {
        this.f4765d.setTitle(charSequence);
    }

    @Override // p006b.p007a.p014o.AbstractC0902b
    /* renamed from: s */
    public void mo23685s(boolean z) {
        super.mo23685s(z);
        this.f4765d.setTitleOptional(z);
    }
}
