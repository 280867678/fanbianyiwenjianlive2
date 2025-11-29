package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.adapter.MyListAdapter;
import com.seven.movie.commonres.entity.MyListBean;
import java.util.List;

public class MyListView extends LinearLayout {
    private LayoutManager mLayoutManager;
    private MyListAdapter mMyListAdapter;
    private OnPersonItemListener onPersonItemListener;
    private RecyclerView rvList;
    private long time;

    public interface OnPersonItemListener {
        void myBuyVideo();

        void onCache();

        void onCollect();

        void onPlayRecord();
    }

    public MyListView(Context context) {
        this(context, null);
    }

    public MyListView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyListView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.widget_my_list_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.rvList = (RecyclerView) inflate.findViewById(R$id.rv_list);
        initRecyclerView();
    }

    public void initRecyclerView() {
        this.mMyListAdapter = new MyListAdapter(1);
        this.mLayoutManager = new GridLayoutManager(getContext(), 4) {
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        };
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mMyListAdapter);
    }

    public void setData(List<MyListBean> list) {
        this.mMyListAdapter.setNewData(list);
    }

    public void setListener(OnPersonItemListener onPersonItemListener) {
        this.onPersonItemListener = onPersonItemListener;
    }
}
