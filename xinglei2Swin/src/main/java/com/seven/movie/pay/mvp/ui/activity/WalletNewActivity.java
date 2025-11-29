package com.seven.movie.pay.mvp.ui.activity;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.provider.PayTabProvider;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerWalletNewComponent;
import com.seven.movie.pay.mvp.contract.WalletNewContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.presenter.CashInOderPresenter;
import com.seven.movie.pay.mvp.presenter.WalletNewPresenter;
import com.seven.movie.pay.mvp.ui.fragment.BindAlipayNewFragment;
import com.seven.movie.pay.mvp.ui.fragment.BindBankNewFragment;
import com.seven.movie.pay.mvp.ui.fragment.BindUsdtFragment;
import java.util.ArrayList;
import java.util.List;

@Route(extras = 1, path = "/pay/WalletNewActivity")
public class WalletNewActivity extends HLWBaseActivity<WalletNewPresenter> implements View {
    private HistoryFragmentAdapter adapter;
    private LiveConfigIncomep balance;
    private BindBankNewFragment bindBankNewFragment;
    @BindView(2131427472)
    CoordinatorLayout clWallet;
    @BindView(2131427355)
    AppBarLayout mBarLayout;
    private BindAlipayNewFragment mBindAlipayNewFragment;
    private BindUsdtFragment mBindUsdtFragment;
    private List<Fragment> mFragmentList = new ArrayList();
    private BaseFragment mMyCashFragment;
    @BindView(2131427837)
    NestedScrollView mNestedScrollView;
    private List<String> titleList = new ArrayList();
    private String[] titles;
    @BindView(2131428065)
    Toolbar toolbarTitle;
    @BindView(2131428098)
    TextView tvBalanceMoney;
    @BindView(2131428103)
    TextView tvBtnEmpty;
    @BindView(2131428109)
    TextView tvCheckQuota;
    @BindView(2131428133)
    TextView tvEmpty;
    @BindView(2131428356)
    SmartTabLayout viewpagertab;
    @BindView(2131428365)
    ViewPager vpWallet;

    protected int providerPageId() {
        return 4;
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerWalletNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_wallet_new;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("提现", ArmsUtils.getString(this, R.string.buy_detail));
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    protected void onRightTitleClick() {
        LiveConfigIncomep liveConfigIncomep = this.balance;
        CashInOderPresenter.startActivity(this, liveConfigIncomep != null ? (double) liveConfigIncomep.getTotalWithdraw() : 0.0d);
    }

    protected void initWidget() {
        super.initWidget();
        this.tvBtnEmpty.setVisibility(8);
        this.tvEmpty.setText("暂无提现方式");
        this.tvCheckQuota.setOnClickListener(new WalletNewActivity$1(this));
    }

    public void showContent(boolean z) {
        int i = 0;
        this.mBarLayout.setVisibility(z ? 0 : 8);
        ViewGroup viewGroup = this.vpWallet;
        if (viewGroup != null) {
            if (!z) {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
    }

    public void setBalanceConfig(LiveConfigIncomep liveConfigIncomep) {
        initTabView(liveConfigIncomep);
    }

    public void setBalance(LiveConfigIncomep liveConfigIncomep) {
        this.tvBalanceMoney.setText(MoneyUtils.getRealMoneyCent(liveConfigIncomep.getWithdrawAmount().longValue()));
    }

    public void refreshBalance(String str) {
        this.tvBalanceMoney.setText(str);
    }

    public void initTabView(LiveConfigIncomep liveConfigIncomep) {
        this.balance = liveConfigIncomep;
        String str = "balance";
        if (liveConfigIncomep.getBank() != null && liveConfigIncomep.getBank().isSwitch()) {
            this.bindBankNewFragment = new BindBankNewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(str, liveConfigIncomep);
            this.bindBankNewFragment.setArguments(bundle);
            this.mFragmentList.add(this.bindBankNewFragment);
            this.titleList.add("银行卡提现");
        }
        if (liveConfigIncomep.getAlipay() != null && liveConfigIncomep.getAlipay().isSwitch()) {
            this.mBindAlipayNewFragment = new BindAlipayNewFragment();
            bundle = new Bundle();
            bundle.putParcelable(str, liveConfigIncomep);
            this.mBindAlipayNewFragment.setArguments(bundle);
            this.mFragmentList.add(this.mBindAlipayNewFragment);
            this.titleList.add("支付宝提现");
        }
        if (liveConfigIncomep.getUsdt() != null && liveConfigIncomep.getUsdt().isMSwitch()) {
            this.mBindUsdtFragment = new BindUsdtFragment();
            bundle = new Bundle();
            bundle.putParcelable(str, liveConfigIncomep);
            this.mBindUsdtFragment.setArguments(bundle);
            this.mFragmentList.add(this.mBindUsdtFragment);
            this.titleList.add("USDT提现");
        }
        if (this.mFragmentList.size() == null) {
            this.mNestedScrollView.setVisibility(0);
            this.viewpagertab.setVisibility(8);
        } else {
            this.mNestedScrollView.setVisibility(8);
            this.viewpagertab.setVisibility(0);
            this.viewpagertab.setCustomTabView(new PayTabProvider(R.color.tab_bast_styles_text_color_selector, 15));
            this.adapter = new HistoryFragmentAdapter(getSupportFragmentManager(), this.mFragmentList, getTitles(this.titleList));
            this.vpWallet.setAdapter(this.adapter);
            this.vpWallet.setOffscreenPageLimit(this.titleList.size());
            this.viewpagertab.setViewPager(this.vpWallet);
        }
        this.mBarLayout.setVisibility(0);
        this.vpWallet.setCurrentItem(((WalletNewPresenter) this.mPresenter).getShowTypeItem());
    }

    public BaseFragment getMyCashFragment(CashConfigp cashConfigp, LiveConfigIncomep liveConfigIncomep) {
        if (this.mMyCashFragment == null) {
            this.mMyCashFragment = (BaseFragment) ARouter.getInstance().build(RouterHub.AGENT_MYCASH).navigation();
            Bundle bundle = new Bundle();
            bundle.putParcelable(ApiConstant.DATA, cashConfigp);
            bundle.putDouble("balance", (double) liveConfigIncomep.getWithdrawAmount().longValue());
            this.mMyCashFragment.setArguments(bundle);
        }
        return this.mMyCashFragment;
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this).withRetry(new WalletNewActivity$2(this));
        }
    }

    public void scrollToTop() {
        this.mBarLayout.setExpanded(false, true);
    }

    public String[] getTitles(List<String> list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = (String) list.get(i);
        }
        return strArr;
    }
}
