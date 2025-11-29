package com.wasai.apk.view.recycle;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.view.recycle.a */
/* loaded from: classes2.dex */
public abstract class AbsRecycleAdapter extends RecyclerView.AbstractC0647a<ViewHolder> {

    /* renamed from: a */
    private OnItemClickListener f23419a;

    /* renamed from: c */
    protected C6129a[] f23420c;

    /* renamed from: d */
    protected List f23421d;

    /* renamed from: a */
    public void mo3503a(ViewHolder hVar) {
    }

    /* renamed from: a */
    public abstract void mo3501a(ViewHolder hVar, Object obj);

    public AbsRecycleAdapter(C6129a... aVarArr) {
        this.f23420c = aVarArr;
    }

    public AbsRecycleAdapter(List list, C6129a... aVarArr) {
        this.f23420c = aVarArr;
        this.f23421d = list;
    }

    /* renamed from: a */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ViewHolder a = ViewHolder.m3469a(viewGroup, i);
        a.m3468a(new OnItemClickListener() { // from class: com.wasai.apk.view.recycle.a.1
            @Override // com.wasai.apk.view.recycle.OnItemClickListener
            /* renamed from: a */
            public void mo3475a(View view, Object obj, int i2) {
                if (AbsRecycleAdapter.this.f23419a != null) {
                    AbsRecycleAdapter.this.f23419a.mo3475a(view, obj, i2);
                }
            }
        });
        mo3503a(a);
        return a;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemViewType(int i) {
        C6129a[] aVarArr = this.f23420c;
        if (aVarArr != null) {
            for (C6129a aVar : aVarArr) {
                Object obj = this.f23421d.get(i);
                if (!(aVar == null || obj == null || aVar.f23424b != this.f23421d.get(i).getClass())) {
                    return aVar.f23423a;
                }
            }
        }
        return super.getItemViewType(i);
    }

    /* renamed from: a */
    public void onBindViewHolder(ViewHolder hVar, int i) {
        hVar.m3464b(i);
        List list = this.f23421d;
        mo3501a(hVar, list == null ? null : list.get(i));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List list = this.f23421d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public List m3507a() {
        return this.f23421d;
    }

    /* renamed from: a */
    public void m3500a(List list) {
        if (this.f23421d == null) {
            this.f23421d = new ArrayList();
        }
        this.f23421d.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m3498b(List list) {
        if (this.f23421d == null) {
            this.f23421d = new ArrayList();
        }
        this.f23421d.clear();
        this.f23421d.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m3499a(List list, boolean z) {
        if (z) {
            m3498b(list);
        } else {
            m3500a(list);
        }
    }

    /* renamed from: c */
    public void m3497c(List list) {
        this.f23421d = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m3504a(OnItemClickListener dVar) {
        this.f23419a = dVar;
    }

    /* compiled from: AbsRecycleAdapter.java */
    /* renamed from: com.wasai.apk.view.recycle.a$a */
    /* loaded from: classes2.dex */
    public static class C6129a {

        /* renamed from: a */
        int f23423a;

        /* renamed from: b */
        Class f23424b;

        public C6129a(int i, Class cls) {
            this.f23423a = i;
            this.f23424b = cls;
        }
    }
}
