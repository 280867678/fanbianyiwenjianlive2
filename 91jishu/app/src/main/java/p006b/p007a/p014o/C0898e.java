package p006b.p007a.p014o;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import p006b.p007a.p014o.AbstractC0894b;

/* renamed from: b.a.o.e */
/* loaded from: classes.dex */
public class C0898e extends AbstractC0894b implements C0126g.AbstractC0127a {

    /* renamed from: c */
    private Context f4779c;

    /* renamed from: d */
    private ActionBarContextView f4780d;

    /* renamed from: e */
    private AbstractC0894b.AbstractC0895a f4781e;

    /* renamed from: f */
    private WeakReference<View> f4782f;

    /* renamed from: g */
    private boolean f4783g;

    /* renamed from: h */
    private boolean f4784h;

    /* renamed from: i */
    private C0126g f4785i;

    public C0898e(Context context, ActionBarContextView actionBarContextView, AbstractC0894b.AbstractC0895a abstractC0895a, boolean z) {
        this.f4779c = context;
        this.f4780d = actionBarContextView;
        this.f4781e = abstractC0895a;
        C0126g m26177W = new C0126g(actionBarContextView.getContext()).m26177W(1);
        this.f4785i = m26177W;
        m26177W.mo26081V(this);
        this.f4784h = z;
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
    /* renamed from: a */
    public boolean mo9271a(C0126g c0126g, MenuItem menuItem) {
        return this.f4781e.mo22636d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0126g.AbstractC0127a
    /* renamed from: b */
    public void mo9270b(C0126g c0126g) {
        mo22647k();
        this.f4780d.m26068l();
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: c */
    public void mo22653c() {
        if (this.f4783g) {
            return;
        }
        this.f4783g = true;
        this.f4780d.sendAccessibilityEvent(32);
        this.f4781e.mo22639a(this);
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: d */
    public View mo22652d() {
        WeakReference<View> weakReference = this.f4782f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: e */
    public Menu mo22651e() {
        return this.f4785i;
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: f */
    public MenuInflater mo22650f() {
        return new C0901g(this.f4780d.getContext());
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: g */
    public CharSequence mo22649g() {
        return this.f4780d.getSubtitle();
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: i */
    public CharSequence mo22648i() {
        return this.f4780d.getTitle();
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: k */
    public void mo22647k() {
        this.f4781e.mo22637c(this, this.f4785i);
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: l */
    public boolean mo22646l() {
        return this.f4780d.m26070j();
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: m */
    public void mo22645m(View view) {
        this.f4780d.setCustomView(view);
        this.f4782f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: n */
    public void mo22644n(int i) {
        mo22643o(this.f4779c.getString(i));
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: o */
    public void mo22643o(CharSequence charSequence) {
        this.f4780d.setSubtitle(charSequence);
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: q */
    public void mo22642q(int i) {
        mo22641r(this.f4779c.getString(i));
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: r */
    public void mo22641r(CharSequence charSequence) {
        this.f4780d.setTitle(charSequence);
    }

    @Override // p006b.p007a.p014o.AbstractC0894b
    /* renamed from: s */
    public void mo22640s(boolean z) {
        super.mo22640s(z);
        this.f4780d.setTitleOptional(z);
    }
}
