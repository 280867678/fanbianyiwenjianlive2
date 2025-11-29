package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.BarUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.adapter.AwardsHistoryAdapter;
import com.slzhibo.library.ui.presenter.AwardHistoryPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IAwardListView;
import com.slzhibo.library.ui.view.widget.pickView.builder.OptionsPickerBuilder;
import com.slzhibo.library.ui.view.widget.pickView.builder.TimePickerBuilder;
import com.slzhibo.library.ui.view.widget.pickView.view.OptionsPickerView;
import com.slzhibo.library.ui.view.widget.pickView.view.TimePickerView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AwardHistoryActivity extends BaseActivity<AwardHistoryPresenter> implements IAwardListView {
    private Date currentDate;
    private boolean isAwarded = true;
    private LinearLayout llSelectorBg;
    private AwardsHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView mTvDatePick;
    private TextView mTvStatusPick;
    private OptionsPickerView<String> pvOptions;
    private TimePickerView pvTime;
    private RelativeLayout rlTipsShadowBg;
    private String winningStatus = "";
    private String winningTime;

    private String getStatusId(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "3" : "2" : "1" : "0";
    }

    public void onResultError(int i) {
    }

    protected AwardHistoryPresenter createPresenter() {
        return new AwardHistoryPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_awards_history;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.isAwarded = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.isAwarded != null) {
            setActivityRightTitle(R.string.fq_hd_awards_history, R.string.fq_hd_appeal_history, new -$$Lambda$AwardHistoryActivity$4wQ4uxAIMCKf_sTkS3BmShF_CZg());
        } else {
            setActivityTitle(R.string.fq_my_live_give_awards);
        }
        this.llSelectorBg = (LinearLayout) findViewById(R.id.ll_selector);
        this.mTvDatePick = (TextView) findViewById(R.id.fq_tv_date_pick);
        this.mTvStatusPick = (TextView) findViewById(R.id.fq_tv_status_pick);
        this.rlTipsShadowBg = (RelativeLayout) findViewById(R.id.rl_tips_shadow_bg);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        int i = 8;
        findViewById(R.id.v_divider).setVisibility(this.isAwarded ? 8 : 0);
        findViewById(R.id.v_divider_2).setVisibility(this.isAwarded ? 8 : 0);
        findViewById(R.id.v_top).setVisibility(!this.isAwarded ? 8 : 0);
        this.llSelectorBg.setVisibility(this.isAwarded ? 8 : 0);
        bundle = this.rlTipsShadowBg;
        if (this.isAwarded) {
            i = 0;
        }
        bundle.setVisibility(i);
        this.mTvDatePick.setText(new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_1, Locale.getDefault()).format(new Date()));
        initAdapter();
        initTimePickerView();
        initOptionsPickerView();
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initView$0$AwardHistoryActivity(View view) {
        startActivity(AppealHistoryActivity.class);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new AwardsHistoryAdapter(this.isAwarded, R.layout.fq_item_list_awards_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, this.isAwarded ? 54 : 53));
    }

    private void sendRequest(boolean z, boolean z2) {
        ((AwardHistoryPresenter) this.mPresenter).getDataList(this.isAwarded, this.winningTime, this.winningStatus, this.mStateView, this.pageNum, z, z2);
    }

    public void initListener() {
        super.initListener();
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AwardHistoryEntity awardHistoryEntity = (AwardHistoryEntity) baseQuickAdapter.getItem(i);
                if (awardHistoryEntity != null) {
                    view = new Intent(AwardHistoryActivity.this.mContext, AwardDetailActivity.class);
                    view.putExtra(ConstantUtils.RESULT_ITEM, AwardHistoryActivity.this.isAwarded != 0 ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName());
                    view.putExtra(ConstantUtils.RESULT_ID, awardHistoryEntity.getWinningRecordId());
                    view.putExtra(ConstantUtils.RESULT_FLAG, AwardHistoryActivity.this.isAwarded);
                    AwardHistoryActivity.this.startActivity(view);
                }
            }
        });
        this.mStateView.setOnRetryClickListener(new -$$Lambda$AwardHistoryActivity$hVC0-maPJJPT0wnQE4A_k6oOBa8());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = AwardHistoryActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = AwardHistoryActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mTvDatePick.setOnClickListener(new -$$Lambda$AwardHistoryActivity$4COtBpjrIi7dEXFWXpLfUKYbZ0E());
        this.mTvStatusPick.setOnClickListener(new -$$Lambda$AwardHistoryActivity$dWqlRhtb_1Hj35AYL2lF5lWZXqQ());
    }

    public /* synthetic */ void lambda$initListener$1$AwardHistoryActivity() {
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$AwardHistoryActivity(View view) {
        view = this.pvTime;
        if (view != null) {
            view.show();
        }
    }

    public /* synthetic */ void lambda$initListener$3$AwardHistoryActivity(View view) {
        view = this.pvOptions;
        if (view != null) {
            view.show();
        }
    }

    public void onDataListSuccess(List<AwardHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
            if (this.isAwarded) {
                this.rlTipsShadowBg.setVisibility(list.isEmpty() != null ? 8 : null);
            }
        } else {
            this.mAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    private void initTimePickerView() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        this.pvTime = new TimePickerBuilder(this.mContext, new -$$Lambda$AwardHistoryActivity$c_-yhORywpWh1RperilqLAT0FjQ()).setType(new boolean[]{true, true, false, false, false, false}).setCancelText(this.mContext.getString(R.string.fq_btn_cancel)).setSubmitText(this.mContext.getString(R.string.fq_done)).setOutSideCancelable(true).isCyclic(false).setTitleColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black)).setSubmitColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed)).setCancelColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black)).setTitleBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite)).setBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite)).setContentTextSize(20).setDate(instance).setRangDate(instance2, instance3).setLabel(getTimePickerTimeLabel(0), getTimePickerTimeLabel(1), getTimePickerTimeLabel(2), getTimePickerTimeLabel(3), getTimePickerTimeLabel(4), getTimePickerTimeLabel(5)).build();
        if (BarUtils.isSupportNavBar()) {
            LayoutParams layoutParams = (LayoutParams) this.pvTime.getDialogContainerLayout().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.getNavBarHeight();
            this.pvTime.getDialogContainerLayout().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initTimePickerView$4$AwardHistoryActivity(Date date, View view) {
        this.currentDate = date;
        this.mTvDatePick.setText(new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_1, Locale.getDefault()).format(this.currentDate));
        this.winningTime = String.valueOf(this.currentDate.getTime());
        this.pageNum = 1;
        sendRequest(null, true);
    }

    private void initOptionsPickerView() {
        List arrayList = new ArrayList();
        arrayList.add(getString(R.string.fq_hd_text_all));
        arrayList.addAll(Arrays.asList(getResources().getStringArray(R.array.fq_given_award_status)));
        this.pvOptions = new OptionsPickerBuilder(this.mContext, new -$$Lambda$AwardHistoryActivity$tP-FFz3iajj9tZQZeTbYVZxgE1k(this, arrayList)).setCancelText(this.mContext.getString(R.string.fq_btn_cancel)).setSubmitText(this.mContext.getString(R.string.fq_done)).setOutSideCancelable(true).setTitleColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black)).setSubmitColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed)).setCancelColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black)).setTitleBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite)).setBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite)).setContentTextSize(20).build();
        this.pvOptions.setPicker(arrayList);
        if (BarUtils.isSupportNavBar()) {
            LayoutParams layoutParams = (LayoutParams) this.pvOptions.getDialogContainerLayout().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.getNavBarHeight();
            this.pvOptions.getDialogContainerLayout().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initOptionsPickerView$5$AwardHistoryActivity(ArrayList arrayList, int i, int i2, int i3, View view) {
        this.mTvStatusPick.setText((CharSequence) arrayList.get(i));
        this.winningStatus = getStatusId(i);
        this.pageNum = 1;
        sendRequest(0, true);
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof AwardDetailEvent) != null) {
            this.pageNum = 1;
            sendRequest(false, true);
        }
    }

    private String getTimePickerTimeLabel(int i) {
        return AppUtils.getTimePickerTimeLabel(this.mContext, i);
    }
}
