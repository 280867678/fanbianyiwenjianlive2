package com.one.tomato.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.db.AdPage;
import com.one.tomato.entity.event.AdFinishEvent;
import com.one.tomato.entity.event.PostTabStatusChange;
import com.one.tomato.entity.event.VideoTabStatusChange;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment;
import com.one.tomato.mvp.ui.mine.view.MineTabFragment;
import com.one.tomato.mvp.ui.papa.view.NewPaPaHomeFragment;
import com.one.tomato.mvp.ui.post.utils.PostUtils;
import com.one.tomato.mvp.ui.post.view.NewPostTabFragment;
import com.one.tomato.net.ResponseObserver;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.TimerTaskUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.UpdateManager;
import com.one.tomato.utils.ad.AdUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.tomatolive.library.ui.fragment.LiveHomeFragment;
import java.util.ArrayList;
import org.json.JSONObject;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.Event;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_main_tab)
/* loaded from: classes3.dex */
public class MainTabActivity extends BaseActivity implements ResponseObserver {
    @ViewInject(R.id.ad_img)
    private ImageView ad_img;
    @ViewInject(R.id.cl_ad)
    private ConstraintLayout cl_ad;
    private GameTypeScrollTabFragment gameSpreadFragment;
    @ViewInject(R.id.iv_find)
    private ImageView iv_find;
    @ViewInject(R.id.iv_game)
    private ImageView iv_game;
    @ViewInject(R.id.iv_live)
    private ImageView iv_live;
    @ViewInject(R.id.iv_mine)
    private ImageView iv_mine;
    @ViewInject(R.id.iv_tomato)
    private ImageView iv_tomato;
    private Fragment liveTabFragment;
    @ViewInject(R.id.main_red_point)
    private View main_red_point;
    private MineTabFragment mineTabFragment;
    private NewPaPaHomeFragment paPaHomeFragment;
    private NewPostTabFragment postTabFragment;
    private Animation tabAnimation;
    @ViewInject(R.id.tv_count_down)
    private TextView tv_count_down;
    @ViewInject(R.id.tv_find)
    private TextView tv_find;
    @ViewInject(R.id.tv_game)
    private TextView tv_game;
    @ViewInject(R.id.tv_live)
    private TextView tv_live;
    @ViewInject(R.id.tv_mine)
    private TextView tv_mine;
    @ViewInject(R.id.tv_tomato)
    private TextView tv_tomato;
    private int tabItem = 0;
    private int checkedTab = -1;
    private boolean exitApp = false;
    private boolean isRefreshLive = false;
    private AdPage page = new AdPage();
    private AdUtil adUtil = new AdUtil(this);

