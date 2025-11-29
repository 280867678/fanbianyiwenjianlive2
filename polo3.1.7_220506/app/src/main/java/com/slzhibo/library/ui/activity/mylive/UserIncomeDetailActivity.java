package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import p067e.blankj.utilcode.util.TimeUtils;
import p067e.slzhibo.library.base.BasePresenter;

/* renamed from: com.slzhibo.library.ui.activity.mylive.UserIncomeDetailActivity */
/* loaded from: classes2.dex */
public class UserIncomeDetailActivity extends BaseActivity {

    /* renamed from: n */
    public TextView f5418n;

    /* renamed from: o */
    public TextView f5419o;

    /* renamed from: p */
    public TextView f5420p;

    /* renamed from: q */
    public TextView f5421q;

    /* renamed from: r */
    public TextView f5422r;

    /* renamed from: s */
    public TextView f5423s;

    /* renamed from: t */
    public TextView f5424t;

    /* renamed from: u */
    public TextView f5425u;

    /* renamed from: v */
    public TextView f5426v;

    /* renamed from: w */
    public PaidLiveIncomeExpenseEntity f5427w;

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_user_income_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_income_detail_tips);
        this.f5418n = (TextView) findViewById(R$id.tv_start_live_time);
        this.f5419o = (TextView) findViewById(R$id.tv_end_live_time);
        this.f5420p = (TextView) findViewById(R$id.tv_live_id);
        this.f5421q = (TextView) findViewById(R$id.tv_live_title);
        this.f5422r = (TextView) findViewById(R$id.tv_watch_count);
        this.f5423s = (TextView) findViewById(R$id.tv_ticket);
        this.f5424t = (TextView) findViewById(R$id.tv_live_times);
        this.f5425u = (TextView) findViewById(R$id.tv_max_popularity);
        this.f5426v = (TextView) findViewById(R$id.tv_price);
        this.f5427w = (PaidLiveIncomeExpenseEntity) getIntent().getSerializableExtra(ConstantUtils.RESULT_ITEM);
        PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = this.f5427w;
        if (paidLiveIncomeExpenseEntity != null) {
            String formatDisplayPrice = AppUtils.formatDisplayPrice(paidLiveIncomeExpenseEntity.getTicketPracticalPrice(), true);
            this.f5426v.setText(formatDisplayPrice);
            this.f5418n.setText(Html.fromHtml(getString(R$string.fq_income_detail_start_live_time_tips, new Object[]{TimeUtils.m10214c(NumberUtils.string2long(this.f5427w.getBeginTime()) * 1000)})));
            this.f5419o.setText(Html.fromHtml(getString(R$string.fq_income_detail_end_live_time_tips, new Object[]{TimeUtils.m10214c(NumberUtils.string2long(this.f5427w.getEndTime()) * 1000)})));
            this.f5420p.setText(Html.fromHtml(getString(R$string.fq_income_detail_live_id_tips, new Object[]{this.f5427w.getLiveCount()})));
            this.f5421q.setText(Html.fromHtml(getString(R$string.fq_income_detail_live_title_tips, new Object[]{this.f5427w.getTopic()})));
            this.f5422r.setText(Html.fromHtml(getString(R$string.fq_income_detail_watch_count_tips, new Object[]{this.f5427w.getWatchMemberCount()})));
            this.f5423s.setText(Html.fromHtml(getString(R$string.fq_income_detail_ticket_tips, new Object[]{formatDisplayPrice})));
            this.f5424t.setText(Html.fromHtml(getString(R$string.fq_income_detail_live_time_tips, new Object[]{this.f5427w.getLiveTime()})));
            this.f5425u.setText(Html.fromHtml(getString(R$string.fq_income_detail_max_popularity_tips, new Object[]{this.f5427w.getMaxPopularity()})));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z */
    public BasePresenter mo17085z() {
        return null;
    }
}
