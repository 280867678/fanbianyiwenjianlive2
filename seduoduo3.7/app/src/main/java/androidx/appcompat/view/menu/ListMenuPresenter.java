package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ListMenuPresenter implements MenuPresenter, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Context f663a;

    /* renamed from: b */
    public LayoutInflater f664b;

    /* renamed from: c */
    public MenuBuilder f665c;

    /* renamed from: d */
    public ExpandedMenuView f666d;

    /* renamed from: e */
    public int f667e;

    /* renamed from: f */
    public int f668f;

    /* renamed from: g */
    public int f669g;

    /* renamed from: h */
    public MenuPresenter.Callback f670h;

    /* renamed from: i */
    public MenuAdapter f671i;

    /* renamed from: j */
    public int f672j;

    /* loaded from: classes.dex */
    private class MenuAdapter extends BaseAdapter {

        /* renamed from: a */
        public int f673a = -1;

        public MenuAdapter() {
            m42313a();
        }

        /* renamed from: a */
        public void m42313a() {
            MenuItemImpl f = ListMenuPresenter.this.f665c.m42272f();
            if (f != null) {
                ArrayList<MenuItemImpl> j = ListMenuPresenter.this.f665c.m42266j();
                int size = j.size();
                for (int i = 0; i < size; i++) {
                    if (j.get(i) == f) {
                        this.f673a = i;
                        return;
                    }
                }
            }
            this.f673a = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.f665c.m42266j().size() - ListMenuPresenter.this.f667e;
            return this.f673a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                ListMenuPresenter listMenuPresenter = ListMenuPresenter.this;
                view = listMenuPresenter.f664b.inflate(listMenuPresenter.f669g, viewGroup, false);
            }
            ((MenuView.ItemView) view).mo20458a(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m42313a();
            super.notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public MenuItemImpl getItem(int i) {
            ArrayList<MenuItemImpl> j = ListMenuPresenter.this.f665c.m42266j();
            int i2 = i + ListMenuPresenter.this.f667e;
            int i3 = this.f673a;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return j.get(i2);
        }
    }

    public ListMenuPresenter(Context context, int i) {
        this(i, 0);
        this.f663a = context;
        this.f664b = LayoutInflater.from(this.f663a);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20437a(Context context, MenuBuilder menuBuilder) {
        int i = this.f668f;
        if (i != 0) {
            this.f663a = new ContextThemeWrapper(context, i);
            this.f664b = LayoutInflater.from(this.f663a);
        } else if (this.f663a != null) {
            this.f663a = context;
            if (this.f664b == null) {
                this.f664b = LayoutInflater.from(this.f663a);
            }
        }
        this.f665c = menuBuilder;
        MenuAdapter menuAdapter = this.f671i;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20435a(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    /* renamed from: b */
    public void m42315b(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f666d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20429b(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    /* renamed from: c */
    public ListAdapter m42314c() {
        if (this.f671i == null) {
            this.f671i = new MenuAdapter();
        }
        return this.f671i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f672j;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f665c.m42298a(this.f671i.getItem(i), this, 0);
    }

    public ListMenuPresenter(int i, int i2) {
        this.f669g = i;
        this.f668f = i2;
    }

    /* renamed from: a */
    public MenuView m42316a(ViewGroup viewGroup) {
        if (this.f666d == null) {
            this.f666d = (ExpandedMenuView) this.f664b.inflate(C0072R.C0078layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f671i == null) {
                this.f671i = new MenuAdapter();
            }
            this.f666d.setAdapter((ListAdapter) this.f671i);
            this.f666d.setOnItemClickListener(this);
        }
        return this.f666d;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        MenuAdapter menuAdapter = this.f671i;
        if (menuAdapter != null) {
            menuAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo42210a(MenuPresenter.Callback callback) {
        this.f670h = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(subMenuBuilder).m42259a((IBinder) null);
        MenuPresenter.Callback callback = this.f670h;
        if (callback == null) {
            return true;
        }
        callback.mo42120a(subMenuBuilder);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        MenuPresenter.Callback callback = this.f670h;
        if (callback != null) {
            callback.mo42119a(menuBuilder, z);
        }
    }

    /* renamed from: a */
    public void m42317a(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f666d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public Parcelable mo20439a() {
        if (this.f666d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m42315b(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20436a(Parcelable parcelable) {
        m42317a((Bundle) parcelable);
    }
}
