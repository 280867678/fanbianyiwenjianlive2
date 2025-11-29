package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.adapter.GVPAdapter;
import com.seven.movie.commonres.adapter.GVPAdapter.OnDataChangedListener;

public class GridViewPager extends ViewPager implements OnDataChangedListener {
    private GVPAdapter mAdapter;
    private int mItemCount;
    private int mNumColumns;
    private PageAdapter mPageAdapter;
    private int mPageCount;
    private int mPageSize;

    private class GVAdapter<T> extends Adapter<ViewHolder> {
        private GVPAdapter<T> mAdapter;
        private int mIndex;

        private class Holder extends ViewHolder {
            public Holder(View view) {
                super(view);
            }
        }

        GVAdapter(GVPAdapter<T> gVPAdapter, int i) {
            this.mAdapter = gVPAdapter;
            this.mIndex = i;
        }

        @NonNull
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new Holder(LayoutInflater.from(viewGroup.getContext()).inflate(this.mAdapter.getLayoutId(), null));
        }

        public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
            int access$300 = (this.mIndex * GridViewPager.this.mPageSize) + i;
            viewHolder.itemView.setTag(Integer.valueOf(access$300));
            i = this.mAdapter;
            i.bindItem(viewHolder.itemView, access$300, i.getData(access$300));
        }

        public int getItemCount() {
            int access$200 = GridViewPager.this.mItemCount;
            if (this.mIndex < GridViewPager.this.mPageCount - 1) {
                return GridViewPager.this.mPageSize;
            }
            return access$200 - (GridViewPager.this.mPageSize * (GridViewPager.this.mPageCount - 1));
        }

        public ItemDecoration getItemDecoration() {
            return this.mAdapter.getItemDecoration();
        }
    }

    private class PageAdapter extends PagerAdapter {
        public int getItemPosition(Object obj) {
            return -2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private PageAdapter() {
        }

        public int getCount() {
            GridViewPager gridViewPager = GridViewPager.this;
            gridViewPager.mPageCount = gridViewPager.mItemCount % GridViewPager.this.mPageSize == 0 ? GridViewPager.this.mItemCount / GridViewPager.this.mPageSize : (GridViewPager.this.mItemCount / GridViewPager.this.mPageSize) + 1;
            return GridViewPager.this.mPageCount;
        }

        public View instantiateItem(ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.widget_recycler_view_pager, null);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_rvg_pager);
            recyclerView.setLayoutManager(new GridLayoutManager(viewGroup.getContext(), GridViewPager.this.mNumColumns));
            setGVAdapterOrRefresh(recyclerView, i);
            viewGroup.addView(inflate);
            return inflate;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        private void setGVAdapterOrRefresh(RecyclerView recyclerView, int i) {
            Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                return;
            }
            GridViewPager gridViewPager = GridViewPager.this;
            adapter = new GVAdapter(gridViewPager.mAdapter, i);
            recyclerView.setAdapter(adapter);
            i = adapter.getItemDecoration();
            if (i != 0) {
                recyclerView.addItemDecoration(i);
            }
        }
    }

    public GridViewPager(Context context) {
        this(context, null);
    }

    public GridViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPageSize = 4;
        this.mNumColumns = 4;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            context = context.obtainStyledAttributes(attributeSet, R$styleable.GridViewPager);
            this.mPageSize = context.getInteger(R$styleable.GridViewPager_page_size, 4);
            this.mNumColumns = context.getInteger(R$styleable.GridViewPager_num_columns, 4);
            context.recycle();
        }
    }

    public void setGVPAdapter(GVPAdapter gVPAdapter) {
        if (gVPAdapter != null) {
            this.mAdapter = gVPAdapter;
            this.mItemCount = gVPAdapter.getCount();
            if (this.mItemCount > null) {
                this.mPageAdapter = new PageAdapter();
                setAdapter(this.mPageAdapter);
                this.mAdapter.bindGridViewPager(this);
                return;
            }
            throw new RuntimeException("条目总数必须大于0");
        }
        throw new IllegalArgumentException("适配器不能为空");
    }

    @Deprecated
    public void notifyDataSetChanged() {
        onDataChanged();
    }

    public void setPageSize(int i) {
        this.mPageSize = i;
    }

    public int getPageSize() {
        return this.mPageSize;
    }

    public void setNumColumns(int i) {
        this.mNumColumns = i;
    }

    public int getNumColumns() {
        return this.mNumColumns;
    }

    public int getPageCount() {
        return this.mPageCount;
    }

    public void onDataChanged() {
        PagerAdapter pagerAdapter = this.mPageAdapter;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
    }
}
