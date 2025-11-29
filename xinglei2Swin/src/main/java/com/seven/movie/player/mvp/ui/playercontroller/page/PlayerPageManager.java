package com.seven.movie.player.mvp.ui.playercontroller.page;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout.LayoutParams;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.model.VideoExtraInfo;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.BASE;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.playercontroller.AnimEndCallBack;
import com.seven.movie.player.mvp.ui.playercontroller.IPlayerSizeAnimation;
import com.seven.movie.player.mvp.ui.playercontroller.IVideoViewController;
import com.seven.movie.player.mvp.ui.widget.player.DispatchLinearLayout;
import com.seven.movie.player.mvp.ui.widget.player.DispatchViewListener;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.simple.eventbus.EventBus;

public class PlayerPageManager implements IPlayerPageManager, DispatchViewListener {
    static PlayerPageManager playerPageManager;
    public final String TAG = PlayerPageManager.class.getName();
    View activityContainer;
    int contentHeight;
    int endHeight = 0;
    FragmentProvider fragmentProvider;
    private boolean isActivity;
    boolean isEnd;
    boolean isStartAnim = false;
    boolean isTouch = false;
    private List<String> lastFragments = new ArrayList();
    private List<String> lastTags = new ArrayList();
    private long mPressedTime;
    DispatchLinearLayout playerContainer;
    IPlayerSizeAnimation playerSizeAnim;
    int status;
    int statusHeight;
    IVideoViewController videoViewController;

    public void onStartScroll() {
    }

    private PlayerPageManager() {
    }

    public boolean isTouch() {
        return this.isTouch;
    }

    public boolean isCanReSize() {
        return this.videoViewController.isCanReSize();
    }

    public void changeUrl(AddressInfoq addressInfoq) {
        IVideoViewController iVideoViewController = this.videoViewController;
        if (iVideoViewController != null) {
            iVideoViewController.onStartPlay(addressInfoq);
        }
    }

    public boolean isActivity() {
        return this.isActivity;
    }

    public void useActivity() {
        this.isActivity = true;
    }

    public void notUseActivity() {
        this.isActivity = false;
    }

    public void setExtraInfo(VideoExtraInfo videoExtraInfo) {
        IVideoViewController iVideoViewController = this.videoViewController;
        if (iVideoViewController != null) {
            iVideoViewController.setExtraInfo(videoExtraInfo);
        }
    }

    public static PlayerPageManager getInstance() {
        if (playerPageManager == null) {
            playerPageManager = new PlayerPageManager();
        }
        return playerPageManager;
    }

    public IPlayerPageManager init(IPlayerSizeAnimation iPlayerSizeAnimation, IVideoViewController iVideoViewController, DispatchLinearLayout dispatchLinearLayout, View view) {
        PlayerPageManager playerPageManager = playerPageManager;
        playerPageManager.playerSizeAnim = iPlayerSizeAnimation;
        playerPageManager.videoViewController = iVideoViewController;
        playerPageManager.playerContainer = dispatchLinearLayout;
        playerPageManager.activityContainer = view;
        playerPageManager.statusHeight = iVideoViewController.provideStatusHeight(view.getContext());
        playerPageManager.contentHeight = (int) ((DeviceUtils.getScreenHeight(dispatchLinearLayout.getContext()) - ((float) playerPageManager.statusHeight)) - DeviceUtils.dpToPixel(dispatchLinearLayout.getContext(), 180.0f));
        playerPageManager.playerContainer.setDispatchViewListener(this);
        return playerPageManager;
    }

    public View provideTargetView() {
        return this.videoViewController.provideTargetView();
    }

    public View providePause() {
        return this.videoViewController.providePause();
    }

    public View provideClose() {
        return this.videoViewController.provideClose();
    }

    public View provideNoVipClose() {
        return this.videoViewController.provideNoVipClose();
    }

    public View provideVipBtn() {
        return this.videoViewController.provideVipBtn();
    }

    public boolean isNoVip() {
        return this.videoViewController.isNoVip();
    }

