package com.seven.movie.mvp.ui.activity;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.DisplayUtil;
import com.seven.movie.commonres.widget.bottomnavigationviewex.BottomNavigationViewEx;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.core.RouterHub.Live;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment;
import org.simple.eventbus.EventBus;

public class MainPageCtl {
    public static final String PAGE_TAG_FIFTH = "fifth";
    public static final String PAGE_TAG_FIRST = "first";
    public static final String PAGE_TAG_FOURTH = "fourth";
    public static final String PAGE_TAG_SECOND = "second";
    public static final String PAGE_TAG_THIRD = "third";
    private Drawable drawable;
    private RelativeLayout ivHomeNavFourth;
    private RelativeLayout ivHomeNavThird;
    private int lastPageId = R.id.page_main_first;
    private RelativeLayout llHomeNavSecond;
    private BottomNavigationViewEx mBottomNavigationViewEx;
    private Context mContext;
    private LinearLayout mFragmentContainer;
    private FragmentManager mFragmentManager;
    private ObjectAnimator objectAnimator;
    private SparseArray<PageNav> tabViewArray = new SparseArray();
    private String title;
    private View viewTopLine;

    public MainPageCtl(BottomNavigationViewEx bottomNavigationViewEx, LinearLayout linearLayout, View view, FragmentManager fragmentManager) {
        this.mBottomNavigationViewEx = bottomNavigationViewEx;
        this.mFragmentContainer = linearLayout;
        this.viewTopLine = view;
        this.mFragmentManager = fragmentManager;
    }

    public void initBottomNavView(Activity activity) {
        LVideoManager.getInstance().setFullScreenPlay(DisplayUtil.isFullScreen(activity));
        this.mContext = activity;
        this.mBottomNavigationViewEx.setOnNavigationItemSelectedListener(new MainPageCtl$1(this, activity));
        this.mBottomNavigationViewEx.setOnNavigationItemReselectedListener(new MainPageCtl$2(this));
    }

