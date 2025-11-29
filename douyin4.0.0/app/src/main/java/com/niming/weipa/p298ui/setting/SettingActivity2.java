package com.niming.weipa.p298ui.setting;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment;
import com.niming.weipa.App;
import com.niming.weipa.C5205R;
import com.niming.weipa.C5210a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.edit_info.EditPersonalActivity2;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p298ui.lock.CreateGesturePasswordActivity;
import com.niming.weipa.p298ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p298ui.login.LoginActivity;
import com.niming.weipa.p298ui.scan.ScanQrCodeActivity;
import com.niming.weipa.p298ui.welfare_cards.InputInviteCodeActivity;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.GlideUtils;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.OnLazyClickListener;
import com.shuyu.gsyvideoplayer.p321b.CacheFactory;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* compiled from: SettingActivity2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0003#$%B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\"\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0007J\u0006\u0010\"\u001a\u00020\u0005¨\u0006&"}, m3940d2 = {"Lcom/niming/weipa/ui/setting/SettingActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "authLoginDevice", "", "checkUpdate", "clickLockPwd", "closeGesturePassword", "findAccountByPhone", "findAccountByQrCode", "getUserInfo", "getViewRes", "", "handlerAppUpdateInfo", "appUpdate", "Lcom/niming/weipa/model/AppUpdate2;", "initListener", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewByData", "needOpenUpdateDialog", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onLazyClick", "view", "Landroid/view/View;", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "showUnbinderAlter", "ClearCacheTask", "Companion", "GetCacheSizeTask", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.setting.SettingActivity2 */
/* loaded from: classes2.dex */
public final class SettingActivity2 extends BaseActivity implements OnLazyClickListener {

    /* renamed from: a */
    public static final C6388b f32151a = new C6388b(null);

    /* renamed from: b */
    private HashMap f32152b;

