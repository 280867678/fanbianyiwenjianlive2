package com.gen.p031mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.gen.p031mh.webapp_extensions.C1989R;
import com.gen.p031mh.webapp_extensions.views.player.BasePlayerDialogView;
import com.gen.p031mh.webapp_extensions.views.player.PlayerDialogCallback;
import com.gen.p031mh.webapp_extensions.views.player.custom.CustomResolutionAdapter;
import com.gen.p031mh.webapps.utils.Logger;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView */
/* loaded from: classes7.dex */
public class CustomClarityChoiceView extends BasePlayerDialogView<List> {
    private CustomResolutionAdapter commonAdapter;
    private int defaultPosition;
    private RecyclerView recyclerView;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView$ClarityChoiceViewCallback */
    /* loaded from: classes7.dex */
    public interface ClarityChoiceViewCallback extends PlayerDialogCallback {
        void onChoiceClarity(int i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public CustomClarityChoiceView() {
    }

    public CustomClarityChoiceView(Context context, int i) {
        super(context);
        this.defaultPosition = i;
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.BasePlayerDialogView
    protected int getViewForRes() {
        return C1989R.C1994layout.custom_view_video_clarity_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p031mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initView() {
        super.initView();
        this.recyclerView = (RecyclerView) this.contentView.findViewById(C1989R.C1993id.recycler_view);
        initRecyclerView();
    }

    private void initRecyclerView() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.commonAdapter = new CustomResolutionAdapter(C1989R.C1994layout.custom_item_player_resolution);
        this.recyclerView.setAdapter(this.commonAdapter);
        this.commonAdapter.setResolutionClickListener(new CustomResolutionAdapter.ResolutionClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView.1
            @Override // com.gen.p031mh.webapp_extensions.views.player.custom.CustomResolutionAdapter.ResolutionClickListener
            public void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity) {
                if (!z && ((BasePlayerDialogView) CustomClarityChoiceView.this).playerDialogCallback != null && (((BasePlayerDialogView) CustomClarityChoiceView.this).playerDialogCallback instanceof ClarityChoiceViewCallback)) {
                    ((ClarityChoiceViewCallback) ((BasePlayerDialogView) CustomClarityChoiceView.this).playerDialogCallback).onChoiceClarity(i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p031mh.webapp_extensions.views.player.BasePlayerDialogView
    public void initData() {
        super.initData();
        if (this.commonAdapter != null) {
            Logger.m1534i(((List) this.data).toString());
            this.commonAdapter.refreshData((List) this.data, this.defaultPosition);
        }
    }
}
