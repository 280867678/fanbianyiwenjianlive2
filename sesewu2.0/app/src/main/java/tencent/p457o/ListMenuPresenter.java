package tencent.p457o;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p302j.AlertDialog;

/* renamed from: tencent.o.e */
/* loaded from: classes.dex */
public class ListMenuPresenter implements MenuPresenter, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Context f15112a;

    /* renamed from: b */
    public LayoutInflater f15113b;

    /* renamed from: c */
    public MenuBuilder f15114c;

    /* renamed from: d */
    public ExpandedMenuView f15115d;

    /* renamed from: e */
    public MenuPresenter.AbstractC3581a f15116e;

    /* renamed from: f */
    public C3571a f15117f;

    /* compiled from: ListMenuPresenter.java */
    /* renamed from: tencent.o.e$a */
    /* loaded from: classes.dex */
    public class C3571a extends BaseAdapter {

        /* renamed from: a */
        public int f15118a = -1;

        public C3571a() {
            m6678a();
        }

        /* renamed from: a */
        public void m6678a() {
            MenuBuilder gVar = ListMenuPresenter.this.f15114c;
            MenuItemImpl iVar = gVar.f15147v;
            if (iVar != null) {
                gVar.m6667i();
                ArrayList<MenuItemImpl> arrayList = gVar.f15135j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList.get(i) == iVar) {
                        this.f15118a = i;
                        return;
                    }
                }
            }
            this.f15118a = -1;
        }

        /* renamed from: b */
        public MenuItemImpl getItem(int i) {
            MenuBuilder gVar = ListMenuPresenter.this.f15114c;
            gVar.m6667i();
            ArrayList<MenuItemImpl> arrayList = gVar.f15135j;
            Objects.requireNonNull(ListMenuPresenter.this);
            int i2 = i + 0;
            int i3 = this.f15118a;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayList.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            MenuBuilder gVar = ListMenuPresenter.this.f15114c;
            gVar.m6667i();
            int size = gVar.f15135j.size();
            Objects.requireNonNull(ListMenuPresenter.this);
            int i = size + 0;
            return this.f15118a < 0 ? i : i - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ListMenuPresenter.this.f15113b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((MenuView.AbstractC3582a) view).mo6624d(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m6678a();
            super.notifyDataSetChanged();
        }
    }

    public ListMenuPresenter(Context context, int i) {
        this.f15112a = context;
        this.f15113b = LayoutInflater.from(context);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: a */
    public void mo5232a(MenuBuilder gVar, boolean z) {
        MenuPresenter.AbstractC3581a aVar = this.f15116e;
        if (aVar != null) {
            aVar.mo5216a(gVar, z);
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: b */
    public void mo5231b(Context context, MenuBuilder gVar) {
        if (this.f15112a != null) {
            this.f15112a = context;
            if (this.f15113b == null) {
                this.f15113b = LayoutInflater.from(context);
            }
        }
        this.f15114c = gVar;
        C3571a aVar = this.f15117f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: c */
    public void mo5230c(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f15115d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: d */
    public boolean mo5229d(SubMenuBuilder rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        MenuDialogHelper hVar = new MenuDialogHelper(rVar);
        AlertDialog.C2499a aVar = new AlertDialog.C2499a(rVar.f15126a);
        ListMenuPresenter eVar = new ListMenuPresenter(aVar.getContext(), R.layout.abc_list_menu_item_layout);
        hVar.f15152c = eVar;
        eVar.f15116e = hVar;
        MenuBuilder gVar = hVar.f15150a;
        gVar.m6671b(eVar, gVar.f15126a);
        ListAdapter e = hVar.f15152c.m6679e();
        AlertController.C0021b bVar = aVar.f11005a;
        bVar.f115k = e;
        bVar.f116l = hVar;
        View view = rVar.f15140o;
        if (view != null) {
            bVar.f109e = view;
        } else {
            bVar.f107c = rVar.f15139n;
            aVar.setTitle(rVar.f15138m);
        }
        aVar.f11005a.f114j = hVar;
        AlertDialog create = aVar.create();
        hVar.f15151b = create;
        create.setOnDismissListener(hVar);
        WindowManager.LayoutParams attributes = hVar.f15151b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        hVar.f15151b.show();
        MenuPresenter.AbstractC3581a aVar2 = this.f15116e;
        if (aVar2 == null) {
            return true;
        }
        aVar2.mo5215b(rVar);
        return true;
    }

    /* renamed from: e */
    public ListAdapter m6679e() {
        if (this.f15117f == null) {
            this.f15117f = new C3571a();
        }
        return this.f15117f;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: f */
    public void mo5227f(boolean z) {
        C3571a aVar = this.f15117f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: g */
    public boolean mo5226g() {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    public int getId() {
        return 0;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: h */
    public Parcelable mo5225h() {
        if (this.f15115d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f15115d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: i */
    public boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: j */
    public boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: k */
    public void mo6623k(MenuPresenter.AbstractC3581a aVar) {
        this.f15116e = aVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f15114c.m6662s(this.f15117f.getItem(i), this, 0);
    }
}
