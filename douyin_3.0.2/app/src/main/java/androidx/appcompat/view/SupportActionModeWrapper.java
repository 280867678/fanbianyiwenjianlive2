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
import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.p023d.p024a.SupportMenuItem;
import androidx.p013b.SimpleArrayMap;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.f */
/* loaded from: classes.dex */
public class SupportActionModeWrapper extends ActionMode {

    /* renamed from: a */
    final Context f568a;

    /* renamed from: b */
    final ActionMode f569b;

    public SupportActionModeWrapper(Context context, ActionMode bVar) {
        this.f568a = context;
        this.f569b = bVar;
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f569b.m38408j();
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f569b.m38409a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f569b.mo38391b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f569b.mo38396a(charSequence);
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f569b.mo38389d();
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f569b.mo38390c();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.f568a, (SupportMenu) this.f569b.mo38394b());
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f569b.mo38388f();
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f569b.mo38400a(i);
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f569b.mo38387g();
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f569b.mo38393b(i);
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f569b.mo38385i();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f569b.mo38399a(view);
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f569b.mo38401a();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f569b.m38407k();
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f569b.mo38395a(z);
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f569b.mo38386h();
    }

    /* compiled from: SupportActionModeWrapper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.view.f$a */
    /* loaded from: classes.dex */
    public static class C0138a implements ActionMode.AbstractC0137a {

        /* renamed from: a */
        final ActionMode.Callback f570a;

        /* renamed from: b */
        final Context f571b;

        /* renamed from: c */
        final ArrayList<SupportActionModeWrapper> f572c = new ArrayList<>();

        /* renamed from: d */
        final SimpleArrayMap<Menu, Menu> f573d = new SimpleArrayMap<>();

        public C0138a(Context context, ActionMode.Callback callback) {
            this.f571b = context;
            this.f570a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: a */
        public boolean mo38381a(ActionMode bVar, Menu menu) {
            return this.f570a.onCreateActionMode(m38379b(bVar), m38383a(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: b */
        public boolean mo38378b(ActionMode bVar, Menu menu) {
            return this.f570a.onPrepareActionMode(m38379b(bVar), m38383a(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: a */
        public boolean mo38380a(ActionMode bVar, MenuItem menuItem) {
            return this.f570a.onActionItemClicked(m38379b(bVar), new MenuItemWrapperICS(this.f571b, (SupportMenuItem) menuItem));
        }

        @Override // androidx.appcompat.view.ActionMode.AbstractC0137a
        /* renamed from: a */
        public void mo38382a(ActionMode bVar) {
            this.f570a.onDestroyActionMode(m38379b(bVar));
        }

        /* renamed from: a */
        private Menu m38383a(Menu menu) {
            Menu menu2 = this.f573d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuWrapperICS oVar = new MenuWrapperICS(this.f571b, (SupportMenu) menu);
            this.f573d.put(menu, oVar);
            return oVar;
        }

        /* renamed from: b */
        public android.view.ActionMode m38379b(ActionMode bVar) {
            int size = this.f572c.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper fVar = this.f572c.get(i);
                if (fVar != null && fVar.f569b == bVar) {
                    return fVar;
                }
            }
            SupportActionModeWrapper fVar2 = new SupportActionModeWrapper(this.f571b, bVar);
            this.f572c.add(fVar2);
            return fVar2;
        }
    }
}
