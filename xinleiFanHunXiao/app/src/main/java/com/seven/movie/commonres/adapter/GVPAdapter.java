package com.seven.movie.commonres.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.listener.OnItemClickListener;
import com.seven.movie.commonres.listener.OnItemLongClickListener;
import com.seven.movie.commonres.widget.GridViewPager;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class GVPAdapter<T> {
    private List<T> mDataList;
    private RecyclerView.ItemDecoration mItemDecoration;
    private int mLayoutId;
    private OnItemClickListener<T> mOnItemClickListener;
    private OnItemLongClickListener<T> mOnItemLongClickListener;
    private GridViewPager mView;

    /* loaded from: classes10.dex */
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
        List<T> list = this.mDataList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final T getData(int i) {
        return this.mDataList.get(i);
    }

    public final void bindItem(final View view, final int i, final T t) {
        view.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.adapter.GVPAdapter.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (GVPAdapter.this.mOnItemClickListener != null) {
                    GVPAdapter.this.mOnItemClickListener.onItemClick(view, i, t);
                }
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.seven.movie.commonres.adapter.GVPAdapter.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                if (GVPAdapter.this.mOnItemLongClickListener != null) {
                    return GVPAdapter.this.mOnItemLongClickListener.onItemLongClick(view, i, t);
                }
                return false;
            }
        });
        bind(view, i, t);
    }

    public void setItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        this.mItemDecoration = itemDecoration;
    }

    public RecyclerView.ItemDecoration getItemDecoration() {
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
