package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.MyListAdapter;
import com.seven.movie.commonres.entity.MyListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class MyListView extends LinearLayout {
    private RecyclerView.LayoutManager mLayoutManager;
    private MyListAdapter mMyListAdapter;
    private OnPersonItemListener onPersonItemListener;
    private RecyclerView rvList;
    private long time;

    /* loaded from: classes10.dex */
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
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_my_list_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.rvList = (RecyclerView) inflate.findViewById(C4053R.C4058id.rv_list);
        initRecyclerView();
    }

    public void initRecyclerView() {
        this.mMyListAdapter = new MyListAdapter(1);
        this.mLayoutManager = new GridLayoutManager(getContext(), 4) { // from class: com.seven.movie.commonres.widget.MyListView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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
