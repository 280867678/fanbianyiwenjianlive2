package com.seven.movie.pay.mvp.p097ui.activity;

import android.os.Bundle;
import android.view.View;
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
import com.common.use.delayclick.HOnClickListener;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.provider.PayTabProvider;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.WalletNewContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.p097ui.fragment.BindAlipayNewFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.BindBankNewFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.BindFlashUsdtFragment;
import com.seven.movie.pay.mvp.p097ui.fragment.BindUsdtFragment;
import com.seven.movie.pay.mvp.presenter.CashInOderPresenter;
import com.seven.movie.pay.mvp.presenter.WalletNewPresenter;
import com.seven.movie.pay.p096di.component.DaggerWalletNewComponent;
import java.util.ArrayList;
import java.util.List;

@Route(extras = 1, path = RouterHub.PAY_NEW_WALLET)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.WalletNewActivity */
/* loaded from: classes2.dex */
public class WalletNewActivity extends HLWBaseActivity<WalletNewPresenter> implements WalletNewContract.View {
    private HistoryFragmentAdapter adapter;
    private LiveConfigIncomep balance;
    private BindBankNewFragment bindBankNewFragment;
    @BindView(2131427473)
    CoordinatorLayout clWallet;
    @BindView(2131427355)
    AppBarLayout mBarLayout;
    private BindAlipayNewFragment mBindAlipayNewFragment;
    private BindFlashUsdtFragment mBindFlashUsdtFragment;
    private BindUsdtFragment mBindUsdtFragment;
    private BaseFragment mMyCashFragment;
    @BindView(2131427842)
    NestedScrollView mNestedScrollView;
    private String[] titles;
    @BindView(2131428071)
    Toolbar toolbarTitle;
    @BindView(2131428104)
    TextView tvBalanceMoney;
    @BindView(2131428109)
    TextView tvBtnEmpty;
    @BindView(2131428115)
    TextView tvCheckQuota;
    @BindView(2131428139)
    TextView tvEmpty;
    @BindView(2131428365)
    SmartTabLayout viewpagertab;
    @BindView(2131428374)
    ViewPager vpWallet;
    private List<Fragment> mFragmentList = new ArrayList();
    private List<String> titleList = new ArrayList();

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 4;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerWalletNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_wallet_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("提现", ArmsUtils.getString(this, C5080R.string.buy_detail));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        LiveConfigIncomep liveConfigIncomep = this.balance;
        CashInOderPresenter.startActivity(this, liveConfigIncomep != null ? liveConfigIncomep.getTotalWithdraw() : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.tvBtnEmpty.setVisibility(8);
        this.tvEmpty.setText("暂无提现方式");
        this.tvCheckQuota.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.WalletNewActivity.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_WITHDRAW_CHECK);
            }
        });
    }

    @Override // com.seven.movie.pay.mvp.contract.WalletNewContract.View
    public void showContent(boolean z) {
        int i = 0;
        this.mBarLayout.setVisibility(z ? 0 : 8);
        ViewPager viewPager = this.vpWallet;
        if (viewPager != null) {
            if (!z) {
                i = 8;
            }
            viewPager.setVisibility(i);
        }
    }

    @Override // com.seven.movie.pay.mvp.contract.WalletNewContract.View
    public void setBalanceConfig(LiveConfigIncomep liveConfigIncomep) {
        initTabView(liveConfigIncomep);
    }

    @Override // com.seven.movie.pay.mvp.contract.WalletNewContract.View
    public void setBalance(LiveConfigIncomep liveConfigIncomep) {
        this.tvBalanceMoney.setText(MoneyUtils.getRealMoneyCent(liveConfigIncomep.getWithdrawAmount().longValue()));
    }

    @Override // com.seven.movie.pay.mvp.contract.WalletNewContract.View
    public void refreshBalance(String str) {
        this.tvBalanceMoney.setText(str);
    }

    public void initTabView(LiveConfigIncomep liveConfigIncomep) {
        this.balance = liveConfigIncomep;
        if (liveConfigIncomep.getBank() != null && liveConfigIncomep.getBank().isSwitch()) {
            this.bindBankNewFragment = new BindBankNewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("balance", liveConfigIncomep);
            this.bindBankNewFragment.setArguments(bundle);
            this.mFragmentList.add(this.bindBankNewFragment);
            this.titleList.add("银行卡提现");
        }
        if (liveConfigIncomep.getAlipay() != null && liveConfigIncomep.getAlipay().isSwitch()) {
            this.mBindAlipayNewFragment = new BindAlipayNewFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("balance", liveConfigIncomep);
            this.mBindAlipayNewFragment.setArguments(bundle2);
            this.mFragmentList.add(this.mBindAlipayNewFragment);
            this.titleList.add("支付宝提现");
        }
        if (liveConfigIncomep.getUsdt() != null && liveConfigIncomep.getUsdt().isMSwitch()) {
            this.mBindUsdtFragment = new BindUsdtFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putParcelable("balance", liveConfigIncomep);
            this.mBindUsdtFragment.setArguments(bundle3);
            this.mFragmentList.add(this.mBindUsdtFragment);
            this.titleList.add("USDT提现");
        }
        if (liveConfigIncomep.getUsdtFlash() != null && liveConfigIncomep.getUsdtFlash().isMSwitch()) {
            this.mBindFlashUsdtFragment = new BindFlashUsdtFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putParcelable("balance", liveConfigIncomep);
            this.mBindFlashUsdtFragment.setArguments(bundle4);
            this.mFragmentList.add(this.mBindFlashUsdtFragment);
            this.titleList.add("USDT闪提");
        }
        if (this.mFragmentList.size() == 0) {
            this.mNestedScrollView.setVisibility(0);
            this.viewpagertab.setVisibility(8);
        } else {
            this.mNestedScrollView.setVisibility(8);
            this.viewpagertab.setVisibility(0);
            this.viewpagertab.setCustomTabView(new PayTabProvider(C5080R.C5083color.tab_bast_styles_text_color_selector, 15));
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
            bundle.putDouble("balance", liveConfigIncomep.getWithdrawAmount().longValue());
            this.mMyCashFragment.setArguments(bundle);
        }
        return this.mMyCashFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.getDefault().wrap(this).withRetry(new Runnable() { // from class: com.seven.movie.pay.mvp.ui.activity.WalletNewActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    ((WalletNewPresenter) ((BaseActivity) WalletNewActivity.this).mPresenter).getBalanceInfo(false);
                }
            });
        }
    }

    public void scrollToTop() {
        this.mBarLayout.setExpanded(false, true);
    }

    public String[] getTitles(List<String> list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = list.get(i);
        }
        return strArr;
    }
}
