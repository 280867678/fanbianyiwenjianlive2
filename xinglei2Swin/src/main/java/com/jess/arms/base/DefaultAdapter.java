package com.jess.arms.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;

public abstract class DefaultAdapter<T> extends Adapter<BaseHolder<T>> {
    private BaseHolder<T> mHolder;
    protected List<T> mInfos;
    protected DefaultAdapter$OnRecyclerViewItemClickListener mOnItemClickListener = null;

    @NonNull
    public abstract BaseHolder<T> getHolder(@NonNull View view, int i);

    public abstract int getLayoutId(int i);

    public DefaultAdapter(List<T> list) {
        this.mInfos = list;
    }

    public BaseHolder<T> onCreateViewHolder(ViewGroup viewGroup, final int i) {
        this.mHolder = getHolder(LayoutInflater.from(viewGroup.getContext()).inflate(getLayoutId(i), viewGroup, false), i);
        this.mHolder.setOnItemClickListener(new BaseHolder$OnViewClickListener() {
            public void onViewClick(View view, int i) {
                DefaultAdapter defaultAdapter = DefaultAdapter.this;
                if (defaultAdapter.mOnItemClickListener != null && defaultAdapter.mInfos.size() > 0) {
                    defaultAdapter = DefaultAdapter.this;
                    defaultAdapter.mOnItemClickListener.onItemClick(view, i, defaultAdapter.mInfos.get(i), i);
                }
            }
        });
        return this.mHolder;
    }

    public void onBindViewHolder(BaseHolder<T> baseHolder, int i) {
        baseHolder.setData(this.mInfos.get(i), i);
    }

    public int getItemCount() {
        return this.mInfos.size();
    }

    public List<T> getInfos() {
        return this.mInfos;
    }

    public T getItem(int i) {
        List list = this.mInfos;
        return list == null ? null : list.get(i);
    }

    public static void releaseAllHolder(RecyclerView recyclerView) {
        if (recyclerView != null) {
            for (int childCount = recyclerView.getChildCount() - 1; childCount >= 0; childCount--) {
                ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(childCount));
                if (childViewHolder != null && (childViewHolder instanceof BaseHolder)) {
                    ((BaseHolder) childViewHolder).onRelease();
                }
            }
        }
    }

    public void setOnItemClickListener(DefaultAdapter$OnRecyclerViewItemClickListener defaultAdapter$OnRecyclerViewItemClickListener) {
        this.mOnItemClickListener = defaultAdapter$OnRecyclerViewItemClickListener;
    }
}
