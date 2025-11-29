package com.tomatolive.library.p400ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.p111b.C3503a;
import com.bigkoo.pickerview.p111b.C3504b;
import com.bigkoo.pickerview.p113d.AbstractC3510e;
import com.bigkoo.pickerview.p113d.AbstractC3512g;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3523b;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3524c;
import com.blankj.utilcode.util.C3671d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.AwardHistoryEntity;
import com.tomatolive.library.model.event.AwardDetailEvent;
import com.tomatolive.library.model.event.BaseEvent;
import com.tomatolive.library.p400ui.adapter.AwardsHistoryAdapter;
import com.tomatolive.library.p400ui.presenter.AwardHistoryPresenter;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.p400ui.view.iview.IAwardListView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: com.tomatolive.library.ui.activity.mylive.AwardHistoryActivity */
/* loaded from: classes5.dex */
public class AwardHistoryActivity extends BaseActivity<AwardHistoryPresenter> implements IAwardListView {
    private Date currentDate;
    private LinearLayout llSelectorBg;
    private AwardsHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView mTvDatePick;
    private TextView mTvStatusPick;
    private View$OnClickListenerC3523b<String> pvOptions;
    private View$OnClickListenerC3524c pvTime;
    private RelativeLayout rlTipsShadowBg;
    private String winningTime;
    private String winningStatus = "";
    private boolean isAwarded = true;

