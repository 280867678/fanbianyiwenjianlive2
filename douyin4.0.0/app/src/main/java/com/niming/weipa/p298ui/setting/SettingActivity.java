package com.niming.weipa.p298ui.setting;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment;
import com.niming.weipa.App;
import com.niming.weipa.C5210a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p298ui.lock.CreateGesturePasswordActivity;
import com.niming.weipa.p298ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p298ui.login.LoginActivity;
import com.niming.weipa.p298ui.scan.ScanQrCodeActivity;
import com.niming.weipa.p298ui.welfare_cards.InputInviteCodeActivity;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.GlideUtils;
import com.niming.weipa.utils.MyAppUtil;
import com.shuyu.gsyvideoplayer.p321b.CacheFactory;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* renamed from: com.niming.weipa.ui.setting.SettingActivity */
/* loaded from: classes2.dex */
public class SettingActivity extends BaseActivity {

    /* renamed from: a */
    private UserInfo2 f32139a;
    @BindView(R.id.item_bind_invite_code)
    ItemView itemBindInviteCode;
    @BindView(R.id.item_bind_phone)
    ItemView itemBindPhone;
    @BindView(R.id.item_check_update)
    ItemView itemCheckUpdate;
    @BindView(R.id.item_clean_cache)
    ItemView itemCleanCache;
    @BindView(R.id.item_lock)
    ItemView itemLock;
    @BindView(R.id.item_online_feedback)
    ItemView itemOnlineFeedback;
    @BindView(R.id.title_view)
    TitleView titleView;
    @BindView(R.id.tvSwitch)
    TextView tvSwitch;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_setting;
    }

    /* renamed from: a */
    public static void m7134a(Context context) {
        context.startActivity(new Intent(context, SettingActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f32139a = getUserInfo2();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "設置");
        this.titleView.setBackgroundColor(getResources().getColor(R.color.main_color));
        if (TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
            this.itemLock.setChecked(false);
        } else {
            this.itemLock.setChecked(true);
        }
        this.itemLock.getRightSwitch().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SettingActivity.this.m7125c();
            }
        });
        try {
            this.itemCheckUpdate.setRightText(App.f29049a.getPackageManager().getPackageInfo(App.f29049a.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        m7119f();
        new AsyncTaskC6386b().execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            if (i2 == 0) {
                this.itemLock.setChecked(false);
            } else {
                this.itemLock.setChecked(true);
            }
        } else if (i != 42) {
        } else {
            if (TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
                m7123d();
            } else {
                this.itemLock.setChecked(true);
            }
        }
    }

    /* renamed from: com.niming.weipa.ui.setting.SettingActivity$b */
    /* loaded from: classes2.dex */
    public class AsyncTaskC6386b extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC6386b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(Void... voidArr) {
            return GlideUtils.m6447c(SettingActivity.this.activity);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            SettingActivity.this.itemCleanCache.setRightText(str);
        }
    }

    /* renamed from: com.niming.weipa.ui.setting.SettingActivity$a */
    /* loaded from: classes2.dex */
    public class AsyncTaskC6385a extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC6385a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(Void... voidArr) {
            GlideUtils.m6450a(SettingActivity.this.activity);
            return GlideUtils.m6447c(SettingActivity.this.activity);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            GlideUtils.m6446d(SettingActivity.this.activity);
            ToastUtils.m30046b("清理成功");
            SettingActivity.this.itemCleanCache.setRightText(str);
        }
    }

    @OnClick({R.id.tvSwitch, R.id.item_bind_phone, R.id.item_online_feedback, R.id.item_clean_cache, R.id.item_check_update, R.id.item_find_account, R.id.item_id_card})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.item_bind_phone /* 2131296663 */:
                if (TextUtils.isEmpty(this.f32139a.getBind_mobile())) {
                    FireBaseUtil.m6459a().m6456a("设置-点击绑定手机号");
                    LoginActivity.m8682a(this.activity, 2);
                    return;
                }
                ToastUtils.m30055a("已綁定手機號");
                return;
            case R.id.item_check_update /* 2131296665 */:
                FireBaseUtil.m6459a().m6456a("设置-点击检查更新");
                m7117g();
                return;
            case R.id.item_clean_cache /* 2131296667 */:
                FireBaseUtil.m6459a().m6456a("设置-点击清理缓存");
                WebViewCacheInterceptorInst.m504d().mo503a();
                CacheFactory.m5647a().mo375a(this, null, null);
                new AsyncTaskC6385a().execute(new Void[0]);
                return;
            case R.id.item_find_account /* 2131296674 */:
                ArrayList arrayList = new ArrayList();
                arrayList.add("用身份卡找回");
                arrayList.add("手機號碼找回");
                new AlertSheetDialogFragment.C5175a().m11648b(false).m11646c(false).m11652a(arrayList).m11656a().m11660a(new AlertSheetDialogFragment.AbstractC5179c() { // from class: com.niming.weipa.ui.setting.SettingActivity.3
                    @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.AbstractC5179c
                    /* renamed from: a */
                    public void mo7076a(int i) {
                        if (i == 0) {
                            SettingActivity.this.m7135a();
                        } else if (i == 1) {
                            SettingActivity.this.m7128b();
                        }
                    }
                }).m11662a(this.activity);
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
                new AlertSheetDialogFragment.C5175a().m11648b(false).m11646c(false).m11652a(arrayList2).m11656a().m11660a(new AlertSheetDialogFragment.AbstractC5179c() { // from class: com.niming.weipa.ui.setting.SettingActivity.2
                    @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.AbstractC5179c
                    /* renamed from: a */
                    public void mo7076a(int i) {
                        if (i == 0) {
                            SettingActivity.this.m7135a();
                        } else if (i == 1) {
                            SettingActivity.this.m7128b();
                        }
                    }
                }).m11662a(this.activity);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7135a() {
        PermissionUtils.m30623b(PermissionConstants.f12234b, PermissionConstants.f12241i).m30641a(new PermissionUtils.AbstractC1921b() { // from class: com.niming.weipa.ui.setting.SettingActivity.5
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
            public void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
                aVar.mo30608a(true);
            }
        }).m30642a(new PermissionUtils.AbstractC1920a() { // from class: com.niming.weipa.ui.setting.SettingActivity.4
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
            public void onDenied(List<String> list, List<String> list2) {
            }

            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
            public void onGranted(List<String> list) {
                ScanQrCodeActivity.m7461a(SettingActivity.this.activity);
            }
        }).m30615e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7128b() {
        LoginActivity.m8682a(this.activity, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7125c() {
        if (TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
            FireBaseUtil.m6459a().m6456a("设置-点击生成锁屏密码");
            CreateGesturePasswordActivity.m8749a(this.activity);
            return;
        }
        FireBaseUtil.m6459a().m6456a("设置-点击关闭锁屏密码");
        ValidatePasswordActivity.m8739a(this.activity, 1, true);
    }

    /* renamed from: d */
    private void m7123d() {
        ConfigUtil.m12047a().m12041b(AbstractC5211a.f29093k);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7132a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(8)) {
            m7121e();
        } else if (refreshEvent.isCode(11)) {
            m7121e();
        }
    }

    /* renamed from: e */
    private void m7121e() {
        HttpHelper2.m11293a().m11282a(new AbsHttpCallback() { // from class: com.niming.weipa.ui.setting.SettingActivity.6
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    SettingActivity.this.f32139a = (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class);
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, SettingActivity.this.f32139a);
                    SettingActivity.this.m7119f();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m7119f() {
        if (!TextUtils.isEmpty(this.f32139a.getBind_mobile())) {
            ItemView itemView = this.itemBindPhone;
            itemView.setRightText("已綁定 " + this.f32139a.getBind_mobile());
        } else {
            this.itemBindPhone.setRightText("未綁定");
            this.itemBindPhone.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LoginActivity.m8682a(SettingActivity.this.activity, 1);
                }
            });
        }
        if (this.f32139a.getHas_parent().equals("y")) {
            this.itemBindInviteCode.setRightText("已綁定");
            return;
        }
        this.itemBindInviteCode.setRightText("未綁定");
        this.itemBindInviteCode.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputInviteCodeActivity.m6836a(SettingActivity.this.activity);
            }
        });
    }

    /* renamed from: g */
    private void m7117g() {
        HttpHelper2.m11293a().m11269a(MyAppUtil.f32702a.m6436a(this, "LINK"), new AbsHttpCallback() { // from class: com.niming.weipa.ui.setting.SettingActivity.9
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    AppUpdate2 appUpdate2 = (AppUpdate2) JSONUtil.m12169a(result.getData(), AppUpdate2.class);
                    if (ObjectUtils.m30698b(appUpdate2)) {
                        SettingActivity.this.m7133a(appUpdate2);
                        return;
                    }
                    return;
                }
                LogUtils.m31413b("app 信息 未获取到");
            }
        }.setLoadingListener(this, "請求中"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7133a(AppUpdate2 appUpdate2) {
        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29090h, appUpdate2);
        if (VersionUtil.m6696a(C5210a.f29065f, appUpdate2.getVersion_code())) {
            m7127b(appUpdate2);
        } else {
            ToastUtils.m30055a("已是最新版本");
        }
    }

    /* renamed from: b */
    private void m7127b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6748a(appUpdate2);
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }
}
