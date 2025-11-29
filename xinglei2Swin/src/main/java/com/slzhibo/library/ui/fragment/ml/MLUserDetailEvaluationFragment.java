package com.slzhibo.library.ui.fragment.ml;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.MLTabDetailEntity;
import com.slzhibo.library.ui.adapter.MLEvaluateAdapter;
import com.slzhibo.library.ui.presenter.MLUserDetailPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IMLUserDetailView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;

public class MLUserDetailEvaluationFragment extends BaseFragment<MLUserDetailPresenter> implements IMLUserDetailView {
    private MLEvaluateAdapter adapter;
    private String anchorId;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RecyclerView recyclerView;

    public void onResultError(int i) {
    }

    public static MLUserDetailEvaluationFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        Fragment mLUserDetailEvaluationFragment = new MLUserDetailEvaluationFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        mLUserDetailEvaluationFragment.setArguments(bundle);
        return mLUserDetailEvaluationFragment;
    }

    protected MLUserDetailPresenter createPresenter() {
        return new MLUserDetailPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorId = bundle.getString(ConstantUtils.RESULT_ID);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_fragment_user_detail_video;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout.setEnableRefresh(null);
        initAdapter();
        sendDataListRequest(true);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                MLUserDetailEvaluationFragment.this.pageNum = MLUserDetailEvaluationFragment.this.pageNum + 1;
                MLUserDetailEvaluationFragment.this.sendDataListRequest(false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                refreshLayout.finishRefresh();
            }
        });
    }

    private void initAdapter() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.adapter = new MLEvaluateAdapter(R.layout.fq_ml_item_list_evaluate);
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
    }

    private void sendDataListRequest(boolean z) {
        ((MLUserDetailPresenter) this.mPresenter).senDataListRequest(this.anchorId, "comment", this.pageNum, 20, z);
    }

    public void onDataListSuccess(List<MLTabDetailEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.adapter.setNewData(list);
        } else {
            this.adapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }
}
