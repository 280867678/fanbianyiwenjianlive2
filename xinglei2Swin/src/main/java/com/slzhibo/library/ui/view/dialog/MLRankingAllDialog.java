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
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.ui.adapter.MLRankingAdapter;
import com.slzhibo.library.ui.interfaces.MLCommonCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;

public class MLRankingAllDialog extends BaseBottomDialogFragment {
    private MLCommonCallback commonCallback;
    private MLRankingAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private ProgressBar progressBar;
    private int rankingType;

    public static MLRankingAllDialog newInstance(int i, MLCommonCallback mLCommonCallback) {
        Bundle bundle = new Bundle();
        Fragment mLRankingAllDialog = new MLRankingAllDialog();
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        mLRankingAllDialog.setArguments(bundle);
        mLRankingAllDialog.setCommonCallback(mLCommonCallback);
        return mLRankingAllDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingType = bundle.getInt(ConstantUtils.RESULT_FLAG);
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_live_top_all;
    }

    public void initView(View view) {
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.progressBar = (ProgressBar) view.findViewById(R.id.progress_wheel);
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new MLRankingAdapter(R.layout.fq_ml_item_list_ranking, this.rankingType);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
        sendRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MLAnchorEntity mLAnchorEntity = (MLAnchorEntity) baseQuickAdapter.getItem(i);
                if (!(mLAnchorEntity == null || MLRankingAllDialog.this.commonCallback == null)) {
                    MLRankingAllDialog.this.commonCallback.onShowUserDetailCallback(mLAnchorEntity);
                }
            }
        });
    }

    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void sendRequest() {
        Map mLRankParams = new RequestParams().getMLRankParams("all");
        int i = this.rankingType;
        Observable onErrorResumeNext = i == 5 ? ApiRetrofit.getInstance().getApiService().getMLExpenseRankListService(mLRankParams).map(new ServerResultFunction<List<MLAnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()) : i == 4 ? ApiRetrofit.getInstance().getApiService().getMLIncomeRankListService(mLRankParams).map(new ServerResultFunction<List<MLAnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()) : i == 6 ? ApiRetrofit.getInstance().getApiService().getMLVideoCallRankListService(mLRankParams).map(new ServerResultFunction<List<MLAnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()) : null;
        if (onErrorResumeNext != null) {
            onErrorResumeNext.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<MLAnchorEntity>>() {
                public void onSubscribe(Disposable disposable) {
                    MLRankingAllDialog.this.showLoading(true);
                }

                public void onNext(List<MLAnchorEntity> list) {
                    MLRankingAllDialog.this.mAdapter.setNewData(list);
                }

                public void onError(Throwable th) {
                    MLRankingAllDialog.this.showLoading(false);
                }

                public void onComplete() {
                    MLRankingAllDialog.this.showLoading(false);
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

    public MLCommonCallback getCommonCallback() {
        return this.commonCallback;
    }

    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
        this.commonCallback = mLCommonCallback;
    }
}
