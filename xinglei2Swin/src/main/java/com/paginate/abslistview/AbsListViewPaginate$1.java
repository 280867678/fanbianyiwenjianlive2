package com.paginate.abslistview;

import android.database.DataSetObserver;

class AbsListViewPaginate$1 extends DataSetObserver {
    final /* synthetic */ AbsListViewPaginate this$0;

    AbsListViewPaginate$1(AbsListViewPaginate absListViewPaginate) {
        this.this$0 = absListViewPaginate;
    }

    public void onChanged() {
        AbsListViewPaginate.access$100(this.this$0).displayLoadingRow(AbsListViewPaginate.access$000(this.this$0).hasLoadedAllItems() ^ 1);
        AbsListViewPaginate.access$100(this.this$0).notifyDataSetChanged();
    }

    public void onInvalidated() {
        AbsListViewPaginate.access$100(this.this$0).displayLoadingRow(AbsListViewPaginate.access$000(this.this$0).hasLoadedAllItems() ^ 1);
        AbsListViewPaginate.access$100(this.this$0).notifyDataSetInvalidated();
    }
}
