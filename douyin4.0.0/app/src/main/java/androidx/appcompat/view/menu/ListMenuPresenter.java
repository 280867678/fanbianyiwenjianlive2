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
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.menu.d */
/* loaded from: classes.dex */
public class ListMenuPresenter implements AdapterView.OnItemClickListener, MenuPresenter {

    /* renamed from: i */
    public static final String f749i = "android:menu:list";

    /* renamed from: j */
    private static final String f750j = "ListMenuPresenter";

    /* renamed from: a */
    Context f751a;

    /* renamed from: b */
    LayoutInflater f752b;

    /* renamed from: c */
    MenuBuilder f753c;

    /* renamed from: d */
    ExpandedMenuView f754d;

    /* renamed from: e */
    int f755e;

    /* renamed from: f */
    int f756f;

    /* renamed from: g */
    int f757g;

    /* renamed from: h */
    C0153a f758h;

    /* renamed from: k */
    private MenuPresenter.AbstractC0163a f759k;

    /* renamed from: l */
    private int f760l;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17271a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17264b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17260b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    public ListMenuPresenter(Context context, int i) {
        this(i, 0);
        this.f751a = context;
        this.f752b = LayoutInflater.from(this.f751a);
    }

    public ListMenuPresenter(int i, int i2) {
        this.f757g = i;
        this.f756f = i2;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17277a(Context context, MenuBuilder fVar) {
        int i = this.f756f;
        if (i != 0) {
            this.f751a = new ContextThemeWrapper(context, i);
            this.f752b = LayoutInflater.from(this.f751a);
        } else if (this.f751a != null) {
            this.f751a = context;
            if (this.f752b == null) {
                this.f752b = LayoutInflater.from(this.f751a);
            }
        }
        this.f753c = fVar;
        C0153a aVar = this.f758h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo17272a(ViewGroup viewGroup) {
        if (this.f754d == null) {
            this.f754d = (ExpandedMenuView) this.f752b.inflate(C0060R.C0063layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f758h == null) {
                this.f758h = new C0153a();
            }
            this.f754d.setAdapter((ListAdapter) this.f758h);
            this.f754d.setOnItemClickListener(this);
        }
        return this.f754d;
    }

    /* renamed from: a */
    public ListAdapter m43248a() {
        if (this.f758h == null) {
            this.f758h = new C0153a();
        }
        return this.f758h;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        C0153a aVar = this.f758h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17268a(MenuPresenter.AbstractC0163a aVar) {
        this.f759k = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(rVar).m43181a((IBinder) null);
        MenuPresenter.AbstractC0163a aVar = this.f759k;
        if (aVar == null) {
            return true;
        }
        aVar.mo43032a(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
        MenuPresenter.AbstractC0163a aVar = this.f759k;
        if (aVar != null) {
            aVar.mo43031a(fVar, z);
        }
    }

    /* renamed from: d */
    int m43243d() {
        return this.f755e;
    }

    /* renamed from: a */
    public void m43247a(int i) {
        this.f755e = i;
        if (this.f754d != null) {
            mo17265a(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f753c.m43224a(this.f758h.getItem(i), this, 0);
    }

    /* renamed from: a */
    public void m43246a(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f754d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(f749i, sparseArray);
    }

    /* renamed from: b */
    public void m43244b(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(f749i);
        if (sparseParcelableArray != null) {
            this.f754d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* renamed from: b */
    public void m43245b(int i) {
        this.f760l = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo17258c() {
        return this.f760l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo17252f() {
        if (this.f754d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m43246a(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17274a(Parcelable parcelable) {
        m43244b((Bundle) parcelable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListMenuPresenter.java */
    /* renamed from: androidx.appcompat.view.menu.d$a */
    /* loaded from: classes.dex */
    public class C0153a extends BaseAdapter {

        /* renamed from: b */
        private int f762b = -1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public C0153a() {
            m43242a();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.f753c.m43188n().size() - ListMenuPresenter.this.f755e;
            return this.f762b < 0 ? size : size - 1;
        }

        /* renamed from: a */
        public MenuItemImpl getItem(int i) {
            ArrayList<MenuItemImpl> n = ListMenuPresenter.this.f753c.m43188n();
            int i2 = i + ListMenuPresenter.this.f755e;
            int i3 = this.f762b;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return n.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ListMenuPresenter.this.f752b.inflate(ListMenuPresenter.this.f757g, viewGroup, false);
            }
            ((MenuView.AbstractC0164a) view).mo17353a(getItem(i), 0);
            return view;
        }

        /* renamed from: a */
        void m43242a() {
            MenuItemImpl t = ListMenuPresenter.this.f753c.m43183t();
            if (t != null) {
                ArrayList<MenuItemImpl> n = ListMenuPresenter.this.f753c.m43188n();
                int size = n.size();
                for (int i = 0; i < size; i++) {
                    if (n.get(i) == t) {
                        this.f762b = i;
                        return;
                    }
                }
            }
            this.f762b = -1;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m43242a();
            super.notifyDataSetChanged();
        }
    }
}
