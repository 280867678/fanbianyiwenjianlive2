package p006b.p007a.p014o;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p006b.p007a.p014o.AbstractC0876b;

/* renamed from: b.a.o.e */
/* loaded from: classes.dex */
public class C0880e extends AbstractC0876b implements C0116g.AbstractC0117a {

    /* renamed from: c */
    private Context f4773c;

    /* renamed from: d */
    private ActionBarContextView f4774d;

    /* renamed from: e */
    private AbstractC0876b.AbstractC0877a f4775e;

    /* renamed from: f */
    private WeakReference<View> f4776f;

    /* renamed from: g */
    private boolean f4777g;

    /* renamed from: h */
    private boolean f4778h;

    /* renamed from: i */
    private C0116g f4779i;

    public C0880e(Context context, ActionBarContextView actionBarContextView, AbstractC0876b.AbstractC0877a abstractC0877a, boolean z) {
        this.f4773c = context;
        this.f4774d = actionBarContextView;
        this.f4775e = abstractC0877a;
        C0116g mo624W = new C0116g(actionBarContextView.getContext()).mo624W(1);
        this.f4779i = mo624W;
        mo624W.mo623V(this);
        this.f4778h = z;
    }

    @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
    /* renamed from: a */
    public boolean mo312a(C0116g c0116g, MenuItem menuItem) {
        return this.f4775e.mo344d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0116g.AbstractC0117a
    /* renamed from: b */
    public void mo313b(C0116g c0116g) {
        mo431k();
        this.f4774d.mo906l();
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: c */
    public void mo425c() {
        if (this.f4777g) {
            return;
        }
        this.f4777g = true;
        this.f4774d.sendAccessibilityEvent(32);
        this.f4775e.mo341a(this);
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: d */
    public View mo426d() {
        WeakReference<View> weakReference = this.f4776f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: e */
    public Menu mo427e() {
        return this.f4779i;
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: f */
    public MenuInflater mo428f() {
        return new C0883g(this.f4774d.getContext());
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: g */
    public CharSequence mo429g() {
        return this.f4774d.getSubtitle();
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: i */
    public CharSequence mo430i() {
        return this.f4774d.getTitle();
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: k */
    public void mo431k() {
        this.f4775e.mo343c(this, this.f4779i);
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: l */
    public boolean mo432l() {
        return this.f4774d.mo904j();
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: m */
    public void mo433m(View view) {
        this.f4774d.setCustomView(view);
        this.f4776f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: n */
    public void mo434n(int i) {
        mo435o(this.f4773c.getString(i));
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: o */
    public void mo435o(CharSequence charSequence) {
        this.f4774d.setSubtitle(charSequence);
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: q */
    public void mo436q(int i) {
        mo437r(this.f4773c.getString(i));
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: r */
    public void mo437r(CharSequence charSequence) {
        this.f4774d.setTitle(charSequence);
    }

    @Override // p006b.p007a.p014o.AbstractC0876b
    /* renamed from: s */
    public void mo438s(boolean z) {
        super.mo438s(z);
        this.f4774d.setTitleOptional(z);
    }
}
