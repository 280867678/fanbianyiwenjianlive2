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

/* renamed from: com.niming.baseadapter.l */
/* loaded from: classes2.dex */
public abstract class ListSupportAdapter<T> extends RecyclerSupportAdapter<T> implements ListAdapter, SpinnerAdapter {
    private AbsListView mAbsListView;
    private DataSetObservable mDataSetObservable = new DataSetObservable();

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

    public ListSupportAdapter(Context context) {
        super(context);
    }

    public ListSupportAdapter(Context context, List<T> list) {
        super(context, list);
    }

    public ListSupportAdapter(Context context, List<T> list, IMulItemViewType<T> jVar) {
        super(context, list, jVar);
    }

    @Override // android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return getView(i, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.mDataSetObservable.registerObserver(dataSetObserver);
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.mDataSetObservable.unregisterObserver(dataSetObserver);
    }

    public void notifyDataSetHasChanged() {
        if (this.mRecyclerView == null) {
            this.mDataSetObservable.notifyChanged();
        } else {
            notifyDataSetChanged();
        }
    }

    public void notifyDataSetInvalidated() {
        if (this.mRecyclerView == null) {
            this.mDataSetObservable.notifyInvalidated();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.mData == null) {
            return 0;
        }
        return this.mData.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i) {
        if (i >= this.mData.size()) {
            return null;
        }
        return this.mData.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.mAbsListView == null && (viewGroup instanceof AbsListView)) {
            this.mAbsListView = (AbsListView) viewGroup;
        }
        BaseViewHolder cVar = new BaseViewHolder(createItemView(getContext(), getItemViewType(i), viewGroup));
        getItem(i);
        bindViewHolder(cVar, i);
        addLoadAnimation(cVar);
        return cVar.f6243a;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        if (this.mMulItemViewType != null) {
            return this.mMulItemViewType.getViewTypeCount();
        }
        return 1;
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return getCount() == 0;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, com.niming.baseadapter.IHeaderFooter
    public void addHeaderView(View view) {
        AbsListView absListView = this.mAbsListView;
        if (absListView == null || !(absListView instanceof ListView)) {
            super.addHeaderView(view);
            return;
        }
        ((ListView) absListView).addHeaderView(view);
        this.mHeader = view;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, com.niming.baseadapter.IHeaderFooter
    public boolean removeHeaderView() {
        AbsListView absListView = this.mAbsListView;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.removeHeaderView();
        }
        return ((ListView) absListView).removeHeaderView(this.mHeader);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, com.niming.baseadapter.IHeaderFooter
    public boolean hasHeaderView() {
        AbsListView absListView = this.mAbsListView;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.hasHeaderView();
        }
        return ((ListView) absListView).getHeaderViewsCount() > 0;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, com.niming.baseadapter.IHeaderFooter
    public void addFooterView(View view) {
        AbsListView absListView = this.mAbsListView;
        if (absListView == null || !(absListView instanceof ListView)) {
            super.addFooterView(view);
            return;
        }
        ((ListView) absListView).addFooterView(view);
        this.mFooter = view;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, com.niming.baseadapter.IHeaderFooter
    public boolean removeFooterView() {
        AbsListView absListView = this.mAbsListView;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.removeFooterView();
        }
        return ((ListView) absListView).removeFooterView(this.mFooter);
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, com.niming.baseadapter.IHeaderFooter
    public boolean hasFooterView() {
        AbsListView absListView = this.mAbsListView;
        if (absListView == null || !(absListView instanceof ListView)) {
            return super.hasFooterView();
        }
        return ((ListView) absListView).getFooterViewsCount() > 0;
    }
}
