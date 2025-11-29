package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.interfaces.OnLivePusherInfoCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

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

    public float getDimAmount() {
        return 0.0f;
    }

    public static DedicateTopAllDialog newInstance(int i, AnchorEntity anchorEntity, OnLivePusherInfoCallback onLivePusherInfoCallback) {
        Bundle bundle = new Bundle();
        Fragment dedicateTopAllDialog = new DedicateTopAllDialog();
        bundle.putInt("liveType", i);
        bundle.putParcelable(ANCHORID_KEY, anchorEntity);
        dedicateTopAllDialog.setArguments(bundle);
        dedicateTopAllDialog.setOnLivePusherInfoCallback(onLivePusherInfoCallback);
        return dedicateTopAllDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_dedicate_top_all;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveType = getArgumentsInt("liveType", 2);
        this.anchorInfoItem = (AnchorEntity) bundle.getParcelable(ANCHORID_KEY);
        bundle = this.anchorInfoItem;
        this.anchorId = bundle != null ? bundle.userId : "";
    }

    public void initView(View view) {
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.progressBar = (ProgressBar) view.findViewById(R.id.progress_wheel);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new DedicateTopAdapter(R.layout.fq_item_list_dedicate_top_live, true);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        sendRequest(this.anchorId);
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.mAdapter.setOnItemClickListener(new -$$Lambda$DedicateTopAllDialog$W6CtcSDhXpVCCHpWXgndcabSAnk());
    }

    public /* synthetic */ void lambda$initListener$1$DedicateTopAllDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if (anchorEntity.isRankHideBoolean() == null || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId()) != null) {
                view = this.onLivePusherInfoCallback;
                if (view != null) {
                    view.onClickUserAvatarListener(AppUtils.formatUserEntity(anchorEntity));
                }
                return;
            }
            NobilityOpenTipsDialog.newInstance(13, new -$$Lambda$DedicateTopAllDialog$QU7VH3GXdTgBXRG3Y3qgNht6xco()).show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$0$DedicateTopAllDialog(View view) {
        if (AppUtils.isAnchorLiveType(this.liveType) == null) {
            view = this.onLivePusherInfoCallback;
            if (view != null) {
                view.onNobilityOpenListener();
            }
        }
    }

    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void sendRequest(String str) {
        ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams("all", str)).map(new ServerResultFunction<List<AnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<AnchorEntity>>() {
            public void onSubscribe(Disposable disposable) {
                DedicateTopAllDialog.this.showLoading(true);
            }

            public void onNext(List<AnchorEntity> list) {
                if (list != null) {
                    DedicateTopAllDialog.this.mAdapter.setNewData(list);
                }
            }

            public void onError(Throwable th) {
                DedicateTopAllDialog.this.showLoading(false);
            }

            public void onComplete() {
                DedicateTopAllDialog.this.showLoading(false);
            }
        });
    }

    private void showLoading(boolean z) {
        int i = 0;
        this.progressBar.setVisibility(z ? 0 : 4);
        ViewGroup viewGroup = this.mRecyclerView;
        if (z) {
            i = 4;
        }
        viewGroup.setVisibility(i);
    }

    public OnLivePusherInfoCallback getOnLivePusherInfoCallback() {
        return this.onLivePusherInfoCallback;
    }

    public void setOnLivePusherInfoCallback(OnLivePusherInfoCallback onLivePusherInfoCallback) {
        this.onLivePusherInfoCallback = onLivePusherInfoCallback;
    }
}
