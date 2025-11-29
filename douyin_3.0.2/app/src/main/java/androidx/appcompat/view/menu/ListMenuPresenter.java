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
    public static final String f755i = "android:menu:list";

    /* renamed from: j */
    private static final String f756j = "ListMenuPresenter";

    /* renamed from: a */
    Context f757a;

    /* renamed from: b */
    LayoutInflater f758b;

    /* renamed from: c */
    MenuBuilder f759c;

    /* renamed from: d */
    ExpandedMenuView f760d;

    /* renamed from: e */
    int f761e;

    /* renamed from: f */
    int f762f;

    /* renamed from: g */
    int f763g;

    /* renamed from: h */
    C0149a f764h;

    /* renamed from: k */
    private MenuPresenter.AbstractC0159a f765k;

    /* renamed from: l */
    private int f766l;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14686a(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14675b(MenuBuilder fVar, MenuItemImpl iVar) {
        return false;
    }

    public ListMenuPresenter(Context context, int i) {
        this(i, 0);
        this.f757a = context;
        this.f758b = LayoutInflater.from(this.f757a);
    }

    public ListMenuPresenter(int i, int i2) {
        this.f763g = i;
        this.f762f = i2;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14692a(Context context, MenuBuilder fVar) {
        int i = this.f762f;
        if (i != 0) {
            this.f757a = new ContextThemeWrapper(context, i);
            this.f758b = LayoutInflater.from(this.f757a);
        } else if (this.f757a != null) {
            this.f757a = context;
            if (this.f758b == null) {
                this.f758b = LayoutInflater.from(this.f757a);
            }
        }
        this.f759c = fVar;
        C0149a aVar = this.f764h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo14687a(ViewGroup viewGroup) {
        if (this.f760d == null) {
            this.f760d = (ExpandedMenuView) this.f758b.inflate(C0060R.C0063layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f764h == null) {
                this.f764h = new C0149a();
            }
            this.f760d.setAdapter((ListAdapter) this.f764h);
            this.f760d.setOnItemClickListener(this);
        }
        return this.f760d;
    }

    /* renamed from: a */
    public ListAdapter m38324a() {
        if (this.f764h == null) {
            this.f764h = new C0149a();
        }
        return this.f764h;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        C0149a aVar = this.f764h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14683a(MenuPresenter.AbstractC0159a aVar) {
        this.f765k = aVar;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(rVar).m38257a((IBinder) null);
        MenuPresenter.AbstractC0159a aVar = this.f765k;
        if (aVar == null) {
            return true;
        }
        aVar.mo38109a(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14685a(MenuBuilder fVar, boolean z) {
        MenuPresenter.AbstractC0159a aVar = this.f765k;
        if (aVar != null) {
            aVar.mo38108a(fVar, z);
        }
    }

    /* renamed from: d */
    int m38319d() {
        return this.f761e;
    }

    /* renamed from: a */
    public void m38323a(int i) {
        this.f761e = i;
        if (this.f760d != null) {
            mo14680a(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f759c.m38300a(this.f764h.getItem(i), this, 0);
    }

    /* renamed from: a */
    public void m38322a(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f760d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(f755i, sparseArray);
    }

    /* renamed from: b */
    public void m38320b(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(f755i);
        if (sparseParcelableArray != null) {
            this.f760d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* renamed from: b */
    public void m38321b(int i) {
        this.f766l = i;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: c */
    public int mo14673c() {
        return this.f766l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo14667f() {
        if (this.f760d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m38322a(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14689a(Parcelable parcelable) {
        m38320b((Bundle) parcelable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListMenuPresenter.java */
    /* renamed from: androidx.appcompat.view.menu.d$a */
    /* loaded from: classes.dex */
    public class C0149a extends BaseAdapter {

        /* renamed from: b */
        private int f768b = -1;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public C0149a() {
            m38318a();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = ListMenuPresenter.this.f759c.m38264n().size() - ListMenuPresenter.this.f761e;
            return this.f768b < 0 ? size : size - 1;
        }

        /* renamed from: a */
        public MenuItemImpl getItem(int i) {
            ArrayList<MenuItemImpl> n = ListMenuPresenter.this.f759c.m38264n();
            int i2 = i + ListMenuPresenter.this.f761e;
            int i3 = this.f768b;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return n.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ListMenuPresenter.this.f758b.inflate(ListMenuPresenter.this.f763g, viewGroup, false);
            }
            ((MenuView.AbstractC0160a) view).mo14768a(getItem(i), 0);
            return view;
        }

        /* renamed from: a */
        void m38318a() {
            MenuItemImpl t = ListMenuPresenter.this.f759c.m38259t();
            if (t != null) {
                ArrayList<MenuItemImpl> n = ListMenuPresenter.this.f759c.m38264n();
                int size = n.size();
                for (int i = 0; i < size; i++) {
                    if (n.get(i) == t) {
                        this.f768b = i;
                        return;
                    }
                }
            }
            this.f768b = -1;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m38318a();
            super.notifyDataSetChanged();
        }
    }
}
