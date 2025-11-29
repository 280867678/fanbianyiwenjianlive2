package com.one.cucumber.p292ui.main;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.WithdrawRuleBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.favo.BaseRvFragment;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.utils.C10724x;

/* renamed from: com.one.cucumber.ui.main.WithdrawRuleDetailFragment */
/* loaded from: classes4.dex */
public class WithdrawRuleDetailFragment extends BaseRvFragment<WithdrawRuleBean> {
    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: a */
    protected int mo39171a() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: a */
    public void mo39170a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo39166a(BaseViewHolder baseViewHolder, WithdrawRuleBean withdrawRuleBean, Integer num) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: b */
    public void mo39162b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: d */
    protected int mo39160d() {
        return 0;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: e */
    protected int mo39159e() {
        return 0;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: g */
    protected void mo39157g() {
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: h */
    protected boolean mo39156h() {
        return false;
    }

    /* renamed from: k */
    public static WithdrawRuleDetailFragment m39155k() {
        return new WithdrawRuleDetailFragment();
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: b */
    protected int mo39163b() {
        return C8607R.C8611layout.fragment_withdraw_rule_detail;
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: c */
    protected int mo39161c() {
        return C8607R.C8611layout.item_withdraw_detail;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo39167a(BaseViewHolder baseViewHolder, WithdrawRuleBean withdrawRuleBean) {
        baseViewHolder.setText(C8607R.C8610id.tv_in, C10724x.m35995b(withdrawRuleBean.getAmount() / 100.0f));
        baseViewHolder.setText(C8607R.C8610id.tv_all, C10724x.m35995b(withdrawRuleBean.getAmount() / 100.0f));
        baseViewHolder.setText(C8607R.C8610id.tv_ed, C10724x.m35995b(withdrawRuleBean.getCheckedAmount() / 100.0f));
        baseViewHolder.setText(C8607R.C8610id.tv_status, withdrawRuleBean.getIsCheck() == 1 ? "完成" : "未完成");
    }

    @Override // com.one.cucumber.p292ui.favo.BaseRvFragment
    /* renamed from: f */
    protected void mo39158f() {
        C8940b.m41306a(C8915i.f29292dB, WithdrawRuleBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f31706a)).m41253a(new RequestCallback<WithdrawRuleBean>() { // from class: com.one.cucumber.ui.main.WithdrawRuleDetailFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<WithdrawRuleBean> baseModel2, boolean z) {
                WithdrawRuleDetailFragment.this.m39957a(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<WithdrawRuleBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                WithdrawRuleDetailFragment.this.m39952j();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                WithdrawRuleDetailFragment.this.hideWaitingDialog();
            }
        });
    }
}
