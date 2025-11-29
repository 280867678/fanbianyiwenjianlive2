package com.one.tomato.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CommonBaseAdapter.java */
/* loaded from: classes.dex */
public abstract class a<T> extends BaseAdapter {
    protected Context a;
    protected List<T> b;
    protected final int c;

    public a(Context context, List<T> list, int i) {
        this.a = context;
        LayoutInflater.from(this.a);
        this.b = list;
        this.c = i;
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    private g a(int i, View view, ViewGroup viewGroup) {
        return g.a(this.a, view, viewGroup, this.c, i);
    }

    public abstract void a(g gVar, T t, int i);

    public List<T> b() {
        return this.b;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        return this.b.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        g a = a(i, view, viewGroup);
        a(a, (g) getItem(i), i);
        return a.a();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    public void a(List<T> list) {
        a();
        this.b = list;
        notifyDataSetChanged();
    }

    public void a() {
        List<T> list = this.b;
        if (list != null && list.size() > 0) {
            this.b.clear();
        }
    }
}
