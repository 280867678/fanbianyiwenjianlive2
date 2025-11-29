package com.niming.baseadapter;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SpinnerAdapter;
import java.util.List;

/* renamed from: com.niming.baseadapter.m */
/* loaded from: classes2.dex */
public abstract class ListSupportAdapter1<T> extends RecyclerSupportAdapter1<T> implements ListAdapter, SpinnerAdapter {

    /* renamed from: g */
    private AbsListView f26458g;

    /* renamed from: h */
    private DataSetObservable f26459h = new DataSetObservable();

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return true;
    }

    public ListSupportAdapter1(Context context) {
        super(context);
    }

    public ListSupportAdapter1(Context context, List<T> list) {
        super(context, list);
    }

    public ListSupportAdapter1(Context context, List<T> list, IMulItemViewType<T> jVar) {
        super(context, list, jVar);
    }

    @Override // android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return getView(i, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.f26459h.registerObserver(dataSetObserver);
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.f26459h.unregisterObserver(dataSetObserver);
    }

    /* renamed from: a */
    public void m9830a() {
        if (this.f26465c == null) {
            this.f26459h.notifyChanged();
        } else {
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public void m9829b() {
        if (this.f26465c == null) {
            this.f26459h.notifyInvalidated();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f26463a == null) {
            return 0;
        }
        return this.f26463a.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        if (i >= this.f26463a.size()) {
            return null;
        }
        return this.f26463a.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.f26458g == null && (viewGroup instanceof AbsListView)) {
            this.f26458g = (AbsListView) viewGroup;
        }
        BaseViewHolder cVar = new BaseViewHolder(m9824a(m9817c(), viewGroup, getItemViewType(i)));
        getItem(i);
        bindViewHolder(cVar, i);
        addLoadAnimation(cVar);
        return cVar.f6243a;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        if (this.f26464b != null) {
            return this.f26464b.getViewTypeCount();
        }
        return 1;
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return getCount() == 0;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, com.niming.baseadapter.IHeaderFooter
    public void addHeaderView(View view) {
        AbsListView absListView = this.f26458g;
        if (absListView == null || !(absListView instanceof ListView)) {
            super.addHeaderView(view);
            return;
        }
        ((ListView) absListView).addHeaderView(view);
        this.f26466d = view;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, com.niming.baseadapter.IHeaderFooter
    public boolean removeHeaderView() {
        AbsListView absListView = this.f26458g;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.removeHeaderView();
        }
        return ((ListView) absListView).removeHeaderView(this.f26466d);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, com.niming.baseadapter.IHeaderFooter
    public boolean hasHeaderView() {
        AbsListView absListView = this.f26458g;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.hasHeaderView();
        }
        return ((ListView) absListView).getHeaderViewsCount() > 0;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, com.niming.baseadapter.IHeaderFooter
    public void addFooterView(View view) {
        AbsListView absListView = this.f26458g;
        if (absListView == null || !(absListView instanceof ListView)) {
            super.addFooterView(view);
            return;
        }
        ((ListView) absListView).addFooterView(view);
        this.f26467e = view;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, com.niming.baseadapter.IHeaderFooter
    public boolean removeFooterView() {
        AbsListView absListView = this.f26458g;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.removeFooterView();
        }
        return ((ListView) absListView).removeFooterView(this.f26467e);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter1, com.niming.baseadapter.IHeaderFooter
    public boolean hasFooterView() {
        AbsListView absListView = this.f26458g;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.hasFooterView();
        }
        return ((ListView) absListView).getFooterViewsCount() > 0;
    }
}
