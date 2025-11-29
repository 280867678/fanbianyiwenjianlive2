package tencent.p426n;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import tencent.p426n.ActionMode;
import tencent.p457o.MenuBuilder;
import tencent.p488p.ActionMenuPresenter;

/* renamed from: tencent.n.d */
/* loaded from: classes.dex */
public class StandaloneActionMode extends ActionMode implements MenuBuilder.AbstractC3572a {

    /* renamed from: c */
    public Context f14082c;

    /* renamed from: d */
    public ActionBarContextView f14083d;

    /* renamed from: e */
    public ActionMode.AbstractC3324a f14084e;

    /* renamed from: f */
    public WeakReference<View> f14085f;

    /* renamed from: g */
    public boolean f14086g;

    /* renamed from: h */
    public MenuBuilder f14087h;

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.AbstractC3324a aVar, boolean z) {
        this.f14082c = context;
        this.f14083d = actionBarContextView;
        this.f14084e = aVar;
        MenuBuilder gVar = new MenuBuilder(actionBarContextView.getContext());
        gVar.f15137l = 1;
        this.f14087h = gVar;
        gVar.f15130e = this;
    }

    @Override // tencent.p457o.MenuBuilder.AbstractC3572a
    /* renamed from: a */
    public boolean mo6654a(MenuBuilder gVar, MenuItem menuItem) {
        return this.f14084e.mo6922c(this, menuItem);
    }

    @Override // tencent.p457o.MenuBuilder.AbstractC3572a
    /* renamed from: b */
    public void mo6653b(MenuBuilder gVar) {
        mo6932i();
        ActionMenuPresenter cVar = this.f14083d.f16625d;
        if (cVar != null) {
            cVar.m5220p();
        }
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: c */
    public void mo6938c() {
        if (!this.f14086g) {
            this.f14086g = true;
            this.f14083d.sendAccessibilityEvent(32);
            this.f14084e.mo6923b(this);
        }
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: d */
    public View mo6937d() {
        WeakReference<View> weakReference = this.f14085f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: e */
    public Menu mo6936e() {
        return this.f14087h;
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: f */
    public MenuInflater mo6935f() {
        return new SupportMenuInflater(this.f14083d.getContext());
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: g */
    public CharSequence mo6934g() {
        return this.f14083d.getSubtitle();
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: h */
    public CharSequence mo6933h() {
        return this.f14083d.getTitle();
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: i */
    public void mo6932i() {
        this.f14084e.mo6924a(this, this.f14087h);
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: j */
    public boolean mo6931j() {
        return this.f14083d.f171s;
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: k */
    public void mo6930k(View view) {
        this.f14083d.setCustomView(view);
        this.f14085f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: l */
    public void mo6929l(int i) {
        this.f14083d.setSubtitle(this.f14082c.getString(i));
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: m */
    public void mo6928m(CharSequence charSequence) {
        this.f14083d.setSubtitle(charSequence);
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: n */
    public void mo6927n(int i) {
        this.f14083d.setTitle(this.f14082c.getString(i));
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: o */
    public void mo6926o(CharSequence charSequence) {
        this.f14083d.setTitle(charSequence);
    }

    @Override // tencent.p426n.ActionMode
    /* renamed from: p */
    public void mo6925p(boolean z) {
        this.f14076b = z;
        this.f14083d.setTitleOptional(z);
    }
}