    public void initPageData() {
        Object pageNav;
        PageNav pageNav2;
        MenuItem findItem;
        PageNav pageNav3;
        PageNav pageNav4;
        PageNav pageNav5;
        int showHome = ChannelInfoMgr.getChannelInfo().getShowHome();
        String str = HomeComponent.HOME_FRAGMENT;
        String str2 = "first";
        if (showHome != 1) {
            if (ChannelInfoMgr.getChannelInfo().getShowHome() != 2) {
                if (ChannelInfoMgr.getChannelInfo().getShowHome() == 3 && ChannelInfoMgr.isOpenGamecenter()) {
                    pageNav = new PageNav(str2, HomeComponent.NEWER_HOME_FRAGMENT);
                } else {
                    pageNav = new PageNav(str2, str);
                }
                pageNav2 = new PageNav("second", "/little_video/LVideoFragment");
                findItem = this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_second);
                this.drawable = findItem.getIcon();
                this.title = findItem.getTitle().toString();
                pageNav3 = new PageNav("third", RouterHub.AGENT_GAME_CENTER_K);
                this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_third).setVisible(false);
                this.ivHomeNavThird.setVisibility(4);
                pageNav4 = new PageNav("fourth", Live.HOME);
                this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_fourth).setVisible(false);
                pageNav5 = new PageNav("fifth", RouterHub.USER_MY_FRAGMENT);
                this.tabViewArray.put(R.id.page_main_first, pageNav);
                this.tabViewArray.put(R.id.page_main_second, pageNav2);
                this.tabViewArray.put(R.id.page_main_third, pageNav3);
                this.tabViewArray.put(R.id.page_main_fourth, pageNav4);
                this.tabViewArray.put(R.id.page_main_fifth, pageNav5);
            }
        }
        pageNav = new PageNav(str2, str);
        pageNav2 = new PageNav("second", "/little_video/LVideoFragment");
        findItem = this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_second);
        this.drawable = findItem.getIcon();
        this.title = findItem.getTitle().toString();
        pageNav3 = new PageNav("third", RouterHub.AGENT_GAME_CENTER_K);
        this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_third).setVisible(false);
        this.ivHomeNavThird.setVisibility(4);
        pageNav4 = new PageNav("fourth", Live.HOME);
        this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_fourth).setVisible(false);
        pageNav5 = new PageNav("fifth", RouterHub.USER_MY_FRAGMENT);
        this.tabViewArray.put(R.id.page_main_first, pageNav);
        this.tabViewArray.put(R.id.page_main_second, pageNav2);
        this.tabViewArray.put(R.id.page_main_third, pageNav3);
        this.tabViewArray.put(R.id.page_main_fourth, pageNav4);
        this.tabViewArray.put(R.id.page_main_fifth, pageNav5);
    }

    public void pageToId(int i) {
        MenuItem findItem = this.mBottomNavigationViewEx.getMenu().findItem(i);
        if (findItem != null) {
            switchStatusBar(i, AppManager.getAppManager().getTopActivity());
            findItem.setChecked(true);
            showPage(i);
        }
    }

    public void showPage(int i) {
        checkPage(i);
        PageNav pageNav = (PageNav) this.tabViewArray.get(i);
        if (pageNav != null) {
            FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
            hideFragment(beginTransaction);
            Fragment fragment = pageNav.getmFragment();
            int i2 = this.lastPageId;
            if (i2 == R.id.page_main_second) {
                if (i == i2) {
                    if (((LVideoFragment) fragment).doRefresh() != 0) {
                        showLvideoLoading();
                    }
                    return;
                }
                refreshEnd();
            }
            this.lastPageId = i;
            i = 1;
            if (fragment == null) {
                fragment = (Fragment) ARouter.getInstance().build(pageNav.getRouterFragmentTag()).navigation();
                beginTransaction.add(R.id.ll_fragment, fragment, pageNav.getmTag());
                pageNav.setmFragment(fragment);
                i = 0;
            }
            beginTransaction.show(fragment);
            beginTransaction.commitAllowingStateLoss();
            if (i != 0) {
                fragment.onResume();
            }
        }
    }

    public void showPopNotice() {
        if (this.lastPageId == R.id.page_main_first) {
            NoticePopManager.getInstance().nextNewGroupPop(this.mContext);
        }
    }

    public void showLvideoLoading() {
        MenuItem findItem = this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_second);
        findItem.setIcon(0);
        findItem.setTitle("");
        this.llHomeNavSecond.setVisibility(0);
        this.objectAnimator = ObjectAnimator.ofFloat((ImageView) this.llHomeNavSecond.findViewById(R.id.img_loading), "rotation", new float[]{0.0f, 360.0f});
        this.objectAnimator.setDuration(1000);
        this.objectAnimator.setRepeatCount(-1);
        this.objectAnimator.setRepeatMode(1);
        this.objectAnimator.start();
    }

    public void refreshEnd() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.llHomeNavSecond.setVisibility(4);
            this.objectAnimator.cancel();
            MenuItem findItem = this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_second);
            findItem.setIcon(this.drawable);
            findItem.setTitle(this.title);
        }
    }

    private void showNavPage(boolean z) {
        if (z) {
            pageToId(true);
            return;
        }
        z = ChannelInfoMgr.getChannelInfo();
        if (z.getShowHome() == 2 && z.isOpenLive()) {
            pageToId(true);
        } else {
            pageToId(true);
        }
    }

    private void checkHomeGame() {
        PageNav pageNav = (PageNav) this.tabViewArray.get(R.id.page_main_first);
        String routerFragmentTag = pageNav.getRouterFragmentTag();
        if (ChannelInfoMgr.getChannelInfo().getShowHome() == 3 && ChannelInfoMgr.isOpenGamecenter()) {
            String str = HomeComponent.NEWER_HOME_FRAGMENT;
            if (!routerFragmentTag.equals(str)) {
                FragmentTransaction beginTransaction = this.mFragmentManager.beginTransaction();
                beginTransaction.remove(pageNav.getmFragment());
                beginTransaction.commitAllowingStateLoss();
                pageNav.setRouterFragmentTag(str);
                pageNav.setmFragment(null);
            }
        }
    }

    public void showDynamicNav(boolean z) {
        checkHomeGame();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo.isOpenLive()) {
            this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_fourth).setVisible(true);
            this.ivHomeNavFourth.setVisibility(4);
        } else {
            this.ivHomeNavFourth.setVisibility(8);
        }
        MenuItem findItem = this.mBottomNavigationViewEx.getMenu().findItem(R.id.page_main_third);
        PageNav pageNav = (PageNav) this.tabViewArray.get(R.id.page_main_third);
        if (channelInfo.getBottomFunction() == 1 && channelInfo.isOpenGamecenter()) {
            pageNav.setRouterFragmentTag(RouterHub.AGENT_GAME_CENTER_K);
            this.ivHomeNavThird.setVisibility(4);
        } else if (channelInfo.getBottomFunction() == 2 && ChannelInfoMgr.isUniversalPromotionSwitch()) {
            findItem.setVisible(true);
            pageNav.setRouterFragmentTag(RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN);
            this.ivHomeNavThird.setVisibility(0);
        } else if (channelInfo.getBottomFunction() == 3) {
            pageNav.setRouterFragmentTag(RouterHub.USER_CREATION_CENTER);
            this.ivHomeNavThird.setVisibility(4);
        } else {
            this.ivHomeNavThird.setVisibility(4);
            findItem.setVisible(false);
        }
        showNavPage(z);
    }

    private void checkPage(int i) {
        if (i == R.id.page_main_first) {
            NoticePopManager.getInstance().nextNewGroupPop(this.mContext);
        }
        selectedUPromotion(i);
        releaseVideo(i);
    }

    private void releaseVideo(int i) {
        if (this.lastPageId != R.id.page_main_second) {
            PlayerManager.getInstance().onRelease();
        }
        EventBus.getDefault().post("", PLAY_SCREEN.CLOSE_VIDEO);
    }

    private void selectedUPromotion(int i) {
        new CUPromote(1).record();
    }

    private void hideFragment(FragmentTransaction fragmentTransaction) {
        for (int i = 0; i < this.tabViewArray.size(); i++) {
            Fragment fragment = ((PageNav) this.tabViewArray.get(this.tabViewArray.keyAt(i))).getmFragment();
            if (fragment != null && fragment.isVisible()) {
                fragment.onPause();
                fragmentTransaction.hide(fragment);
            }
        }
    }

    private void changeBottomNavThemeBlack(Context context) {
        this.mBottomNavigationViewEx.setBackgroundColor(ArmsUtils.getColor(context, R.color.lv_background));
        this.viewTopLine.setVisibility(4);
    }

    private void changeBottomNavThemeWhite(Context context) {
        this.mBottomNavigationViewEx.setBackgroundColor(ArmsUtils.getColor(context, R.color.white));
        this.viewTopLine.setVisibility(0);
    }

    private void changeBottomNavToOther(Activity activity) {
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.mFragmentContainer.setPadding(0, 0, 0, ArmsUtils.dip2px(activity, 50.0f));
        }
        changeBottomNavThemeWhite(activity);
    }

    private void changeBottomNavToLVideo(Activity activity) {
        if (LVideoManager.getInstance().isFullScreenPlay()) {
            this.llHomeNavSecond.setBackgroundResource(R.color.lv_background);
            changeBottomNavThemeBlack(activity);
            return;
        }
        this.mFragmentContainer.setPadding(0, 0, 0, 0);
        this.mBottomNavigationViewEx.setBackgroundColor(ArmsUtils.getColor(activity, R.color.white_transparent_0));
        this.viewTopLine.setVisibility(4);
        this.llHomeNavSecond.setBackgroundResource(R.color.white_transparent_0);
    }

    private void changeBottomNavToGameCenter(Activity activity) {
        changeBottomNavThemeBlack(activity);
    }

    public void switchStatusBar(int i, Activity activity) {
        switch (i) {
            case R.id.page_main_fifth:
            case R.id.page_main_first:
            case R.id.page_main_fourth:
                changeBottomNavToOther(activity);
                return;
            case R.id.page_main_second:
                changeBottomNavToLVideo(activity);
                return;
            case R.id.page_main_third:
                changeBottomNavToOther(activity);
                return;
            default:
                return;
        }
    }

    public void setLlHomeNavSecond(RelativeLayout relativeLayout) {
        this.llHomeNavSecond = relativeLayout;
    }

    public void setIvHomeNavThird(RelativeLayout relativeLayout) {
        this.ivHomeNavThird = relativeLayout;
    }

    public void setIvHomeNavFourth(RelativeLayout relativeLayout) {
        this.ivHomeNavFourth = relativeLayout;
    }
}
