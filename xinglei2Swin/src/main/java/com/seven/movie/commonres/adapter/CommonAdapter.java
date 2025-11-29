package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

public abstract class CommonAdapter<T, V extends androidx.recyclerview.widget.RecyclerView.ViewHolder> extends RefreshAdapterWrapper<T> {
    public static final int TYPE_FOOTER = 2;
    public static final int TYPE_HEADER = 0;
    public static final int TYPE_NORMAL = 1;
    private boolean isNeedPosition;
    private View mFooterView;
    private View mHeaderView;

    public class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        public ViewHolder(View view) {
            super(view);
            if (view != CommonAdapter.this.mHeaderView) {
            }
        }
    }

    public abstract V initViewHolder(ViewGroup viewGroup);

    protected void setUpView(V v, T t) {
    }

    protected void setUpView(V v, T t, int i) {
    }

    public void setHeaderView(View view) {
        this.mHeaderView = view;
        notifyItemInserted(null);
    }

    public void setFooterView(View view) {
        this.mFooterView = view;
        notifyItemInserted(getItemCount() - 1);
    }

    public View getHeaderView() {
        return this.mHeaderView;
    }

    public CommonAdapter(boolean z) {
        this.isNeedPosition = z;
    }

    public int getItemViewType(int i) {
        if (this.mHeaderView != null && i == 0) {
            return 0;
        }
        if (this.mFooterView == null || i != getItemCount() - 1) {
            return 1;
        }
        return 2;
    }

    @NonNull
    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view = this.mHeaderView;
        if (view != null && i == 0) {
            return new ViewHolder(view);
        }
        if (i == 2) {
            return new ViewHolder(this.mFooterView);
        }
        return initViewHolder(viewGroup);
    }

    public void onBindViewHolder(@NonNull androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 0) {
            return;
        }
        if (getItemViewType(i) != 2) {
            i = this.mData.get(getRealPosition(viewHolder));
            if (this.isNeedPosition) {
                setUpView(viewHolder, i, getRealPosition(viewHolder));
            } else {
                setUpView(viewHolder, i);
            }
        }
    }

    public int getRealPosition(androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder) {
        viewHolder = viewHolder.getLayoutPosition();
        return this.mHeaderView == null ? viewHolder : viewHolder - 1;
    }

    public int getRealPosition(int i) {
        return this.mHeaderView == null ? i : i - 1;
    }

    public int getItemCount() {
        int size = this.mData.size();
        if (this.mHeaderView != null) {
            size++;
        }
        return this.mFooterView != null ? size + 1 : size;
    }
}
