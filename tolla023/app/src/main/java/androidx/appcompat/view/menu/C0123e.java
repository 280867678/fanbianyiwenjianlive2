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
import p006b.p007a.C0877g;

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
            m27234a();
        }

        /* renamed from: a */
        void m27234a() {
            C0130i m27182x = C0123e.this.f521c.m27182x();
            if (m27182x != null) {
                ArrayList<C0130i> m27227B = C0123e.this.f521c.m27227B();
                int size = m27227B.size();
                for (int i = 0; i < size; i++) {
                    if (m27227B.get(i) == m27182x) {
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
            ArrayList<C0130i> m27227B = C0123e.this.f521c.m27227B();
            int i2 = i + C0123e.this.f523e;
            int i3 = this.f529a;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return m27227B.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0123e.this.f521c.m27227B().size() - C0123e.this.f523e;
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
            ((AbstractC0143n.AbstractC0144a) view).mo10380e(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m27234a();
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
    public ListAdapter m27238a() {
        if (this.f527i == null) {
            this.f527i = new C0124a();
        }
        return this.f527i;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f526h;
        if (abstractC0142a != null) {
            abstractC0142a.mo26798b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        C0124a c0124a = this.f527i;
        if (c0124a != null) {
            c0124a.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo10292d() {
        return this.f528j;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo10291e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo10290f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo10289g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: h */
    public void mo27129h(AbstractC0141m.AbstractC0142a abstractC0142a) {
        this.f526h = abstractC0142a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10288i(Context context, C0126g c0126g) {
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
    public void mo10287j(Parcelable parcelable) {
        m27236n((Bundle) parcelable);
    }

    /* renamed from: k */
    public AbstractC0143n m27237k(ViewGroup viewGroup) {
        if (this.f522d == null) {
            this.f522d = (ExpandedMenuView) this.f520b.inflate(C0877g.f4365i, viewGroup, false);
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
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        if (!subMenuC0150r.hasVisibleItems()) {
            return false;
        }
        new DialogInterface$OnKeyListenerC0129h(subMenuC0150r).m27178d(null);
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f526h;
        if (abstractC0142a == null) {
            return true;
        }
        abstractC0142a.mo26797c(subMenuC0150r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo10284m() {
        if (this.f522d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m27235o(bundle);
        return bundle;
    }

    /* renamed from: n */
    public void m27236n(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f522d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* renamed from: o */
    public void m27235o(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f522d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f521c.m27219O(this.f527i.getItem(i), this, 0);
    }
}