    public static void startActivity(Context context, int i) {
        Intent intent = new Intent();
        intent.setClass(context, MainTabActivity.class);
        intent.putExtra("tabItem", i);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!(getIntent() == null || getIntent().getExtras() == null)) {
            this.tabItem = getIntent().getExtras().getInt("tabItem");
        }
        registerReceiver();
        configNewYear();
        selectTab(this.tabItem);
        if (!initAD()) {
            lateInitData();
        }
    }

    private void configNewYear() {
        int newYearFlag = AppUtil.newYearFlag();
        if (newYearFlag == 1) {
            this.iv_tomato.setImageResource(R.drawable.new_year_select_main_tab_home1);
            this.iv_game.setImageResource(R.drawable.new_year_select_main_tab_game1);
            this.iv_live.setImageResource(R.drawable.new_year_select_main_tab_live1);
            this.iv_find.setImageResource(R.drawable.new_year_select_main_tab_papa1);
            this.iv_mine.setImageResource(R.drawable.new_year_select_main_tab_mine1);
        } else if (newYearFlag != 2) {
            this.iv_tomato.setImageResource(R.drawable.select_main_tab_home);
            this.iv_game.setImageResource(R.drawable.select_main_tab_game);
            this.iv_live.setImageResource(R.drawable.select_main_tab_live);
            this.iv_find.setImageResource(R.drawable.select_main_tab_papa);
            this.iv_mine.setImageResource(R.drawable.select_main_tab_mine);
        } else {
            this.iv_tomato.setImageResource(R.drawable.new_year_select_main_tab_home2);
            this.iv_game.setImageResource(R.drawable.new_year_select_main_tab_game2);
            this.iv_live.setImageResource(R.drawable.new_year_select_main_tab_live2);
            this.iv_find.setImageResource(R.drawable.new_year_select_main_tab_papa2);
            this.iv_mine.setImageResource(R.drawable.new_year_select_main_tab_mine2);
        }
    }

    private void lateInitData() {
        UpdateManager.getUpdateManager().checkAppUpdate(this, false);
        queryMyMessage();
    }

    @Event({R.id.ll_tomato, R.id.rl_game, R.id.ll_live, R.id.ll_find, R.id.ll_mine, R.id.cl_ad, R.id.tv_count_down})
    private void onClick(View view) {
        switch (view.getId()) {
            case R.id.cl_ad /* 2131296506 */:
                clickAD();
                return;
            case R.id.ll_find /* 2131297643 */:
                selectTab(3);
                return;
            case R.id.ll_live /* 2131297679 */:
                selectTab(2);
                return;
            case R.id.ll_mine /* 2131297691 */:
                this.main_red_point.setVisibility(8);
                selectTab(4);
                return;
            case R.id.ll_tomato /* 2131297784 */:
                selectTab(0);
                return;
            case R.id.rl_game /* 2131298195 */:
                selectTab(1);
                return;
            case R.id.tv_count_down /* 2131298990 */:
                finishAD();
                return;
            default:
                return;
        }
    }

    public void selectTab(int i) {
        int i2 = this.checkedTab;
        if (i2 == i) {
            if (i2 == 0) {
                PostTabStatusChange postTabStatusChange = new PostTabStatusChange();
                postTabStatusChange.refresh = true;
                RxBus.getDefault().post(postTabStatusChange);
            }
            if (this.checkedTab == 3) {
                VideoTabStatusChange videoTabStatusChange = new VideoTabStatusChange();
                videoTabStatusChange.refresh = true;
                RxBus.getDefault().post(videoTabStatusChange);
            }
            changeTabStatus(i);
            return;
        }
        hideAllFragment();
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        changeTabStatus(i);
        if (i == 0) {
            NewPostTabFragment newPostTabFragment = this.postTabFragment;
            if (newPostTabFragment == null) {
                this.postTabFragment = new NewPostTabFragment();
                beginTransaction.add(R.id.fl_content, this.postTabFragment);
            } else {
                beginTransaction.show(newPostTabFragment);
            }
        } else if (i == 1) {
            GameTypeScrollTabFragment gameTypeScrollTabFragment = this.gameSpreadFragment;
            if (gameTypeScrollTabFragment == null) {
                this.gameSpreadFragment = new GameTypeScrollTabFragment();
                beginTransaction.add(R.id.fl_content, this.gameSpreadFragment);
            } else {
                beginTransaction.show(gameTypeScrollTabFragment);
            }
        } else if (i == 2) {
            Fragment fragment = this.liveTabFragment;
            if (fragment == null) {
                this.liveTabFragment = LiveHomeFragment.newInstance();
                beginTransaction.add(R.id.fl_content, this.liveTabFragment);
                TomatoLiveSDKUtils.getSingleton().updateServerUrl();
                TomatoLiveSDKUtils.getSingleton().initAnim();
                TomatoLiveSDKUtils.getSingleton().loadOperationActivityDialog(this);
            } else {
                beginTransaction.show(fragment);
            }
        } else if (i == 3) {
            NewPaPaHomeFragment newPaPaHomeFragment = this.paPaHomeFragment;
            if (newPaPaHomeFragment == null) {
                this.paPaHomeFragment = new NewPaPaHomeFragment();
                beginTransaction.add(R.id.fl_content, this.paPaHomeFragment);
            } else {
                beginTransaction.show(newPaPaHomeFragment);
            }
        } else if (i == 4) {
            MineTabFragment mineTabFragment = this.mineTabFragment;
            if (mineTabFragment == null) {
                this.mineTabFragment = new MineTabFragment();
                beginTransaction.add(R.id.fl_content, this.mineTabFragment);
            } else {
                beginTransaction.show(mineTabFragment);
            }
        }
        beginTransaction.commitAllowingStateLoss();
        this.checkedTab = i;
    }

    private void changeTabStatus(int i) {
        clearTabStatus();
        if (this.tabAnimation == null) {
            this.tabAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.main_tab);
        }
        if (i == 0) {
            this.iv_tomato.setSelected(true);
            this.iv_tomato.startAnimation(this.tabAnimation);
            this.tv_tomato.setTextColor(getResources().getColor(R.color.colorHomeTabText));
        } else if (i == 1) {
            this.iv_game.setSelected(true);
            this.iv_game.startAnimation(this.tabAnimation);
            this.tv_game.setTextColor(getResources().getColor(R.color.colorHomeTabText));
        } else if (i == 2) {
            this.iv_live.setSelected(true);
            this.iv_live.startAnimation(this.tabAnimation);
            this.tv_live.setTextColor(getResources().getColor(R.color.colorHomeTabText));
        } else if (i == 3) {
            this.iv_find.setSelected(true);
            this.iv_find.startAnimation(this.tabAnimation);
            this.tv_find.setTextColor(getResources().getColor(R.color.colorHomeTabText));
        } else if (i == 4) {
            this.iv_mine.setSelected(true);
            this.iv_mine.startAnimation(this.tabAnimation);
            this.tv_mine.setTextColor(getResources().getColor(R.color.colorHomeTabText));
        }
    }

    private void clearTabStatus() {
        this.iv_tomato.setSelected(false);
        this.tv_tomato.setTextColor(getResources().getColor(R.color.main_tab_text_color));
        this.iv_game.setSelected(false);
        this.tv_game.setTextColor(getResources().getColor(R.color.main_tab_text_color));
        this.iv_live.setSelected(false);
        this.tv_live.setTextColor(getResources().getColor(R.color.main_tab_text_color));
        this.iv_find.setSelected(false);
        this.tv_find.setTextColor(getResources().getColor(R.color.main_tab_text_color));
        this.iv_mine.setSelected(false);
        this.tv_mine.setTextColor(getResources().getColor(R.color.main_tab_text_color));
    }

    private void hideAllFragment() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        NewPostTabFragment newPostTabFragment = this.postTabFragment;
        if (newPostTabFragment != null && newPostTabFragment.isVisible()) {
            beginTransaction.hide(this.postTabFragment);
        }
        GameTypeScrollTabFragment gameTypeScrollTabFragment = this.gameSpreadFragment;
        if (gameTypeScrollTabFragment != null && gameTypeScrollTabFragment.isVisible()) {
            beginTransaction.hide(this.gameSpreadFragment);
        }
        Fragment fragment = this.liveTabFragment;
        if (fragment != null && fragment.isVisible()) {
            beginTransaction.hide(this.liveTabFragment);
        }
        NewPaPaHomeFragment newPaPaHomeFragment = this.paPaHomeFragment;
        if (newPaPaHomeFragment != null && newPaPaHomeFragment.isVisible()) {
            beginTransaction.hide(this.paPaHomeFragment);
        }
        MineTabFragment mineTabFragment = this.mineTabFragment;
        if (mineTabFragment != null && mineTabFragment.isVisible()) {
            beginTransaction.hide(this.mineTabFragment);
        }
        beginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i != 20) {
                if (i == 30) {
                    NewPaPaHomeFragment newPaPaHomeFragment = this.paPaHomeFragment;
                    if (newPaPaHomeFragment != null && newPaPaHomeFragment.isVisible() && !this.paPaHomeFragment.isHidden()) {
                        this.paPaHomeFragment.onActivityResult(i, i2, intent);
                        return;
                    }
                    return;
                } else if (i != 188) {
                    return;
                }
            }
            this.postTabFragment.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.one.tomato.base.BaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginSuccess() {
        super.onLoginSuccess();
        this.isRefreshLive = true;
    }

    @Override // com.one.tomato.base.BaseActivity, com.one.tomato.net.LoginResponseObserver
    public void onLoginCancel() {
        super.onLoginCancel();
        this.isRefreshLive = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Fragment fragment;
        super.onResume();
        if (this.isRefreshLive && (fragment = this.liveTabFragment) != null && !fragment.isHidden()) {
            if (this.checkedTab == 2) {
                selectTab(2);
            }
            this.isRefreshLive = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TimerTaskUtil.getInstance().onStop();
        unregisterReceiver();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!PostUtils.INSTANCE.notifyBackObserver(true)) {
            if (this.exitApp) {
                AppManager.getAppManager().exitApp();
                return;
            }
            ToastUtil.showCenterToast((int) R.string.app_exit);
            this.exitApp = true;
            DataUploadUtil.uploadUseTime();
            TimerTaskUtil.getInstance().onStart(2, new TimerTaskUtil.TimeTask() { // from class: com.one.tomato.ui.MainTabActivity.1
                @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
                public void position(int i) {
                }

                @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
                public void stop() {
                    MainTabActivity.this.exitApp = false;
                }
            });
        }
    }

    private void queryMyMessage() {
        ApiImplService.Companion.getApiImplService().queryMyMessage(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<String>() { // from class: com.one.tomato.ui.MainTabActivity.2
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(String str) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int i = jSONObject.getInt("1");
                        int i2 = jSONObject.getInt("2");
                        int i3 = jSONObject.getInt("4");
                        int i4 = jSONObject.getInt("6");
                        int i5 = jSONObject.getInt("8");
                        int i6 = jSONObject.getInt("9");
                        int i7 = i + i2 + i3 + i4 + i5 + i6 + jSONObject.getInt("10") + jSONObject.getInt("3");
                        if (i7 != 0) {
                            BaseApplication.getApplication();
                            BaseApplication.setIsMyMessageHave(i7);
                            MainTabActivity.this.main_red_point.setVisibility(0);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    private boolean initAD() {
        String str;
        ArrayList<AdPage> adPage = DBUtil.getAdPage(Ad.TYPE_START);
        if (adPage == null || adPage.isEmpty()) {
            return false;
        }
        this.cl_ad.setVisibility(0);
        this.page = adPage.get(0);
        if (this.page.getWeight() > 0) {
            this.page = adPage.get(AdUtil.getListIndexByWeight(adPage));
        } else {
            int i = PreferencesUtil.getInstance().getInt("start_ad_index");
            if (i >= adPage.size()) {
                i = 0;
            }
            this.page = adPage.get(i);
            PreferencesUtil.getInstance().putInt("start_ad_index", i + 1);
        }
        int adTime = this.page.getAdTime();
        if (adTime == 0) {
            adTime = 3;
        }
        this.tv_count_down.setVisibility(0);
        TextView textView = this.tv_count_down;
        textView.setText(adTime + "s");
        TimerTaskUtil.getInstance().onStart(adTime, new TimerTaskUtil.TimeTask() { // from class: com.one.tomato.ui.MainTabActivity.3
            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void position(int i2) {
                TextView textView2 = MainTabActivity.this.tv_count_down;
                textView2.setText(i2 + "s");
                MainTabActivity.this.tv_count_down.setEnabled(false);
            }

            @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
            public void stop() {
                if ("1".equals(MainTabActivity.this.page.getDirectApp())) {
                    MainTabActivity.this.finishAD();
                    return;
                }
                MainTabActivity.this.tv_count_down.setText(R.string.common_close);
                MainTabActivity.this.tv_count_down.setEnabled(true);
            }
        });
        if ("1".equals(this.page.getMaterialType())) {
            this.ad_img.setVisibility(0);
            int densityDpi = DisplayMetricsUtils.getDensityDpi();
            if (densityDpi > 480) {
                str = this.page.getAndImageUrl10802280Sec();
            } else if (densityDpi > 480 || densityDpi < 320) {
                str = this.page.getAndImageUrl7201280Sec();
            } else {
                str = this.page.getAndImageUrl10801920Sec();
            }
            ImageLoaderUtil.loadViewPagerOriginImage(this, this.ad_img, null, new ImageBean(str), 0);
        }
        DataUploadUtil.uploadAD(this.page.getAdId(), 1);
        return true;
    }

    private void clickAD() {
        this.adUtil.clickAd(this.page);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishAD() {
        this.cl_ad.setVisibility(8);
        TimerTaskUtil.getInstance().onStop();
        lateInitData();
        RxBus.getDefault().post(new AdFinishEvent());
    }
}
