package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.GVPAdapter;

/* loaded from: classes10.dex */
public class GridViewPager extends ViewPager implements GVPAdapter.OnDataChangedListener {
    private GVPAdapter mAdapter;
    private int mItemCount;
    private int mNumColumns;
    private PageAdapter mPageAdapter;
    private int mPageCount;
    private int mPageSize;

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
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4053R.styleable.GridViewPager);
            this.mPageSize = obtainStyledAttributes.getInteger(C4053R.styleable.GridViewPager_page_size, 4);
            this.mNumColumns = obtainStyledAttributes.getInteger(C4053R.styleable.GridViewPager_num_columns, 4);
            obtainStyledAttributes.recycle();
        }
    }

    public void setGVPAdapter(GVPAdapter gVPAdapter) {
        if (gVPAdapter != null) {
            this.mAdapter = gVPAdapter;
            this.mItemCount = gVPAdapter.getCount();
            if (this.mItemCount > 0) {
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

    @Override // com.seven.movie.commonres.adapter.GVPAdapter.OnDataChangedListener
    public void onDataChanged() {
        PageAdapter pageAdapter = this.mPageAdapter;
        if (pageAdapter != null) {
            pageAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class PageAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private PageAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            GridViewPager gridViewPager = GridViewPager.this;
            gridViewPager.mPageCount = gridViewPager.mItemCount % GridViewPager.this.mPageSize == 0 ? GridViewPager.this.mItemCount / GridViewPager.this.mPageSize : (GridViewPager.this.mItemCount / GridViewPager.this.mPageSize) + 1;
            return GridViewPager.this.mPageCount;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public View instantiateItem(ViewGroup viewGroup, int i) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C4053R.C4060layout.widget_recycler_view_pager, (ViewGroup) null);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C4053R.C4058id.rv_rvg_pager);
            recyclerView.setLayoutManager(new GridLayoutManager(viewGroup.getContext(), GridViewPager.this.mNumColumns));
            setGVAdapterOrRefresh(recyclerView, i);
            viewGroup.addView(inflate);
            return inflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        private void setGVAdapterOrRefresh(RecyclerView recyclerView, int i) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                return;
            }
            GridViewPager gridViewPager = GridViewPager.this;
            GVAdapter gVAdapter = new GVAdapter(gridViewPager.mAdapter, i);
            recyclerView.setAdapter(gVAdapter);
            RecyclerView.ItemDecoration itemDecoration = gVAdapter.getItemDecoration();
            if (itemDecoration != null) {
                recyclerView.addItemDecoration(itemDecoration);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class GVAdapter<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private GVPAdapter<T> mAdapter;
        private int mIndex;

        GVAdapter(GVPAdapter<T> gVPAdapter, int i) {
            this.mAdapter = gVPAdapter;
            this.mIndex = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new C4150Holder(LayoutInflater.from(viewGroup.getContext()).inflate(this.mAdapter.getLayoutId(), (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            int i2 = (this.mIndex * GridViewPager.this.mPageSize) + i;
            viewHolder.itemView.setTag(Integer.valueOf(i2));
            GVPAdapter<T> gVPAdapter = this.mAdapter;
            gVPAdapter.bindItem(viewHolder.itemView, i2, gVPAdapter.getData(i2));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mIndex < GridViewPager.this.mPageCount + (-1) ? GridViewPager.this.mPageSize : GridViewPager.this.mItemCount - (GridViewPager.this.mPageSize * (GridViewPager.this.mPageCount - 1));
        }

        public RecyclerView.ItemDecoration getItemDecoration() {
            return this.mAdapter.getItemDecoration();
        }

        /* renamed from: com.seven.movie.commonres.widget.GridViewPager$GVAdapter$Holder */
        /* loaded from: classes10.dex */
        private class C4150Holder extends RecyclerView.ViewHolder {
            public C4150Holder(View view) {
                super(view);
            }
        }
    }
}
