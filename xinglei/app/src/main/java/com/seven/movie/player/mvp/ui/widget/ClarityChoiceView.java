package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter;
import java.util.List;

/* loaded from: classes2.dex */
public class ClarityChoiceView extends BasePlayerDialogView<List> {
    private ResolutionAdapter commonAdapter;
    private int defaultPosition;
    private RecyclerView recyclerView;

    /* loaded from: classes2.dex */
    public interface ClarityChoiceViewCallback extends PlayerDialogCallback {
        void onChoiceClarity(int i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public ClarityChoiceView() {
    }

    public ClarityChoiceView(Context context) {
        super(context);
    }

    public ClarityChoiceView(Context context, int i) {
        super(context);
        this.defaultPosition = i;
    }

    @Override // com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView
    protected int getViewForRes() {
        return R.layout.view_video_clarity_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(R.id.recycler_view);
        initRecyclerView();
    }

    private void initRecyclerView() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.commonAdapter = new ResolutionAdapter(R.layout.item_player_resolution);
        this.recyclerView.setAdapter(this.commonAdapter);
        this.commonAdapter.setResolutionClickListener(new ResolutionAdapter.ResolutionClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.-$$Lambda$ClarityChoiceView$NNDdHqUwChOKDO8LBKEGMR3mVcE
            @Override // com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter.ResolutionClickListener
            public final void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity) {
                ClarityChoiceView.this.lambda$initRecyclerView$0$ClarityChoiceView(z, i, resourceEntity);
            }
        });
    }

    public /* synthetic */ void lambda$initRecyclerView$0$ClarityChoiceView(boolean z, int i, ResourceEntity resourceEntity) {
        PlayerDialogCallback playerDialogCallback;
        if (!z && (playerDialogCallback = this.playerDialogCallback) != null && (playerDialogCallback instanceof ClarityChoiceViewCallback)) {
            ((ClarityChoiceViewCallback) playerDialogCallback).onChoiceClarity(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView
    public void initData() {
        super.initData();
        ResolutionAdapter resolutionAdapter = this.commonAdapter;
        if (resolutionAdapter != null) {
            resolutionAdapter.refreshData((List) this.data, this.defaultPosition);
        }
    }
}
