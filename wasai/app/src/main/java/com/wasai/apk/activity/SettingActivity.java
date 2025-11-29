package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.p025v4.content.FileProvider;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.UpdateBean;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.MyDataCleanManager;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.FileCallBack;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class SettingActivity extends BaseActivity {
    @BindView
    TextView mCacheNumberTv;
    @BindView
    TextView mCheckTv;
    @BindView
    ImageView mSoundIv;
    @BindView
    ImageView mVibrateIv;
    private HandlerC5329a mHandler = new HandlerC5329a(this);
    private final int DONE = 1;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_setting_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.setting_center);
        initView();
    }

    private void initView() {
        this.mSoundIv.setSelected(SharedPreferenceHelper.m4329f(getApplicationContext()));
        this.mVibrateIv.setSelected(SharedPreferenceHelper.m4327g(getApplicationContext()));
        if (!TextUtils.isEmpty("1.1.6")) {
            this.mCheckTv.setText("1.1.6");
        }
        try {
            this.mCacheNumberTv.setText(MyDataCleanManager.m3844a(getApplicationContext()));
            this.mCacheNumberTv.setVisibility(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        AppManager.m4489h().m4498b(new OnCommonListener<UserCenterBean>() { // from class: com.wasai.apk.activity.SettingActivity.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(UserCenterBean userCenterBean) {
                if (userCenterBean != null) {
                    SettingActivity.this.refreshSwitch(userCenterBean);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshSwitch(UserCenterBean userCenterBean) {
        View findViewById = findViewById(R.id.video_chat_iv);
        View findViewById2 = findViewById(R.id.audio_chat_iv);
        View findViewById3 = findViewById(R.id.private_chat_iv);
        if (userCenterBean != null) {
            boolean z = false;
            findViewById2.setSelected(userCenterBean.t_voice_switch == 1);
            findViewById3.setSelected(userCenterBean.t_text_switch == 1);
            if (userCenterBean.t_is_not_disturb == 1) {
                z = true;
            }
            findViewById.setSelected(z);
        }
        findViewById.setTag(1);
        findViewById2.setTag(2);
        findViewById3.setTag(3);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.activity.SettingActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(final View view) {
                SettingActivity.this.mContext.showLoadingDialog();
                final int parseInt = Integer.parseInt(view.getTag().toString());
                int i = 1;
                final boolean z2 = !view.isSelected();
                HashMap hashMap = new HashMap();
                hashMap.put("userId", SettingActivity.this.mContext.getUserId());
                hashMap.put("chatType", Integer.valueOf(parseInt));
                if (!z2) {
                    i = 0;
                }
                hashMap.put("switchType", Integer.valueOf(i));
                OkHttpUtils.m387e().m380a(ChatApi.f21928cr).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.SettingActivity.2.1
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i2) {
                        if (!SettingActivity.this.isFinishing()) {
                            SettingActivity.this.mContext.dismissLoadingDialog();
                            if (baseResponse == null || baseResponse.m_istatus != 1) {
                                ToastUtil.m3822a(SettingActivity.this.mContext, (int) R.string.system_error);
                                return;
                            }
                            view.setSelected(z2);
                            if (!z2) {
                                ToastUtil.m3822a(SettingActivity.this.mContext, new int[]{R.string.swtich_off_alert_video, R.string.swtich_off_alert_audio, R.string.swtich_off_alert_private}[parseInt - 1]);
                            }
                        }
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i2) {
                        super.onError(eVar, exc, i2);
                        if (!SettingActivity.this.isFinishing()) {
                            SettingActivity.this.mContext.dismissLoadingDialog();
                        }
                    }
                });
            }
        };
        findViewById.setOnClickListener(onClickListener);
        findViewById2.setOnClickListener(onClickListener);
        findViewById3.setOnClickListener(onClickListener);
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.black_tv /* 2131296378 */:
                startActivity(new Intent(this, BlackListActivity.class));
                return;
            case R.id.check_rl /* 2131296481 */:
                showLoadingDialog();
                checkUpdate();
                return;
            case R.id.clear_cache_tv /* 2131296488 */:
                showLoadingDialog();
                clearAppCache();
                return;
            case R.id.exit_tv /* 2131296634 */:
                AppManager.m4489h().m4501a(null, false);
                return;
            case R.id.opinion_rl /* 2131297020 */:
                startActivity(new Intent(getApplicationContext(), OpinionActivity.class));
                return;
            case R.id.sound_iv /* 2131297225 */:
                if (this.mSoundIv.isSelected()) {
                    this.mSoundIv.setSelected(false);
                    SharedPreferenceHelper.m4343b(getApplicationContext(), false);
                    return;
                }
                this.mSoundIv.setSelected(true);
                SharedPreferenceHelper.m4343b(getApplicationContext(), true);
                return;
            case R.id.vibrate_iv /* 2131297444 */:
                if (this.mVibrateIv.isSelected()) {
                    this.mVibrateIv.setSelected(false);
                    SharedPreferenceHelper.m4338c(getApplicationContext(), false);
                    return;
                }
                this.mVibrateIv.setSelected(true);
                SharedPreferenceHelper.m4338c(getApplicationContext(), true);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.wasai.apk.activity.SettingActivity$3] */
    public void clearAppCache() {
        new Thread() { // from class: com.wasai.apk.activity.SettingActivity.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    MyDataCleanManager.m3842b(SettingActivity.this.getApplicationContext());
                    SettingActivity.this.mHandler.sendEmptyMessage(1);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }

    private void checkUpdate() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21821aq).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UpdateBean>>() { // from class: com.wasai.apk.activity.SettingActivity.4
            /* renamed from: a */
            public void onResponse(BaseResponse<UpdateBean> baseResponse, int i) {
                UpdateBean updateBean;
                SettingActivity.this.dismissLoadingDialog();
                if (baseResponse != null && baseResponse.m_istatus == 1 && (updateBean = baseResponse.m_object) != null) {
                    String str = updateBean.t_version;
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("1.1.6")) {
                        if (!"1.1.6".equals(str)) {
                            SettingActivity.this.showUpdateDialog(updateBean);
                        } else {
                            ToastUtil.m3822a(SettingActivity.this.getApplicationContext(), (int) R.string.already_the_latest);
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(SettingActivity.this.getApplicationContext(), (int) R.string.system_error);
                SettingActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpdateDialog(UpdateBean updateBean) {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_update_layout, (ViewGroup) null);
        setUpdateDialogView(inflate, dialog, updateBean);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setUpdateDialogView(View view, final Dialog dialog, final UpdateBean updateBean) {
        TextView textView = (TextView) view.findViewById(R.id.des_tv);
        String str = updateBean.t_version_depict;
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        }
        final TextView textView2 = (TextView) view.findViewById(R.id.update_tv);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SettingActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.setCancelable(false);
                SettingActivity.this.downloadApkFile(updateBean, dialog, textView2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadApkFile(UpdateBean updateBean, final Dialog dialog, final TextView textView) {
        String str = updateBean.t_download_url;
        if (TextUtils.isEmpty(str)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.update_fail);
            return;
        }
        File file = new File(C6043h.f23064b);
        if (file.exists() || file.mkdir()) {
            File file2 = new File(Constant.f21967f);
            if (file2.exists()) {
                C6043h.m3865a(file2.getPath());
            } else if (!file2.mkdir()) {
                return;
            }
            OkHttpUtils.m388d().m380a(str).m384a().m350b(new FileCallBack(Constant.f21967f, "chatNew.apk") { // from class: com.wasai.apk.activity.SettingActivity.6
                @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                }

                @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void inProgress(float f, long j, int i) {
                    super.inProgress(f, j, i);
                    textView.setText(((int) (f * 100.0f)) + SettingActivity.this.getResources().getString(R.string.percent));
                }

                /* renamed from: a */
                public void onResponse(File file3, int i) {
                    try {
                        dialog.dismiss();
                        if (file3 == null || !file3.exists() || !file3.isFile()) {
                            ToastUtil.m3822a(SettingActivity.this.getApplicationContext(), (int) R.string.update_fail);
                        } else {
                            SettingActivity.this.checkIsAndroidO(file3);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        dialog.dismiss();
                        ToastUtil.m3822a(SettingActivity.this.getApplicationContext(), (int) R.string.update_fail);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIsAndroidO(File file) {
        if (Build.VERSION.SDK_INT >= 26) {
            boolean canRequestPackageInstalls = getPackageManager().canRequestPackageInstalls();
            C6047k.m3851a("=====未知来源安装权限: " + canRequestPackageInstalls);
            if (canRequestPackageInstalls) {
                installApk(file);
            } else {
                showUnkownPermissionDialog();
            }
        } else {
            installApk(file);
        }
    }

    private void showUnkownPermissionDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_set_unkown_permission_layout, (ViewGroup) null);
        setUnkownDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setUnkownDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SettingActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.set_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SettingActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    SettingActivity.this.startActivityForResult(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES"), 10086);
                }
                dialog.dismiss();
            }
        });
    }

    private void installApk(File file) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setFlags(268435456);
            Context applicationContext = getApplicationContext();
            Uri uriForFile = FileProvider.getUriForFile(applicationContext, getPackageName() + ".fileProvider", file);
            intent.addFlags(1);
            intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        } else {
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
        }
        startActivity(intent);
    }

    /* renamed from: com.wasai.apk.activity.SettingActivity$a */
    /* loaded from: classes2.dex */
    private static class HandlerC5329a extends Handler {

        /* renamed from: a */
        private WeakReference<SettingActivity> f21259a;

        HandlerC5329a(SettingActivity settingActivity) {
            this.f21259a = new WeakReference<>(settingActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            SettingActivity settingActivity = this.f21259a.get();
            if (settingActivity != null) {
                settingActivity.clearDone();
                settingActivity.dismissLoadingDialog();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDone() {
        this.mCacheNumberTv.setText(getResources().getString(R.string.cache_des));
        ToastUtil.m3822a(getApplicationContext(), (int) R.string.clear_done);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HandlerC5329a aVar = this.mHandler;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && Build.VERSION.SDK_INT >= 26) {
            boolean canRequestPackageInstalls = getPackageManager().canRequestPackageInstalls();
            File file = new File(Constant.f21967f, "chatNew.apk");
            if (file.exists() && canRequestPackageInstalls) {
                installApk(file);
            }
        }
    }
}
