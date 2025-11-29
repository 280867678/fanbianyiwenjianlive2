package com.niming.weipa.p274ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p002v4.view.XViewPager;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.p148a.SimpleTarget;
import com.bumptech.glide.request.p149b.Transition;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.C4805a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.MainEvent;
import com.niming.weipa.model.PostWorkEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.SignInModel;
import com.niming.weipa.model.SplashAd;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.NoticeAppV2DialogFragment;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageFragment2;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import com.niming.weipa.p274ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.update.SignInDialogFragment;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.SnackBarUtil;
import com.niming.weipa.widget.ControlViewPager;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.main.MainActivity */
/* loaded from: classes2.dex */
public class MainActivity extends BaseActivity {

    /* renamed from: a */
    private int f28133a;

    /* renamed from: c */
    private int f28135c;
    @BindView(R.id.mainRootView)
    FrameLayout mainRootView;
    @BindView(R.id.ban_view_pager)
    ControlViewPager viewPager;

    /* renamed from: b */
    private int f28134b = 1;

    /* renamed from: d */
    private List<Fragment> f28136d = new ArrayList();

    /* renamed from: e */
    private boolean f28137e = false;

    /* renamed from: f */
    private long f28138f = 0;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_main;
    }

    /* renamed from: a */
    public static void m7649a(Context context) {
        context.startActivity(new Intent(context, MainActivity.class));
    }

    /* renamed from: a */
    public static void m7648a(Context context, String str) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("actionPosition", str);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m7634b(Context context, String str) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("actionPosition", str);
        context.startActivity(intent);
    }

    /* renamed from: a */
    private void m7650a() {
        this.f28135c = getIntent().getIntExtra("currentIndex", 0);
        String stringExtra = getIntent().getStringExtra("actionPosition");
        if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("MEMBER_RECHARGE_DETAIL")) {
            VipDetailActivity3.f28800b.m6720a(this.activity);
        } else if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals(SplashAd.DIAMENT_RECHARGE_DETAIL)) {
            DiamondDetailActivity.f28780b.m6755a(this.activity);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        m7650a();
        LogUtils.m27672b("nimi", "=====savedInstanceState:" + bundle);
        if (bundle != null) {
            this.f28133a = bundle.getInt("homeIndex");
            this.f28134b = bundle.getInt("homeSubIndex");
            this.f28135c = bundle.getInt("currentIndex");
        }
        setTranslucentBar();
        BarUtils.m26418b((Activity) this, false);
        if (BarUtils.m26407d()) {
            BarUtils.m26420b(this, getResources().getColor(R.color.main_tab_bg_color));
        }
        m7631c();
        MainPagerAdapter aVar = new MainPagerAdapter(getSupportFragmentManager(), this.f28136d);
        this.viewPager.setAdapter(aVar);
        m7627e();
        this.viewPager.addOnPageChangeListener(new XViewPager.OnPageChangeListener() { // from class: com.niming.weipa.ui.main.MainActivity.1
            @Override // android.support.p002v4.view.XViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p002v4.view.XViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p002v4.view.XViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MainActivity.this.f28135c = i;
                if (i == 1) {
                    HomeData2 homeData2 = null;
                    int t = ((Main2Fragment) MainActivity.this.f28136d.get(0)).m7653t();
                    if (t == 0) {
                        homeData2 = (HomeData2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26843C, (Class<Object>) HomeData2.class);
                    } else if (t == 1) {
                        homeData2 = (HomeData2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26842B, (Class<Object>) HomeData2.class);
                    }
                    if (homeData2 != null) {
                        ((PersonalHomePageFragment2) MainActivity.this.f28136d.get(i)).m7240c(homeData2.getVideo());
                    }
                }
            }
        });
        this.viewPager.setCurrentItem(this.f28135c);
        this.viewPager.setOffscreenPageLimit(aVar.mo4051b());
        m7624g();
        m7623h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7635b() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        String app_notice = authLoginDeviceModel.getConfig().getSys().getApp_notice();
        authLoginDeviceModel.getConfig().getSys().getNotice();
        LogUtils.m27671b("app_notice = " + app_notice);
        if (!TextUtils.isEmpty(app_notice)) {
            NoticeAppV2DialogFragment.m8775a(app_notice).m8772c(this);
        }
    }

    /* renamed from: c */
    private void m7631c() {
        this.f28136d.add(Main2Fragment.m7654s());
        this.f28136d.add(PersonalHomePageFragment2.f28349z.m7224a());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("homeIndex", this.f28133a);
        bundle.putInt("homeSubIndex", this.f28134b);
        bundle.putInt("currentIndex", this.f28135c);
        super.onSaveInstanceState(bundle);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7644a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(1)) {
            this.f28133a = ((Integer) refreshEvent.getData()).intValue();
            m7627e();
        } else if (refreshEvent.isCode(12)) {
            m7627e();
        } else if (refreshEvent.isCode(4)) {
            LogUtils.m27672b("stateless", "====OPEN_GESTURE_PASSWORD");
            ValidatePasswordActivity.m7730a(this.activity, 1);
        } else if (refreshEvent.isCode(5)) {
            if (!this.f28137e) {
                NoticeAppDialogFragment a = NoticeAppDialogFragment.m6589a("賬號信息更新", "", "妳的賬號信息已更新，請退出重新登陸", "好哒");
                a.m6594a(new BaseDialogFragment.AbstractC4743a() { // from class: com.niming.weipa.ui.main.MainActivity.2
                    @Override // com.niming.framework.base.BaseDialogFragment.AbstractC4743a
                    /* renamed from: a */
                    public void mo6354a() {
                        MainActivity.this.f28137e = true;
                    }

                    @Override // com.niming.framework.base.BaseDialogFragment.AbstractC4743a
                    /* renamed from: b */
                    public void mo6353b() {
                        MainActivity.this.f28137e = false;
                    }
                });
                a.m6593a(new NoticeAppDialogFragment.AbstractC5464a() { // from class: com.niming.weipa.ui.main.MainActivity.3
                    @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
                    /* renamed from: b */
                    public void mo6586b() {
                    }

                    @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC5464a
                    /* renamed from: a */
                    public void mo6587a() {
                        AppUtils.m26484g();
                    }
                });
                a.m6588c(ActivityUtils.m27309d());
            }
        } else if (refreshEvent.isCode(24)) {
            m7629d();
        }
    }

    /* renamed from: d */
    private void m7629d() {
        HttpHelper2.m8877a().m8871a(new AbsHttpCallback() { // from class: com.niming.weipa.ui.main.MainActivity.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    AppUpdate2 appUpdate2 = (AppUpdate2) JSONUtil.m9779a(result.getData(), AppUpdate2.class);
                    if (ObjectUtils.m27072b(appUpdate2)) {
                        MainActivity.this.m7647a(appUpdate2);
                        return;
                    }
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7647a(AppUpdate2 appUpdate2) {
        ConfigUtil.m9667a().m9664a(AbstractC4806a.f26852h, appUpdate2);
        if (VersionUtil.m6521a(C4805a.f26830f, appUpdate2.getVersion_code())) {
            m7633b(appUpdate2);
        } else {
            ToastUtils.m26597a("已是最新版本");
        }
    }

    /* renamed from: b */
    private void m7633b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6573a(appUpdate2);
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7646a(MainEvent mainEvent) {
        if (mainEvent.isCode(1)) {
            this.viewPager.setCurrentItem(0);
        } else if (mainEvent.isCode(2)) {
            this.viewPager.setCurrentItem(1);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7645a(PostWorkEvent postWorkEvent) {
        if (postWorkEvent.isCode(1)) {
            SnackBarUtil.m6341b(this.activity, this.viewPager, "我们将在后台上传视频,您可以在个人页面作品查看进度");
        } else if (postWorkEvent.isCode(2)) {
            SnackBarUtil.m6341b(this.activity, this.viewPager, "您可以在个人页面作品查看草稿");
        } else if (postWorkEvent.isCode(4)) {
            SnackBarUtil.m6341b(this.activity, this.viewPager, "今日上传次数已满，请隔日再上传,已为您暂存草稿");
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f28135c != 0) {
            this.viewPager.setCurrentItem(0);
        } else if (System.currentTimeMillis() - this.f28138f > AdaptiveTrackSelection.f17650f) {
            ToastUtils.m26589b("再按一次退出程序");
            this.f28138f = System.currentTimeMillis();
        } else {
            super.onBackPressed();
        }
    }

    /* renamed from: e */
    private void m7627e() {
        if (this.f28133a == 0 && this.f28134b == 1) {
            this.viewPager.setCanLeftScroll(true);
            this.viewPager.setCanRightScroll(true);
            return;
        }
        this.viewPager.setCanLeftScroll(false);
        this.viewPager.setCanRightScroll(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Main2Fragment main2Fragment = (Main2Fragment) this.f28136d.get(0);
        if (main2Fragment != null) {
            main2Fragment.onActivityResult(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m7625f() {
        HttpHelper2.m8877a().m8857b(new AbsHttpCallback() { // from class: com.niming.weipa.ui.main.MainActivity.5
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, (UserInfo2) JSONUtil.m9779a(result.getData(), UserInfo2.class));
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* renamed from: g */
    private void m7624g() {
        final AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        HttpHelper2.m8877a().m8813l(new AbsHttpCallback() { // from class: com.niming.weipa.ui.main.MainActivity.6
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    final SignInModel signInModel = (SignInModel) JSONUtil.m9779a(result.getData(), SignInModel.class);
                    if (signInModel != null) {
                        MainActivity.this.m7625f();
                        if (signInModel.getIs_first()) {
                            GlideApp.m9644c(MainActivity.this.activity.getApplicationContext()).mo9425b(signInModel.getSign_ini().getIni().get(signInModel.getSign_info().getSign() - 1).getCover()).mo9553a(DiskCacheStrategy.f11954a).m25365a((GlideRequest<Drawable>) new SimpleTarget<Drawable>() { // from class: com.niming.weipa.ui.main.MainActivity.6.1
                                @Override // com.bumptech.glide.request.p148a.Target
                                /* renamed from: a */
                                public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
                                    m7622a((Drawable) obj, (Transition<? super Drawable>) fVar);
                                }

                                /* renamed from: a */
                                public void m7622a(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> fVar) {
                                    LogUtils.m27671b("===当前广告缓存成功了");
                                    MainActivity.this.m7643a(signInModel);
                                }
                            });
                            return;
                        }
                        AuthLoginDeviceModel authLoginDeviceModel2 = authLoginDeviceModel;
                        if (authLoginDeviceModel2 == null || authLoginDeviceModel2.getSkip() == null) {
                            MainActivity.this.m7635b();
                        } else {
                            MainActivity.this.m7636a(authLoginDeviceModel.getSkip().getCover());
                        }
                    }
                } else {
                    ToastUtils.m26597a(result.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7643a(SignInModel signInModel) {
        SignInDialogFragment.f29005d.m6577a(signInModel).m6582a(new SignInDialogFragment.AbstractC5468b() { // from class: com.niming.weipa.ui.main.MainActivity.7
            @Override // com.niming.weipa.update.SignInDialogFragment.AbstractC5468b
            /* renamed from: a */
            public void mo6576a() {
            }

            @Override // com.niming.weipa.update.SignInDialogFragment.AbstractC5468b
            /* renamed from: b */
            public void mo6575b() {
                AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
                if (authLoginDeviceModel == null || authLoginDeviceModel.getSkip() == null) {
                    MainActivity.this.m7635b();
                } else {
                    MainActivity.this.m7636a(authLoginDeviceModel.getSkip().getCover());
                }
            }
        }).m6581c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7636a(final String str) {
        final AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        GlideApp.m9644c(this.activity.getApplicationContext()).mo9425b(str).mo9553a(DiskCacheStrategy.f11954a).m25365a((GlideRequest<Drawable>) new SimpleTarget<Drawable>() { // from class: com.niming.weipa.ui.main.MainActivity.8
            @Override // com.bumptech.glide.request.p148a.Target
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
                m7621a((Drawable) obj, (Transition<? super Drawable>) fVar);
            }

            /* renamed from: a */
            public void m7621a(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> fVar) {
                LogUtils.m27671b("===当前弹窗背景缓存成功了");
                new DoubleTwelveDialogFragment.C5458a().m6624a(str).m6627a().m6630a(new DoubleTwelveDialogFragment.AbstractC5459b() { // from class: com.niming.weipa.ui.main.MainActivity.8.2
                    @Override // com.niming.weipa.p274ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.AbstractC5459b
                    /* renamed from: a */
                    public void mo6618a() {
                        if (authLoginDeviceModel != null && authLoginDeviceModel.getSkip().getLink() != null) {
                            ActivityJumpUtil.m6492a(MainActivity.this, authLoginDeviceModel.getSkip().getLink(), false);
                        }
                    }
                }).m6632a(new BaseDialogFragment.AbstractC4743a() { // from class: com.niming.weipa.ui.main.MainActivity.8.1
                    @Override // com.niming.framework.base.BaseDialogFragment.AbstractC4743a
                    /* renamed from: a */
                    public void mo6354a() {
                    }

                    @Override // com.niming.framework.base.BaseDialogFragment.AbstractC4743a
                    /* renamed from: b */
                    public void mo6353b() {
                        MainActivity.this.m7635b();
                    }
                }).m6628c(MainActivity.this.activity);
            }
        });
    }

    /* renamed from: h */
    private void m7623h() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && authLoginDeviceModel.getStartup() != null && authLoginDeviceModel.getStartup().getCover() != null) {
            GlideApp.m9644c(this.activity.getApplicationContext()).mo9425b(authLoginDeviceModel.getStartup().getCover()).mo9553a(DiskCacheStrategy.f11954a).m25365a((GlideRequest<Drawable>) new SimpleTarget<Drawable>() { // from class: com.niming.weipa.ui.main.MainActivity.9
                @Override // com.bumptech.glide.request.p148a.Target
                /* renamed from: a */
                public /* bridge */ /* synthetic */ void mo7619a(@NonNull Object obj, @Nullable Transition fVar) {
                    m7620a((Drawable) obj, (Transition<? super Drawable>) fVar);
                }

                /* renamed from: a */
                public void m7620a(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> fVar) {
                    LogUtils.m27671b("===当前广告缓存成功了");
                }
            });
        }
    }
}
