package com.gen.p060mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.gen.p060mh.webapp_extensions.R$id;
import com.gen.p060mh.webapp_extensions.R$layout;
import com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView;
import com.gen.p060mh.webapp_extensions.views.player.PlayerDialogCallback;
import com.gen.p060mh.webapp_extensions.views.player.custom.CustomResolutionAdapter;
import com.gen.p060mh.webapps.utils.Logger;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView */
public class CustomClarityChoiceView extends BasePlayerDialogView<List> {
    private CustomResolutionAdapter commonAdapter;
    private int defaultPosition;
    private RecyclerView recyclerView;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView$ClarityChoiceViewCallback */
    public interface ClarityChoiceViewCallback extends PlayerDialogCallback {
        void onChoiceClarity(int i);
    }

    public void onClick(View view) {
    }

    public CustomClarityChoiceView(Context context, int i) {
        super(context);
        this.defaultPosition = i;
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView
    public int getViewForRes() {
        return R$layout.custom_view_video_clarity_layout;
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(R$id.recycler_view);
        initRecyclerView();
    }

    private void initRecyclerView() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.commonAdapter = new CustomResolutionAdapter(R$layout.custom_item_player_resolution);
        this.recyclerView.setAdapter(this.commonAdapter);
        this.commonAdapter.setResolutionClickListener(new CustomResolutionAdapter.ResolutionClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.player.custom.CustomClarityChoiceView.C17351 */

            @Override // com.gen.p060mh.webapp_extensions.views.player.custom.CustomResolutionAdapter.ResolutionClickListener
            public void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity) {
                if (!z && ((BasePlayerDialogView) CustomClarityChoiceView.this).playerDialogCallback != null && (((BasePlayerDialogView) CustomClarityChoiceView.this).playerDialogCallback instanceof ClarityChoiceViewCallback)) {
                    ((ClarityChoiceViewCallback) ((BasePlayerDialogView) CustomClarityChoiceView.this).playerDialogCallback).onChoiceClarity(i);
                }
            }
        });
    }

    /* access modifiers changed from: protected */
    @Override // com.gen.p060mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initData() {
        super.initData();
        if (this.commonAdapter != null) {
            Logger.m1711i(this.data.toString());
            this.commonAdapter.refreshData(this.data, this.defaultPosition);
        }
    }
}
