package com.one.cucumber.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.adapter.d */
/* loaded from: classes4.dex */
public abstract class AbstractC8774d<T> extends BaseAdapter {

    /* renamed from: a */
    protected LayoutInflater f28526a;

    /* renamed from: b */
    protected Context f28527b;

    /* renamed from: c */
    protected List<T> f28528c;

    /* renamed from: d */
    protected final int f28529d;

    /* renamed from: a */
    public abstract void m41638a(C8781i iVar, T t, int i);

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    public AbstractC8774d(Context context, List<T> list, int i) {
        this.f28527b = context;
        this.f28526a = LayoutInflater.from(this.f28527b);
        this.f28528c = list;
        this.f28529d = i;
        if (this.f28528c == null) {
            this.f28528c = new ArrayList();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f28528c.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        return this.f28528c.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C8781i a = m41639a(i, view, viewGroup);
        m41638a(a, (C8781i) getItem(i), i);
        return a.m41626a();
    }

    /* renamed from: a */
    private C8781i m41639a(int i, View view, ViewGroup viewGroup) {
        return C8781i.m41621a(this.f28527b, view, viewGroup, this.f28529d, i);
    }

    /* renamed from: a */
    public void m41637a(List<T> list) {
        this.f28528c = list;
        notifyDataSetChanged();
    }
}
