package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReceiveGiftRecordEntity;
import com.slzhibo.library.model.ReceiveGiftRecordPageEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.GiftRecordAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class GiftRecordDialog extends BaseBottomDialogFragment {
    private GiftRecordAdapter adapter;
    private boolean isDownFresh;
    private int liveCount;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RecyclerView recyclerView;
    private SimpleUserCardCallback simpleUserCardCallback;
    private TextView tv_expected_profits;
    private TextView tv_rewards_personal;

    public float getDimAmount() {
        return 0.0f;
    }

    public static GiftRecordDialog newInstance(int i, SimpleUserCardCallback simpleUserCardCallback) {
        Fragment giftRecordDialog = new GiftRecordDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(ConstantUtils.RESULT_COUNT, i);
        giftRecordDialog.setArguments(bundle);
        giftRecordDialog.setSimpleUserCardCallback(simpleUserCardCallback);
        return giftRecordDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveCount = bundle.getInt(ConstantUtils.RESULT_COUNT);
    }

    public int getLayoutRes() {
        return R.layout.fq_layout_bottom_gift_record_view;
    }

    public void initView(View view) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.rv_operate);
        this.tv_expected_profits = (TextView) view.findViewById(R.id.tv_expected_profits);
        this.tv_rewards_personal = (TextView) view.findViewById(R.id.tv_rewards_personal);
        initAdapter();
    }

    public void onResume() {
        super.onResume();
        this.isDownFresh = true;
        this.pageNum = 1;
        this.mSmartRefreshLayout.autoRefresh();
        sendRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                GiftRecordDialog.this.isDownFresh = false;
                refreshLayout = GiftRecordDialog.this;
                refreshLayout.pageNum++;
                refreshLayout.sendRequest();
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                GiftRecordDialog.this.isDownFresh = true;
                BaseRxDialogFragment baseRxDialogFragment = GiftRecordDialog.this;
                baseRxDialogFragment.pageNum = 1;
                baseRxDialogFragment.sendRequest();
                refreshLayout.finishRefresh();
            }
        });
        this.adapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ReceiveGiftRecordEntity receiveGiftRecordEntity = (ReceiveGiftRecordEntity) baseQuickAdapter.getItem(i);
                if (!(receiveGiftRecordEntity == null || GiftRecordDialog.this.simpleUserCardCallback == null)) {
                    view = new UserEntity();
                    view.setUserId(receiveGiftRecordEntity.userId);
                    view.setAvatar(receiveGiftRecordEntity.avatar);
                    view.setName(receiveGiftRecordEntity.name);
                    view.setSex(receiveGiftRecordEntity.sex);
                    view.setExpGrade(receiveGiftRecordEntity.expGrade);
                    view.setGuardType(NumberUtils.string2int(receiveGiftRecordEntity.guardType));
                    view.setRole(receiveGiftRecordEntity.role);
                    view.setNobilityType(receiveGiftRecordEntity.nobilityType);
                    view.setUserRole(receiveGiftRecordEntity.userRole);
                    GiftRecordDialog.this.simpleUserCardCallback.onUserItemClickListener(view);
                }
            }
        });
    }

    private void initAdapter() {
        this.adapter = new GiftRecordAdapter(R.layout.fq_item_list_gift_record_view);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 40));
        this.adapter.setHeaderAndEmpty(true);
    }

    public void setSimpleUserCardCallback(SimpleUserCardCallback simpleUserCardCallback) {
        this.simpleUserCardCallback = simpleUserCardCallback;
    }

    public double getHeightScale() {
        return this.maxHeightScale;
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getLiveCountPageService(new RequestParams().getLiveCountPageService(this.pageNum, this.liveCount)).map(new ServerResultFunction<ReceiveGiftRecordPageEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<ReceiveGiftRecordPageEntity>(this.mContext) {
            public void accept(ReceiveGiftRecordPageEntity receiveGiftRecordPageEntity) {
                if (receiveGiftRecordPageEntity != null) {
                    if (receiveGiftRecordPageEntity.statis != null) {
                        GiftRecordDialog.this.tv_expected_profits.setText(GiftRecordDialog.this.mContext.getString(R.string.fq_git_expected_profits, new Object[]{AppUtils.formatDisplayPrice(r0.totalPracticalPrice, false)}));
                        GiftRecordDialog.this.tv_rewards_personal.setText(GiftRecordDialog.this.mContext.getString(R.string.fq_git_rewards_personal, new Object[]{String.valueOf(r0.payMemberCount)}));
                    }
                    receiveGiftRecordPageEntity = receiveGiftRecordPageEntity.page;
                    if (receiveGiftRecordPageEntity != null) {
                        if (GiftRecordDialog.this.isDownFresh) {
                            GiftRecordDialog.this.adapter.setNewData(receiveGiftRecordPageEntity.dataList);
                        } else {
                            GiftRecordDialog.this.adapter.addData(receiveGiftRecordPageEntity.dataList);
                        }
                        AppUtils.updateRefreshLayoutFinishStatus(GiftRecordDialog.this.mSmartRefreshLayout, receiveGiftRecordPageEntity.isMorePage(), GiftRecordDialog.this.isDownFresh);
                    }
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                if (GiftRecordDialog.this.isDownFresh == null) {
                    GiftRecordDialog.this.mSmartRefreshLayout.finishLoadMore();
                }
            }
        });
    }
}
