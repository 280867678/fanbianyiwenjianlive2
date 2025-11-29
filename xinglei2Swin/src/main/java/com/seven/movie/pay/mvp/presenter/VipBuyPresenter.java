package com.seven.movie.pay.mvp.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.contract.VipBuyContract.Model;
import com.seven.movie.pay.mvp.contract.VipBuyContract.View;
import com.seven.movie.pay.mvp.ui.fragment.VipPayFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class VipBuyPresenter extends HLWBasePresenter<Model, View> {
    private boolean isJumpLive;
    private List<String> listTitles = new ArrayList();
    private List<Fragment> mFragmentList = new ArrayList();
    private WalletModelService mWalletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));
    private String[] titles;
    private int type = null;

    public void initSesameCoinFragment() {
    }

    public void statusSeven() {
    }

    public void statusThirteen() {
    }

    @Inject
    public VipBuyPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type", 0);
        if (SessionManager.getDefault().isSystemStartup() == null) {
            ((View) this.mRootView).showErrorView();
        } else {
            initData();
        }
    }

    public void initData() {
        boolean z;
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
        View view = (View) this.mRootView;
        List list = this.mFragmentList;
        if (list != null) {
            if (list.size() != 0) {
                z = false;
                view.showNodata(z);
                ((View) this.mRootView).initTabView();
            }
        }
        z = true;
        view.showNodata(z);
        ((View) this.mRootView).initTabView();
    }

    public void setOpenWalletGoods() {
        if (isOpenWalletGoods()) {
            if (this.type == 4) {
                this.isJumpLive = true;
            }
            initWalletGoods();
            List arrayList = new ArrayList(this.listTitles);
            arrayList.add("钱包充值");
            this.titles = (String[]) arrayList.toArray(new String[arrayList.size()]);
            return;
        }
        arrayList = this.listTitles;
        this.titles = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void initWalletGoods() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 4);
        Fragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(bundle);
        this.mFragmentList.add(vipPayFragment);
    }

    public void initCodeFragment() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        Fragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(bundle);
        this.mFragmentList.add(vipPayFragment);
    }

    public void initVipFragment() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        Fragment vipPayFragment = new VipPayFragment();
        vipPayFragment.setArguments(bundle);
        this.mFragmentList.add(vipPayFragment);
    }

    public void statusOne() {
        this.listTitles = Arrays.asList(new String[]{"代理员兑换码"});
        initCodeFragment();
        initSesameCoinFragment();
    }

    public void statusTwo() {
        this.listTitles = Arrays.asList(new String[]{"VIP会员"});
        initVipFragment();
        initSesameCoinFragment();
    }

    public void statusThree() {
        initSesameCoinFragment();
    }

    public void statusFour() {
        this.listTitles = Arrays.asList(new String[]{"VIP会员"});
        initVipFragment();
        initSesameCoinFragment();
    }

    public void statusFive() {
        this.listTitles = Arrays.asList(new String[]{"代理员兑换码"});
        initCodeFragment();
    }

    public void statusSix() {
        this.listTitles = Arrays.asList(new String[]{"VIP会员"});
        initVipFragment();
    }

    public void statusEight() {
        this.listTitles = Arrays.asList(new String[]{"VIP会员"});
        initVipFragment();
    }

    public void statusNine() {
        initSesameCoinFragment();
    }

    public void statusTen() {
        this.listTitles = Arrays.asList(new String[]{"代理员兑换码"});
        initCodeFragment();
        initSesameCoinFragment();
    }

    public void statusEleven() {
        initSesameCoinFragment();
    }

    public void statusTwelve() {
        this.listTitles = Arrays.asList(new String[]{"代理员兑换码"});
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
