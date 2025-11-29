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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.AbstractC0143n;
import java.util.ArrayList;
import p006b.p007a.C0869g;

/* renamed from: androidx.appcompat.view.menu.e */
/* loaded from: classes.dex */
public class C0123e implements AbstractC0141m, AdapterView.OnItemClickListener {

    /* renamed from: a */
    Context f519a;

    /* renamed from: b */
    LayoutInflater f520b;

    /* renamed from: c */
    C0126g f521c;

    /* renamed from: d */
    ExpandedMenuView f522d;

    /* renamed from: e */
    int f523e;

    /* renamed from: f */
    int f524f;

    /* renamed from: g */
    int f525g;

    /* renamed from: h */
    private AbstractC0141m.AbstractC0142a f526h;

    /* renamed from: i */
    C0124a f527i;

    /* renamed from: j */
    private int f528j;

    /* renamed from: androidx.appcompat.view.menu.e$a */
    /* loaded from: classes.dex */
    public class C0124a extends BaseAdapter {

        /* renamed from: a */
        private int f529a = -1;

        public C0124a() {
            C0123e.this = r1;
            m26199a();
        }

        /* renamed from: a */
        void m26199a() {
            C0130i m26147x = C0123e.this.f521c.m26147x();
            if (m26147x != null) {
                ArrayList<C0130i> m26192B = C0123e.this.f521c.m26192B();
                int size = m26192B.size();
                for (int i = 0; i < size; i++) {
                    if (m26192B.get(i) == m26147x) {
                        this.f529a = i;
                        return;
                    }
                }
            }
            this.f529a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b */
        public C0130i getItem(int i) {
            ArrayList<C0130i> m26192B = C0123e.this.f521c.m26192B();
            int i2 = i + C0123e.this.f523e;
            int i3 = this.f529a;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return m26192B.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0123e.this.f521c.m26192B().size() - C0123e.this.f523e;
            return this.f529a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0123e c0123e = C0123e.this;
                view = c0123e.f520b.inflate(c0123e.f525g, viewGroup, false);
            }
            ((AbstractC0143n.AbstractC0144a) view).mo9470e(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m26199a();
            super.notifyDataSetChanged();
        }
    }

    public C0123e(int i, int i2) {
        this.f525g = i;
        this.f524f = i2;
    }

    public C0123e(Context context, int i) {
        this(i, 0);
        this.f519a = context;
        this.f520b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public ListAdapter m26203a() {
        if (this.f527i == null) {
            this.f527i = new C0124a();
        }
        return this.f527i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo9384b(C0126g c0126g, boolean z) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f526h;
        if (abstractC0142a != null) {
            abstractC0142a.mo25763b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo9383c(boolean z) {
        C0124a c0124a = this.f527i;
        if (c0124a != null) {
            c0124a.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo9382d() {
        return this.f528j;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo9381e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo9380f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo9379g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: h */
    public void mo26094h(AbstractC0141m.AbstractC0142a abstractC0142a) {
        this.f526h = abstractC0142a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9378i(Context context, C0126g c0126g) {
        LayoutInflater from;
        C0124a c0124a;
        if (this.f524f == 0) {
            if (this.f519a != null) {
                this.f519a = context;
                if (this.f520b == null) {
                    from = LayoutInflater.from(context);
                }
            }
            this.f521c = c0126g;
            c0124a = this.f527i;
            if (c0124a != null) {
                return;
            }
            c0124a.notifyDataSetChanged();
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f524f);
        this.f519a = contextThemeWrapper;
        from = LayoutInflater.from(contextThemeWrapper);
        this.f520b = from;
        this.f521c = c0126g;
        c0124a = this.f527i;
        if (c0124a != null) {
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo9377j(Parcelable parcelable) {
        m26201n((Bundle) parcelable);
    }

    /* renamed from: k */
    public AbstractC0143n m26202k(ViewGroup viewGroup) {
        if (this.f522d == null) {
            this.f522d = (ExpandedMenuView) this.f520b.inflate(C0869g.f4380i, viewGroup, false);
            if (this.f527i == null) {
                this.f527i = new C0124a();
            }
            this.f522d.setAdapter((ListAdapter) this.f527i);
            this.f522d.setOnItemClickListener(this);
        }
        return this.f522d;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo9375l(SubMenuC0150r subMenuC0150r) {
        if (!subMenuC0150r.hasVisibleItems()) {
            return false;
        }
        new DialogInterface$OnKeyListenerC0129h(subMenuC0150r).m26143d(null);
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f526h;
        if (abstractC0142a == null) {
            return true;
        }
        abstractC0142a.mo25762c(subMenuC0150r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo9374m() {
        if (this.f522d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m26200o(bundle);
        return bundle;
    }

    /* renamed from: n */
    public void m26201n(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f522d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* renamed from: o */
    public void m26200o(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f522d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f521c.m26184O(this.f527i.getItem(i), this, 0);
    }
}
