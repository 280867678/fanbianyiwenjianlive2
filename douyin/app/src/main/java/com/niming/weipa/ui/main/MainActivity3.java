package com.niming.weipa.ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.bumptech.glide.request.k.n;
import com.niming.framework.b.g;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.SplashAd;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.NoticeAppV2DialogFragment;
import com.niming.weipa.ui.focus_on.p;
import com.niming.weipa.ui.hot_video.VideoLoadModel;
import com.niming.weipa.ui.lock.ValidatePasswordActivity;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment;
import com.niming.weipa.update.NoticeAppDialogFragment;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.utils.j;
import com.niming.weipa.utils.v;
import com.niming.weipa.utils.x;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\rH\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\rH\u0016J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0018H\u0002J\u0012\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0002J\"\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020\u0018H\u0016J\u0010\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u000204H\u0007J\u0010\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020&H\u0014J\b\u00107\u001a\u00020\u0018H\u0002J\u0010\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0005H\u0002J\b\u00109\u001a\u00020\u0018H\u0002J\u0010\u0010:\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082.¢\u0006\u0004\n\u0002\u0010\u0013R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u000fj\b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/niming/weipa/ui/main/MainActivity3;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "actionPosition", "", "exitTime", "", "isTokenDialogFragment", "", "lastShowFragment", "Landroidx/fragment/app/Fragment;", "lastShowFragmentIndex", "", "mTabEntities", "Ljava/util/ArrayList;", "Lcom/flyco/tablayout/listener/CustomTabEntity;", "mTitles", "", "[Ljava/lang/String;", "rbtnList", "Landroid/widget/RadioButton;", "Lkotlin/collections/ArrayList;", "changeTab", "", "position", "clickTab", "id", "getMyUserInfo", "getSiteVersion", "getViewRes", "handlerAppUpdateInfo", "appUpdate", "Lcom/niming/weipa/model/AppUpdate2;", "initTab2", "initUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "jumpPage", "needOpenUpdateDialog", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onLazyClick", "v", "Landroid/view/View;", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/RefreshEvent;", "onSaveInstanceState", "outState", "showActivityDialog", "imgUrl", "showNoticeAppDialog", "updateTab", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class MainActivity3 extends BaseActivity implements x {
    public static final a x0 = new a(null);
    private String[] o0;
    private final ArrayList<com.flyco.tablayout.b.a> p0 = new ArrayList<>();
    private String q0 = "";
    private ArrayList<RadioButton> r0 = j.a(new RadioButton[0]);
    private Fragment s0;
    private int t0;
    private long u0;
    private boolean v0;
    private HashMap w0;

    /* compiled from: MainActivity3.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, MainActivity3.class));
        }

        public final void b(@NotNull Context context, @NotNull String actionPosition) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(actionPosition, "actionPosition");
            Intent intent = new Intent(context, MainActivity3.class);
            intent.putExtra("actionPosition", actionPosition);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @NotNull String actionPosition) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(actionPosition, "actionPosition");
            Intent intent = new Intent(context, MainActivity3.class);
            intent.putExtra("actionPosition", actionPosition);
            context.startActivity(intent);
        }
    }

    /* compiled from: MainActivity3.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            MainActivity3.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                h.a().a(com.niming.weipa.b.a.e, (UserInfo2) g.b(result.getData(), UserInfo2.class));
                MainActivity3.this.h();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MainActivity3.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AppUpdate2 appUpdate2 = (AppUpdate2) g.b(result.getData(), AppUpdate2.class);
                if (k0.c(appUpdate2)) {
                    MainActivity3 mainActivity3 = MainActivity3.this;
                    Intrinsics.checkExpressionValueIsNotNull(appUpdate2, "appUpdate2");
                    mainActivity3.a(appUpdate2);
                    return;
                }
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MainActivity3.kt */
    /* loaded from: classes2.dex */
    public static final class d implements BaseDialogFragment.a {
        d() {
        }

        @Override // com.niming.framework.base.BaseDialogFragment.a
        public void b() {
            MainActivity3.this.v0 = true;
        }

        @Override // com.niming.framework.base.BaseDialogFragment.a
        public void dismiss() {
            MainActivity3.this.v0 = false;
        }
    }

    /* compiled from: MainActivity3.kt */
    /* loaded from: classes2.dex */
    public static final class e implements NoticeAppDialogFragment.a {
        e() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void a() {
        }

        @Override // com.niming.weipa.update.NoticeAppDialogFragment.a
        public void b() {
            com.blankj.utilcode.util.c.a();
        }
    }

    /* compiled from: MainActivity3.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0010\u0010\b\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/niming/weipa/ui/main/MainActivity3$showActivityDialog$1", "Lcom/bumptech/glide/request/target/SimpleTarget;", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", "", "errorDrawable", "onResourceReady", "resource", "transition", "Lcom/bumptech/glide/request/transition/Transition;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class f extends n<Drawable> {
        final /* synthetic */ String s0;
        final /* synthetic */ AuthLoginDeviceModel t0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MainActivity3.kt */
        /* loaded from: classes2.dex */
        public static final class a implements DoubleTwelveDialogFragment.e {
            a() {
            }

            @Override // com.niming.weipa.ui.welfare_cards.dialog_fragment.DoubleTwelveDialogFragment.e
            public final void a() {
                AuthLoginDeviceModel authLoginDeviceModel = f.this.t0;
                if (authLoginDeviceModel != null) {
                    AuthLoginDeviceModel.SkipBean skip = authLoginDeviceModel.getSkip();
                    Intrinsics.checkExpressionValueIsNotNull(skip, "appInfo.skip");
                    if (skip.getLink() != null) {
                        Activity activity = ((com.niming.framework.base.BaseActivity) MainActivity3.this).activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        AuthLoginDeviceModel.SkipBean skip2 = f.this.t0.getSkip();
                        Intrinsics.checkExpressionValueIsNotNull(skip2, "appInfo.skip");
                        String link = skip2.getLink();
                        Intrinsics.checkExpressionValueIsNotNull(link, "appInfo.skip.link");
                        AuthLoginDeviceModel.SkipBean skip3 = f.this.t0.getSkip();
                        Intrinsics.checkExpressionValueIsNotNull(skip3, "appInfo.skip");
                        com.niming.weipa.utils.b.a(activity, link, false, false, skip3.getPosition(), 8, (Object) null);
                    }
                }
            }
        }

        /* compiled from: MainActivity3.kt */
        /* loaded from: classes2.dex */
        public static final class b implements BaseDialogFragment.a {
            b() {
            }

            @Override // com.niming.framework.base.BaseDialogFragment.a
            public void b() {
            }

            @Override // com.niming.framework.base.BaseDialogFragment.a
            public void dismiss() {
                MainActivity3.this.j();
            }
        }

        f(String str, AuthLoginDeviceModel authLoginDeviceModel) {
            this.s0 = str;
            this.t0 = authLoginDeviceModel;
        }

        @Override // com.bumptech.glide.request.k.p
        public /* bridge */ /* synthetic */ void a(Object obj, com.bumptech.glide.request.l.f fVar) {
            a((Drawable) obj, (com.bumptech.glide.request.l.f<? super Drawable>) fVar);
        }

        @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
        public void a(@Nullable Drawable drawable) {
            super.a(drawable);
            MainActivity3.this.j();
        }

        public void a(@NotNull Drawable resource, @Nullable com.bumptech.glide.request.l.f<? super Drawable> fVar) {
            Intrinsics.checkParameterIsNotNull(resource, "resource");
            LogUtils.b("===当前弹窗背景缓存成功了");
            new DoubleTwelveDialogFragment.d().a(this.s0).a().a(new a()).a(new b()).c(((com.niming.framework.base.BaseActivity) MainActivity3.this).activity);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        x0.a(context);
    }

    private final void g() {
        if (v.f9338a.a()) {
            RadioButton rbtn1 = (RadioButton) a(R.id.rbtn1);
            Intrinsics.checkExpressionValueIsNotNull(rbtn1, "rbtn1");
            rbtn1.setVisibility(0);
            this.r0 = j.a((RadioButton) a(R.id.rbtn0), (RadioButton) a(R.id.rbtn1), (RadioButton) a(R.id.rbtn2), (RadioButton) a(R.id.rbtn3), (RadioButton) a(R.id.rbtn4));
        } else {
            RadioButton rbtn12 = (RadioButton) a(R.id.rbtn1);
            Intrinsics.checkExpressionValueIsNotNull(rbtn12, "rbtn1");
            rbtn12.setVisibility(8);
            this.r0 = j.a((RadioButton) a(R.id.rbtn0), (RadioButton) a(R.id.rbtn2), (RadioButton) a(R.id.rbtn3), (RadioButton) a(R.id.rbtn4));
        }
        ((RadioButton) a(R.id.rbtn0)).setOnClickListener(this);
        ((RadioButton) a(R.id.rbtn1)).setOnClickListener(this);
        ((RadioButton) a(R.id.rbtn2)).setOnClickListener(this);
        ((RadioButton) a(R.id.rbtn3)).setOnClickListener(this);
        ((RadioButton) a(R.id.rbtn4)).setOnClickListener(this);
        c(com.wechat.zeroone_twenty_five_0125.R.id.rbtn0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        i();
        b(this.q0);
    }

    private final void i() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || authLoginDeviceModel.getSkip() == null) {
            j();
            return;
        }
        AuthLoginDeviceModel.SkipBean skip = authLoginDeviceModel.getSkip();
        Intrinsics.checkExpressionValueIsNotNull(skip, "appInfo.skip");
        String cover = skip.getCover();
        Intrinsics.checkExpressionValueIsNotNull(cover, "appInfo.skip.cover");
        c(cover);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && authLoginDeviceModel.getConfig() != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
            if (config.getSys() != null) {
                AuthLoginDeviceModel.ConfigBean config2 = authLoginDeviceModel.getConfig();
                Intrinsics.checkExpressionValueIsNotNull(config2, "authLoginDeviceModel.config");
                AuthLoginDeviceModel.ConfigBean.SysBean sys = config2.getSys();
                Intrinsics.checkExpressionValueIsNotNull(sys, "authLoginDeviceModel.config.sys");
                String app_notice = sys.getApp_notice();
                LogUtils.b("app_notice = " + app_notice);
                if (!TextUtils.isEmpty(app_notice)) {
                    NoticeAppV2DialogFragment.a(app_notice).c(this.activity);
                }
            }
        }
    }

    public View a(int i) {
        if (this.w0 == null) {
            this.w0 = new HashMap();
        }
        View view = (View) this.w0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.w0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.w0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_main_2;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("actionPosition");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.q0 = stringExtra;
        g();
        setTranslucentBar();
        com.blankj.utilcode.util.e.c((Activity) this, false);
        if (com.blankj.utilcode.util.e.d()) {
            com.blankj.utilcode.util.e.a((Activity) this, getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.main_tab_bg_color));
        }
        if (getUserInfo2() == null) {
            c();
        } else {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Fragment fragment = this.s0;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwNpe();
            }
            fragment.onActivityResult(i, i2, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (System.currentTimeMillis() - this.u0 > 2000) {
            ToastUtils.b("再按一次退出程序", new Object[0]);
            this.u0 = System.currentTimeMillis();
            return;
        }
        super.onBackPressed();
    }

    @Override // com.niming.weipa.utils.x, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        c(v.getId());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        outState.putInt("lastShowFragmentIndex", this.t0);
        super.onSaveInstanceState(outState);
        LogUtils.b("niming", "====onSaveInstanceState:" + outState);
    }

    private final void b(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1729396412) {
            if (hashCode == 425872398 && str.equals(SplashAd.DIAMENT_RECHARGE_DETAIL)) {
                DiamondDetailActivity.a aVar = DiamondDetailActivity.r0;
                Activity activity = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
            }
        } else if (str.equals("MEMBER_RECHARGE_DETAIL")) {
            VipDetailActivity4.a aVar2 = VipDetailActivity4.t0;
            Activity activity2 = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            aVar2.a(activity2);
        }
    }

    private final void c(int i) {
        if (this.t0 != i) {
            b(i);
            for (RadioButton radioButton : this.r0) {
                radioButton.setSelected(i == radioButton.getId());
            }
        }
    }

    private final void d(int i) {
        b(i);
    }

    private final void d() {
        com.niming.weipa.e.c.b().j(v.f9338a.b(this, "LINK"), new c());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(4)) {
            LogUtils.b("stateless", "====OPEN_GESTURE_PASSWORD");
            ValidatePasswordActivity.a(this.activity, 1);
        } else if (event.isCode(5)) {
            if (!this.v0) {
                NoticeAppDialogFragment a2 = NoticeAppDialogFragment.a("账号信息更新", "", "你的账号信息已更新，请退出重新登录", "好哒");
                a2.a(new d());
                a2.a(new e());
                a2.c(com.blankj.utilcode.util.a.f());
            }
        } else if (event.isCode(24)) {
            d();
        }
    }

    private final void b(int i) {
        Fragment fragment;
        this.t0 = i;
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        m a2 = supportFragmentManager.a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "fm.beginTransaction()");
        com.niming.framework.b.d.b(new NoticeEvent(1, Integer.valueOf(i)));
        switch (i) {
            case com.wechat.zeroone_twenty_five_0125.R.id.rbtn0 /* 2131296978 */:
                fragment = getSupportFragmentManager().a("IndexFragment");
                if (fragment != null) {
                    a2.f(fragment);
                    break;
                } else {
                    new VideoLoadModel();
                    fragment = p.D0.a();
                    a2.a(com.wechat.zeroone_twenty_five_0125.R.id.container, fragment, "IndexFragment");
                    break;
                }
            case com.wechat.zeroone_twenty_five_0125.R.id.rbtn1 /* 2131296979 */:
                fragment = getSupportFragmentManager().a("GameFragment");
                if (fragment != null) {
                    a2.f(fragment);
                    break;
                } else {
                    fragment = com.niming.weipa.ui.game.a.F0.a(true);
                    a2.a(com.wechat.zeroone_twenty_five_0125.R.id.container, fragment, "GameFragment");
                    break;
                }
            case com.wechat.zeroone_twenty_five_0125.R.id.rbtn2 /* 2131296980 */:
                fragment = getSupportFragmentManager().a("VipFragment");
                if (fragment != null) {
                    a2.f(fragment);
                    break;
                } else {
                    fragment = com.niming.weipa.ui.vip.a.D0.a();
                    a2.a(com.wechat.zeroone_twenty_five_0125.R.id.container, fragment, "VipFragment");
                    break;
                }
            case com.wechat.zeroone_twenty_five_0125.R.id.rbtn3 /* 2131296981 */:
                fragment = getSupportFragmentManager().a("DateFragment");
                if (fragment != null) {
                    a2.f(fragment);
                    break;
                } else {
                    fragment = com.niming.weipa.ui.focus_on.d.D0.a();
                    a2.a(com.wechat.zeroone_twenty_five_0125.R.id.container, fragment, "DateFragment");
                    break;
                }
            case com.wechat.zeroone_twenty_five_0125.R.id.rbtn4 /* 2131296982 */:
                fragment = getSupportFragmentManager().a("Profile4Fragment");
                if (fragment != null) {
                    a2.f(fragment);
                    break;
                } else {
                    fragment = com.niming.weipa.ui.profile.a.D0.a();
                    a2.a(com.wechat.zeroone_twenty_five_0125.R.id.container, fragment, "Profile4Fragment");
                    break;
                }
            default:
                fragment = null;
                break;
        }
        Fragment fragment2 = this.s0;
        if (fragment2 != null) {
            if (fragment2 == null) {
                Intrinsics.throwNpe();
            }
            a2.c(fragment2);
        }
        this.s0 = fragment;
        a2.g();
    }

    private final void c(String str) {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        com.niming.framework.image.a.c(activity.getApplicationContext()).a(str).a(com.bumptech.glide.load.engine.j.f3828a).b((com.niming.framework.image.c<Drawable>) new f(str, (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class)));
    }

    private final void c() {
        setStatusLoading((FrameLayout) a(R.id.container));
        com.niming.weipa.e.c.b().h(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(AppUpdate2 appUpdate2) {
        h.a().a(com.niming.weipa.b.a.h, appUpdate2);
        if (com.niming.weipa.update.b.b(com.niming.weipa.a.f, appUpdate2.getVersion_code())) {
            b(appUpdate2);
        } else {
            ToastUtils.c("已是最新版本", new Object[0]);
        }
    }

    private final void b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a2 = UpdateAppDialogFragment.a(appUpdate2);
        a2.show(getSupportFragmentManager(), a2.getClass().getSimpleName());
    }
}
