package com.niming.weipa.p274ui.setting;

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
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment;
import com.niming.weipa.App;
import com.niming.weipa.C4805a;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p274ui.lock.CreateGesturePasswordActivity;
import com.niming.weipa.p274ui.lock.ValidatePasswordActivity;
import com.niming.weipa.p274ui.login.LoginActivity;
import com.niming.weipa.p274ui.scan.ScanQrCodeActivity;
import com.niming.weipa.p274ui.welfare_cards.InputInviteCodeActivity;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.GlideUtils;
import com.shuyu.gsyvideoplayer.p292b.CacheFactory;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* renamed from: com.niming.weipa.ui.setting.SettingActivity */
/* loaded from: classes2.dex */
public class SettingActivity extends BaseActivity {

    /* renamed from: a */
    private UserInfo2 f28718a;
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
    public static void m6832a(Context context) {
        context.startActivity(new Intent(context, SettingActivity.class));
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28718a = getUserInfo2();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        initTitle(this.titleView, "設置");
        this.titleView.setBackgroundColor(getResources().getColor(R.color.main_color));
        if (TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
            this.itemLock.setChecked(false);
        } else {
            this.itemLock.setChecked(true);
        }
        this.itemLock.getRightSwitch().setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SettingActivity.this.m6823c();
            }
        });
        try {
            this.itemCheckUpdate.setRightText(App.f26814a.getPackageManager().getPackageInfo(App.f26814a.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        m6817f();
        new AsyncTaskC5386b().execute(new Void[0]);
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
            if (TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
                m6821d();
            } else {
                this.itemLock.setChecked(true);
            }
        }
    }

    /* renamed from: com.niming.weipa.ui.setting.SettingActivity$b */
    /* loaded from: classes2.dex */
    public class AsyncTaskC5386b extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC5386b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(Void... voidArr) {
            return GlideUtils.m6395c(SettingActivity.this.activity);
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
    public class AsyncTaskC5385a extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC5385a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String doInBackground(Void... voidArr) {
            GlideUtils.m6398a(SettingActivity.this.activity);
            return GlideUtils.m6395c(SettingActivity.this.activity);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            GlideUtils.m6394d(SettingActivity.this.activity);
            ToastUtils.m26589b("清理成功");
            SettingActivity.this.itemCleanCache.setRightText(str);
        }
    }

    @OnClick({R.id.tvSwitch, R.id.item_bind_phone, R.id.item_online_feedback, R.id.item_clean_cache, R.id.item_check_update, R.id.item_find_account, R.id.item_id_card})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.item_bind_phone /* 2131296602 */:
                if (TextUtils.isEmpty(this.f28718a.getBind_mobile())) {
                    FireBaseUtil.m6407a().m6404a("设置-点击绑定手机号");
                    LoginActivity.m7672a(this.activity, 2);
                    return;
                }
                ToastUtils.m26597a("已綁定手機號");
                return;
            case R.id.item_check_update /* 2131296603 */:
                FireBaseUtil.m6407a().m6404a("设置-点击检查更新");
                m6815g();
                return;
            case R.id.item_clean_cache /* 2131296605 */:
                FireBaseUtil.m6407a().m6404a("设置-点击清理缓存");
                WebViewCacheInterceptorInst.m504d().mo503a();
                CacheFactory.m5726a().mo375a(this, null, null);
                new AsyncTaskC5385a().execute(new Void[0]);
                return;
            case R.id.item_find_account /* 2131296606 */:
                ArrayList arrayList = new ArrayList();
                arrayList.add("用身份卡找回");
                arrayList.add("手機號碼找回");
                new AlertSheetDialogFragment.C4777a().m9268b(false).m9266c(false).m9272a(arrayList).m9276a().m9281a(new AlertSheetDialogFragment.AbstractC4781c() { // from class: com.niming.weipa.ui.setting.SettingActivity.3
                    @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.AbstractC4781c
                    /* renamed from: a */
                    public void mo6808a(int i) {
                        if (i == 0) {
                            SettingActivity.this.m6833a();
                        } else if (i == 1) {
                            SettingActivity.this.m6826b();
                        }
                    }
                }).m9277c(this.activity);
                return;
            case R.id.item_id_card /* 2131296607 */:
                FireBaseUtil.m6407a().m6404a("设置-点击显示身份卡");
                IDCardDialogFragment.m6839i().m6840c(this.activity);
                return;
            case R.id.item_online_feedback /* 2131296609 */:
                FireBaseUtil.m6407a().m6404a("设置-点击意见反馈");
                FeedbackReplyActivity.m8585a(this.activity);
                return;
            case R.id.tvSwitch /* 2131297110 */:
                FireBaseUtil.m6407a().m6404a("设置-点击切換帳號");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("用身份卡");
                arrayList2.add("手機號碼");
                new AlertSheetDialogFragment.C4777a().m9268b(false).m9266c(false).m9272a(arrayList2).m9276a().m9281a(new AlertSheetDialogFragment.AbstractC4781c() { // from class: com.niming.weipa.ui.setting.SettingActivity.2
                    @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment.AbstractC4781c
                    /* renamed from: a */
                    public void mo6808a(int i) {
                        if (i == 0) {
                            SettingActivity.this.m6833a();
                        } else if (i == 1) {
                            SettingActivity.this.m6826b();
                        }
                    }
                }).m9277c(this.activity);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6833a() {
        PermissionUtils.m27554b("android.permission-group.CAMERA", "android.permission-group.STORAGE").m27568a(new PermissionUtils.AbstractC1657b() { // from class: com.niming.weipa.ui.setting.SettingActivity.5
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1657b
            public void rationale(PermissionUtils.AbstractC1657b.AbstractC1658a aVar) {
                aVar.mo27536a(true);
            }
        }).m27569a(new PermissionUtils.AbstractC1656a() { // from class: com.niming.weipa.ui.setting.SettingActivity.4
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
            public void onDenied(List<String> list, List<String> list2) {
            }

            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
            public void onGranted(List<String> list) {
                ScanQrCodeActivity.m7122a(SettingActivity.this.activity);
            }
        }).m27544e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m6826b() {
        LoginActivity.m7672a(this.activity, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m6823c() {
        if (TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
            FireBaseUtil.m6407a().m6404a("设置-点击生成锁屏密码");
            CreateGesturePasswordActivity.m7739a(this.activity);
            return;
        }
        FireBaseUtil.m6407a().m6404a("设置-点击关闭锁屏密码");
        ValidatePasswordActivity.m7729a(this.activity, 1, true);
    }

    /* renamed from: d */
    private void m6821d() {
        ConfigUtil.m9667a().m9661b(AbstractC4806a.f26855k);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m6830a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(8)) {
            m6819e();
        } else if (refreshEvent.isCode(11)) {
            m6819e();
        }
    }

    /* renamed from: e */
    private void m6819e() {
        HttpHelper2.m8877a().m8857b(new AbsHttpCallback() { // from class: com.niming.weipa.ui.setting.SettingActivity.6
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    SettingActivity.this.f28718a = (UserInfo2) JSONUtil.m9779a(result.getData(), UserInfo2.class);
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, SettingActivity.this.f28718a);
                    SettingActivity.this.m6817f();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m6817f() {
        if (!TextUtils.isEmpty(this.f28718a.getBind_mobile())) {
            ItemView itemView = this.itemBindPhone;
            itemView.setRightText("已綁定 " + this.f28718a.getBind_mobile());
        } else {
            this.itemBindPhone.setRightText("未綁定");
            this.itemBindPhone.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LoginActivity.m7672a(SettingActivity.this.activity, 1);
                }
            });
        }
        if (this.f28718a.getHas_parent()) {
            this.itemBindInviteCode.setRightText("已綁定");
            return;
        }
        this.itemBindInviteCode.setRightText("未綁定");
        this.itemBindInviteCode.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.setting.SettingActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                InputInviteCodeActivity.m6660a(SettingActivity.this.activity);
            }
        });
    }

    /* renamed from: g */
    private void m6815g() {
        HttpHelper2.m8877a().m8871a(new AbsHttpCallback() { // from class: com.niming.weipa.ui.setting.SettingActivity.9
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    AppUpdate2 appUpdate2 = (AppUpdate2) JSONUtil.m9779a(result.getData(), AppUpdate2.class);
                    if (ObjectUtils.m27072b(appUpdate2)) {
                        SettingActivity.this.m6831a(appUpdate2);
                        return;
                    }
                    return;
                }
                LogUtils.m27671b("app 信息 未获取到");
            }
        }.setLoadingListener(this, "請求中"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6831a(AppUpdate2 appUpdate2) {
        ConfigUtil.m9667a().m9664a(AbstractC4806a.f26852h, appUpdate2);
        if (VersionUtil.m6521a(C4805a.f26830f, appUpdate2.getVersion_code())) {
            m6825b(appUpdate2);
        } else {
            ToastUtils.m26597a("已是最新版本");
        }
    }

    /* renamed from: b */
    private void m6825b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6573a(appUpdate2);
        a.show(getSupportFragmentManager(), a.getClass().getSimpleName());
    }
}
