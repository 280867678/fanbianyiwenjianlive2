package com.seven.movie.mvp.p094ui.activity;

import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jess.arms.utils.ArmsUtils;
import com.lhspdzb.szxl316.R;
import com.movie.hlww.R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.live.StartupLive;
import com.seven.movie.commonres.utils.DisplayUtil;
import com.seven.movie.commonres.widget.bottomnavigationviewex.BottomNavigationViewEx;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.systemsetting.bean.NavItem;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoFragment;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragmentNew;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.mvp.ui.activity.NavViewCtl */
/* loaded from: classes14.dex */
public class NavViewCtl {
    public static final int NAV_INDEX_FIFTH = 4;
    public static final int NAV_INDEX_FIRST = 0;
    public static final int NAV_INDEX_FOURTH = 3;
    public static final int NAV_INDEX_SECOND = 1;
    public static final int NAV_INDEX_SIXTH = 5;
    public static final int NAV_INDEX_SIZE = 6;
    public static final int NAV_INDEX_THIRD = 2;
    private BottomNavigationViewEx bnveContainer;
    private View bottomContainer;
    private LinearLayout fragmentContainer;
    private Main2Activity mContext;
    private View viewNavLine;
    private int showLastIndex = 0;
    private int navMyIndex = -1;
    private int navGameCenter = -1;
    private SparseArray<NavItemView> navItemViewArray = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: private */
    public int getNavItemView(int i) {
        switch (i) {
            case R.id.page_main_fifth /* 2131298271 */:
                return 4;
            case R.id.page_main_first /* 2131298272 */:
            default:
                return 0;
            case R.id.page_main_fourth /* 2131298273 */:
                return 3;
            case R.id.page_main_second /* 2131298274 */:
                return 1;
            case R.id.page_main_sixth /* 2131298275 */:
                return 5;
            case R.id.page_main_third /* 2131298276 */:
                return 2;
        }
    }

    private String getPageTag(int i) {
        switch (i) {
            case R.id.page_main_fifth /* 2131298271 */:
                return "fifth";
            case R.id.page_main_first /* 2131298272 */:
                return "first";
            case R.id.page_main_fourth /* 2131298273 */:
                return "fourth";
            case R.id.page_main_second /* 2131298274 */:
                return "second";
            case R.id.page_main_sixth /* 2131298275 */:
                return PageNav.PAGE_TAG_SIXTH;
            case R.id.page_main_third /* 2131298276 */:
                return "third";
            default:
                return "fifth";
        }
    }

    public NavViewCtl(View view, LinearLayout linearLayout, Main2Activity main2Activity) {
        this.bottomContainer = view;
        this.fragmentContainer = linearLayout;
        this.mContext = main2Activity;
        initView();
    }

    public void canvasView() {
        ChannelInfoMgr.getInstance().getPageNavigation().initNavBean();
        initNavData();
    }

    private void initView() {
        LVideoManager.getInstance().setFullScreenPlay(DisplayUtil.isFullScreen(this.mContext));
        this.bnveContainer = (BottomNavigationViewEx) this.bottomContainer.findViewById(R.id.bnve_bottom);
        this.viewNavLine = this.bottomContainer.findViewById(R.id.view_top_line);
        addNavItem(R.id.ll_home_nav_first, R.id.iv_home_nav_first_loading, R.id.iv_home_nav_first_red, R.id.rtv_home_nav_first_vip, R.id.page_main_first, 0);
        addNavItem(R.id.ll_home_nav_second, R.id.iv_home_nav_second_loading, R.id.iv_home_nav_second_red, R.id.rtv_home_nav_second_vip, R.id.page_main_second, 1);
        addNavItem(R.id.ll_home_nav_third, R.id.iv_home_nav_third_loading, R.id.iv_home_nav_third_red, R.id.rtv_home_nav_third_vip, R.id.page_main_third, 2);
        addNavItem(R.id.ll_home_nav_fourth, R.id.iv_home_nav_fourth_loading, R.id.iv_home_nav_fourth_red, R.id.rtv_home_nav_fourth_vip, R.id.page_main_fourth, 3);
        addNavItem(R.id.ll_home_nav_five, R.id.iv_home_nav_second_five_loading, R.id.iv_home_nav_five_red, R.id.rtv_home_nav_five_vip, R.id.page_main_fifth, 4);
        addNavItem(R.id.ll_home_nav_sixth, R.id.iv_home_nav_second_sixth_loading, R.id.iv_home_nav_sixth_red, R.id.rtv_home_nav_second_vip, R.id.page_main_sixth, 5);
        initBottomNavListener();
    }

