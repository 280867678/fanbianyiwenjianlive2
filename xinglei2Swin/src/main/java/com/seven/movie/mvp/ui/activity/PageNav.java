package com.seven.movie.mvp.ui.activity;

import androidx.fragment.app.Fragment;
import com.seven.movie.R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.core.RouterHub.LVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.Live;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class PageNav {
    public static final String PAGE_TAG_FIFTH = "fifth";
    public static final String PAGE_TAG_FIRST = "first";
    public static final String PAGE_TAG_FOURTH = "fourth";
    public static final String PAGE_TAG_SECOND = "second";
    public static final String PAGE_TAG_SIXTH = "sixth";
    public static final String PAGE_TAG_THIRD = "third";
    private Fragment mFragment;
    private String mTag;
    private String routerFragmentTag;
    private int tabIconRes;
    private String tabName;
    private int tabType;

    public int getIconForTabType(int i) {
        switch (i) {
            case 1:
                return R.drawable.nav_home_channel;
            case 2:
                return R.drawable.nav_home_new;
            case 3:
                return R.drawable.nav_little_video;
            case 4:
                return R.drawable.nav_game_center;
            case 5:
                return R.drawable.nav_promotion;
            case 6:
                return R.drawable.nav_creator;
            case 7:
                return R.drawable.nav_recharge;
            case 8:
                return R.drawable.nav_promotion_vip;
            case 9:
                return R.drawable.nav_live;
            case 10:
                return R.drawable.nav_my;
            case 11:
                return R.drawable.nav_hot;
            case 12:
                return R.drawable.nav_custom_service;
            case 13:
                return R.drawable.nav_community;
            case 14:
                return R.drawable.nav_recharge;
            default:
                return -1;
        }
    }

    public String getRouterFroTabType(int i) {
        switch (i) {
            case 1:
                return HomeComponent.HOME_FRAGMENT;
            case 2:
                return HomeComponent.NEWER_HOME_FRAGMENT;
            case 3:
                return "/little_video/LVideoFragment";
            case 4:
                return RouterHub.AGENT_GAME_CENTER_K;
            case 5:
                return RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN;
            case 6:
                return RouterHub.USER_CREATION_CENTER;
            case 7:
                return RouterHub.PAY_VIP_NEW_FRAGMENT;
            case 8:
                return RouterHub.USER_PROMOTION_VIP_FRAGMENT;
            case 9:
                return Live.HOME;
            case 10:
                return RouterHub.USER_MY_FRAGMENT;
            case 11:
                return LVideoComponent.LVIDEO_HOT_FRAGMENT;
            case 12:
                return RouterHub.USER_FEEDBACK_DETAIL_FRAGMENT;
            case 13:
                return CommunityComponent.COMMUNITY_FRAGMENT;
            case 14:
                return RouterHub.PAY_WALLET_FRAGMENT;
            default:
                return "";
        }
    }

    public String getTabName(int i) {
        String str = "首页";
        switch (i) {
            case 1:
            case 2:
                return str;
            case 3:
                return "短视频";
            case 4:
                return "游戏";
            case 5:
                return "全民推广";
            case 6:
                return "创作者中心";
            case 7:
                return "充值";
            case 8:
                return "推广vip";
            case 9:
                return "直播";
            case 10:
                return "我的";
            case 11:
                return "热门";
            case 12:
                return "客服";
            default:
                return str;
        }
    }

    public PageNav(String str, String str2) {
        this.mTag = str;
        this.routerFragmentTag = str2;
    }

    public PageNav(int i, String str, String str2) {
        this.tabType = i;
        this.tabName = str;
        this.mTag = str2;
        initData();
    }

    public String getmTag() {
        return this.mTag;
    }

    public void setmTag(String str) {
        this.mTag = str;
    }

    public Fragment getmFragment() {
        return this.mFragment;
    }

    public void setmFragment(Fragment fragment) {
        this.mFragment = fragment;
    }

    public String getRouterFragmentTag() {
        return this.routerFragmentTag;
    }

    public void setRouterFragmentTag(String str) {
        this.routerFragmentTag = str;
    }

    public int getTabType() {
        return this.tabType;
    }

    public void setTabType(int i) {
        this.tabType = i;
    }

    public String getTabName() {
        return this.tabName;
    }

    public void setTabName(String str) {
        this.tabName = str;
    }

    public int getTabIconRes() {
        return this.tabIconRes;
    }

    public void setTabIconRes(int i) {
        this.tabIconRes = i;
    }

    private void initData() {
        this.tabIconRes = getIconForTabType(this.tabType);
        this.routerFragmentTag = getRouterFroTabType(this.tabType);
    }

    public boolean isNewerHomeNav() {
        return this.tabType == 2;
    }

    public boolean isLVideoNav() {
        return this.tabType == 3;
    }

    public boolean isPromotionNav() {
        return this.tabType == 5;
    }

    public boolean isGameCenterNav() {
        return this.tabType == 4;
    }

    public boolean isPromotionVIPNav() {
        return this.tabType == 8;
    }

    public boolean isLiveNav() {
        return this.tabType == 8;
    }

    public boolean checkSwitch() {
        if (isOpenGameCenter() == 2 || isOpenPromotion() == 2 || isOpenPromoteVIP() == 2 || isOpenLive() == 2) {
            return false;
        }
        return true;
    }

    private int isOpenGameCenter() {
        if (isGameCenterNav() && ChannelInfoMgr.isOpenGamecenter()) {
            return 1;
        }
        return isGameCenterNav() ? 2 : 0;
    }

    private int isOpenPromotion() {
        if (isPromotionNav() && ChannelInfoMgr.isUniversalPromotionSwitch()) {
            return 1;
        }
        return isPromotionNav() ? 2 : 0;
    }

    private int isOpenPromoteVIP() {
        if (isPromotionVIPNav() && SessionManager.getDefault().getSessionUser().isPromoteVipSwitch()) {
            return 1;
        }
        return isPromotionVIPNav() ? 2 : 0;
    }

    private int isOpenLive() {
        if (isLiveNav() && ChannelInfoMgr.getChannelInfo().isOpenLive()) {
            return 1;
        }
        return isLiveNav() ? 2 : 0;
    }
}
