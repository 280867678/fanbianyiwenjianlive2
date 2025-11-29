package com.wasai.apk.view.recycle;

import android.support.p036v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.wasai.apk.view.recycle.h */
/* loaded from: classes2.dex */
public class ViewHolder extends RecyclerView.AbstractC0681x {

    /* renamed from: a */
    private SparseArray<View> f23447a = new SparseArray<>();

    /* renamed from: b */
    private int f23448b;

    /* renamed from: c */
    private View f23449c;

    /* renamed from: d */
    private Object f23450d;

    /* renamed from: a */
    public void mo3466a(ViewHolder hVar, Object obj) {
    }

    public ViewHolder(View view) {
        super(view);
        this.f23449c = view;
        this.f23449c.setTag(this);
    }

    /* renamed from: a */
    public static ViewHolder m3469a(ViewGroup viewGroup, int i) {
        return new ViewHolder(m3463b(viewGroup, i));
    }

    /* renamed from: b */
    public static View m3463b(ViewGroup viewGroup, int i) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
    }

    /* renamed from: a */
    public <V extends View> V m3470a(int i) {
        V v = (V) this.f23447a.get(i);
        if (v != null) {
            return v;
        }
        V v2 = (V) this.f23449c.findViewById(i);
        this.f23447a.put(i, v2);
        return v2;
    }

    /* renamed from: a */
    public int m3471a() {
        return this.f23448b;
    }

    /* renamed from: b */
    public void m3464b(int i) {
        this.f23448b = i;
    }

    /* renamed from: a */
    public final void m3465a(Object obj) {
        this.f23450d = obj;
        mo3466a(this, obj);
    }

    /* renamed from: a */
    public void m3468a(final OnItemClickListener dVar) {
        this.f23449c.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.view.recycle.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dVar.mo3475a(view, ViewHolder.this.f23450d, ViewHolder.this.m3471a());
            }
        });
    }
}
