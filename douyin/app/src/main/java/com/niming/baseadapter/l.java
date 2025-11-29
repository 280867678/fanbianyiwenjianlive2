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

/* compiled from: ListSupportAdapter1.java */
/* loaded from: classes2.dex */
public abstract class l<T> extends q<T> implements ListAdapter, SpinnerAdapter {
    private AbsListView D0;
    private DataSetObservable E0 = new DataSetObservable();

    public l(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.q, com.niming.baseadapter.h
    public void addFooterView(View view) {
        AbsListView absListView = this.D0;
        if (absListView == null || !(absListView instanceof ListView)) {
            super.addFooterView(view);
            return;
        }
        ((ListView) absListView).addFooterView(view);
        this.v0 = view;
    }

    @Override // com.niming.baseadapter.q, com.niming.baseadapter.h
    public void addHeaderView(View view) {
        AbsListView absListView = this.D0;
        if (absListView == null || !(absListView instanceof ListView)) {
            super.addHeaderView(view);
            return;
        }
        ((ListView) absListView).addHeaderView(view);
        this.u0 = view;
    }

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return true;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<T> list = this.o0;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return getView(i, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        if (i >= this.o0.size()) {
            return null;
        }
        return this.o0.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // com.niming.baseadapter.q, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.D0 == null && (viewGroup instanceof AbsListView)) {
            this.D0 = (AbsListView) viewGroup;
        }
        c cVar = new c(a(getContext(), viewGroup, getItemViewType(i)));
        getItem(i);
        bindViewHolder(cVar, i);
        addLoadAnimation(cVar);
        return cVar.itemView;
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        j<T> jVar = this.q0;
        if (jVar != null) {
            return jVar.getViewTypeCount();
        }
        return 1;
    }

    @Override // com.niming.baseadapter.q, com.niming.baseadapter.h
    public boolean hasFooterView() {
        AbsListView absListView = this.D0;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.hasFooterView();
        }
        return ((ListView) absListView).getFooterViewsCount() > 0;
    }

    @Override // com.niming.baseadapter.q, com.niming.baseadapter.h
    public boolean hasHeaderView() {
        AbsListView absListView = this.D0;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.hasHeaderView();
        }
        return ((ListView) absListView).getHeaderViewsCount() > 0;
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return getCount() == 0;
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return true;
    }

    public void notifyDataSetHasChanged() {
        if (this.r0 == null) {
            this.E0.notifyChanged();
        } else {
            notifyDataSetChanged();
        }
    }

    public void notifyDataSetInvalidated() {
        if (this.r0 == null) {
            this.E0.notifyInvalidated();
        }
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.E0.registerObserver(dataSetObserver);
    }

    @Override // com.niming.baseadapter.q, com.niming.baseadapter.h
    public boolean removeFooterView() {
        AbsListView absListView = this.D0;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.removeFooterView();
        }
        return ((ListView) absListView).removeFooterView(this.v0);
    }

    @Override // com.niming.baseadapter.q, com.niming.baseadapter.h
    public boolean removeHeaderView() {
        AbsListView absListView = this.D0;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.removeHeaderView();
        }
        return ((ListView) absListView).removeHeaderView(this.u0);
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.E0.unregisterObserver(dataSetObserver);
    }

    public l(Context context, List<T> list) {
        super(context, list);
    }

    public l(Context context, List<T> list, j<T> jVar) {
        super(context, list, jVar);
    }
}
