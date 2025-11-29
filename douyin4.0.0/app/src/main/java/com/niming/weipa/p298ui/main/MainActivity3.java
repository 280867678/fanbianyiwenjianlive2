package com.niming.weipa.p298ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.p155a.SimpleTarget;
import com.bumptech.glide.request.p156b.Transition;
import com.flyco.tablayout.CommonTabLayout;
import com.flyco.tablayout.p174a.CustomTabEntity;
import com.flyco.tablayout.p174a.OnTabSelectListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.C5210a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.SplashAd;
import com.niming.weipa.model.TabEntity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.NoticeAppV2DialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.DateFragment;
import com.niming.weipa.p298ui.focus_on.IndexFragment;
import com.niming.weipa.p298ui.hot_video.VideoLoadModel;
import com.niming.weipa.p298ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p298ui.message.MessageFragment;
import com.niming.weipa.p298ui.profile.Profile4Fragment;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.p298ui.vip.VipFragment;
import com.niming.weipa.p298ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.MyAppUtil;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MainActivity3.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\fH\u0016J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\u0012\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\"\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020\u0014H\u0016J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020 H\u0014J\b\u0010.\u001a\u00020\u0014H\u0002J\u0010\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u0004H\u0002J\b\u00100\u001a\u00020\u0014H\u0002J\u0010\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011X\u0082.¢\u0006\u0004\n\u0002\u0010\u0012¨\u00063"}, m3940d2 = {"Lcom/niming/weipa/ui/main/MainActivity3;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "actionPosition", "", "exitTime", "", "isTokenDialogFragment", "", "lastShowFragment", "Landroidx/fragment/app/Fragment;", "lastShowFragmentIndex", "", "mTabEntities", "Ljava/util/ArrayList;", "Lcom/flyco/tablayout/listener/CustomTabEntity;", "mTitles", "", "[Ljava/lang/String;", "changeTab", "", "position", "getMyUserInfo", "getSiteVersion", "getViewRes", "handlerAppUpdateInfo", "appUpdate", "Lcom/niming/weipa/model/AppUpdate2;", "initTab", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "jumpPage", "needOpenUpdateDialog", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "onSaveInstanceState", "outState", "showActivityDialog", "imgUrl", "showNoticeAppDialog", "updateTab", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.main.MainActivity3 */
/* loaded from: classes2.dex */
public final class MainActivity3 extends BaseActivity {

    /* renamed from: a */
    public static final C5936a f31138a = new C5936a(null);

    /* renamed from: b */
    private String[] f31139b;

    /* renamed from: c */
    private final ArrayList<CustomTabEntity> f31140c = new ArrayList<>();

    /* renamed from: d */
    private String f31141d = "";

    /* renamed from: e */
    private Fragment f31142e;

    /* renamed from: f */
    private int f31143f;

    /* renamed from: g */
    private long f31144g;

    /* renamed from: h */
    private boolean f31145h;

    /* renamed from: i */
    private HashMap f31146i;

    @JvmStatic
    /* renamed from: a */
    public static final void m8667a(@NotNull Context context) {
        f31138a.m8645a(context);
    }

    /* renamed from: a */
    public View m8668a(int i) {
        if (this.f31146i == null) {
            this.f31146i = new HashMap();
        }
        View view = (View) this.f31146i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31146i.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8669a() {
        HashMap hashMap = this.f31146i;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.fragment_main_2;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("actionPosition");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f31141d = stringExtra;
        m8648e();
        m8652c(this.f31143f);
        setTranslucentBar();
        MainActivity3 mainActivity3 = this;
        BarUtils.m29529b((Activity) mainActivity3, false);
        if (BarUtils.m29517d()) {
            BarUtils.m29531b(mainActivity3, getResources().getColor(R.color.main_tab_bg_color));
        }
        if (getUserInfo2() == null) {
            m8647f();
        } else {
            m8658b();
        }
    }

    /* renamed from: a */
    private final void m8659a(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1729396412) {
            if (hashCode == 425872398 && str.equals(SplashAd.DIAMENT_RECHARGE_DETAIL)) {
                DiamondDetailActivity.C6420a aVar = DiamondDetailActivity.f32216b;
                Activity activity = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m7016a(activity);
            }
        } else if (str.equals("MEMBER_RECHARGE_DETAIL")) {
            VipDetailActivity4.C6440a aVar2 = VipDetailActivity4.f32256b;
            Activity activity2 = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            aVar2.m6939a(activity2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8658b() {
        m8653c();
        m8659a(this.f31141d);
    }

    /* renamed from: c */
    private final void m8653c() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || authLoginDeviceModel.getSkip() == null) {
            m8650d();
            return;
        }
        AuthLoginDeviceModel.SkipBean skip = authLoginDeviceModel.getSkip();
        Intrinsics.checkExpressionValueIsNotNull(skip, "appInfo.skip");
        String cover = skip.getCover();
        Intrinsics.checkExpressionValueIsNotNull(cover, "appInfo.skip.cover");
        m8654b(cover);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m8650d() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && authLoginDeviceModel.getConfig() != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
            if (config.getSys() != null) {
                AuthLoginDeviceModel.ConfigBean config2 = authLoginDeviceModel.getConfig();
                Intrinsics.checkExpressionValueIsNotNull(config2, "authLoginDeviceModel.config");
                AuthLoginDeviceModel.ConfigBean.SysBean sys = config2.getSys();
                Intrinsics.checkExpressionValueIsNotNull(sys, "authLoginDeviceModel.config.sys");
                String app_notice = sys.getApp_notice();
                LogUtils.m31413b("app_notice = " + app_notice);
                if (!TextUtils.isEmpty(app_notice)) {
                    NoticeAppV2DialogFragment.m11092a(app_notice).m11095a(this.activity);
                }
            }
        }
    }

    /* renamed from: b */
    private final void m8654b(String str) {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        GlideApp.m12024c(activity.getApplicationContext()).mo11805b(str).mo11933a(DiskCacheStrategy.f13698a).m28498a((GlideRequest<Drawable>) new C5942g(str, (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class)));
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0010\u0010\b\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$showActivityDialog$1", "Lcom/bumptech/glide/request/target/SimpleTarget;", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", "", "errorDrawable", "onResourceReady", "resource", "transition", "Lcom/bumptech/glide/request/transition/Transition;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$g */
    /* loaded from: classes2.dex */
    public static final class C5942g extends SimpleTarget<Drawable> {

        /* renamed from: b */
        final /* synthetic */ String f31152b;

        /* renamed from: d */
        final /* synthetic */ AuthLoginDeviceModel f31153d;

        C5942g(String str, AuthLoginDeviceModel authLoginDeviceModel) {
            this.f31152b = str;
            this.f31153d = authLoginDeviceModel;
        }

        @Override // com.bumptech.glide.request.p155a.Target
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo7038a(Object obj, Transition fVar) {
            m8640a((Drawable) obj, (Transition<? super Drawable>) fVar);
        }

        @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
        /* renamed from: b */
        public void mo7037b(@Nullable Drawable drawable) {
            super.mo7037b(drawable);
            MainActivity3.this.m8650d();
        }

        /* renamed from: a */
        public void m8640a(@NotNull Drawable resource, @Nullable Transition<? super Drawable> fVar) {
            Intrinsics.checkParameterIsNotNull(resource, "resource");
            LogUtils.m31413b("===当前弹窗背景缓存成功了");
            new DoubleTwelveDialogFragment.C6495a().m6799a(this.f31152b).m6802a().m6805a(new C5943a()).m6807a(new C5944b()).m6808a(MainActivity3.this.activity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MainActivity3.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "clickSubmit"}, m3939k = 3, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.main.MainActivity3$g$a */
        /* loaded from: classes2.dex */
        public static final class C5943a implements DoubleTwelveDialogFragment.AbstractC6496b {
            C5943a() {
            }

            @Override // com.niming.weipa.p298ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.AbstractC6496b
            /* renamed from: a */
            public final void mo6793a() {
                if (C5942g.this.f31153d != null) {
                    AuthLoginDeviceModel.SkipBean skip = C5942g.this.f31153d.getSkip();
                    Intrinsics.checkExpressionValueIsNotNull(skip, "appInfo.skip");
                    if (skip.getLink() != null) {
                        Activity activity = MainActivity3.this.activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        AuthLoginDeviceModel.SkipBean skip2 = C5942g.this.f31153d.getSkip();
                        Intrinsics.checkExpressionValueIsNotNull(skip2, "appInfo.skip");
                        String link = skip2.getLink();
                        Intrinsics.checkExpressionValueIsNotNull(link, "appInfo.skip.link");
                        ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
                    }
                }
            }
        }

        /* compiled from: MainActivity3.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$showActivityDialog$1$onResourceReady$2", "Lcom/niming/framework/base/BaseDialogFragment$OnShowDismissFragmentListener;", "dismiss", "", "show", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.main.MainActivity3$g$b */
        /* loaded from: classes2.dex */
        public static final class C5944b implements BaseDialogFragment.AbstractC5141a {
            @Override // com.niming.framework.base.BaseDialogFragment.AbstractC5141a
            /* renamed from: a */
            public void mo6387a() {
            }

            C5944b() {
            }

            @Override // com.niming.framework.base.BaseDialogFragment.AbstractC5141a
            /* renamed from: b */
            public void mo6386b() {
                MainActivity3.this.m8650d();
            }
        }
    }

    /* renamed from: e */
    private final void m8648e() {
        this.f31139b = new String[]{"首页", "约啪", "会员", "消息", "我的"};
        int[] iArr = {R.drawable.index_selected, R.drawable.date_selected, R.drawable.vip_selected, R.drawable.message_selected, R.drawable.me_selected};
        int[] iArr2 = {R.drawable.index_unselected, R.drawable.date_unselected, R.drawable.vip_unselected, R.drawable.message_unselected, R.drawable.me_unselected};
        ((FrameLayout) m8668a(C5205R.C5207id.container)).bringToFront();
        String[] strArr = this.f31139b;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitles");
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            ArrayList<CustomTabEntity> arrayList = this.f31140c;
            String[] strArr2 = this.f31139b;
            if (strArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitles");
            }
            arrayList.add(new TabEntity(strArr2[i], iArr[i], iArr2[i]));
        }
        ((CommonTabLayout) m8668a(C5205R.C5207id.tab)).setTabData(this.f31140c);
        ((CommonTabLayout) m8668a(C5205R.C5207id.tab)).setOnTabSelectListener(new C5939d());
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$initTab$1", "Lcom/flyco/tablayout/listener/OnTabSelectListener;", "onTabReselect", "", "position", "", "onTabSelect", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$d */
    /* loaded from: classes2.dex */
    public static final class C5939d implements OnTabSelectListener {
        C5939d() {
        }

        @Override // com.flyco.tablayout.p174a.OnTabSelectListener
        /* renamed from: a */
        public void mo8642a(int i) {
            MainActivity3.this.m8657b(i);
        }

        @Override // com.flyco.tablayout.p174a.OnTabSelectListener
        /* renamed from: b */
        public void mo8641b(int i) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (b.m12190c() && i == 0) {
                EventUtils.m12180c(new NoticeEvent(4));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8657b(int i) {
        m8652c(i);
        EventUtils.m12180c(new RefreshEvent(1, Integer.valueOf(i)));
    }

    /* renamed from: c */
    private final void m8652c(int i) {
        this.f31143f = i;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        FragmentTransaction a = supportFragmentManager.mo37677a();
        Intrinsics.checkExpressionValueIsNotNull(a, "fm.beginTransaction()");
        IndexFragment pVar = null;
        EventUtils.m12180c(new NoticeEvent(1, Integer.valueOf(i)));
        switch (i) {
            case 0:
                pVar = getSupportFragmentManager().mo37644a("IndexFragment");
                if (pVar != null) {
                    a.mo37513c(pVar);
                    break;
                } else {
                    new VideoLoadModel();
                    pVar = IndexFragment.f30236j.m9826a();
                    a.m37528a(R.id.container, pVar, "IndexFragment");
                    break;
                }
            case 1:
                pVar = getSupportFragmentManager().mo37644a("DateFragment");
                if (pVar != null) {
                    a.mo37513c(pVar);
                    break;
                } else {
                    pVar = DateFragment.f30187j.m9943a();
                    a.m37528a(R.id.container, pVar, "DateFragment");
                    break;
                }
            case 2:
                pVar = getSupportFragmentManager().mo37644a("VipFragment");
                if (pVar != null) {
                    a.mo37513c(pVar);
                    break;
                } else {
                    pVar = VipFragment.f32273j.m6920a();
                    a.m37528a(R.id.container, pVar, "VipFragment");
                    break;
                }
            case 3:
                pVar = getSupportFragmentManager().mo37644a("MessageFragment");
                if (pVar != null) {
                    a.mo37513c(pVar);
                    break;
                } else {
                    pVar = MessageFragment.f29419j.m11041a();
                    a.m37528a(R.id.container, pVar, "MessageFragment");
                    break;
                }
            case 4:
                pVar = getSupportFragmentManager().mo37644a("Profile4Fragment");
                if (pVar != null) {
                    a.mo37513c(pVar);
                    break;
                } else {
                    pVar = Profile4Fragment.f31174j.m8590a();
                    a.m37528a(R.id.container, pVar, "Profile4Fragment");
                    break;
                }
        }
        Fragment fragment = this.f31142e;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwNpe();
            }
            a.mo37516b(fragment);
        }
        this.f31142e = pVar;
        a.mo37503h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        outState.putInt("lastShowFragmentIndex", this.f31143f);
        super.onSaveInstanceState(outState);
        LogUtils.m31414b("niming", "====onSaveInstanceState:" + outState);
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$getMyUserInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$b */
    /* loaded from: classes2.dex */
    public static final class C5937b extends AbsHttpCallback {
        C5937b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class));
                MainActivity3.this.m8658b();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MainActivity3.this.setStatusComplete();
        }
    }

    /* renamed from: f */
    private final void m8647f() {
        setStatusLoading((FrameLayout) m8668a(C5205R.C5207id.container));
        HttpHelper2.m11293a().m11282a(new C5937b());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (System.currentTimeMillis() - this.f31144g > 2000) {
            ToastUtils.m30045b("再按一次退出程序", new Object[0]);
            this.f31144g = System.currentTimeMillis();
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Fragment fragment = this.f31142e;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwNpe();
            }
            fragment.onActivityResult(i, i2, intent);
        }
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/main/MainActivity3$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "startAndToDiamontCenter", "actionPosition", "", "startAndToVIPCenter", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$a */
    /* loaded from: classes2.dex */
    public static final class C5936a {
        private C5936a() {
        }

        public /* synthetic */ C5936a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8645a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, MainActivity3.class));
        }

        /* renamed from: a */
        public final void m8644a(@NotNull Context context, @NotNull String actionPosition) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(actionPosition, "actionPosition");
            Intent intent = new Intent(context, MainActivity3.class);
            intent.putExtra("actionPosition", actionPosition);
            context.startActivity(intent);
        }

        /* renamed from: b */
        public final void m8643b(@NotNull Context context, @NotNull String actionPosition) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(actionPosition, "actionPosition");
            Intent intent = new Intent(context, MainActivity3.class);
            intent.putExtra("actionPosition", actionPosition);
            context.startActivity(intent);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8665a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(4)) {
            LogUtils.m31414b("stateless", "====OPEN_GESTURE_PASSWORD");
            ValidatePasswordActivity.m8740a(this.activity, 1);
        } else if (event.isCode(5)) {
            if (!this.f31145h) {
                NoticeAppDialogFragment a = NoticeAppDialogFragment.m6763a("账号信息更新", "", "你的账号信息已更新，请退出重新登录", "好哒");
                a.m6768a(new C5940e());
                a.m6767a(new C5941f());
                a.m6769a(ActivityUtils.m30979f());
            }
        } else if (event.isCode(24)) {
            m8646g();
        }
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$onMessageEvent$1", "Lcom/niming/framework/base/BaseDialogFragment$OnShowDismissFragmentListener;", "dismiss", "", "show", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$e */
    /* loaded from: classes2.dex */
    public static final class C5940e implements BaseDialogFragment.AbstractC5141a {
        C5940e() {
        }

        @Override // com.niming.framework.base.BaseDialogFragment.AbstractC5141a
        /* renamed from: a */
        public void mo6387a() {
            MainActivity3.this.f31145h = true;
        }

        @Override // com.niming.framework.base.BaseDialogFragment.AbstractC5141a
        /* renamed from: b */
        public void mo6386b() {
            MainActivity3.this.f31145h = false;
        }
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$onMessageEvent$2", "Lcom/niming/weipa/update/NoticeAppDialogFragment$NoticeAppDialogFragmentListener;", "clickClose", "", "clickSure", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$f */
    /* loaded from: classes2.dex */
    public static final class C5941f implements NoticeAppDialogFragment.AbstractC6501a {
        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: b */
        public void mo6761b() {
        }

        C5941f() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.AbstractC6501a
        /* renamed from: a */
        public void mo6762a() {
            AppUtils.m29795g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8666a(AppUpdate2 appUpdate2) {
        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29090h, appUpdate2);
        if (VersionUtil.m6696a(C5210a.f29065f, appUpdate2.getVersion_code())) {
            m8656b(appUpdate2);
        } else {
            ToastUtils.m30052a("已是最新版本", new Object[0]);
        }
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/main/MainActivity3$getSiteVersion$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.main.MainActivity3$c */
    /* loaded from: classes2.dex */
    public static final class C5938c extends AbsHttpCallback {
        C5938c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AppUpdate2 appUpdate2 = (AppUpdate2) JSONUtil.m12169a(result.getData(), AppUpdate2.class);
                if (ObjectUtils.m30698b(appUpdate2)) {
                    MainActivity3 mainActivity3 = MainActivity3.this;
                    Intrinsics.checkExpressionValueIsNotNull(appUpdate2, "appUpdate2");
                    mainActivity3.m8666a(appUpdate2);
                    return;
                }
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: g */
    private final void m8646g() {
        HttpHelper2.m11293a().m11269a(MyAppUtil.f32702a.m6436a(this, "LINK"), (AbsHttpCallback) new C5938c());
    }

    /* renamed from: b */
    private final void m8656b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6748a(appUpdate2);
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }
}
