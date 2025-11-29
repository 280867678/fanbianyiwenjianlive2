package com.wasai.apk.view.recycle;

import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.view.recycle.c */
/* loaded from: classes2.dex */
public class ListTypeAdapter extends RecyclerView.AbstractC0647a<ViewHolder> {

    /* renamed from: a */
    protected C6134a[] f23438a;

    /* renamed from: b */
    protected List<C6134a> f23439b = new ArrayList();

    public ListTypeAdapter(C6134a... aVarArr) {
        C6134a[] aVarArr2;
        this.f23438a = aVarArr;
        for (C6134a aVar : this.f23438a) {
            if (aVar != null) {
                this.f23439b.add(aVar);
                aVar.m3478a(this);
            }
        }
    }

    /* renamed from: a */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        C6134a aVar = this.f23439b.get(i);
        return aVar.mo3480a(viewGroup, aVar.f23443d);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        int i2 = -1;
        int i3 = 0;
        for (C6134a aVar : this.f23439b) {
            int b = aVar.m3476b();
            if (b > 0 && i <= (i2 = i2 + b)) {
                return i3;
            }
            i3++;
        }
        return 0;
    }

    /* renamed from: a */
    private int m3484a(int i) {
        int i2 = 0;
        for (C6134a aVar : this.f23439b) {
            int b = aVar.m3476b();
            if (b > 0) {
                int i3 = b + i2;
                if (i == i3) {
                    return 0;
                }
                if (i < i3) {
                    return i - i2;
                }
                i2 = i3;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public void onBindViewHolder(ViewHolder hVar, int i) {
        C6134a b = m3481b(i);
        int a = m3484a(i);
        hVar.m3464b(a);
        hVar.m3465a(b.f23440a ? b.f23441b.get(a) : b.f23442c);
    }

    /* renamed from: b */
    private C6134a m3481b(int i) {
        return this.f23439b.get(getItemViewType(i));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        int i = 0;
        for (C6134a aVar : this.f23439b) {
            i += aVar.m3476b();
        }
        return i;
    }

    /* compiled from: ListTypeAdapter.java */
    /* renamed from: com.wasai.apk.view.recycle.c$a */
    /* loaded from: classes2.dex */
    public static class C6134a {

        /* renamed from: a */
        private boolean f23440a;

        /* renamed from: b */
        protected List f23441b;

        /* renamed from: c */
        Object f23442c;

        /* renamed from: d */
        int f23443d;

        /* renamed from: e */
        private ListTypeAdapter f23444e;

        public C6134a(int i) {
            this.f23443d = i;
            this.f23441b = new ArrayList();
        }

        public C6134a(int i, boolean z) {
            this.f23443d = i;
            this.f23440a = z;
        }

        /* renamed from: b */
        public int m3476b() {
            if (!this.f23440a) {
                return 1;
            }
            List list = this.f23441b;
            if (list == null || list.size() <= 0 || !this.f23440a) {
                return 0;
            }
            return this.f23441b.size();
        }

        /* renamed from: a */
        public void m3478a(ListTypeAdapter cVar) {
            this.f23444e = cVar;
        }

        /* renamed from: a */
        public void m3477a(List list, boolean z) {
            if (this.f23441b == null) {
                this.f23441b = new ArrayList();
            }
            if (z) {
                this.f23441b.clear();
            }
            if (list != null) {
                this.f23441b.addAll(list);
            }
            ListTypeAdapter cVar = this.f23444e;
            if (cVar != null) {
                cVar.notifyDataSetChanged();
            }
        }

        /* renamed from: a */
        public ViewHolder mo3480a(ViewGroup viewGroup, int i) {
            return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        }
    }
}