    public void refreshPosition(int i, boolean z) {
        if (!playerPageManager.videoViewController.lockChangeSize() && i >= 30) {
            playerPageManager.videoViewController.lockProgressChange(true);
            boolean z2 = false;
            this.isEnd = false;
            if (!z) {
                this.isTouch = true;
                LayoutParams layoutParams;
                if (getPlayerStatus() && i > 0) {
                    layoutParams = (LayoutParams) playerPageManager.playerContainer.getLayoutParams();
                    layoutParams.topMargin = i;
                    playerPageManager.playerContainer.setLayoutParams(layoutParams);
                    z = playerPageManager;
                    int i2 = z.statusHeight;
                    if (i > i2) {
                        z.videoViewController.showStatusView(0);
                    } else {
                        z.videoViewController.showStatusView(i2 - i);
                    }
                    i = (float) i;
                    z = playerPageManager;
                    z.videoViewController.provideContent().setAlpha(1.0f - (i / ((float) z.contentHeight)));
                } else if (getPlayerStatus()) {
                    if (i < this.endHeight) {
                        layoutParams = (LayoutParams) playerPageManager.playerContainer.getLayoutParams();
                        layoutParams.height = playerPageManager.playerContainer.getHeight() + (this.endHeight - i);
                        layoutParams.topMargin = i;
                        playerPageManager.playerContainer.setLayoutParams(layoutParams);
                        z = this.endHeight;
                        if (z - i <= 300) {
                            playerPageManager.videoViewController.updateLayoutSize(((float) (z - i)) / true);
                        } else {
                            playerPageManager.videoViewController.updateLayoutSize(1.0f);
                        }
                        i = (float) i;
                        z = playerPageManager;
                        z.videoViewController.provideContent().setAlpha(1.0f - (i / ((float) z.contentHeight)));
                    } else {
                        layoutParams = (LayoutParams) playerPageManager.playerContainer.getLayoutParams();
                        layoutParams.topMargin = i;
                        playerPageManager.playerContainer.setLayoutParams(layoutParams);
                        z = playerPageManager;
                        int i3 = z.statusHeight;
                        if (i > i3) {
                            z.videoViewController.showStatusView(0);
                        } else {
                            z.videoViewController.showStatusView(i3 - i);
                        }
                        if (i - this.endHeight > true) {
                            z2 = true;
                        }
                        this.isEnd = z2;
                    }
                }
            }
        }
    }

    public void onFinishScroll(boolean z) {
        if (!playerPageManager.videoViewController.lockChangeSize() && !this.isStartAnim) {
            playerPageManager.videoViewController.lockProgressChange(false);
            this.isTouch = false;
            Object obj = this.playerContainer.getY() > 500.0f ? 1 : null;
            if (getPlayerStatus() == 1) {
                if (obj != null) {
                    this.isStartAnim = true;
                    doMiniSize(new -$$Lambda$PlayerPageManager$5EESug3-0O3R1U0BOkuxuN8KsGc());
                } else {
                    playerPageManager.videoViewController.provideContent().setAlpha(1.0f);
                    z = playerPageManager.playerContainer.getY();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
                    ofFloat.setDuration(300);
                    ofFloat.addUpdateListener(new -$$Lambda$PlayerPageManager$TgWahRcqzrGuqA4sxyt1R6ZNo34(z));
                    ofFloat.start();
                }
            } else if (getPlayerStatus() == 3 && !z) {
                if (this.isEnd) {
                    closeVideo();
                    setPlayerStatus(0);
                } else {
                    z = new AddressInfoq();
                    z.setVodId(-1);
                    getInstance().fromMiniToNormal(z);
                }
            }
        }
    }

    public /* synthetic */ void lambda$onFinishScroll$0$PlayerPageManager() {
        this.endHeight = (int) this.playerContainer.getY();
        this.isStartAnim = false;
    }

    static /* synthetic */ void lambda$onFinishScroll$1(float f, ValueAnimator valueAnimator) {
        valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        LayoutParams layoutParams = (LayoutParams) playerPageManager.playerContainer.getLayoutParams();
        layoutParams.topMargin = (int) (valueAnimator * f);
        playerPageManager.playerContainer.setLayoutParams(layoutParams);
        if (f > 0.0f) {
            f = playerPageManager;
            f.videoViewController.showStatusView((int) (((float) f.statusHeight) * (1.0f - valueAnimator)));
        }
    }

    public IPlayerPageManager setFragmentProvider(FragmentProvider fragmentProvider) {
        IPlayerPageManager iPlayerPageManager = playerPageManager;
        iPlayerPageManager.fragmentProvider = fragmentProvider;
        return iPlayerPageManager;
    }

