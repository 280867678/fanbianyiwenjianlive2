package com.seven.movie.pay.mvp.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.contract.VipBuyContract;
import com.seven.movie.pay.mvp.p097ui.fragment.VipPayFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class VipBuyPresenter extends HLWBasePresenter<VipBuyContract.Model, VipBuyContract.View> {
    private boolean isJumpLive;
    private String[] titles;
    private List<Fragment> mFragmentList = new ArrayList();
    private int type = 0;
    private List<String> listTitles = new ArrayList();
    private WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);

    public void initSesameCoinFragment() {
    }

    public void statusSeven() {
    }

    public void statusThirteen() {
    }

    @Inject
    public VipBuyPresenter(VipBuyContract.Model model, VipBuyContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 0);
        if (!SessionManager.getDefault().isSystemStartup()) {
            ((VipBuyContract.View) this.mRootView).showErrorView();
        } else {
            initData();
        }
    }

    public void initData() {
        this.mFragmentList.clear();
        if (isPaySwith() && isOpenLive() && isPromotionSwitch() && isPromotion()) {
            statusOne();
        } else if (isPaySwith() && isOpenLive() && isPromotionSwitch() && !isPromotion()) {
            statusTwo();
        } else if (isPaySwith() && isOpenLive() && !isPromotionSwitch() && isPromotion()) {
            statusThree();
        } else if (isPaySwith() && isOpenLive() && !isPromotionSwitch() && !isPromotion()) {
            statusFour();
        } else if (isPaySwith() && !isOpenLive() && isPromotionSwitch() && isPromotion()) {
            statusFive();
        } else if (isPaySwith() && !isOpenLive() && isPromotionSwitch() && !isPromotion()) {
            statusSix();
        } else if (isPaySwith() && !isOpenLive() && !isPromotionSwitch() && isPromotion()) {
            statusSeven();
        } else if (isPaySwith() && !isOpenLive() && !isPromotionSwitch() && !isPromotion()) {
            statusEight();
        } else if (!isPaySwith() && isOpenLive() && !isPromotionSwitch()) {
            statusNine();
        } else if (!isPaySwith() && isOpenLive() && isPromotionSwitch() && isPromotion()) {
            statusTen();
        } else if (!isPaySwith() && isOpenLive() && isPromotionSwitch() && !isPromotion()) {
            statusEleven();
        } else if (!isPaySwith() && !isOpenLive() && isPromotionSwitch() && isPromotion()) {
            statusTwelve();
        } else if (isPaySwith() || isOpenLive() || isPromotionSwitch()) {
            statusThirteen();
        } else {
            statusThirteen();
        }
        setOpenWalletGoods();
        VipBuyContract.View view = (VipBuyContract.View) this.mRootView;
        List<Fragment> list = this.mFragmentList;
        view.showNodata(list == null || list.size() == 0);
        ((VipBuyContract.View) this.mRootView).initTabView();
    }

    public void setOpenWalletGoods() {
        if (isOpenWalletGoods()) {
            if (this.type == 4) {
                this.isJumpLive = true;
            }
            initWalletGoods();
            ArrayList arrayList = new ArrayList(this.listTitles);
            arrayList.add("钱包充值");
            this.titles = (String[]) arrayList.toArray(new String[arrayList.size()]);
            return;
        }
        List<String> list = this.listTitles;
        this.titles = (String[]) list.toArray(new String[list.size()]);
    }

    public void initWalletGoods() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 4);
        VipPayFragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(bundle);
        this.mFragmentList.add(vipPayFragment);
    }

    public void initCodeFragment() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        VipPayFragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(bundle);
        this.mFragmentList.add(vipPayFragment);
    }

    public void initVipFragment() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        VipPayFragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(bundle);
        this.mFragmentList.add(vipPayFragment);
    }

    public void statusOne() {
        this.listTitles = Arrays.asList("代理员兑换码");
        initCodeFragment();
        initSesameCoinFragment();
    }

    public void statusTwo() {
        this.listTitles = Arrays.asList("VIP会员");
        initVipFragment();
        initSesameCoinFragment();
    }

    public void statusThree() {
        initSesameCoinFragment();
    }

    public void statusFour() {
        this.listTitles = Arrays.asList("VIP会员");
        initVipFragment();
        initSesameCoinFragment();
    }

    public void statusFive() {
        this.listTitles = Arrays.asList("代理员兑换码");
        initCodeFragment();
    }

    public void statusSix() {
        this.listTitles = Arrays.asList("VIP会员");
        initVipFragment();
    }

    public void statusEight() {
        this.listTitles = Arrays.asList("VIP会员");
        initVipFragment();
    }

    public void statusNine() {
        initSesameCoinFragment();
    }

    public void statusTen() {
        this.listTitles = Arrays.asList("代理员兑换码");
        initCodeFragment();
        initSesameCoinFragment();
    }

    public void statusEleven() {
        initSesameCoinFragment();
    }

    public void statusTwelve() {
        this.listTitles = Arrays.asList("代理员兑换码");
        initCodeFragment();
    }

    public void reflushUserInfoFromKd() {
        this.mWalletModelService.reflushUserInfoFromKd(composeNoLoading(), null);
    }

    public boolean isPaySwith() {
        return ChannelInfoMgr.getPaySwitch();
    }

    public boolean isOpenLive() {
        return ChannelInfoMgr.getIsOpenLive();
    }

    public boolean isPromotionSwitch() {
        return SessionManager.getDefault().getSessionUser().isPromotionSwitch();
    }

    public boolean isPromotion() {
        return SessionManager.getDefault().isPromotion();
    }

    public boolean isOpenWalletGoods() {
        return SessionManager.getDefault().getSessionUser().isOpenWalletGoods();
    }

    public List<Fragment> getFragmentList() {
        return this.mFragmentList;
    }

    public String[] getTitles() {
        return this.titles;
    }

    public boolean isJumpLive() {
        return this.isJumpLive;
    }
}
