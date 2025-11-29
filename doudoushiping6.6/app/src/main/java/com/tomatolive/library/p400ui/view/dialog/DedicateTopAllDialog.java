package com.tomatolive.library.p400ui.view.dialog;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.adapter.DedicateTopAdapter;
import com.tomatolive.library.p400ui.interfaces.OnLivePusherInfoCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.UserInfoManager;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.dialog.DedicateTopAllDialog */
/* loaded from: classes5.dex */
public class DedicateTopAllDialog extends BaseBottomDialogFragment {
    private static final String ANCHORID_KEY = "anchorId_key";
    private static final String LIVE_TYPE = "liveType";
    private String anchorId;
    private AnchorEntity anchorInfoItem;
    private int liveType = 2;
    private DedicateTopAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private OnLivePusherInfoCallback onLivePusherInfoCallback;
    private ProgressBar progressBar;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    public static DedicateTopAllDialog newInstance(int i, AnchorEntity anchorEntity, OnLivePusherInfoCallback onLivePusherInfoCallback) {
        Bundle bundle = new Bundle();
        DedicateTopAllDialog dedicateTopAllDialog = new DedicateTopAllDialog();
        bundle.putInt("liveType", i);
        bundle.putParcelable(ANCHORID_KEY, anchorEntity);
        dedicateTopAllDialog.setArguments(bundle);
        dedicateTopAllDialog.setOnLivePusherInfoCallback(onLivePusherInfoCallback);
        return dedicateTopAllDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_dedicate_top_all;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveType = getArgumentsInt("liveType", 2);
        this.anchorInfoItem = (AnchorEntity) bundle.getParcelable(ANCHORID_KEY);
        AnchorEntity anchorEntity = this.anchorInfoItem;
        this.anchorId = anchorEntity != null ? anchorEntity.userId : "";
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.mRecyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.recycler_view);
        this.progressBar = (ProgressBar) view.findViewById(C14375R.C14378id.progress_wheel);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new DedicateTopAdapter(C14375R.C14379layout.fq_item_list_dedicate_top_live, true);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        sendRequest(this.anchorId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$DedicateTopAllDialog$TZPbp0XrYuLrj4FNsqjMEK0axD0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                DedicateTopAllDialog.this.lambda$initListener$1$DedicateTopAllDialog(baseQuickAdapter, view2, i);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$DedicateTopAllDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                OnLivePusherInfoCallback onLivePusherInfoCallback = this.onLivePusherInfoCallback;
                if (onLivePusherInfoCallback != null) {
                    onLivePusherInfoCallback.onClickUserAvatarListener(AppUtils.formatUserEntity(anchorEntity));
                    return;
                }
                return;
            }
            NobilityOpenTipsDialog.newInstance(13, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$DedicateTopAllDialog$7p8HKF7BVF3SsL_RxCoVuShJBC8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DedicateTopAllDialog.this.lambda$null$0$DedicateTopAllDialog(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$0$DedicateTopAllDialog(View view) {
        OnLivePusherInfoCallback onLivePusherInfoCallback;
        if (!AppUtils.isAnchorLiveType(this.liveType) && (onLivePusherInfoCallback = this.onLivePusherInfoCallback) != null) {
            onLivePusherInfoCallback.onNobilityOpenListener();
        }
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void sendRequest(String str) {
        ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams("all", str)).m15073u(new ServerResultFunction<List<AnchorEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.DedicateTopAllDialog.2
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new AbstractC17742ag<List<AnchorEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.DedicateTopAllDialog.1
            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                DedicateTopAllDialog.this.showLoading(true);
            }

            public void onNext(List<AnchorEntity> list) {
                if (list != null) {
                    DedicateTopAllDialog.this.mAdapter.setNewData(list);
                }
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                DedicateTopAllDialog.this.showLoading(false);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                DedicateTopAllDialog.this.showLoading(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoading(boolean z) {
        int i = 0;
        this.progressBar.setVisibility(z ? 0 : 4);
        RecyclerView recyclerView = this.mRecyclerView;
        if (z) {
            i = 4;
        }
        recyclerView.setVisibility(i);
    }

    public OnLivePusherInfoCallback getOnLivePusherInfoCallback() {
        return this.onLivePusherInfoCallback;
    }

    public void setOnLivePusherInfoCallback(OnLivePusherInfoCallback onLivePusherInfoCallback) {
        this.onLivePusherInfoCallback = onLivePusherInfoCallback;
    }
}
