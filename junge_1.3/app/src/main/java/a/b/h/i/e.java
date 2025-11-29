package a.b.h.i;

import a.b.c.i;
import a.b.h.i.m;
import a.b.h.i.n;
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
import com.junge.algorithmAide.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public Context f229b;

    /* renamed from: c  reason: collision with root package name */
    public LayoutInflater f230c;

    /* renamed from: d  reason: collision with root package name */
    public g f231d;

    /* renamed from: e  reason: collision with root package name */
    public ExpandedMenuView f232e;

    /* renamed from: f  reason: collision with root package name */
    public m.a f233f;

    /* renamed from: g  reason: collision with root package name */
    public a f234g;

    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: b  reason: collision with root package name */
        public int f235b = -1;

        public a() {
            a();
        }

        public void a() {
            g gVar = e.this.f231d;
            i iVar = gVar.v;
            if (iVar != null) {
                gVar.i();
                ArrayList<i> arrayList = gVar.j;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList.get(i) == iVar) {
                        this.f235b = i;
                        return;
                    }
                }
            }
            this.f235b = -1;
        }

        /* renamed from: b */
        public i getItem(int i) {
            g gVar = e.this.f231d;
            gVar.i();
            ArrayList<i> arrayList = gVar.j;
            e.this.getClass();
            int i2 = i + 0;
            int i3 = this.f235b;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayList.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            g gVar = e.this.f231d;
            gVar.i();
            int size = gVar.j.size();
            e.this.getClass();
            int i = size + 0;
            return this.f235b < 0 ? i : i - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = e.this.f230c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((n.a) view).d(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i) {
        this.f229b = context;
        this.f230c = LayoutInflater.from(context);
    }

    @Override // a.b.h.i.m
    public void a(g gVar, boolean z) {
        m.a aVar = this.f233f;
        if (aVar != null) {
            aVar.a(gVar, z);
        }
    }

    public ListAdapter b() {
        if (this.f234g == null) {
            this.f234g = new a();
        }
        return this.f234g;
    }

    @Override // a.b.h.i.m
    public int c() {
        return 0;
    }

    @Override // a.b.h.i.m
    public boolean d() {
        return false;
    }

    @Override // a.b.h.i.m
    public Parcelable e() {
        if (this.f232e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f232e;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // a.b.h.i.m
    public void g(Context context, g gVar) {
        if (this.f229b != null) {
            this.f229b = context;
            if (this.f230c == null) {
                this.f230c = LayoutInflater.from(context);
            }
        }
        this.f231d = gVar;
        a aVar = this.f234g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // a.b.h.i.m
    public void h(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f232e.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // a.b.h.i.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // a.b.h.i.m
    public boolean j(g gVar, i iVar) {
        return false;
    }

    @Override // a.b.h.i.m
    public void l(m.a aVar) {
        this.f233f = aVar;
    }

    @Override // a.b.h.i.m
    public boolean m(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        h hVar = new h(rVar);
        i.a aVar = new i.a(rVar.f243a);
        e eVar = new e(aVar.f40a.f1571a, R.layout.abc_list_menu_item_layout);
        hVar.f252d = eVar;
        eVar.f233f = hVar;
        g gVar = hVar.f250b;
        gVar.b(eVar, gVar.f243a);
        ListAdapter b2 = hVar.f252d.b();
        AlertController.b bVar = aVar.f40a;
        bVar.m = b2;
        bVar.n = hVar;
        View view = rVar.o;
        if (view != null) {
            bVar.f1575e = view;
        } else {
            bVar.f1573c = rVar.n;
            bVar.f1574d = rVar.m;
        }
        bVar.l = hVar;
        i a2 = aVar.a();
        hVar.f251c = a2;
        a2.setOnDismissListener(hVar);
        WindowManager.LayoutParams attributes = hVar.f251c.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        hVar.f251c.show();
        m.a aVar2 = this.f233f;
        if (aVar2 == null) {
            return true;
        }
        aVar2.b(rVar);
        return true;
    }

    @Override // a.b.h.i.m
    public void n(boolean z) {
        a aVar = this.f234g;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f231d.s(this.f234g.getItem(i), this, 0);
    }
}
