package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.AbstractC0133n;
import java.util.ArrayList;
import p006b.p007a.C0851g;

/* renamed from: androidx.appcompat.view.menu.e */
/* loaded from: classes.dex */
public class C0113e implements AbstractC0131m, AdapterView.OnItemClickListener {

    /* renamed from: a */
    Context f519a;

    /* renamed from: b */
    LayoutInflater f520b;

    /* renamed from: c */
    C0116g f521c;

    /* renamed from: d */
    ExpandedMenuView f522d;

    /* renamed from: e */
    int f523e;

    /* renamed from: f */
    int f524f;

    /* renamed from: g */
    int f525g;

    /* renamed from: h */
    private AbstractC0131m.AbstractC0132a f526h;

    /* renamed from: i */
    C0114a f527i;

    /* renamed from: j */
    private int f528j;

    /* renamed from: androidx.appcompat.view.menu.e$a */
    /* loaded from: classes.dex */
    public class C0114a extends BaseAdapter {

        /* renamed from: a */
        private int f529a = -1;

        public C0114a() {
            C0113e.this = r1;
            mo588a();
        }

        /* renamed from: a */
        void mo588a() {
            C0120i mo677x = C0113e.this.f521c.mo677x();
            if (mo677x != null) {
                ArrayList<C0120i> mo605B = C0113e.this.f521c.mo605B();
                int size = mo605B.size();
                for (int i = 0; i < size; i++) {
                    if (mo605B.get(i) == mo677x) {
                        this.f529a = i;
                        return;
                    }
                }
            }
            this.f529a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b */
        public C0120i getItem(int i) {
            ArrayList<C0120i> mo605B = C0113e.this.f521c.mo605B();
            int i2 = i + C0113e.this.f523e;
            int i3 = this.f529a;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return mo605B.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0113e.this.f521c.mo605B().size() - C0113e.this.f523e;
            return this.f529a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0113e c0113e = C0113e.this;
                view = c0113e.f520b.inflate(c0113e.f525g, viewGroup, false);
            }
            ((AbstractC0133n.AbstractC0134a) view).mo443e(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            mo588a();
            super.notifyDataSetChanged();
        }
    }

    public C0113e(int i, int i2) {
        this.f525g = i;
        this.f524f = i2;
    }

    public C0113e(Context context, int i) {
        this(i, 0);
        this.f519a = context;
        this.f520b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public ListAdapter mo583a() {
        if (this.f527i == null) {
            this.f527i = new C0114a();
        }
        return this.f527i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f526h;
        if (abstractC0132a != null) {
            abstractC0132a.mo339b(c0116g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        C0114a c0114a = this.f527i;
        if (c0114a != null) {
            c0114a.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: d */
    public int mo538d() {
        return this.f528j;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: e */
    public boolean mo560e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: f */
    public boolean mo539f(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: g */
    public boolean mo540g(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: h */
    public void mo541h(AbstractC0131m.AbstractC0132a abstractC0132a) {
        this.f526h = abstractC0132a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo542i(Context context, C0116g c0116g) {
        LayoutInflater from;
        C0114a c0114a;
        if (this.f524f == 0) {
            if (this.f519a != null) {
                this.f519a = context;
                if (this.f520b == null) {
                    from = LayoutInflater.from(context);
                }
            }
            this.f521c = c0116g;
            c0114a = this.f527i;
            if (c0114a != null) {
                return;
            }
            c0114a.notifyDataSetChanged();
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f524f);
        this.f519a = contextThemeWrapper;
        from = LayoutInflater.from(contextThemeWrapper);
        this.f520b = from;
        this.f521c = c0116g;
        c0114a = this.f527i;
        if (c0114a != null) {
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: j */
    public void mo561j(Parcelable parcelable) {
        mo585n((Bundle) parcelable);
    }

    /* renamed from: k */
    public AbstractC0133n mo584k(ViewGroup viewGroup) {
        if (this.f522d == null) {
            this.f522d = (ExpandedMenuView) this.f520b.inflate(C0851g.f4374i, viewGroup, false);
            if (this.f527i == null) {
                this.f527i = new C0114a();
            }
            this.f522d.setAdapter((ListAdapter) this.f527i);
            this.f522d.setOnItemClickListener(this);
        }
        return this.f522d;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        if (!subMenuC0140r.hasVisibleItems()) {
            return false;
        }
        new DialogInterface$OnKeyListenerC0119h(subMenuC0140r).mo681d(null);
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f526h;
        if (abstractC0132a == null) {
            return true;
        }
        abstractC0132a.mo340c(subMenuC0140r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: m */
    public Parcelable mo563m() {
        if (this.f522d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        mo586o(bundle);
        return bundle;
    }

    /* renamed from: n */
    public void mo585n(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f522d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* renamed from: o */
    public void mo586o(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f522d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f521c.mo617O(this.f527i.getItem(i), this, 0);
    }
}
