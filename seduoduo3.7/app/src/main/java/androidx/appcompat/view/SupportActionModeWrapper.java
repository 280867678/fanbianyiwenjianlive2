package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SupportActionModeWrapper extends ActionMode {

    /* renamed from: a */
    public final Context f511a;

    /* renamed from: b */
    public final ActionMode f512b;

    public SupportActionModeWrapper(Context context, ActionMode actionMode) {
        this.f511a = context;
        this.f512b = actionMode;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f512b.mo42386a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f512b.mo42381b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuWrapperICS(this.f511a, (SupportMenu) this.f512b.mo42378c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f512b.mo42377d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f512b.mo42376e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f512b.m42393f();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f512b.mo42375g();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f512b.m42392h();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f512b.mo42374i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f512b.mo42373j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f512b.mo42384a(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f512b.mo42383a(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f512b.m42394a(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f512b.mo42379b(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f512b.mo42382a(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f512b.mo42385a(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f512b.mo42380b(i);
    }

    /* loaded from: classes.dex */
    public static class CallbackWrapper implements ActionMode.Callback {

        /* renamed from: a */
        public final ActionMode.Callback f513a;

        /* renamed from: b */
        public final Context f514b;

        /* renamed from: c */
        public final ArrayList<SupportActionModeWrapper> f515c = new ArrayList<>();

        /* renamed from: d */
        public final SimpleArrayMap<Menu, Menu> f516d = new SimpleArrayMap<>();

        public CallbackWrapper(Context context, ActionMode.Callback callback) {
            this.f514b = context;
            this.f513a = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: a */
        public boolean mo42370a(ActionMode actionMode, Menu menu) {
            return this.f513a.onCreateActionMode(m42368b(actionMode), m42372a(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: b */
        public boolean mo42367b(ActionMode actionMode, Menu menu) {
            return this.f513a.onPrepareActionMode(m42368b(actionMode), m42372a(menu));
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: a */
        public boolean mo42369a(ActionMode actionMode, MenuItem menuItem) {
            return this.f513a.onActionItemClicked(m42368b(actionMode), new MenuItemWrapperICS(this.f514b, (SupportMenuItem) menuItem));
        }

        /* renamed from: b */
        public android.view.ActionMode m42368b(ActionMode actionMode) {
            int size = this.f515c.size();
            for (int i = 0; i < size; i++) {
                SupportActionModeWrapper supportActionModeWrapper = this.f515c.get(i);
                if (supportActionModeWrapper != null && supportActionModeWrapper.f512b == actionMode) {
                    return supportActionModeWrapper;
                }
            }
            SupportActionModeWrapper supportActionModeWrapper2 = new SupportActionModeWrapper(this.f514b, actionMode);
            this.f515c.add(supportActionModeWrapper2);
            return supportActionModeWrapper2;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        /* renamed from: a */
        public void mo42371a(ActionMode actionMode) {
            this.f513a.onDestroyActionMode(m42368b(actionMode));
        }

        /* renamed from: a */
        public final Menu m42372a(Menu menu) {
            Menu menu2 = this.f516d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuWrapperICS menuWrapperICS = new MenuWrapperICS(this.f514b, (SupportMenu) menu);
            this.f516d.put(menu, menuWrapperICS);
            return menuWrapperICS;
        }
    }
}
