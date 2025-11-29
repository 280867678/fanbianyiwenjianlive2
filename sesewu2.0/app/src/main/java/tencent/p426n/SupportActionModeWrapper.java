package tencent.p426n;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import tencent.p303j0.SupportMenu;
import tencent.p303j0.SupportMenuItem;
import tencent.p426n.ActionMode;
import tencent.p457o.MenuItemWrapperICS;
import tencent.p457o.MenuWrapperICS;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.n.e */
/* loaded from: classes.dex */
public class SupportActionModeWrapper extends ActionMode {

    /* renamed from: a */
    public final Context f14088a;

    /* renamed from: b */
    public final ActionMode f14089b;

    /* compiled from: SupportActionModeWrapper.java */
    /* renamed from: tencent.n.e$a */
    /* loaded from: classes.dex */
    public static class C3325a implements ActionMode.AbstractC3324a {

        /* renamed from: a */
        public final ActionMode.Callback f14090a;

        /* renamed from: b */
        public final Context f14091b;

        /* renamed from: c */
        public final ArrayList<SupportActionModeWrapper> f14092c = new ArrayList<>();

        /* renamed from: d */
        public final SimpleArrayMap<Menu, Menu> f14093d = new SimpleArrayMap<>();

        public C3325a(Context context, ActionMode.Callback callback) {
            this.f14091b = context;
            this.f14090a = callback;
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: a */
        public boolean mo6924a(ActionMode aVar, Menu menu) {
            return this.f14090a.onPrepareActionMode(m6920e(aVar), m6919f(menu));
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: b */
        public void mo6923b(ActionMode aVar) {
            this.f14090a.onDestroyActionMode(m6920e(aVar));
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: c */
        public boolean mo6922c(ActionMode aVar, MenuItem menuItem) {
            return this.f14090a.onActionItemClicked(m6920e(aVar), new MenuItemWrapperICS(this.f14091b, (SupportMenuItem) menuItem));
        }

        @Override // tencent.p426n.ActionMode.AbstractC3324a
        /* renamed from: d */
        public boolean mo6921d(ActionMode aVar, Menu menu) {
            return this.f14090a.onCreateActionMode(m6920e(aVar), m6919f(menu));
        }

        /* renamed from: e */
        public android.view.ActionMode m6920e(ActionMode aVar) {
            int size = this.f14092c.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper eVar = this.f14092c.get(i);
                if (eVar != null && eVar.f14089b == aVar) {
                    return eVar;
                }
            }
            SupportActionModeWrapper eVar2 = new SupportActionModeWrapper(this.f14091b, aVar);
            this.f14092c.add(eVar2);
            return eVar2;
        }

        /* renamed from: f */
        public final Menu m6919f(Menu menu) {
            Menu orDefault = this.f14093d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            MenuWrapperICS oVar = new MenuWrapperICS(this.f14091b, (SupportMenu) menu);
            this.f14093d.put(menu, oVar);
            return oVar;
        }
    }

    public SupportActionModeWrapper(Context context, ActionMode aVar) {
        this.f14088a = context;
        this.f14089b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f14089b.mo6938c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f14089b.mo6937d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.f14088a, (SupportMenu) this.f14089b.mo6936e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f14089b.mo6935f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f14089b.mo6934g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f14089b.f14075a;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f14089b.mo6933h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f14089b.f14076b;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f14089b.mo6932i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f14089b.mo6931j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f14089b.mo6930k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f14089b.mo6928m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f14089b.f14075a = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f14089b.mo6926o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f14089b.mo6925p(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f14089b.mo6929l(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f14089b.mo6927n(i);
    }
}
