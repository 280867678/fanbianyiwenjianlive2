package co.tinode.tinodesdk.basic.recycler;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;

/* loaded from: classes2.dex */
public class LoadRecyclerView extends RecyclerView {
    private static final String TAG = "LoadRecyclerView";
    private View emptyView;
    private final RecyclerView.AdapterDataObserver observer;
    private RecyclerViewScrollListener rvScrollListener;

    public LoadRecyclerView(Context context) {
        this(context, null);
    }

    public LoadRecyclerView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadRecyclerView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.observer = new RecyclerView.AdapterDataObserver() { // from class: co.tinode.tinodesdk.basic.recycler.LoadRecyclerView.1
            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                LoadRecyclerView.this.checkIfEmpty();
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i2, int i3) {
                LoadRecyclerView.this.checkIfEmpty();
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i2, int i3) {
                LoadRecyclerView.this.checkIfEmpty();
            }
        };
        init();
    }

    private void init() {
        this.rvScrollListener = new RecyclerViewScrollListener();
        addOnScrollListener(this.rvScrollListener);
    }

    public void setLoading(boolean z) {
        this.rvScrollListener.setLoadingMore(z);
    }

    public void setOnLoadListener(RecyclerViewScrollListener.OnLoadListener onLoadListener) {
        RecyclerViewScrollListener recyclerViewScrollListener = this.rvScrollListener;
        if (recyclerViewScrollListener != null) {
            recyclerViewScrollListener.setOnLoadListener(onLoadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIfEmpty() {
        if (this.emptyView != null && getAdapter() != null) {
            int i = 0;
            boolean z = getAdapter().getItemCount() == 0;
            this.emptyView.setVisibility(z ? 0 : 8);
            if (z) {
                i = 8;
            }
            setVisibility(i);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.observer);
        }
        super.setAdapter(adapter);
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.observer);
        }
        checkIfEmpty();
    }

    public void setEmptyView(View view) {
        View view2 = this.emptyView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.emptyView = view;
        checkIfEmpty();
    }
}