    private void addNavItem(int i, int i2, int i3, int i4, int i5, int i6) {
        this.navItemViewArray.put(i6, new NavItemView(this.bnveContainer.getMenu().findItem(i5), (RelativeLayout) this.bottomContainer.findViewById(i), (ImageView) this.bottomContainer.findViewById(i2), (ImageView) this.bottomContainer.findViewById(i3), (RoundTextView) this.bottomContainer.findViewById(i4)));
    }

    public void clearPage() {
        this.navGameCenter = -1;
        this.navMyIndex = -1;
        for (int i = 0; i < 6; i++) {
            NavItemView navItemView = this.navItemViewArray.get(i);
            navItemView.showMsgRed(false);
            navItemView.showVipSign(false);
            navItemView.setmPageNav(null);
        }
        FragmentManager supportFragmentManager = this.mContext.getSupportFragmentManager();
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        for (Fragment fragment : supportFragmentManager.getFragments()) {
            if (!(fragment instanceof HPlayerFragmentNew)) {
                beginTransaction.remove(fragment);
            }
        }
        beginTransaction.commitAllowingStateLoss();
    }

    private void initNavData() {
        clearPage();
        List<NavItem> navItems = ChannelInfoMgr.getInstance().getPageNavigation().getNavItems();
        int size = navItems.size();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            NavItem navItem = navItems.get(i);
            PageNav pageNav = new PageNav(navItem.getValue(), navItem.getName(), getPageTag(i));
            if (pageNav.getTabType() != -1 && !StringUtils.isEmpty(pageNav.getRouterFragmentTag())) {
                arrayList.add(pageNav);
            }
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            PageNav pageNav2 = (PageNav) arrayList.get(i2);
            this.navItemViewArray.get(i2).setmPageNav(pageNav2);
            if (pageNav2.getTabType() == 10) {
                this.navMyIndex = i2;
            }
            if (pageNav2.getTabType() == 4) {
                this.navGameCenter = i2;
            }
        }
        for (int i3 = 0; i3 < 6; i3++) {
            NavItemView navItemView = this.navItemViewArray.get(i3);
            if (navItemView.getmPageNav() == null) {
                navItemView.hiddenItem();
            } else {
                navItemView.showNavItem();
            }
        }
    }

    private void initBottomNavListener() {
        this.bnveContainer.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.seven.movie.mvp.ui.activity.NavViewCtl.1
            @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                NavViewCtl navViewCtl = NavViewCtl.this;
                navViewCtl.showPageId(navViewCtl.getNavItemView(menuItem.getItemId()));
                return true;
            }
        });
        this.bnveContainer.setOnNavigationItemReselectedListener(new BottomNavigationView.OnNavigationItemReselectedListener() { // from class: com.seven.movie.mvp.ui.activity.NavViewCtl.2
            @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemReselectedListener
            public void onNavigationItemReselected(@NonNull MenuItem menuItem) {
                NavViewCtl.this.showRefresh(menuItem);
                NavItemView navItemView = (NavItemView) NavViewCtl.this.navItemViewArray.get(NavViewCtl.this.getNavItemView(menuItem.getItemId()));
                if (navItemView != null && navItemView.getmPageNav() != null) {
                    int tabType = navItemView.getmPageNav().getTabType();
                    if (tabType == 1) {
                        EventBus.getDefault().post(0, EventBusHub.MAIN.SCROLL_TOP_HOME);
                    } else if (tabType == 5) {
                        EventBus.getDefault().post(0, EventBusHub.MAIN.SCROLL_TOP_UPOROMOTION);
                    } else if (tabType == 10) {
                        EventBus.getDefault().post(0, EventBusHub.MAIN.SCROLL_TOP_MY);
                    } else if (tabType == 13) {
                        EventBus.getDefault().post(0, EventBusHub.MAIN.SCROLL_TOP_COMMNITY);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRefresh(MenuItem menuItem) {
        Fragment fragment;
        PageNav pageNav = this.navItemViewArray.get(getNavItemView(menuItem.getItemId())).getmPageNav();
        if (pageNav != null && pageNav.isLVideoNav() && (fragment = pageNav.getmFragment()) != null && (fragment instanceof LVideoFragment) && ((LVideoFragment) fragment).doRefresh()) {
            this.navItemViewArray.get(getNavItemView(menuItem.getItemId())).showRefreshAnimation();
        }
    }

    public void showMegRed(boolean z) {
        int i = this.navMyIndex;
        if (i != -1) {
            this.navItemViewArray.get(i).showMsgRed(z);
        }
    }

    public void showGameCenterVipSign(boolean z) {
        int i = this.navGameCenter;
        if (i != -1) {
            this.navItemViewArray.get(i).showVipSign(z);
        }
    }

    public void showPopNotice() {
        if (this.showLastIndex == 0) {
            NoticePopManager.getInstance().setHasNewGroupPop(true);
            NoticePopManager.getInstance().nextNewGroupPop(this.mContext);
        }
    }

    public void showDynamicNav(boolean z, boolean z2) {
        int i;
        if (z2) {
            initNavData();
        }
        if (!z || (i = this.navMyIndex) == -1) {
            showPageId(0);
        } else {
            showPageId(i);
        }
    }

    public void showDynamicNav(boolean z) {
        int i;
        if (!z || (i = this.navMyIndex) == -1) {
            showPageId(0);
        } else {
            showPageId(i);
        }
    }

    public void showPageToMenuId(int i) {
        showPageId(getNavItemView(i));
    }

    public void showPageNavId(int i) {
        int size = this.navItemViewArray.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.navItemViewArray.get(i2).getmPageNav().getTabType() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            showPageId(i2);
        }
    }

    public void showPageId(int i) {
        NavItemView navItemView = this.navItemViewArray.get(i);
        if (navItemView != null && navItemView.getmPageNav() != null) {
            checkPageId(i);
            ChannelInfoMgr.getInstance().getPageNavigation().setCurSelectedPageId(navItemView.getmPageNav().getTabType());
            switchStatusBar(navItemView.getmPageNav().getTabType());
            FragmentManager supportFragmentManager = this.mContext.getSupportFragmentManager();
            hiddenPage(supportFragmentManager);
            NavItemView navItemView2 = this.navItemViewArray.get(this.showLastIndex);
            if (!(navItemView2 == null || navItemView2.getmPageNav() == null || !navItemView2.getmPageNav().isLVideoNav())) {
                this.navItemViewArray.get(this.showLastIndex).hiddenHomeRefreshAnimation();
            }
            navItemView.showPage(supportFragmentManager);
            this.showLastIndex = i;
        }
    }

    private void hiddenPage(FragmentManager fragmentManager) {
        Fragment fragment;
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        for (int i = 0; i < 6; i++) {
            NavItemView navItemView = this.navItemViewArray.get(i);
            if (!(navItemView == null || navItemView.getmPageNav() == null || (fragment = navItemView.getmPageNav().getmFragment()) == null || !fragment.isVisible())) {
                fragment.onPause();
                beginTransaction.hide(fragment);
            }
        }
        beginTransaction.commitAllowingStateLoss();
    }

    private void checkPageId(int i) {
        if (i == 0) {
            NoticePopManager.getInstance().nextNewGroupPop(this.mContext);
        }
        NavItemView navItemView = this.navItemViewArray.get(i);
        if (!(navItemView == null || navItemView.getmPageNav() == null || !navItemView.getmPageNav().isPromotionNav())) {
            new CUPromote(1).record();
        }
        NavItemView navItemView2 = this.navItemViewArray.get(i);
        if (!(navItemView2 == null || navItemView2.getmPageNav() == null || !navItemView2.getmPageNav().isNewerHomeNav())) {
            EventBus.getDefault().post("page_select", EventBusHub.HOME.PAGE_SELECT);
        }
        NavItemView navItemView3 = this.navItemViewArray.get(i);
        if (navItemView3 != null && navItemView3.getmPageNav() != null && navItemView3.getmPageNav().isLiveNav() && !StartupLive.INSTANCE.isStartupLive()) {
            ToastUtils.showLong("正在努力启动直播中...");
        }
        NavItemView navItemView4 = this.navItemViewArray.get(this.showLastIndex);
        if (!(navItemView4 == null || navItemView4.getmPageNav() == null || !navItemView4.getmPageNav().isLVideoNav())) {
            PlayerManager.getInstance().onRelease();
        }
        EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
    }

    private void changeBottomNavThemeBlack() {
        this.bnveContainer.setBackgroundColor(ArmsUtils.getColor(this.mContext, (int) R.color.lv_background));
        this.viewNavLine.setVisibility(4);
    }

    private void changeBottomNavThemeWhite() {
        this.bnveContainer.setBackgroundColor(ArmsUtils.getColor(this.mContext, (int) R.color.white));
        this.viewNavLine.setVisibility(0);
    }

    private void changeBottomNavToOther() {
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.fragmentContainer.setPadding(0, 0, 0, ArmsUtils.dip2px(this.mContext, 50.0f));
        }
        changeBottomNavThemeWhite();
    }

    private void changeBottomNavToLVideo() {
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.fragmentContainer.setPadding(0, 0, 0, 0);
            this.bnveContainer.setBackgroundColor(ArmsUtils.getColor(this.mContext, (int) R.color.white_transparent_0));
            this.viewNavLine.setVisibility(4);
            return;
        }
        changeBottomNavThemeBlack();
    }

    public void switchStatusBar(int i) {
        if (i == 3 || i == 11) {
            changeBottomNavToLVideo();
        } else {
            changeBottomNavToOther();
        }
    }
}
