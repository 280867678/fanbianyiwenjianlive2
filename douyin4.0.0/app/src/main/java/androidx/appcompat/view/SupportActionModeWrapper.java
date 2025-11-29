package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.p026d.p027a.SupportMenuItem;
import androidx.p013b.SimpleArrayMap;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.f */
/* loaded from: classes.dex */
public class SupportActionModeWrapper extends ActionMode {

    /* renamed from: a */
    final Context f566a;

    /* renamed from: b */
    final ActionMode f567b;

    public SupportActionModeWrapper(Context context, ActionMode bVar) {
        this.f566a = context;
        this.f567b = bVar;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f567b.m43332j();
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f567b.m43333a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f567b.mo43315b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f567b.mo43320a(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f567b.mo43313d();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f567b.mo43314c();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.f566a, (SupportMenu) this.f567b.mo43318b());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f567b.mo43312f();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f567b.mo43324a(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f567b.mo43311g();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f567b.mo43317b(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f567b.mo43309i();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f567b.mo43323a(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f567b.mo43325a();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f567b.m43331k();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f567b.mo43319a(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f567b.mo43310h();
    }

    /* compiled from: SupportActionModeWrapper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.view.f$a */
    /* loaded from: classes.dex */
    public static class C0142a implements ActionMode.AbstractC0141a {

        /* renamed from: a */
        final ActionMode.Callback f568a;

        /* renamed from: b */
        final Context f569b;

        /* renamed from: c */
        final ArrayList<SupportActionModeWrapper> f570c = new ArrayList<>();

        /* renamed from: d */
        final SimpleArrayMap<Menu, Menu> f571d = new SimpleArrayMap<>();

        public C0142a(Context context, ActionMode.Callback callback) {
            this.f569b = context;
            this.f568a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: a */
        public boolean mo43305a(ActionMode bVar, Menu menu) {
            return this.f568a.onCreateActionMode(m43303b(bVar), m43307a(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: b */
        public boolean mo43302b(ActionMode bVar, Menu menu) {
            return this.f568a.onPrepareActionMode(m43303b(bVar), m43307a(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: a */
        public boolean mo43304a(ActionMode bVar, MenuItem menuItem) {
            return this.f568a.onActionItemClicked(m43303b(bVar), new MenuItemWrapperICS(this.f569b, (SupportMenuItem) menuItem));
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0141a
        /* renamed from: a */
        public void mo43306a(ActionMode bVar) {
            this.f568a.onDestroyActionMode(m43303b(bVar));
        }

        /* renamed from: a */
        private Menu m43307a(Menu menu) {
            Menu menu2 = this.f571d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuWrapperICS oVar = new MenuWrapperICS(this.f569b, (SupportMenu) menu);
            this.f571d.put(menu, oVar);
            return oVar;
        }

        /* renamed from: b */
        public android.view.ActionMode m43303b(ActionMode bVar) {
            int size = this.f570c.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper fVar = this.f570c.get(i);
                if (fVar != null && fVar.f567b == bVar) {
                    return fVar;
                }
            }
            SupportActionModeWrapper fVar2 = new SupportActionModeWrapper(this.f569b, bVar);
            this.f570c.add(fVar2);
            return fVar2;
        }
    }
}
