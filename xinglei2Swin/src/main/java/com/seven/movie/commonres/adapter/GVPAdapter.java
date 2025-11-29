package com.seven.movie.commonres.adapter;

import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import com.seven.movie.commonres.listener.OnItemClickListener;
import com.seven.movie.commonres.listener.OnItemLongClickListener;
import com.seven.movie.commonres.widget.GridViewPager;
import java.util.List;

public abstract class GVPAdapter<T> {
    private List<T> mDataList;
    private ItemDecoration mItemDecoration;
    private int mLayoutId;
    private OnItemClickListener<T> mOnItemClickListener;
    private OnItemLongClickListener<T> mOnItemLongClickListener;
    private GridViewPager mView;

    public interface OnDataChangedListener {
        void onDataChanged();
    }

    public abstract void bind(View view, int i, T t);

    public GVPAdapter(int i, List<T> list) {
        this.mLayoutId = i;
        this.mDataList = list;
    }

    public GVPAdapter(int i) {
        this.mLayoutId = i;
    }

    public void setDataList(List<T> list) {
        this.mDataList = list;
        notifyDataSetChanged();
    }

    public List<T> getDataList() {
        return this.mDataList;
    }

    public void bindGridViewPager(GridViewPager gridViewPager) {
        this.mView = gridViewPager;
    }

    public final int getLayoutId() {
        return this.mLayoutId;
    }

    public int getCount() {
        List list = this.mDataList;
        return list == null ? 0 : list.size();
    }

    public final T getData(int i) {
        return this.mDataList.get(i);
    }

    public final void bindItem(final View view, final int i, final T t) {
        view.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (GVPAdapter.this.mOnItemClickListener != null) {
                    GVPAdapter.this.mOnItemClickListener.onItemClick(view, i, t);
                }
            }
        });
        view.setOnLongClickListener(new OnLongClickListener() {
            public boolean onLongClick(View view) {
                return GVPAdapter.this.mOnItemLongClickListener != null ? GVPAdapter.this.mOnItemLongClickListener.onItemLongClick(view, i, t) : null;
            }
        });
        bind(view, i, t);
    }

    public void setItemDecoration(ItemDecoration itemDecoration) {
        this.mItemDecoration = itemDecoration;
    }

    public ItemDecoration getItemDecoration() {
        return this.mItemDecoration;
    }

    public void setOnItemClickListener(OnItemClickListener<T> onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener<T> onItemLongClickListener) {
        this.mOnItemLongClickListener = onItemLongClickListener;
    }

    public void notifyDataSetChanged() {
        GridViewPager gridViewPager = this.mView;
        if (gridViewPager != null) {
            gridViewPager.onDataChanged();
        }
    }
}
