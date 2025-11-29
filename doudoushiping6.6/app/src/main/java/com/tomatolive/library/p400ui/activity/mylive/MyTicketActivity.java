package com.tomatolive.library.p400ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.p111b.C3504b;
import com.bigkoo.pickerview.p113d.AbstractC3512g;
import com.bigkoo.pickerview.p115f.View$OnClickListenerC3524c;
import com.blankj.utilcode.util.C3671d;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.MyTicketEntity;
import com.tomatolive.library.p400ui.adapter.MyTicketAdapter;
import com.tomatolive.library.p400ui.presenter.MyTicketPresenter;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.p400ui.view.iview.IMyTicketView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.DateUtils;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.activity.mylive.MyTicketActivity */
/* loaded from: classes5.dex */
public class MyTicketActivity extends BaseActivity<MyTicketPresenter> implements IMyTicketView {
    private MyTicketAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private View$OnClickListenerC3524c pvTime;
    private TextView tvCalendar;
    private TextView tvGetRecord;
    private TextView tvUseRecord;
    private boolean isGetRecord = true;
    private String selectDate = DateUtils.getCurrentDateTime("yyyy-MM-dd");

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public MyTicketPresenter createPresenter() {
        return new MyTicketPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_my_ticket;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C14375R.string.fq_lottery_my_ticket);
        this.tvGetRecord = (TextView) findViewById(C14375R.C14378id.tv_get_record);
        this.tvUseRecord = (TextView) findViewById(C14375R.C14378id.tv_use_record);
        this.tvCalendar = (TextView) findViewById(C14375R.C14378id.tv_calendar);
        this.mRecyclerView = (RecyclerView) findViewById(C14375R.C14378id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C14375R.C14378id.refreshLayout);
        this.tvCalendar.setText(DateUtils.getCurrentDateTime(DateUtils.C_DATE_PATTON_DATE_CHINA_2));
        initAdapter();
        initTimePickerView();
        initRecordStatus(true, true, true);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new MyTicketAdapter(C14375R.C14379layout.fq_item_list_lottery_my_ticket, this.isGetRecord);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequest(boolean z, boolean z2) {
        this.mSmartRefreshLayout.mo33371b();
        ((MyTicketPresenter) this.mPresenter).getDataList(this.mStateView, this.selectDate, this.isGetRecord ? 1 : 2, this.pageNum, z, z2);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$MyTicketActivity$_Gt1WwZPN_wzS0XL9jQO09ZQTPo
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                MyTicketActivity.this.lambda$initListener$0$MyTicketActivity();
            }
        });
        this.tvGetRecord.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$MyTicketActivity$zLF_AWTFIqk_A6caCrwaapa74hw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.lambda$initListener$1$MyTicketActivity(view);
            }
        });
        this.tvUseRecord.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$MyTicketActivity$BaAR0C9roKQUTC6dus6tZTvAz2Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.lambda$initListener$2$MyTicketActivity(view);
            }
        });
        this.tvCalendar.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.mylive.-$$Lambda$MyTicketActivity$g6aqp8WHaqTfwQh8Pm0Sx6jgVMk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.lambda$initListener$3$MyTicketActivity(view);
            }
        });
        this.mSmartRefreshLayout.mo33373a(new AbstractC11542e() { // from class: com.tomatolive.library.ui.activity.mylive.MyTicketActivity.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                MyTicketActivity.this.pageNum++;
                MyTicketActivity.this.sendRequest(false, false);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$MyTicketActivity() {
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$MyTicketActivity(View view) {
        initRecordStatus(true, false, true);
    }

    public /* synthetic */ void lambda$initListener$2$MyTicketActivity(View view) {
        initRecordStatus(false, false, true);
    }

    public /* synthetic */ void lambda$initListener$3$MyTicketActivity(View view) {
        View$OnClickListenerC3524c cVar = this.pvTime;
        if (cVar != null) {
            cVar.m60195d();
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IMyTicketView
    public void onDataListSuccess(List<MyTicketEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IMyTicketView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.mo33363d();
        }
    }

    private void initRecordStatus(boolean z, boolean z2, boolean z3) {
        this.pageNum = 1;
        this.isGetRecord = z;
        this.tvGetRecord.setSelected(z);
        this.tvUseRecord.setSelected(!z);
        this.mAdapter.setGetRecord(z);
        sendRequest(z2, z3);
    }

    private void initTimePickerView() {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(2017, 0, 1);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(2030, 11, 1);
        this.pvTime = new C3504b(this.mContext, new AbstractC3512g() { // from class: com.tomatolive.library.ui.activity.mylive.MyTicketActivity.2
            @Override // com.bigkoo.pickerview.p113d.AbstractC3512g
            public void onTimeSelect(Date date, View view) {
                MyTicketActivity.this.tvCalendar.setText(DateUtils.dateToString(date, DateUtils.C_DATE_PATTON_DATE_CHINA_2));
                MyTicketActivity.this.selectDate = DateUtils.dateToString(date, "yyyy-MM-dd");
                MyTicketActivity myTicketActivity = MyTicketActivity.this;
                myTicketActivity.pageNum = 1;
                myTicketActivity.sendRequest(false, true);
            }
        }).m60262a(new boolean[]{true, true, true, false, false, false}).m60260b(this.mContext.getString(C14375R.string.fq_btn_cancel)).m60267a(this.mContext.getString(C14375R.string.fq_done)).m60254d(true).m60256c(false).m60251f(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60261b(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorPrimary)).m60258c(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black)).m60253e(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60255d(ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite)).m60247i(20).m60265a(calendar).m60264a(calendar2, calendar3).m60266a("年", "月", "日", "时", "分", "秒").m60276a();
        if (C3671d.m58680d()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvTime.m60189j().getLayoutParams();
            layoutParams.bottomMargin = C3671d.m58687c();
            this.pvTime.m60189j().setLayoutParams(layoutParams);
        }
    }
}
