package android.support.p036v7.view;

import android.content.Context;
import android.support.p025v4.p026a.p027a.SupportMenu;
import android.support.p025v4.p026a.p027a.SupportMenuItem;
import android.support.p025v4.p033f.SimpleArrayMap;
import android.support.p036v7.view.ActionMode;
import android.support.p036v7.view.menu.MenuWrapperFactory;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* renamed from: android.support.v7.view.f */
/* loaded from: classes.dex */
public class SupportActionModeWrapper extends ActionMode {

    /* renamed from: a */
    final Context f3050a;

    /* renamed from: b */
    final ActionMode f3051b;

    public SupportActionModeWrapper(Context context, ActionMode bVar) {
        this.f3050a = context;
        this.f3051b = bVar;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f3051b.m23103j();
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f3051b.m23104a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f3051b.mo23090b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f3051b.mo23094a(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f3051b.mo23088d();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f3051b.mo23089c();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return MenuWrapperFactory.m22906a(this.f3050a, (SupportMenu) this.f3051b.mo23092b());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f3051b.mo23087f();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f3051b.mo23096a(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f3051b.mo23086g();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f3051b.mo23091b(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f3051b.mo23084i();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f3051b.mo23095a(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f3051b.mo23097a();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f3051b.m23102k();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f3051b.mo23093a(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f3051b.mo23085h();
    }

    /* compiled from: SupportActionModeWrapper.java */
    /* renamed from: android.support.v7.view.f$a */
    /* loaded from: classes.dex */
    public static class C0593a implements ActionMode.AbstractC0592a {

        /* renamed from: a */
        final ActionMode.Callback f3052a;

        /* renamed from: b */
        final Context f3053b;

        /* renamed from: c */
        final ArrayList<SupportActionModeWrapper> f3054c = new ArrayList<>();

        /* renamed from: d */
        final SimpleArrayMap<Menu, Menu> f3055d = new SimpleArrayMap<>();

        public C0593a(Context context, ActionMode.Callback callback) {
            this.f3053b = context;
            this.f3052a = callback;
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: a */
        public boolean mo23082a(ActionMode bVar, Menu menu) {
            return this.f3052a.onCreateActionMode(m23079b(bVar), m23080a(menu));
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: b */
        public boolean mo23078b(ActionMode bVar, Menu menu) {
            return this.f3052a.onPrepareActionMode(m23079b(bVar), m23080a(menu));
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: a */
        public boolean mo23081a(ActionMode bVar, MenuItem menuItem) {
            return this.f3052a.onActionItemClicked(m23079b(bVar), MenuWrapperFactory.m22905a(this.f3053b, (SupportMenuItem) menuItem));
        }

        @Override // android.support.p036v7.view.ActionMode.AbstractC0592a
        /* renamed from: a */
        public void mo23083a(ActionMode bVar) {
            this.f3052a.onDestroyActionMode(m23079b(bVar));
        }

        /* renamed from: a */
        private Menu m23080a(Menu menu) {
            Menu menu2 = this.f3055d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            Menu a = MenuWrapperFactory.m22906a(this.f3053b, (SupportMenu) menu);
            this.f3055d.put(menu, a);
            return a;
        }

        /* renamed from: b */
        public android.view.ActionMode m23079b(ActionMode bVar) {
            int size = this.f3054c.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper fVar = this.f3054c.get(i);
                if (fVar != null && fVar.f3051b == bVar) {
                    return fVar;
                }
            }
            SupportActionModeWrapper fVar2 = new SupportActionModeWrapper(this.f3053b, bVar);
            this.f3054c.add(fVar2);
            return fVar2;
        }
    }
}
