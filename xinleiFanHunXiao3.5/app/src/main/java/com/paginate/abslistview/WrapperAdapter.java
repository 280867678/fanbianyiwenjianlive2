package com.paginate.abslistview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.WrapperListAdapter;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes8.dex */
public class WrapperAdapter extends BaseAdapter implements WrapperListAdapter {
    private boolean displayLoadingRow = true;
    private final LoadingListItemCreator loadingListItemCreator;
    private final BaseAdapter wrappedAdapter;

    public WrapperAdapter(BaseAdapter baseAdapter, LoadingListItemCreator loadingListItemCreator) {
        this.wrappedAdapter = baseAdapter;
        this.loadingListItemCreator = loadingListItemCreator;
    }

    @Override // android.widget.WrapperListAdapter
    public ListAdapter getWrappedAdapter() {
        return this.wrappedAdapter;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.displayLoadingRow ? this.wrappedAdapter.getCount() + 1 : this.wrappedAdapter.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (isLoadingRow(i)) {
            return null;
        }
        return this.wrappedAdapter.getItem(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (isLoadingRow(i)) {
            return -1L;
        }
        return this.wrappedAdapter.getItemId(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.displayLoadingRow ? this.wrappedAdapter.getViewTypeCount() + 1 : this.wrappedAdapter.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return isLoadingRow(i) ? getViewTypeCount() - 1 : this.wrappedAdapter.getItemViewType(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return !isLoadingRow(i) && this.wrappedAdapter.isEnabled(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!isLoadingRow(i)) {
            return this.wrappedAdapter.getView(i, view, viewGroup);
        }
        if (view == null) {
            view = this.loadingListItemCreator.newView(i, viewGroup);
        }
        this.loadingListItemCreator.bindView(i, view);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void displayLoadingRow(boolean z) {
        if (this.displayLoadingRow != z) {
            this.displayLoadingRow = z;
            notifyDataSetChanged();
        }
    }

    boolean isLoadingRow(int i) {
        return this.displayLoadingRow && i == getLoadingRowPosition();
    }

    private int getLoadingRowPosition() {
        if (this.displayLoadingRow) {
            return getCount() - 1;
        }
        return -1;
    }
}
