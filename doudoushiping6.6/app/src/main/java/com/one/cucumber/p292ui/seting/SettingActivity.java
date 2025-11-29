package com.one.cucumber.p292ui.seting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.p022v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BackBaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LiveLoginInfo;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.UserParamsBean;
import com.one.cucumber.entity.event.LoginOutEvent;
import com.one.cucumber.entity.event.RefreshUploadVideoDataEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.login.BindPhoneActivity;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.login.ModifyPwdActivity;
import com.one.cucumber.p292ui.mine.UploadService;
import com.one.cucumber.p292ui.mine.UserManagerActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10651az;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p300c.C10688a;
import de.greenrobot.event.EventBus;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.seting.SettingActivity */
/* loaded from: classes4.dex */
public class SettingActivity extends BackBaseActivity {

    /* renamed from: j */
    public static final int f34039j = 1001;

    /* renamed from: k */
    private static UserInfoBean f34040k;

    /* renamed from: l */
    private static AlertDialog f34041l;

    /* renamed from: d */
    TextView f34042d;

    /* renamed from: e */
    TextView f34043e;

    /* renamed from: f */
    TextView f34044f;

    /* renamed from: g */
    TextView f34045g;

    /* renamed from: h */
    TextView f34046h;

    /* renamed from: i */
    TextView f34047i;

