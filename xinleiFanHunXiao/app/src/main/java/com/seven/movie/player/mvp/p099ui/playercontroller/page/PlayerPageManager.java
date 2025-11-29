package com.seven.movie.player.mvp.p099ui.playercontroller.page;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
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
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.C5252R;
import com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack;
import com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation;
import com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.DispatchLinearLayout;
import com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager */
/* loaded from: classes2.dex */
public class PlayerPageManager implements IPlayerPageManager, DispatchViewListener {
    static PlayerPageManager playerPageManager;
    View activityContainer;
    int contentHeight;
    FragmentProvider fragmentProvider;
    private boolean isActivity;
    boolean isEnd;
    private long mPressedTime;
    DispatchLinearLayout playerContainer;
    IPlayerSizeAnimation playerSizeAnim;
    int status;
    int statusHeight;
    IVideoViewController videoViewController;
    public final String TAG = PlayerPageManager.class.getName();
    int endHeight = 0;
    boolean isStartAnim = false;
    boolean isTouch = false;
    private List<String> lastFragments = new ArrayList();
    private List<String> lastTags = new ArrayList();

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public void onStartScroll() {
    }

    private PlayerPageManager() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public boolean isTouch() {
        return this.isTouch;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public boolean isCanReSize() {
        return this.videoViewController.isCanReSize();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public IPlayerPageManager init(IPlayerSizeAnimation iPlayerSizeAnimation, IVideoViewController iVideoViewController, DispatchLinearLayout dispatchLinearLayout, View view) {
        PlayerPageManager playerPageManager2 = playerPageManager;
        playerPageManager2.playerSizeAnim = iPlayerSizeAnimation;
        playerPageManager2.videoViewController = iVideoViewController;
        playerPageManager2.playerContainer = dispatchLinearLayout;
        playerPageManager2.activityContainer = view;
        playerPageManager2.statusHeight = iVideoViewController.provideStatusHeight(view.getContext());
        playerPageManager.contentHeight = (int) ((DeviceUtils.getScreenHeight(dispatchLinearLayout.getContext()) - playerPageManager.statusHeight) - DeviceUtils.dpToPixel(dispatchLinearLayout.getContext(), 180.0f));
        playerPageManager.playerContainer.setDispatchViewListener(this);
        return playerPageManager;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public View provideTargetView() {
        return this.videoViewController.provideTargetView();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public View providePause() {
        return this.videoViewController.providePause();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public View provideClose() {
        return this.videoViewController.provideClose();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public View provideNoVipClose() {
        return this.videoViewController.provideNoVipClose();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public View provideVipBtn() {
        return this.videoViewController.provideVipBtn();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public boolean isNoVip() {
        return this.videoViewController.isNoVip();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public void refreshPosition(int i, boolean z) {
        if (!playerPageManager.videoViewController.lockChangeSize() && i >= 30) {
            playerPageManager.videoViewController.lockProgressChange(true);
            boolean z2 = false;
            this.isEnd = false;
            if (!z) {
                this.isTouch = true;
                if (getPlayerStatus() == 1 && i > 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) playerPageManager.playerContainer.getLayoutParams();
                    layoutParams.topMargin = i;
                    playerPageManager.playerContainer.setLayoutParams(layoutParams);
                    PlayerPageManager playerPageManager2 = playerPageManager;
                    int i2 = playerPageManager2.statusHeight;
                    if (i > i2) {
                        playerPageManager2.videoViewController.showStatusView(0);
                    } else {
                        playerPageManager2.videoViewController.showStatusView(i2 - i);
                    }
                    PlayerPageManager playerPageManager3 = playerPageManager;
                    playerPageManager3.videoViewController.provideContent().setAlpha(1.0f - (i / playerPageManager3.contentHeight));
                } else if (getPlayerStatus() != 3) {
                } else {
                    if (i < this.endHeight) {
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) playerPageManager.playerContainer.getLayoutParams();
                        layoutParams2.height = playerPageManager.playerContainer.getHeight() + (this.endHeight - i);
                        layoutParams2.topMargin = i;
                        playerPageManager.playerContainer.setLayoutParams(layoutParams2);
                        int i3 = this.endHeight;
                        if (i3 - i <= 300) {
                            playerPageManager.videoViewController.updateLayoutSize((i3 - i) / 300.0f);
                        } else {
                            playerPageManager.videoViewController.updateLayoutSize(1.0f);
                        }
                        PlayerPageManager playerPageManager4 = playerPageManager;
                        playerPageManager4.videoViewController.provideContent().setAlpha(1.0f - (i / playerPageManager4.contentHeight));
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) playerPageManager.playerContainer.getLayoutParams();
                    layoutParams3.topMargin = i;
                    playerPageManager.playerContainer.setLayoutParams(layoutParams3);
                    PlayerPageManager playerPageManager5 = playerPageManager;
                    int i4 = playerPageManager5.statusHeight;
                    if (i > i4) {
                        playerPageManager5.videoViewController.showStatusView(0);
                    } else {
                        playerPageManager5.videoViewController.showStatusView(i4 - i);
                    }
                    if (i - this.endHeight > 40) {
                        z2 = true;
                    }
                    this.isEnd = z2;
                }
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.DispatchViewListener
    public void onFinishScroll(boolean z) {
        if (!playerPageManager.videoViewController.lockChangeSize() && !this.isStartAnim) {
            playerPageManager.videoViewController.lockProgressChange(false);
            this.isTouch = false;
            boolean z2 = this.playerContainer.getY() > 500.0f;
            if (getPlayerStatus() == 1) {
                if (z2) {
                    this.isStartAnim = true;
                    doMiniSize(new AnimEndCallBack() { // from class: com.seven.movie.player.mvp.ui.playercontroller.page.-$$Lambda$PlayerPageManager$5EESug3-0O3R1U0BOkuxuN8KsGc
                        @Override // com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack
                        public final void onAnimEnd() {
                            PlayerPageManager.this.lambda$onFinishScroll$0$PlayerPageManager();
                        }
                    });
                    return;
                }
                playerPageManager.videoViewController.provideContent().setAlpha(1.0f);
                final float y = playerPageManager.playerContainer.getY();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.setDuration(300L);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.page.-$$Lambda$PlayerPageManager$TgWahRcqzrGuqA4sxyt1R6ZNo34
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        PlayerPageManager.lambda$onFinishScroll$1(y, valueAnimator);
                    }
                });
                ofFloat.start();
            } else if (getPlayerStatus() == 3 && !z) {
                if (this.isEnd) {
                    closeVideo();
                    setPlayerStatus(0);
                    return;
                }
                AddressInfoq addressInfoq = new AddressInfoq();
                addressInfoq.setVodId(-1);
                getInstance().fromMiniToNormal(addressInfoq);
            }
        }
    }

    public /* synthetic */ void lambda$onFinishScroll$0$PlayerPageManager() {
        this.endHeight = (int) this.playerContainer.getY();
        this.isStartAnim = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onFinishScroll$1(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) playerPageManager.playerContainer.getLayoutParams();
        layoutParams.topMargin = (int) (floatValue * f);
        playerPageManager.playerContainer.setLayoutParams(layoutParams);
        if (f > 0.0f) {
            PlayerPageManager playerPageManager2 = playerPageManager;
            playerPageManager2.videoViewController.showStatusView((int) (playerPageManager2.statusHeight * (1.0f - floatValue)));
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public IPlayerPageManager setFragmentProvider(FragmentProvider fragmentProvider) {
        PlayerPageManager playerPageManager2 = playerPageManager;
        playerPageManager2.fragmentProvider = fragmentProvider;
        return playerPageManager2;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public int getPlayerStatus() {
        return this.status;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public IPlayerPageManager setPlayerStatus(int i) {
        PlayerPageManager playerPageManager2 = playerPageManager;
        playerPageManager2.status = i;
        return playerPageManager2;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void showAsActivity(final PagerData pagerData) {
        if (pagerData.getPageType() == 5) {
            setPlayerStatus(0);
        }
        if (getPlayerStatus() == 1) {
            this.isStartAnim = true;
            doMiniSize(new AnimEndCallBack() { // from class: com.seven.movie.player.mvp.ui.playercontroller.page.-$$Lambda$PlayerPageManager$x5zLqbjR1izoUUvUzvPe7_FlDco
                @Override // com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack
                public final void onAnimEnd() {
                    PlayerPageManager.this.lambda$showAsActivity$2$PlayerPageManager(pagerData);
                }
            });
        } else if (getPlayerStatus() == 2) {
            if (isLockLand()) {
                this.videoViewController.setLockLand(false);
            }
            EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.FULL_TO_NORMAL);
            new Handler().postDelayed(new RunnableC53441(pagerData), 500L);
        } else {
            add(pagerData);
        }
    }

    public /* synthetic */ void lambda$showAsActivity$2$PlayerPageManager(PagerData pagerData) {
        add(pagerData);
        this.endHeight = (int) this.playerContainer.getY();
        this.isStartAnim = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager$1 */
    /* loaded from: classes2.dex */
    public class RunnableC53441 implements Runnable {
        final /* synthetic */ PagerData val$pagerData;

        RunnableC53441(PagerData pagerData) {
            this.val$pagerData = pagerData;
        }

        @Override // java.lang.Runnable
        public void run() {
            PlayerPageManager playerPageManager = PlayerPageManager.this;
            playerPageManager.isStartAnim = true;
            final PagerData pagerData = this.val$pagerData;
            playerPageManager.doMiniSize(new AnimEndCallBack() { // from class: com.seven.movie.player.mvp.ui.playercontroller.page.-$$Lambda$PlayerPageManager$1$AnhcKaP7ED4x-aiDwaqPzds9Jv8
                @Override // com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack
                public final void onAnimEnd() {
                    PlayerPageManager.RunnableC53441.this.lambda$run$0$PlayerPageManager$1(pagerData);
                }
            });
        }

        public /* synthetic */ void lambda$run$0$PlayerPageManager$1(PagerData pagerData) {
            PlayerPageManager.this.add(pagerData);
            PlayerPageManager playerPageManager = PlayerPageManager.this;
            playerPageManager.endHeight = (int) playerPageManager.playerContainer.getY();
            PlayerPageManager.this.isStartAnim = false;
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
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
            List<String> list = this.lastFragments;
            if (name.equals(list.get(list.size() - 1))) {
                pagerData.setRouterName(name);
                List<String> list2 = this.lastTags;
                pagerData.setTag(list2.get(list2.size() - 1));
                EventBus.getDefault().post(pagerData, EventBusHub.BASE.ENTER_NEW_PAGE);
                return;
            }
        }
        this.lastFragments.add(fragment.getClass().getName());
        this.lastTags.add(valueOf);
        beginTransaction.setCustomAnimations(C5252R.C5253anim.public_translate_right_to_center, C5252R.C5253anim.public_translate_center_to_left, C5252R.C5253anim.public_translate_left_to_center, C5252R.C5253anim.public_translate_center_to_right).add(this.activityContainer.getId(), fragment, valueOf).addToBackStack(valueOf).commitAllowingStateLoss();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public boolean back() {
        if (this.lastTags.size() == 0) {
            return true;
        }
        List<String> list = this.lastTags;
        list.remove(list.size() - 1);
        List<String> list2 = this.lastFragments;
        list2.remove(list2.size() - 1);
        int backStackEntryCount = this.fragmentProvider.provideFragment().getBackStackEntryCount();
        PlayerManager.getInstance().setMainLVideoPage(backStackEntryCount);
        if (backStackEntryCount > 1) {
            this.fragmentProvider.provideFragment().popBackStack();
            return false;
        } else if (backStackEntryCount != 1) {
            return true;
        } else {
            if (!HFragmentMgr.getInstance().isHomePage()) {
                EventBus.getDefault().post("", EventBusHub.MAIN.BACK_TO_MAIN_NO_HOME);
            }
            this.fragmentProvider.provideFragment().popBackStack();
            View view = this.activityContainer;
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), C5252R.C5253anim.public_translate_center_to_right));
            if (this.activityContainer.getVisibility() == 0) {
                this.activityContainer.setVisibility(8);
                EventBus.getDefault().post(1, EventBusHub.MAIN.RESUME_MAIN_PAGE);
            }
            return false;
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void initEntryPlay(AddressInfoq addressInfoq) {
        this.playerSizeAnim.initEntryPlay(addressInfoq, this.videoViewController, this.playerContainer);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void doMiniSize(AnimEndCallBack animEndCallBack) {
        if (getPlayerStatus() == 1) {
            setPlayerStatus(3);
            this.playerSizeAnim.playerMiniSize(this.videoViewController, this.playerContainer, animEndCallBack);
            if (this.lastFragments.size() == 0) {
                EventBus.getDefault().post(1, EventBusHub.MAIN.PAGE_TO_PLAY_DETAIL_BACK);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void doMiniSize() {
        if (getPlayerStatus() == 1) {
            this.isStartAnim = true;
            doMiniSize(new AnimEndCallBack() { // from class: com.seven.movie.player.mvp.ui.playercontroller.page.-$$Lambda$PlayerPageManager$VPNvWMyFcnFxnWACqP3O6tG9oCs
                @Override // com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack
                public final void onAnimEnd() {
                    PlayerPageManager.this.lambda$doMiniSize$3$PlayerPageManager();
                }
            });
        }
    }

    public /* synthetic */ void lambda$doMiniSize$3$PlayerPageManager() {
        this.endHeight = (int) this.playerContainer.getY();
        this.isStartAnim = false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void fromMiniToNormal(AddressInfoq addressInfoq) {
        setPlayerStatus(1);
        this.playerSizeAnim.playerMiniToNormal(addressInfoq, this.videoViewController, this.playerContainer);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void landscapeModel() {
        if (getPlayerStatus() == 1) {
            this.videoViewController.updateLayoutSize(DeviceUtils.getScreenWidth(this.playerContainer.getContext()), DeviceUtils.getScreenHeight(this.playerContainer.getContext()));
            this.videoViewController.onFullSize();
            this.videoViewController.onViewDidDisappear();
            this.videoViewController.showStatusView(0);
            setPlayerStatus(2);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void fullToNormal() {
        setPlayerStatus(1);
        this.playerSizeAnim.fullToNormal(getPlayerStatus(), this.videoViewController);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void closeVideo() {
        if (getPlayerStatus() == 3) {
            this.playerSizeAnim.closeVideo(getPlayerStatus(), this.videoViewController, this.playerContainer);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void closePage() {
        this.playerSizeAnim.closeVideo(getPlayerStatus(), this.videoViewController, this.playerContainer);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public void onBackPressed() {
        if (isLockLand()) {
            this.videoViewController.setLockLand(false);
        }
        int playerStatus = getPlayerStatus();
        if (playerStatus == 0) {
            EventBus.getDefault().post(true, EventBusHub.STATUS_BAR_COLOR);
            if (back()) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.mPressedTime > 2000) {
                    ToastUtils.showShort("再按一次退出");
                    this.mPressedTime = currentTimeMillis;
                    return;
                }
                AppManager.getAppManager().appExit();
            }
        } else if (playerStatus == 1) {
            EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.MINI_SIZE);
        } else if (playerStatus == 2) {
            EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.FULL_TO_NORMAL);
        } else if (playerStatus == 3 && back()) {
            EventBus.getDefault().post(true, EventBusHub.REFRESH_HISTROY);
            EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public boolean isLockLand() {
        return this.videoViewController.isLockLand();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public boolean isVertical() {
        return this.videoViewController.isVertical();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.page.IPlayerPageManager
    public boolean isStartAnim() {
        return this.isStartAnim;
    }
}