    /* renamed from: a */
    public View m7105a(int i) {
        if (this.f32152b == null) {
            this.f32152b = new HashMap();
        }
        View view = (View) this.f32152b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32152b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m7099b() {
        HashMap hashMap = this.f32152b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_setting2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/niming/framework/widget/ItemView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$k */
    /* loaded from: classes2.dex */
    public static final class C6397k extends Lambda implements Function1<ItemView, Unit> {
        C6397k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ItemView itemView) {
            m7077a(itemView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7077a(ItemView itemView) {
            InputInviteCodeActivity.m6836a(SettingActivity2.this.activity);
        }
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m7105a(C5205R.C5207id.title_view), "账号与安全");
        String d = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k);
        ItemView item_lock = (ItemView) m7105a(C5205R.C5207id.item_lock);
        Intrinsics.checkExpressionValueIsNotNull(item_lock, "item_lock");
        item_lock.setChecked(!TextUtils.isEmpty(d));
        ItemView item_lock2 = (ItemView) m7105a(C5205R.C5207id.item_lock);
        Intrinsics.checkExpressionValueIsNotNull(item_lock2, "item_lock");
        item_lock2.getRightSwitch().setOnClickListener(new View$OnClickListenerC6395i());
        try {
            App app = App.f29049a;
            Intrinsics.checkExpressionValueIsNotNull(app, "App.instance");
            PackageManager packageManager = app.getPackageManager();
            App app2 = App.f29049a;
            Intrinsics.checkExpressionValueIsNotNull(app2, "App.instance");
            ((ItemView) m7105a(C5205R.C5207id.item_check_update)).setRightText(packageManager.getPackageInfo(app2.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        m7084j();
        new AsyncTaskC6389c().execute(new Void[0]);
        m7096c();
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$i */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6395i implements View.OnClickListener {
        View$OnClickListenerC6395i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SettingActivity2.this.m7090f();
        }
    }

    /* renamed from: c */
    private final void m7096c() {
        SettingActivity2 settingActivity2 = this;
        ((ItemView) m7105a(C5205R.C5207id.itemViewEditInfo)).setOnClickListener(settingActivity2);
        ((ItemView) m7105a(C5205R.C5207id.item_bind_phone)).setOnClickListener(settingActivity2);
        ((ItemView) m7105a(C5205R.C5207id.item_id_card)).setOnClickListener(settingActivity2);
        ((ItemView) m7105a(C5205R.C5207id.itemViewRebackByPhone)).setOnClickListener(settingActivity2);
        ((ItemView) m7105a(C5205R.C5207id.itemViewRebackIdCard)).setOnClickListener(settingActivity2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        boolean z = true;
        if (i == 100) {
            ItemView item_lock = (ItemView) m7105a(C5205R.C5207id.item_lock);
            Intrinsics.checkExpressionValueIsNotNull(item_lock, "item_lock");
            if (i2 == 0) {
                z = false;
            }
            item_lock.setChecked(z);
        } else if (i != 42) {
        } else {
            if (TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
                m7088g();
                return;
            }
            ItemView item_lock2 = (ItemView) m7105a(C5205R.C5207id.item_lock);
            Intrinsics.checkExpressionValueIsNotNull(item_lock2, "item_lock");
            item_lock2.setChecked(true);
        }
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J%\u0010\u0006\u001a\u00020\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\b\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0014¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/ui/setting/SettingActivity2$GetCacheSizeTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "", "(Lcom/niming/weipa/ui/setting/SettingActivity2;)V", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/String;", "onPostExecute", "", "s", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$c */
    /* loaded from: classes2.dex */
    public final class AsyncTaskC6389c extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC6389c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public String doInBackground(@NotNull Void... params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            String c = GlideUtils.m6447c(SettingActivity2.this.activity);
            Intrinsics.checkExpressionValueIsNotNull(c, "GlideUtils.getDiskCacheSizeString(activity)");
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(@NotNull String s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            super.onPostExecute(s);
            ((ItemView) SettingActivity2.this.m7105a(C5205R.C5207id.item_clean_cache)).setRightText(s);
        }
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J%\u0010\u0006\u001a\u00020\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\b\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0014¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/ui/setting/SettingActivity2$ClearCacheTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "", "(Lcom/niming/weipa/ui/setting/SettingActivity2;)V", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/String;", "onPostExecute", "", "s", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$a */
    /* loaded from: classes2.dex */
    public final class AsyncTaskC6387a extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC6387a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public String doInBackground(@NotNull Void... params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            GlideUtils.m6450a(SettingActivity2.this.activity);
            String c = GlideUtils.m6447c(SettingActivity2.this.activity);
            Intrinsics.checkExpressionValueIsNotNull(c, "GlideUtils.getDiskCacheSizeString(activity)");
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(@NotNull String s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            super.onPostExecute(s);
            GlideUtils.m6446d(SettingActivity2.this.activity);
            ToastUtils.m30045b("清理成功", new Object[0]);
            ((ItemView) SettingActivity2.this.m7105a(C5205R.C5207id.item_clean_cache)).setRightText(s);
        }
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        switch (view.getId()) {
            case R.id.itemViewEditInfo /* 2131296656 */:
                EditPersonalActivity2.C5373a aVar = EditPersonalActivity2.f29609a;
                Activity activity = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m10791a(activity);
                return;
            case R.id.itemViewRebackByPhone /* 2131296659 */:
                m7092e();
                return;
            case R.id.itemViewRebackIdCard /* 2131296660 */:
                m7094d();
                return;
            case R.id.item_bind_phone /* 2131296663 */:
                UserInfo2 userInfo2 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                if (TextUtils.isEmpty(userInfo2.getBind_mobile())) {
                    FireBaseUtil.m6459a().m6456a("设置-点击绑定手机号");
                    LoginActivity.m8682a(this.activity, 2);
                    return;
                }
                m7106a();
                return;
            case R.id.item_check_update /* 2131296665 */:
                FireBaseUtil.m6459a().m6456a("设置-点击检查更新");
                m7083k();
                return;
            case R.id.item_clean_cache /* 2131296667 */:
                FireBaseUtil.m6459a().m6456a("设置-点击清理缓存");
                WebViewCacheInterceptorInst.m504d().mo503a();
                CacheFactory.m5647a().mo375a(this, null, null);
                new AsyncTaskC6387a().execute(new Void[0]);
                return;
            case R.id.item_find_account /* 2131296674 */:
                ArrayList arrayList = new ArrayList();
                arrayList.add("用身份卡找回");
                arrayList.add("手手机号找回");
                new AlertSheetDialogFragment.C5175a().m11648b(false).m11646c(false).m11652a(arrayList).m11656a().m11660a(new C6399m()).m11662a(this.activity);
                return;
            case R.id.item_id_card /* 2131296675 */:
                FireBaseUtil.m6459a().m6456a("设置-点击显示身份卡");
                IDCardDialogFragment.m7141e().m7146a(this.activity);
                return;
            case R.id.item_online_feedback /* 2131296681 */:
                FireBaseUtil.m6459a().m6456a("设置-点击意见反馈");
                FeedbackReplyActivity.m10755a(this.activity);
                return;
            case R.id.tvSwitch /* 2131297374 */:
                FireBaseUtil.m6459a().m6456a("设置-点击切換帳號");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("用身份卡");
                arrayList2.add("手機號碼");
                new AlertSheetDialogFragment.C5175a().m11648b(false).m11646c(false).m11652a(arrayList2).m11656a().m11660a(new C6398l()).m11662a(this.activity);
                return;
            default:
                return;
        }
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$l */
    /* loaded from: classes2.dex */
    static final class C6398l implements AlertSheetDialogFragment.AbstractC5179c {
        C6398l() {
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.AbstractC5179c
        /* renamed from: a */
        public final void mo7076a(int i) {
            if (i == 0) {
                SettingActivity2.this.m7094d();
            } else if (i == 1) {
                SettingActivity2.this.m7092e();
            }
        }
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$m */
    /* loaded from: classes2.dex */
    static final class C6399m implements AlertSheetDialogFragment.AbstractC5179c {
        C6399m() {
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.AbstractC5179c
        /* renamed from: a */
        public final void mo7076a(int i) {
            if (i == 0) {
                SettingActivity2.this.m7094d();
            } else if (i == 1) {
                SettingActivity2.this.m7092e();
            }
        }
    }

    /* renamed from: a */
    public final void m7106a() {
        AlterDialogFragment.C5260a aVar = AlterDialogFragment.f29350e;
        StringBuilder sb = new StringBuilder();
        sb.append("解除绑定的手机号码？\n ");
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        sb.append(userInfo2.getBind_mobile());
        AlterDialogFragment b = aVar.m11123a(sb.toString()).m11137b(new C6400n());
        Activity activity = this.activity;
        if (activity != null) {
            b.show(((FragmentActivity) activity).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/setting/SettingActivity2$showUnbinderAlter$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$n */
    /* loaded from: classes2.dex */
    public static final class C6400n implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6400n() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            LoginActivity.m8682a(SettingActivity2.this.activity, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "activity", "Lcom/blankj/utilcode/util/UtilsTransActivity;", "kotlin.jvm.PlatformType", "shouldRequest", "Lcom/blankj/utilcode/util/PermissionUtils$OnRationaleListener$ShouldRequest;", "rationale"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$f */
    /* loaded from: classes2.dex */
    public static final class C6392f implements PermissionUtils.AbstractC1921b {

        /* renamed from: a */
        public static final C6392f f32157a = new C6392f();

        C6392f() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
        public final void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
            aVar.mo30608a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m7094d() {
        PermissionUtils.m30623b(PermissionConstants.f12234b, PermissionConstants.f12241i).m30641a(C6392f.f32157a).m30642a(new C6393g()).m30615e();
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/setting/SettingActivity2$findAccountByQrCode$2", "Lcom/blankj/utilcode/util/PermissionUtils$FullCallback;", "onDenied", "", "permissionsDeniedForever", "", "", "permissionsDenied", "onGranted", "permissionsGranted", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$g */
    /* loaded from: classes2.dex */
    public static final class C6393g implements PermissionUtils.AbstractC1920a {
        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
        }

        C6393g() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onGranted(@NotNull List<String> permissionsGranted) {
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            ScanQrCodeActivity.m7461a(SettingActivity2.this.activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m7092e() {
        LoginActivity.m8682a(this.activity, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m7090f() {
        if (TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
            FireBaseUtil.m6459a().m6456a("设置-点击生成锁屏密码");
            CreateGesturePasswordActivity.m8749a(this.activity);
            return;
        }
        FireBaseUtil.m6459a().m6456a("设置-点击关闭锁屏密码");
        ValidatePasswordActivity.m8739a(this.activity, 1, true);
    }

    /* renamed from: g */
    private final void m7088g() {
        ConfigUtil.m12047a().m12041b(AbstractC5211a.f29093k);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7103a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(8)) {
            m7086h();
        } else if (event.isCode(11)) {
            m7086h();
        } else if (event.isCode(28)) {
            m7086h();
        }
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/setting/SettingActivity2$authLoginDevice$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$d */
    /* loaded from: classes2.dex */
    public static final class C6390d extends AbsHttpCallback {
        C6390d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            String str = SettingActivity2.this.TAG;
            L.m6439a(str, "authLoginDevice = " + result.getData());
            if (result.isOk()) {
                AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) JSONUtil.m12169a(result.getData(), AuthLoginDeviceModel.class);
                ConfigUtil a = ConfigUtil.m12047a();
                Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
                AuthLoginDeviceModel.AuthBean auth = authLoginDeviceModel.getAuth();
                Intrinsics.checkExpressionValueIsNotNull(auth, "authLoginDeviceModel.auth");
                a.m12043a(AbstractC5211a.f29088f, auth.getToken());
                SettingActivity2.this.m7085i();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: h */
    private final void m7086h() {
        HttpHelper2.m11293a().m11260a(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a), "", "", new C6390d().setLoadingListener(this));
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/setting/SettingActivity2$getUserInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$h */
    /* loaded from: classes2.dex */
    public static final class C6394h extends AbsHttpCallback {
        C6394h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class));
                EventUtils.m12180c(new RefreshEvent(RefreshEvent.GET_USER_INFO_EVENT));
                SettingActivity2.this.m7084j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final void m7085i() {
        HttpHelper2.m11293a().m11282a(new C6394h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m7084j() {
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (!TextUtils.isEmpty(userInfo2.getBind_mobile())) {
            StringBuilder sb = new StringBuilder();
            sb.append("已绑定 ");
            UserInfo2 userInfo22 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
            sb.append(userInfo22.getBind_mobile());
            ((ItemView) m7105a(C5205R.C5207id.item_bind_phone)).setRightText(sb.toString());
        } else {
            ((ItemView) m7105a(C5205R.C5207id.item_bind_phone)).setRightText("未绑定");
            ((ItemView) m7105a(C5205R.C5207id.item_bind_phone)).setOnClickListener(new View$OnClickListenerC6396j());
        }
        UserInfo2 userInfo23 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        if (Intrinsics.areEqual(userInfo23.getHas_parent(), "y")) {
            ((ItemView) m7105a(C5205R.C5207id.item_bind_invite_code)).setRightText("已绑定");
        } else {
            ((ItemView) m7105a(C5205R.C5207id.item_bind_invite_code)).setRightText("未绑定");
            C6545i.m6557a((ItemView) m7105a(C5205R.C5207id.item_bind_invite_code), 0L, new C6397k(), 1, null);
        }
        UserInfo2 userInfo24 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
        String avatar = userInfo24.getAvatar();
        ItemView itemViewEditInfo = (ItemView) m7105a(C5205R.C5207id.itemViewEditInfo);
        Intrinsics.checkExpressionValueIsNotNull(itemViewEditInfo, "itemViewEditInfo");
        ImageLoaderUtils.m11498f(this.activity, avatar, itemViewEditInfo.getIvLeft());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$j */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6396j implements View.OnClickListener {
        View$OnClickListenerC6396j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginActivity.m8682a(SettingActivity2.this.activity, 1);
        }
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/setting/SettingActivity2$checkUpdate$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$e */
    /* loaded from: classes2.dex */
    public static final class C6391e extends AbsHttpCallback {
        C6391e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AppUpdate2 appUpdate = (AppUpdate2) JSONUtil.m12169a(result.getData(), AppUpdate2.class);
                if (ObjectUtils.m30698b(appUpdate)) {
                    SettingActivity2 settingActivity2 = SettingActivity2.this;
                    Intrinsics.checkExpressionValueIsNotNull(appUpdate, "appUpdate");
                    settingActivity2.m7104a(appUpdate);
                    return;
                }
                return;
            }
            LogUtils.m31413b("app 信息 未获取到");
        }
    }

    /* renamed from: k */
    private final void m7083k() {
        HttpHelper2.m11293a().m11269a(MyAppUtil.f32702a.m6436a(this, "LINK"), new C6391e().setLoadingListener(this, "請求中"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7104a(AppUpdate2 appUpdate2) {
        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29090h, appUpdate2);
        if (VersionUtil.m6696a(C5210a.f29065f, appUpdate2.getVersion_code())) {
            m7098b(appUpdate2);
        } else {
            ToastUtils.m30052a("已是最新版本", new Object[0]);
        }
    }

    /* renamed from: b */
    private final void m7098b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6748a(appUpdate2);
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }

    /* compiled from: SettingActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/setting/SettingActivity2$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.setting.SettingActivity2$b */
    /* loaded from: classes2.dex */
    public static final class C6388b {
        private C6388b() {
        }

        public /* synthetic */ C6388b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m7080a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, SettingActivity2.class));
        }
    }
}
