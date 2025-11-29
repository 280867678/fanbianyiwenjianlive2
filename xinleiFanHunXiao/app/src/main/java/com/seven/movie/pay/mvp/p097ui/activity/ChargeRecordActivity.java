package com.seven.movie.pay.mvp.p097ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.Constants;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import com.seven.movie.pay.mvp.p097ui.fragment.OnlineRechargeFragment;
import com.seven.movie.pay.mvp.presenter.ChargeRecordPresenter;
import com.seven.movie.pay.p096di.component.DaggerChargeRecordComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.PAY_CHARGE_RECORD)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity */
/* loaded from: classes3.dex */
public class ChargeRecordActivity extends HLWBaseActivity<ChargeRecordPresenter> implements ChargeRecordContract.View {
    private static int screenSelect;
    private ChannelInfop channelInfop;
    String link;
    @BindView(2131428004)
    SmartTabLayout stOrderTable;
    @BindView(2131428215)
    TextView tvOrderAll;
    @BindView(2131428216)
    TextView tvOrderCode;
    @BindView(2131428217)
    TextView tvOrderLive;
    @BindView(2131428220)
    TextView tvOrderVip;
    @BindView(2131428221)
    TextView tvOrderWallet;
    @BindView(2131428338)
    View vLiveLine;
    @BindView(2131428362)
    ViewPager vpOrderList;
    private int index = 0;
    private List<String> titles = Arrays.asList("充值成功", "处理中", "充值失败", "退单");
    List<Fragment> mFragments = new ArrayList();

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerChargeRecordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_charge_record;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("充值记录");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        ((ChargeRecordPresenter) this.mPresenter).setDedicatedService();
    }

    @Override // com.seven.movie.pay.mvp.contract.ChargeRecordContract.View
    public void setIndex(int i, String str) {
        this.index = i;
        this.link = str;
        setScreenSelect(i);
        initTable();
    }

    @Override // com.seven.movie.pay.mvp.contract.ChargeRecordContract.View
    public void setCurrent(int i) {
        this.vpOrderList.setCurrentItem(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLive();
    }

    public void initTable() {
        int i = 0;
        while (true) {
            int i2 = 3;
            if (i < this.titles.size()) {
                if (i != 1) {
                    i2 = i == 2 ? 2 : i == 3 ? 6 : 1;
                }
                Bundle bundle = new Bundle();
                OrderRecordq orderRecordq = new OrderRecordq();
                orderRecordq.setPayWay(0);
                orderRecordq.setState(i2);
                orderRecordq.setBussinessType(screenSelect);
                bundle.putParcelable(Constants.PAYMENT_TYPE, orderRecordq);
                bundle.putInt(Constants.VISIBLE_INDEX, i);
                OnlineRechargeFragment onlineRechargeFragment = new OnlineRechargeFragment();
                onlineRechargeFragment.setArguments(bundle);
                this.mFragments.add(onlineRechargeFragment);
                i++;
            } else {
                this.vpOrderList.setAdapter(new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles));
                this.vpOrderList.setOffscreenPageLimit(3);
                this.stOrderTable.setViewPager(this.vpOrderList);
                this.stOrderTable.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.pay.mvp.ui.activity.ChargeRecordActivity.1
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageScrollStateChanged(int i3) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageScrolled(int i3, float f, int i4) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public void onPageSelected(int i3) {
                        ChargeRecordActivity.this.refreshData();
                    }
                });
                return;
            }
        }
    }

    public void initLive() {
        if (ChannelInfoMgr.getChannelInfo().getIsOpenLive() == 0) {
            this.tvOrderLive.setVisibility(8);
            this.vLiveLine.setVisibility(8);
            return;
        }
        this.tvOrderLive.setVisibility(0);
        this.vLiveLine.setVisibility(0);
    }

    public void showOrderCode(boolean z) {
        int i = 0;
        this.tvOrderCode.setVisibility(z ? 0 : 8);
        View view = this.vLiveLine;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        this.tvOrderWallet.setBackgroundResource(z ? C5080R.C5084drawable.order_screen_bg_middle : C5080R.C5084drawable.order_screen_bg_right);
    }

    public void setScreenSelect(int i) {
        this.tvOrderAll.setSelected(false);
        this.tvOrderVip.setSelected(false);
        this.tvOrderLive.setSelected(false);
        this.tvOrderWallet.setSelected(false);
        this.tvOrderCode.setSelected(false);
        if (i == 0) {
            screenSelect = 0;
            this.tvOrderAll.setSelected(true);
        } else if (i == 1) {
            screenSelect = 2;
            this.tvOrderVip.setSelected(true);
        } else if (i == 2) {
            screenSelect = 1;
            this.tvOrderLive.setSelected(true);
        } else if (i == 3) {
            screenSelect = 4;
            this.tvOrderWallet.setSelected(true);
        } else if (i == 4) {
            screenSelect = 5;
            this.tvOrderCode.setSelected(true);
        }
        this.index = i;
    }

    @OnClick({2131428215, 2131428220, 2131428217, 2131428216, 2131428221})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5080R.C5085id.tv_order_all) {
            setScreenSelect(0);
            refreshData();
        } else if (id == C5080R.C5085id.tv_order_vip) {
            setScreenSelect(1);
            refreshData();
        } else if (id == C5080R.C5085id.tv_order_live) {
            setScreenSelect(2);
            refreshData();
        } else if (id == C5080R.C5085id.tv_order_wallet) {
            setScreenSelect(3);
            refreshData();
        } else if (id == C5080R.C5085id.tv_order_code) {
            setScreenSelect(4);
            refreshData();
        }
    }

    public void refreshData() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.BUSINESS_TYPE, screenSelect);
        bundle.putInt(Constants.VISIBLE_INDEX, this.vpOrderList.getCurrentItem());
        EventBus.getDefault().post(bundle, EventBusHub.WALLET.CHARGE_RECORD_REFRESH);
    }
}
