package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter;
import java.util.List;

public class ClarityChoiceView extends BasePlayerDialogView<List> {
    private ResolutionAdapter commonAdapter;
    private int defaultPosition;
    private RecyclerView recyclerView;

    public interface ClarityChoiceViewCallback extends PlayerDialogCallback {
        void onChoiceClarity(int i);
    }

    public void onClick(View view) {
    }

    public ClarityChoiceView(Context context) {
        super(context);
    }

    public ClarityChoiceView(Context context, int i) {
        super(context);
        this.defaultPosition = i;
    }

    protected int getViewForRes() {
        return R.layout.view_video_clarity_layout;
    }

    protected void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(R.id.recycler_view);
        initRecyclerView();
    }

    private void initRecyclerView() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.commonAdapter = new ResolutionAdapter(R.layout.item_player_resolution);
        this.recyclerView.setAdapter(this.commonAdapter);
        this.commonAdapter.setResolutionClickListener(new -$$Lambda$ClarityChoiceView$NNDdHqUwChOKDO8LBKEGMR3mVcE());
    }

    public /* synthetic */ void lambda$initRecyclerView$0$ClarityChoiceView(boolean z, int i, ResourceEntity resourceEntity) {
        if (!z) {
            z = this.playerDialogCallback;
            if (z && (z instanceof ClarityChoiceViewCallback) != null) {
                ((ClarityChoiceViewCallback) z).onChoiceClarity(i);
            }
        }
    }

    protected void initData() {
        super.initData();
        ResolutionAdapter resolutionAdapter = this.commonAdapter;
        if (resolutionAdapter != null) {
            resolutionAdapter.refreshData((List) this.data, this.defaultPosition);
        }
    }
}
