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
import androidx.appcompat.R;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* compiled from: ListMenuPresenter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class d implements m, AdapterView.OnItemClickListener {
    private static final String y0 = "ListMenuPresenter";
    public static final String z0 = "android:menu:list";
    Context o0;
    LayoutInflater p0;
    f q0;
    ExpandedMenuView r0;
    int s0;
    int t0;
    int u0;
    private m.a v0;
    a w0;
    private int x0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListMenuPresenter.java */
    /* loaded from: classes.dex */
    public class a extends BaseAdapter {
        private int o0 = -1;

        public a() {
            a();
        }

        void a() {
            i g = d.this.q0.g();
            if (g != null) {
                ArrayList<i> k = d.this.q0.k();
                int size = k.size();
                for (int i = 0; i < size; i++) {
                    if (k.get(i) == g) {
                        this.o0 = i;
                        return;
                    }
                }
            }
            this.o0 = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = d.this.q0.k().size() - d.this.s0;
            return this.o0 < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                d dVar = d.this;
                view = dVar.p0.inflate(dVar.u0, viewGroup, false);
            }
            ((n.a) view).a(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public i getItem(int i) {
            ArrayList<i> k = d.this.q0.k();
            int i2 = i + d.this.s0;
            int i3 = this.o0;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return k.get(i2);
        }
    }

    public d(Context context, int i) {
        this(i, 0);
        this.o0 = context;
        this.p0 = LayoutInflater.from(this.o0);
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Context context, f fVar) {
        int i = this.t0;
        if (i != 0) {
            this.o0 = new ContextThemeWrapper(context, i);
            this.p0 = LayoutInflater.from(this.o0);
        } else if (this.o0 != null) {
            this.o0 = context;
            if (this.p0 == null) {
                this.p0 = LayoutInflater.from(this.o0);
            }
        }
        this.q0 = fVar;
        a aVar = this.w0;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(f fVar, i iVar) {
        return false;
    }

    public ListAdapter b() {
        if (this.w0 == null) {
            this.w0 = new a();
        }
        return this.w0;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(f fVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable c() {
        if (this.r0 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        b(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    int e() {
        return this.s0;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.q0.a(this.w0.getItem(i), this, 0);
    }

    public d(int i, int i2) {
        this.u0 = i;
        this.t0 = i2;
    }

    public void b(int i) {
        this.s0 = i;
        if (this.r0 != null) {
            a(false);
        }
    }

    public void b(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.r0;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(z0, sparseArray);
    }

    @Override // androidx.appcompat.view.menu.m
    public n a(ViewGroup viewGroup) {
        if (this.r0 == null) {
            this.r0 = (ExpandedMenuView) this.p0.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.w0 == null) {
                this.w0 = new a();
            }
            this.r0.setAdapter((ListAdapter) this.w0);
            this.r0.setOnItemClickListener(this);
        }
        return this.r0;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        a aVar = this.w0;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
        this.v0 = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new g(rVar).a((IBinder) null);
        m.a aVar = this.v0;
        if (aVar == null) {
            return true;
        }
        aVar.a(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(f fVar, boolean z) {
        m.a aVar = this.v0;
        if (aVar != null) {
            aVar.a(fVar, z);
        }
    }

    public void a(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(z0);
        if (sparseParcelableArray != null) {
            this.r0.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void a(int i) {
        this.x0 = i;
    }

    @Override // androidx.appcompat.view.menu.m
    public int a() {
        return this.x0;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
        a((Bundle) parcelable);
    }
}
