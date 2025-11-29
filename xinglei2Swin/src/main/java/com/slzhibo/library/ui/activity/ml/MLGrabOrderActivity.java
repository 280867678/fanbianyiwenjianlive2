package com.slzhibo.library.ui.activity.ml;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MLGrabOrderEntity;
import com.slzhibo.library.ui.adapter.MLGrabOrderAdapter;
import com.slzhibo.library.ui.presenter.MLGrabOrderPresenter;
import com.slzhibo.library.ui.view.emptyview.MLGrabOrderEmptyView;
import com.slzhibo.library.ui.view.iview.IMLGrabOrderView;
import com.slzhibo.library.utils.RxViewUtils;

public class MLGrabOrderActivity extends BaseActivity<MLGrabOrderPresenter> implements IMLGrabOrderView {
    private MLGrabOrderEmptyView emptyView;
    private MLGrabOrderAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private View rlChangeBg;
    private TextView tvChange;
    private TextView tvMaxCountTips;

    public void onDataListFail() {
    }

    public void onResultError(int i) {
    }

    protected MLGrabOrderPresenter createPresenter() {
        return new MLGrabOrderPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_activity_grab_order;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_ml_grab_order);
        this.tvMaxCountTips = (TextView) findViewById(R.id.tv_max_count);
        this.tvChange = (TextView) findViewById(R.id.tv_change);
        this.rlChangeBg = findViewById(R.id.rl_change_bg);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.rv_content);
        initAdapter();
        sendDataListRequest(true);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$MLGrabOrderActivity$cMjvGtl3R1QHvK7L5-eARrCKXss());
        RxViewUtils.getInstance().throttleFirst(this.tvChange, 500, new -$$Lambda$MLGrabOrderActivity$zAbYJTGoaV-Rd4ZIoK_XSaCvfQc());
    }

    public /* synthetic */ void lambda$initListener$0$MLGrabOrderActivity() {
        sendDataListRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$MLGrabOrderActivity(Object obj) {
        sendDataListRequest(null);
    }

    public void onDataListSuccess(MLGrabOrderEntity mLGrabOrderEntity) {
        int i = 8;
        if (mLGrabOrderEntity != null) {
            if (mLGrabOrderEntity.quota != null) {
                this.tvMaxCountTips.setText(getString(R.string.fq_ml_grab_order_day_max_count, new Object[]{mLGrabOrderEntity.getExpendQuota(), mLGrabOrderEntity.getDailyQuota()}));
                this.emptyView.setMaxOrderTips(mLGrabOrderEntity.getDailyQuota());
                this.mAdapter.setNewData(mLGrabOrderEntity.userList);
                mLGrabOrderEntity = this.rlChangeBg;
                if (!this.mAdapter.getData().isEmpty()) {
                    i = 0;
                }
                mLGrabOrderEntity.setVisibility(i);
                return;
            }
        }
        this.rlChangeBg.setVisibility(8);
        mLGrabOrderEntity = this.tvMaxCountTips;
        i = R.string.fq_ml_grab_order_day_max_count;
        Object[] objArr = new Object[2];
        objArr[0] = "0";
        String str = "20";
        objArr[1] = str;
        mLGrabOrderEntity.setText(getString(i, objArr));
        this.emptyView.setMaxOrderTips(str);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.emptyView = new MLGrabOrderEmptyView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new MLGrabOrderAdapter(R.layout.fq_ml_item_list_grab_order);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(this.emptyView);
    }

    private void sendDataListRequest(boolean z) {
        ((MLGrabOrderPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z);
    }
}