    private String getStatusId(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "3" : "2" : "1" : "0";
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public AwardHistoryPresenter createPresenter() {
        return new AwardHistoryPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_awards_history;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.isAwarded = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.isAwarded) {
            setActivityRightTitle(C14375R.string.fq_hd_awards_history, C14375R.string.fq_hd_appeal_history, new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$UvnX7R9dx4WdOnl_dhxYPdvzvvA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AwardHistoryActivity.this.lambda$initView$0$AwardHistoryActivity(view);
                }
            });
        } else {
            setActivityTitle(C14375R.string.fq_my_live_give_awards);
        }
        this.llSelectorBg = (LinearLayout) findViewById(C14375R.C14378id.ll_selector);
        this.mTvDatePick = (TextView) findViewById(C14375R.C14378id.fq_tv_date_pick);
        this.mTvStatusPick = (TextView) findViewById(C14375R.C14378id.fq_tv_status_pick);
        this.rlTipsShadowBg = (RelativeLayout) findViewById(C14375R.C14378id.rl_tips_shadow_bg);
        this.mRecyclerView = (RecyclerView) findViewById(C14375R.C14378id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C14375R.C14378id.refreshLayout);
        int i = 8;
        findViewById(C14375R.C14378id.v_divider).setVisibility(this.isAwarded ? 8 : 0);
        findViewById(C14375R.C14378id.v_divider_2).setVisibility(this.isAwarded ? 8 : 0);
        findViewById(C14375R.C14378id.v_top).setVisibility(!this.isAwarded ? 8 : 0);
        this.llSelectorBg.setVisibility(this.isAwarded ? 8 : 0);
        RelativeLayout relativeLayout = this.rlTipsShadowBg;
        if (this.isAwarded) {
            i = 0;
        }
        relativeLayout.setVisibility(i);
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
        this.mAdapter = new AwardsHistoryAdapter(this.isAwarded, C14375R.C14379layout.fq_item_list_awards_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, this.isAwarded ? 54 : 53));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequest(boolean z, boolean z2) {
        ((AwardHistoryPresenter) this.mPresenter).getDataList(this.isAwarded, this.winningTime, this.winningStatus, this.mStateView, this.pageNum, z, z2);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.AwardHistoryActivity.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AwardHistoryEntity awardHistoryEntity = (AwardHistoryEntity) baseQuickAdapter.getItem(i);
                if (awardHistoryEntity != null) {
                    Intent intent = new Intent(AwardHistoryActivity.this.mContext, AwardDetailActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, AwardHistoryActivity.this.isAwarded ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName());
                    intent.putExtra(ConstantUtils.RESULT_ID, awardHistoryEntity.getWinningRecordId());
                    intent.putExtra(ConstantUtils.RESULT_FLAG, AwardHistoryActivity.this.isAwarded);
                    AwardHistoryActivity.this.startActivity(intent);
                }
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$w803ydGn-lcEidkH5IksBiBFl5E
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                AwardHistoryActivity.this.lambda$initListener$1$AwardHistoryActivity();
            }
        });
        this.mSmartRefreshLayout.mo33373a(new AbstractC11542e() { // from class: com.tomatolive.library.ui.activity.mylive.AwardHistoryActivity.2
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                AwardHistoryActivity.this.pageNum++;
                AwardHistoryActivity.this.sendRequest(false, false);
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                jVar.mo33371b();
                AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
                awardHistoryActivity.pageNum = 1;
                awardHistoryActivity.sendRequest(false, true);
                jVar.mo33366c();
            }
        });
        this.mTvDatePick.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$7jjcykyRyw0HrXQQeNlB5CU4deQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardHistoryActivity.this.lambda$initListener$2$AwardHistoryActivity(view);
            }
        });
        this.mTvStatusPick.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$E2vz2HOo6_PmJyt0gQS5IoGJm58
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardHistoryActivity.this.lambda$initListener$3$AwardHistoryActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$AwardHistoryActivity() {
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$AwardHistoryActivity(View view) {
        View$OnClickListenerC3524c cVar = this.pvTime;
        if (cVar != null) {
            cVar.m60195d();
        }
    }

    public /* synthetic */ void lambda$initListener$3$AwardHistoryActivity(View view) {
        View$OnClickListenerC3523b<String> bVar = this.pvOptions;
        if (bVar != null) {
            bVar.m60195d();
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAwardListView
    public void onDataListSuccess(List<AwardHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
            if (this.isAwarded) {
                this.rlTipsShadowBg.setVisibility(list.isEmpty() ? 8 : 0);
            }
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IAwardListView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.mo33363d();
        }
    }

    private void initTimePickerView() {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2017, 0, 1);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(2030, 11, 1);
        this.pvTime = new C3504b(this.mContext, new AbstractC3512g() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$vlAIvjzyj_2umow7pjrVgXjKvdg
            @Override // com.bigkoo.pickerview.p113d.AbstractC3512g
            public final void onTimeSelect(Date date, View view) {
                AwardHistoryActivity.this.lambda$initTimePickerView$4$AwardHistoryActivity(date, view);
            }
        }).m60262a(new boolean[]{true, true, false, false, false, false}).m60260b(this.mContext.getString(C14375R.string.fq_btn_cancel)).m60267a(this.mContext.getString(C14375R.string.fq_done)).m60254d(true).m60256c(false).m60251f(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60261b(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary)).m60258c(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60253e(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60255d(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60247i(20).m60265a(calendar).m60264a(calendar2, calendar3).m60266a("年", "月", "日", "时", "分", "秒").m60276a();
        if (C3671d.m58680d()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvTime.m60189j().getLayoutParams();
            layoutParams.bottomMargin = C3671d.m58687c();
            this.pvTime.m60189j().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initTimePickerView$4$AwardHistoryActivity(Date date, View view) {
        this.currentDate = date;
        this.mTvDatePick.setText(new SimpleDateFormat(DateUtils.C_DATE_PATTON_DATE_CHINA_1, Locale.getDefault()).format(this.currentDate));
        this.winningTime = String.valueOf(this.currentDate.getTime());
        this.pageNum = 1;
        sendRequest(false, true);
    }

    private void initOptionsPickerView() {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C14375R.string.fq_hd_text_all));
        arrayList.addAll(Arrays.asList(getResources().getStringArray(C14375R.array.fq_given_award_status)));
        this.pvOptions = new C3503a(this.mContext, new AbstractC3510e() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$RZlxZo-TeaLrztnRl4Xavw3ZCPQ
            @Override // com.bigkoo.pickerview.p113d.AbstractC3510e
            public final void onOptionsSelect(int i, int i2, int i3, View view) {
                AwardHistoryActivity.this.lambda$initOptionsPickerView$5$AwardHistoryActivity(arrayList, i, i2, i3, view);
            }
        }).m60295b(this.mContext.getString(C14375R.string.fq_btn_cancel)).m60301a(this.mContext.getString(C14375R.string.fq_done)).m60294b(true).m60285g(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60310a(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary)).m60297b(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60286f(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60288e(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60282j(20).m60312a();
        this.pvOptions.m60179a(arrayList);
        if (C3671d.m58680d()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvOptions.m60189j().getLayoutParams();
            layoutParams.bottomMargin = C3671d.m58687c();
            this.pvOptions.m60189j().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initOptionsPickerView$5$AwardHistoryActivity(ArrayList arrayList, int i, int i2, int i3, View view) {
        this.mTvStatusPick.setText((CharSequence) arrayList.get(i));
        this.winningStatus = getStatusId(i);
        this.pageNum = 1;
        sendRequest(false, true);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof AwardDetailEvent) {
            this.pageNum = 1;
            sendRequest(false, true);
        }
    }
}
