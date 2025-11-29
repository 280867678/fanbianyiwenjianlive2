package android.support.p036v7.view.menu;

import android.content.Context;
import android.os.IBinder;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.view.menu.MenuView;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* renamed from: android.support.v7.view.menu.f */
/* loaded from: classes.dex */
public class ListMenuPresenter implements MenuPresenter, AdapterView.OnItemClickListener {

    /* renamed from: a */
    Context f3213a;

    /* renamed from: b */
    LayoutInflater f3214b;

    /* renamed from: c */
    MenuBuilder f3215c;

    /* renamed from: d */
    ExpandedMenuView f3216d;

    /* renamed from: e */
    int f3217e;

    /* renamed from: f */
    int f3218f;

    /* renamed from: g */
    int f3219g;

    /* renamed from: h */
    C0604a f3220h;

    /* renamed from: i */
    private MenuPresenter.AbstractC0614a f3221i;

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo22436a(MenuBuilder hVar, MenuItemImpl jVar) {
        return false;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo21875b() {
        return false;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo22434b(MenuBuilder hVar, MenuItemImpl jVar) {
        return false;
    }

    public ListMenuPresenter(Context context, int i) {
        this(i, 0);
        this.f3213a = context;
        this.f3214b = LayoutInflater.from(this.f3213a);
    }

    public ListMenuPresenter(int i, int i2) {
        this.f3219g = i;
        this.f3218f = i2;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21888a(Context context, MenuBuilder hVar) {
        int i = this.f3218f;
        if (i != 0) {
            this.f3213a = new ContextThemeWrapper(context, i);
            this.f3214b = LayoutInflater.from(this.f3213a);
        } else if (this.f3213a != null) {
            this.f3213a = context;
            if (this.f3214b == null) {
                this.f3214b = LayoutInflater.from(this.f3213a);
            }
        }
        this.f3215c = hVar;
        C0604a aVar = this.f3220h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public MenuView m23025a(ViewGroup viewGroup) {
        if (this.f3216d == null) {
            this.f3216d = (ExpandedMenuView) this.f3214b.inflate(C0512a.C0519g.abc_expanded_menu_layout, viewGroup, false);
            if (this.f3220h == null) {
                this.f3220h = new C0604a();
            }
            this.f3216d.setAdapter((ListAdapter) this.f3220h);
            this.f3216d.setOnItemClickListener(this);
        }
        return this.f3216d;
    }

    /* renamed from: a */
    public ListAdapter m23026a() {
        if (this.f3220h == null) {
            this.f3220h = new C0604a();
        }
        return this.f3220h;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public void mo21873b(boolean z) {
        C0604a aVar = this.f3220h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo22435a(MenuPresenter.AbstractC0614a aVar) {
        this.f3221i = aVar;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo21882a(SubMenuBuilder uVar) {
        if (!uVar.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(uVar).m22970a((IBinder) null);
        MenuPresenter.AbstractC0614a aVar = this.f3221i;
        if (aVar == null) {
            return true;
        }
        aVar.mo21854a(uVar);
        return true;
    }

    @Override // android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21885a(MenuBuilder hVar, boolean z) {
        MenuPresenter.AbstractC0614a aVar = this.f3221i;
        if (aVar != null) {
            aVar.mo21853a(hVar, z);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f3215c.m23003a(this.f3220h.getItem(i), this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListMenuPresenter.java */
    /* renamed from: android.support.v7.view.menu.f$a */
    /* loaded from: classes.dex */
    public class C0604a extends BaseAdapter {

        /* renamed from: b */
        private int f3223b = -1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public C0604a() {
            m23024a();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.f3215c.m22977m().size() - ListMenuPresenter.this.f3217e;
            return this.f3223b < 0 ? size : size - 1;
        }

        /* renamed from: a */
        public MenuItemImpl getItem(int i) {
            ArrayList<MenuItemImpl> m = ListMenuPresenter.this.f3215c.m22977m();
            int i2 = i + ListMenuPresenter.this.f3217e;
            int i3 = this.f3223b;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return m.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ListMenuPresenter.this.f3214b.inflate(ListMenuPresenter.this.f3219g, viewGroup, false);
            }
            ((MenuView.AbstractC0615a) view).mo22907a(getItem(i), 0);
            return view;
        }

        /* renamed from: a */
        void m23024a() {
            MenuItemImpl s = ListMenuPresenter.this.f3215c.m22972s();
            if (s != null) {
                ArrayList<MenuItemImpl> m = ListMenuPresenter.this.f3215c.m22977m();
                int size = m.size();
                for (int i = 0; i < size; i++) {
                    if (m.get(i) == s) {
                        this.f3223b = i;
                        return;
                    }
                }
            }
            this.f3223b = -1;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m23024a();
            super.notifyDataSetChanged();
        }
    }
}
