package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class RankingAllDialog extends BaseBottomDialogFragment {
    private static final String TOP_TAG_VALUE = "topTagValue";
    private RankingAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private OnUserCardCallback onUserCardCallback;
    private ProgressBar progressBar;
    private int topTagValue;

    public static RankingAllDialog newInstance(int i, OnUserCardCallback onUserCardCallback) {
        Bundle bundle = new Bundle();
        Fragment rankingAllDialog = new RankingAllDialog();
        bundle.putInt(TOP_TAG_VALUE, i);
        rankingAllDialog.setArguments(bundle);
        rankingAllDialog.setOnUserCardCallback(onUserCardCallback);
        return rankingAllDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_live_top_all;
    }

    public void initView(View view) {
        this.topTagValue = getArgumentsInt(TOP_TAG_VALUE, 4);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.progressBar = (ProgressBar) view.findViewById(R.id.progress_wheel);
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new RankingAdapter(R.layout.fq_item_list_live_top_new, 4);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        sendRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (RankingAllDialog.this.onUserCardCallback != null) {
                    AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
                    if (anchorEntity != null) {
                        RankingAllDialog.this.onUserCardCallback.onAnchorItemClickListener(anchorEntity);
                        if (RankingAllDialog.this.topTagValue == 4) {
                            RankingAllDialog.this.dismiss();
                        }
                    }
                }
            }
        });
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$RankingAllDialog$-OZmtMrRxkQuzrY-9cYki63aPOI());
    }

    public /* synthetic */ void lambda$initListener$0$RankingAllDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.tv_attention && this.onUserCardCallback != null) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
            if (anchorEntity != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId) != 0) {
                this.onUserCardCallback.onAttentionAnchorListener(view, anchorEntity);
            }
        }
    }

    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void sendRequest() {
        String str = "all";
        if (this.topTagValue == 4) {
            ApiRetrofit.getInstance().getApiService().getCharmTopListService(new RequestParams().getHomeTopParams(str)).map(new ServerResultFunction<List<AnchorEntity>>() {
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<AnchorEntity>>() {
                public void onSubscribe(Disposable disposable) {
                    RankingAllDialog.this.showLoading(true);
                }

                public void onNext(List<AnchorEntity> list) {
                    if (list != null) {
                        RankingAllDialog.this.mAdapter.setType(4);
                        RankingAllDialog.this.mAdapter.setNewData(list);
                    }
                }

                public void onError(Throwable th) {
                    RankingAllDialog.this.showLoading(false);
                }

                public void onComplete() {
                    RankingAllDialog.this.showLoading(false);
                }
            });
        } else {
            ApiRetrofit.getInstance().getApiService().getStrengthTopListService(new RequestParams().getHomeStrengthTopParams(str)).map(new ServerResultFunction<List<AnchorEntity>>() {
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<AnchorEntity>>() {
                public void onSubscribe(Disposable disposable) {
                    RankingAllDialog.this.showLoading(true);
                }

                public void onNext(List<AnchorEntity> list) {
                    if (list != null) {
                        RankingAllDialog.this.mAdapter.setType(5);
                        RankingAllDialog.this.mAdapter.setNewData(list);
                    }
                }

                public void onError(Throwable th) {
                    RankingAllDialog.this.showLoading(false);
                }

                public void onComplete() {
                    RankingAllDialog.this.showLoading(false);
                }
            });
        }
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

    public OnUserCardCallback getOnUserCardCallback() {
        return this.onUserCardCallback;
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onUserCardCallback = onUserCardCallback;
    }
}