    /* renamed from: m */
    private final HandlerC10116a f34048m = new HandlerC10116a(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.seting.SettingActivity$a */
    /* loaded from: classes4.dex */
    public static class HandlerC10116a extends Handler {

        /* renamed from: a */
        private final WeakReference<SettingActivity> f34056a;

        public HandlerC10116a(SettingActivity settingActivity) {
            this.f34056a = new WeakReference<>(settingActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f34056a.get() != null && SettingActivity.f34041l != null && SettingActivity.f34041l.isShowing()) {
                SettingActivity.f34041l.dismiss();
            }
        }
    }

    /* renamed from: a */
    public static void m38098a(Context context, UserInfoBean userInfoBean) {
        f34040k = userInfoBean;
        context.startActivity(new Intent(context, SettingActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BackBaseActivity, com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.one.cucumber.base.BackBaseActivity
    /* renamed from: b */
    public int mo37851b() {
        return C8607R.string.setting;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m38085i();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_setting;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f34042d = (TextView) findViewById(C8607R.C8610id.setting_size_pg_t);
        this.f34043e = (TextView) findViewById(C8607R.C8610id.setting_version_t);
        this.f34044f = (TextView) findViewById(C8607R.C8610id.tv_isUpdate);
        this.f34045g = (TextView) findViewById(C8607R.C8610id.tv_phone);
        this.f34046h = (TextView) findViewById(C8607R.C8610id.tv_signout);
        this.f34047i = (TextView) findViewById(C8607R.C8610id.tv_language);
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.rl_userinfo, C8607R.C8610id.rl_phone, C8607R.C8610id.rl_password, C8607R.C8610id.rl_clear, C8607R.C8610id.rl_language, C8607R.C8610id.rl_curr_version, C8607R.C8610id.rl_protocol, C8607R.C8610id.tv_signout);
    }

    @Override // com.one.cucumber.base.BaseActivity, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        UserInfoBean userInfoBean;
        int id = view.getId();
        if (id == C8607R.C8610id.rl_userinfo) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30201b);
            if (C10537c.m36867b(this.mContext)) {
                if (f34040k != null) {
                    Intent intent = new Intent(this, UserManagerActivity.class);
                    intent.putExtra(C8911g.f28995E, f34040k);
                    startActivity(intent);
                    return;
                }
                LoginActivity.m39795a(this.mContext);
            }
        } else if (id == C8607R.C8610id.rl_phone) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30202c);
            if (C10537c.m36867b(this.mContext)) {
                if (f34040k.getPhone() == null || f34040k.getPhone().equals("")) {
                    startActivityForResult(new Intent(this, BindPhoneActivity.class), 1001);
                }
            }
        } else if (id == C8607R.C8610id.rl_password) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30203d);
            if (!C10537c.m36867b(this.mContext) || (userInfoBean = f34040k) == null) {
                return;
            }
            if (userInfoBean.getPhone() == null || f34040k.getPhone().equals("")) {
                C10650ay.m36472a(C8607R.string.pls_bind_phone);
            } else {
                ModifyPwdActivity.m39779a(this, f34040k.getPhone(), f34040k.getCountryCode());
            }
        } else if (id == C8607R.C8610id.rl_clear) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30204e);
            m38090d();
        } else if (id == C8607R.C8610id.rl_language) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30205f);
            LanguageActivity.m38099a(this);
        } else if (id == C8607R.C8610id.rl_curr_version) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30207h);
            C10651az.m36458a().m36456a(this.mContext, true, true, null, new C10651az.AbstractC10668a() { // from class: com.one.cucumber.ui.seting.SettingActivity.1
                @Override // com.one.cucumber.utils.C10651az.AbstractC10668a
                /* renamed from: a */
                public void mo36393a(int i) {
                }
            });
        } else if (id == C8607R.C8610id.rl_protocol) {
            C8932e.m41311a("我的", C9025c.C9102z.C9117o.f30200a, C9025c.C9102z.C9117o.f30208i);
            XieYiActivity.m38080a(this);
        } else if (id == C8607R.C8610id.tv_signout) {
            m38084j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m38086h() {
        C8940b.m41306a(C8915i.f29281cr, LiveLoginInfo.class).m41253a(new RequestCallback<LiveLoginInfo>() { // from class: com.one.cucumber.ui.seting.SettingActivity.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<LiveLoginInfo> baseModel2, boolean z) {
                if (baseModel2.dataList.size() > 0) {
                    C10633an.m36595a().m36582a(C8911g.f29005O, baseModel2.dataList.get(0).getToken());
                    C10633an.m36595a().m36591a(baseModel2.dataList.get(0));
                    C10688a.m36253a().m36252a(SettingActivity.this.getmContext());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && i2 == 1001) {
            m38082l();
            this.f34045g.setText(intent.getStringExtra("phone"));
            f34040k.setPhone(intent.getStringExtra("phone"));
            C10633an.m36595a().m36587a(f34040k);
        }
    }

    /* renamed from: i */
    private void m38085i() {
        double d;
        f34040k = C10633an.m36595a().m36558l();
        Double.isNaN(C10723w.m36044a(C10723w.m36033b()));
        this.f34042d.setText(C10724x.m35998a(Double.valueOf((d / 1024.0d) / 1024.0d)) + " M");
        try {
            String str = getString(C8607R.string.now_version) + " v" + m38089e() + AbstractC17582d.f55805a + Integer.parseInt(C8915i.f29237c.replace("dd", ""));
            if (C10633an.m36595a().m36551s() != -1) {
                str = str + AbstractC17582d.f55805a + C10633an.m36595a().m36551s();
            }
            this.f34043e.setText(str);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        this.f34044f.setText(getString(BaseApplication.getInstance().isUpdate() ? C8607R.string.update_version : C8607R.string.last_version));
        UserInfoBean userInfoBean = f34040k;
        if (userInfoBean != null) {
            this.f34045g.setText(userInfoBean.getPhone());
        }
        this.f34046h.setVisibility(isLogin() ? 0 : 4);
        int b = C10633an.m36595a().m36576b(LanguageActivity.f34031d, C8890b.f28913k);
        if (b == 1) {
            this.f34047i.setText(getString(C8607R.string.traditional_chinese));
        } else if (b == 2) {
            this.f34047i.setText(getString(C8607R.string.english));
        } else if (b == 3) {
            this.f34047i.setText(getString(C8607R.string.simplified_chinese));
        }
    }

    /* renamed from: j */
    private void m38084j() {
        new AlertDialog.Builder(this).setTitle(getString(C8607R.string.logout_sure)).setNegativeButton(getString(C8607R.string.cancel), $$Lambda$SettingActivity$u9qP1PxWbgrxTl3i2doaTeZ42A.INSTANCE).setPositiveButton(getString(C8607R.string.sure), new DialogInterface.OnClickListener() { // from class: com.one.cucumber.ui.seting.-$$Lambda$SettingActivity$N0nhRK_sdBPvKwKlFsn1fZXUUyw
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingActivity.this.m38097a(dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38097a(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        m38092c();
        UploadService.m38762b(this, null);
    }

    /* renamed from: c */
    public void m38092c() {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29163af, String.class).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.seting.SettingActivity.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                EventBus.getDefault().post(new RefreshUploadVideoDataEvent(-1));
                C10633an.m36595a().m36584a(C8911g.f29029aL, 0);
                C10633an.m36595a().m36573c();
                SettingActivity.this.m38083k();
                SettingActivity.this.m38081m();
                EventBus.getDefault().post(new LoginOutEvent());
                SettingActivity.this.finish();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SettingActivity.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m38083k() {
        C8940b.m41306a(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.seting.SettingActivity.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                ArrayList<UserInfoBean> arrayList = baseModel2.dataList;
                if (arrayList != null && arrayList.get(0) != null) {
                    C10688a.m36253a().m36249b(SettingActivity.this);
                    UserInfoBean unused = SettingActivity.f34040k = arrayList.get(0);
                    C10633an.m36595a().m36587a(SettingActivity.f34040k);
                    SettingActivity.this.m38086h();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                SettingActivity.this.hideWaitingDialog();
            }
        });
    }

    /* renamed from: l */
    private void m38082l() {
        f34041l = new AlertDialog.Builder(this).setView(LayoutInflater.from(this.mContext).inflate(C8607R.C8611layout.layout_dialog_modify_phone, (ViewGroup) null)).create();
        AlertDialog alertDialog = f34041l;
        if (alertDialog != null && alertDialog.isShowing()) {
            f34041l.show();
        }
        this.f34048m.sendMessageDelayed(new Message(), C6676a.f21793f);
    }

    /* renamed from: d */
    public void m38090d() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(C8607R.string.clear_cache)).setMessage(getString(C8607R.string.clear_cache_now));
        builder.setPositiveButton(getString(C8607R.string.sure), new DialogInterface.OnClickListener() { // from class: com.one.cucumber.ui.seting.SettingActivity.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                double d;
                C10723w.m36039a(C10723w.m36033b().getPath(), true);
                Double.isNaN(C10723w.m36044a(C10723w.m36033b()));
                SettingActivity.this.f34042d.setText(C10724x.m35998a(Double.valueOf((d / 1024.0d) / 1024.0d)) + " M");
                dialogInterface.dismiss();
                SettingActivity.this.f34042d.setTextColor(SettingActivity.this.getResources().getColor(C8607R.color.white));
            }
        });
        builder.setNegativeButton(C8607R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.one.cucumber.ui.seting.SettingActivity.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.create().show();
    }

    /* renamed from: e */
    public String m38089e() throws PackageManager.NameNotFoundException {
        return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m38081m() {
        C8940b.m41306a(C8915i.f29165ah, UserParamsBean.class).m41253a(new RequestCallback<UserParamsBean>() { // from class: com.one.cucumber.ui.seting.SettingActivity.7
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserParamsBean> baseModel2, boolean z) {
                ArrayList<UserParamsBean> arrayList = baseModel2.dataList;
                if (arrayList != null && arrayList.get(0) != null) {
                    C10633an.m36595a().m36584a(C8911g.f29032aO, arrayList.get(0).getIsReward());
                    C10633an.m36595a().m36582a(C8911g.f29030aM, arrayList.get(0).getShare_url());
                    C10633an.m36595a().m36582a(C8911g.f29063ax, arrayList.get(0).getPotato_url());
                    C10624ag.m36660a("TCT", "(PreferencesConstant.USER_MOV_HEADER=" + arrayList.get(0).getMovHeader());
                    C10624ag.m36660a("TCT", "(PreferencesConstant.USER_WATER_MARK=" + arrayList.get(0).getMovWatermark());
                    C10633an.m36595a().m36582a(C8911g.f29064ay, arrayList.get(0).getMovHeader());
                    C10633an.m36595a().m36582a(C8911g.f29065az, arrayList.get(0).getMovWatermark());
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                C10633an.m36595a().m36582a(C8911g.f29064ay, "");
                C10633an.m36595a().m36582a(C8911g.f29065az, "");
            }
        });
    }
}