    public int getPlayerStatus() {
        return this.status;
    }

    public IPlayerPageManager setPlayerStatus(int i) {
        IPlayerPageManager iPlayerPageManager = playerPageManager;
        iPlayerPageManager.status = i;
        return iPlayerPageManager;
    }

    public void showAsActivity(final PagerData pagerData) {
        if (pagerData.getPageType() == 5) {
            setPlayerStatus(0);
        }
        if (getPlayerStatus() == 1) {
            this.isStartAnim = true;
            doMiniSize(new -$$Lambda$PlayerPageManager$x5zLqbjR1izoUUvUzvPe7_FlDco(this, pagerData));
        } else if (getPlayerStatus() == 2) {
            if (isLockLand()) {
                this.videoViewController.setLockLand(false);
            }
            EventBus.getDefault().post("", PLAY_SCREEN.FULL_TO_NORMAL);
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    PlayerPageManager playerPageManager = PlayerPageManager.this;
                    playerPageManager.isStartAnim = true;
                    playerPageManager.doMiniSize(new -$$Lambda$PlayerPageManager$1$AnhcKaP7ED4x-aiDwaqPzds9Jv8(this, pagerData));
                }

                public /* synthetic */ void lambda$run$0$PlayerPageManager$1(PagerData pagerData) {
                    PlayerPageManager.this.add(pagerData);
                    pagerData = PlayerPageManager.this;
                    pagerData.endHeight = (int) pagerData.playerContainer.getY();
                    PlayerPageManager.this.isStartAnim = false;
                }
            }, 500);
        } else {
            add(pagerData);
        }
    }

    public /* synthetic */ void lambda$showAsActivity$2$PlayerPageManager(PagerData pagerData) {
        add(pagerData);
        this.endHeight = (int) this.playerContainer.getY();
        this.isStartAnim = null;
    }

    public void add(PagerData pagerData) {
        Fragment fragment = (Fragment) ARouter.getInstance().build(pagerData.getRouterName()).navigation();
        fragment.setArguments(pagerData.getBundle());
        this.activityContainer.setVisibility(0);
        String valueOf = String.valueOf(new Date().getTime());
        FragmentTransaction beginTransaction = this.fragmentProvider.provideFragment().beginTransaction();
        int backStackEntryCount = this.fragmentProvider.provideFragment().getBackStackEntryCount();
        PlayerManager.getInstance().setMainLVideoPage(backStackEntryCount);
        if (backStackEntryCount > 0 && this.lastFragments.size() > 0 && this.lastTags.size() > 0) {
            String name = fragment.getClass().getName();
            List list = this.lastFragments;
            if (name.equals(list.get(list.size() - 1))) {
                pagerData.setRouterName(name);
                List list2 = this.lastTags;
                pagerData.setTag((String) list2.get(list2.size() - 1));
                EventBus.getDefault().post(pagerData, BASE.ENTER_NEW_PAGE);
                return;
            }
        }
        this.lastFragments.add(fragment.getClass().getName());
        this.lastTags.add(valueOf);
        beginTransaction.setCustomAnimations(R.anim.public_translate_right_to_center, R.anim.public_translate_center_to_left, R.anim.public_translate_left_to_center, R.anim.public_translate_center_to_right).add(this.activityContainer.getId(), fragment, valueOf).addToBackStack(valueOf).commitAllowingStateLoss();
    }

    public boolean back() {
        if (this.lastTags.size() == 0) {
            return true;
        }
        List list = this.lastTags;
        list.remove(list.size() - 1);
        list = this.lastFragments;
        list.remove(list.size() - 1);
        int backStackEntryCount = this.fragmentProvider.provideFragment().getBackStackEntryCount();
        PlayerManager.getInstance().setMainLVideoPage(backStackEntryCount);
        if (backStackEntryCount > 1) {
            this.fragmentProvider.provideFragment().popBackStack();
            return false;
        } else if (backStackEntryCount != 1) {
            return true;
        } else {
            if (!HFragmentMgr.getInstance().isHomePage()) {
                EventBus.getDefault().post("", MAIN.BACK_TO_MAIN_NO_HOME);
            }
            this.fragmentProvider.provideFragment().popBackStack();
            View view = this.activityContainer;
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.public_translate_center_to_right));
            if (this.activityContainer.getVisibility() == 0) {
                this.activityContainer.setVisibility(8);
                EventBus.getDefault().post(Integer.valueOf(1), MAIN.RESUME_MAIN_PAGE);
            }
            return false;
        }
    }

    public void initEntryPlay(AddressInfoq addressInfoq) {
        this.playerSizeAnim.initEntryPlay(addressInfoq, this.videoViewController, this.playerContainer);
    }

    public void doMiniSize(AnimEndCallBack animEndCallBack) {
        if (getPlayerStatus() == 1) {
            setPlayerStatus(3);
            this.playerSizeAnim.playerMiniSize(this.videoViewController, this.playerContainer, animEndCallBack);
            if (this.lastFragments.size() == null) {
                EventBus.getDefault().post(Integer.valueOf(1), MAIN.PAGE_TO_PLAY_DETAIL_BACK);
            }
        }
    }

    public void doMiniSize() {
        if (getPlayerStatus() == 1) {
            this.isStartAnim = true;
            doMiniSize(new -$$Lambda$PlayerPageManager$VPNvWMyFcnFxnWACqP3O6tG9oCs());
        }
    }

    public /* synthetic */ void lambda$doMiniSize$3$PlayerPageManager() {
        this.endHeight = (int) this.playerContainer.getY();
        this.isStartAnim = false;
    }

    public void fromMiniToNormal(AddressInfoq addressInfoq) {
        setPlayerStatus(1);
        this.playerSizeAnim.playerMiniToNormal(addressInfoq, this.videoViewController, this.playerContainer);
    }

    public void landscapeModel() {
        if (getPlayerStatus() == 1) {
            this.videoViewController.updateLayoutSize(DeviceUtils.getScreenWidth(this.playerContainer.getContext()), DeviceUtils.getScreenHeight(this.playerContainer.getContext()));
            this.videoViewController.onFullSize();
            this.videoViewController.onViewDidDisappear();
            this.videoViewController.showStatusView(0);
            setPlayerStatus(2);
        }
    }

    public void portraitModel() {
        if (getPlayerStatus() == 2 || getPlayerStatus() == 3 || getPlayerStatus() == 1) {
            this.videoViewController.updateLayoutSize(DeviceUtils.getScreenWidth(this.playerContainer.getContext()), (DeviceUtils.getScreenWidth(this.playerContainer.getContext()) * 9.0f) / 16.0f);
            IVideoViewController iVideoViewController = this.videoViewController;
            iVideoViewController.showStatusView(iVideoViewController.provideStatusHeight(this.playerContainer.getContext()));
            this.videoViewController.onViewWillAppear();
            this.videoViewController.onNormalSize();
            setPlayerStatus(1);
        }
    }

    public void fullToNormal() {
        setPlayerStatus(1);
        this.playerSizeAnim.fullToNormal(getPlayerStatus(), this.videoViewController);
    }

    public void closeVideo() {
        if (getPlayerStatus() == 3) {
            this.playerSizeAnim.closeVideo(getPlayerStatus(), this.videoViewController, this.playerContainer);
        }
    }

    public void closePage() {
        this.playerSizeAnim.closeVideo(getPlayerStatus(), this.videoViewController, this.playerContainer);
    }

    public void onBackPressed() {
        if (isLockLand()) {
            this.videoViewController.setLockLand(false);
        }
        int playerStatus = getPlayerStatus();
        if (playerStatus != 0) {
            String str = "";
            if (playerStatus == 1) {
                EventBus.getDefault().post(str, PLAY_SCREEN.MINI_SIZE);
            } else if (playerStatus == 2) {
                EventBus.getDefault().post(str, PLAY_SCREEN.FULL_TO_NORMAL);
            } else if (playerStatus == 3) {
                if (back()) {
                    EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_HISTROY);
                    EventBus.getDefault().post(str, PLAY_SCREEN.CLOSE_VIDEO);
                }
            }
        } else {
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.STATUS_BAR_COLOR);
            if (back()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.mPressedTime > 2000) {
                    ToastUtils.showShort("再按一次退出");
                    this.mPressedTime = currentTimeMillis;
                } else {
                    AppManager.getAppManager().appExit();
                }
            }
        }
    }

    public boolean isLockLand() {
        return this.videoViewController.isLockLand();
    }

    public boolean isVertical() {
        return this.videoViewController.isVertical();
    }

    public boolean isStartAnim() {
        return this.isStartAnim;
    }
}
