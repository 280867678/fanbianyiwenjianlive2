package com.seven.movie.pay.mvp.ui.activity;

import android.os.Bundle;
import android.os.Parcelable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.adapter.NormalFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub.WALLET;
import com.seven.movie.commonservice.api.Constants;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerChargeRecordComponent;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract.View;
import com.seven.movie.pay.mvp.model.entity.req.OrderRecordq;
import com.seven.movie.pay.mvp.presenter.ChargeRecordPresenter;
import com.seven.movie.pay.mvp.ui.fragment.OnlineRechargeFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = "/pay/ChargeRecordActivity")
public class ChargeRecordActivity extends HLWBaseActivity<ChargeRecordPresenter> implements View {
    private static int screenSelect;
    private ChannelInfop channelInfop;
    private int index = 0;
    String link;
    List<Fragment> mFragments = new ArrayList();
    @BindView(2131428004)
    SmartTabLayout stOrderTable;
    private List<String> titles = Arrays.asList(new String[]{"充值成功", "处理中", "充值失败", "退单"});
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
    android.view.View vLiveLine;
    @BindView(2131428362)
    ViewPager vpOrderList;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerChargeRecordComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_charge_record;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("充值记录");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        ((ChargeRecordPresenter) this.mPresenter).setDedicatedService();
    }

    public void setIndex(int i, String str) {
        this.index = i;
        this.link = str;
        setScreenSelect(i);
        initTable();
    }

    public void setCurrent(int i) {
        this.vpOrderList.setCurrentItem(i);
    }

    protected void initWidget() {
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
                Parcelable orderRecordq = new OrderRecordq();
                orderRecordq.setPayWay(0);
                orderRecordq.setState(i2);
                orderRecordq.setBussinessType(screenSelect);
                bundle.putParcelable(Constants.PAYMENT_TYPE, orderRecordq);
                bundle.putInt(Constants.VISIBLE_INDEX, i);
                Fragment onlineRechargeFragment = new OnlineRechargeFragment();
                onlineRechargeFragment.setArguments(bundle);
                this.mFragments.add(onlineRechargeFragment);
                i++;
            } else {
                this.vpOrderList.setAdapter(new NormalFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles));
                this.vpOrderList.setOffscreenPageLimit(3);
                this.stOrderTable.setViewPager(this.vpOrderList);
                this.stOrderTable.setOnPageChangeListener(new ChargeRecordActivity$1(this));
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
        android.view.View view = this.vLiveLine;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        this.tvOrderWallet.setBackgroundResource(z ? R.drawable.order_screen_bg_middle : R.drawable.order_screen_bg_right);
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
    public void onClick(android.view.View view) {
        view = view.getId();
        if (view == R.id.tv_order_all) {
            setScreenSelect(null);
            refreshData();
        } else if (view == R.id.tv_order_vip) {
            setScreenSelect(1);
            refreshData();
        } else if (view == R.id.tv_order_live) {
            setScreenSelect(2);
            refreshData();
        } else if (view == R.id.tv_order_wallet) {
            setScreenSelect(3);
            refreshData();
        } else if (view == R.id.tv_order_code) {
            setScreenSelect(4);
            refreshData();
        }
    }

    public void refreshData() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.BUSINESS_TYPE, screenSelect);
        bundle.putInt(Constants.VISIBLE_INDEX, this.vpOrderList.getCurrentItem());
        EventBus.getDefault().post(bundle, WALLET.CHARGE_RECORD_REFRESH);
    }
}
