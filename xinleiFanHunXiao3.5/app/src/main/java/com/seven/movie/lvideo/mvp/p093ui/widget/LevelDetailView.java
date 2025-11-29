package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.p093ui.adapter.LevelDetailAdapter;
import java.util.List;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LevelDetailView */
/* loaded from: classes14.dex */
public class LevelDetailView extends LinearLayout {
    private LevelDetailAdapter mLevelDetailAdapter;
    RecyclerView mRecyclerView;

    public LevelDetailView(Context context) {
        this(context, null);
    }

    public LevelDetailView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LevelDetailView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.view_level_detail, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.mRecyclerView = (RecyclerView) inflate.findViewById(C4717R.C4722id.rw_list);
        this.mLevelDetailAdapter = new LevelDetailAdapter();
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mRecyclerView.setAdapter(this.mLevelDetailAdapter);
    }

    public void setData(List<LevelDataBean.LevelListBean> list) {
        this.mLevelDetailAdapter.setNewData(list);
    }
}
