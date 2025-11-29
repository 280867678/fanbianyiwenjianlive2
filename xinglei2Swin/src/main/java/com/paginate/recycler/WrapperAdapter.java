package com.paginate.recycler;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

class WrapperAdapter extends Adapter<ViewHolder> {
    private static final int ITEM_VIEW_TYPE_LOADING = 2147483597;
    private boolean displayLoadingRow = true;
    private final LoadingListItemCreator loadingListItemCreator;
    private final Adapter wrappedAdapter;

    public WrapperAdapter(Adapter adapter, LoadingListItemCreator loadingListItemCreator) {
        this.wrappedAdapter = adapter;
        this.loadingListItemCreator = loadingListItemCreator;
    }

    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == ITEM_VIEW_TYPE_LOADING) {
            return this.loadingListItemCreator.onCreateViewHolder(viewGroup, i);
        }
        return this.wrappedAdapter.onCreateViewHolder(viewGroup, i);
    }

    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        if (isLoadingRow(i)) {
            this.loadingListItemCreator.onBindViewHolder(viewHolder, i);
        } else {
            this.wrappedAdapter.onBindViewHolder(viewHolder, i);
        }
    }

    public int getItemCount() {
        return this.displayLoadingRow ? this.wrappedAdapter.getItemCount() + 1 : this.wrappedAdapter.getItemCount();
    }

    public int getItemViewType(int i) {
        return isLoadingRow(i) ? ITEM_VIEW_TYPE_LOADING : this.wrappedAdapter.getItemViewType(i);
    }

    public long getItemId(int i) {
        return isLoadingRow(i) ? -1 : this.wrappedAdapter.getItemId(i);
    }

    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        this.wrappedAdapter.setHasStableIds(z);
    }

    public Adapter getWrappedAdapter() {
        return this.wrappedAdapter;
    }

    boolean isDisplayLoadingRow() {
        return this.displayLoadingRow;
    }

    void displayLoadingRow(boolean z) {
        if (this.displayLoadingRow != z) {
            this.displayLoadingRow = z;
            notifyDataSetChanged();
        }
    }

    boolean isLoadingRow(int i) {
        return this.displayLoadingRow && i == getLoadingRowPosition();
    }

    private int getLoadingRowPosition() {
        return this.displayLoadingRow ? getItemCount() - 1 : -1;
    }
}
