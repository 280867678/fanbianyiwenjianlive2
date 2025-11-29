package com.limit.cache.p343ui.page.mine;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0055b;
import androidx.core.content.C0453b;
import com.basics.frame.base.BaseActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.just.agentweb.AgentWebConfig;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.dialog.UpdateDialog;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5520t;
import com.limit.cache.p343ui.page.main.UserMangerActivity;
import com.limit.cache.p343ui.page.main.WebViewHtmlDataActivity;
import com.limit.cache.p343ui.page.mine.SettingsActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.UMConfigure;
import p063c.p089d.p090a.p093l.C1443h;
import p063c.p089d.p090a.p093l.C1446k;
import p063c.p089d.p090a.p093l.C1448l;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p426c0.C7086i;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.SettingsActivity */
/* loaded from: classes.dex */
public final class SettingsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private boolean f21980u;

    /* renamed from: v */
    private int f21981v;

    /* renamed from: w */
    private int f21982w;

    /* renamed from: x */
    private int f21983x;

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5914a extends AbstractC5445c<AppVersion> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5914a(boolean z) {
            super(r1, z);
            SettingsActivity.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(AppVersion appVersion) {
            if (appVersion != null) {
                if (appVersion.getIs_new() != 1) {
                    TextView textView = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView != null) {
                        textView.setText("最新版本");
                    }
                    if (SettingsActivity.this.f21980u) {
                        C1465z.m7463e(SettingsActivity.this, "当前已是最新版本");
                    }
                } else if (SettingsActivity.this.f21980u) {
                    TextView textView2 = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView2 != null) {
                        textView2.setTextColor(C0453b.m2466b(SettingsActivity.this, R.color.white));
                    }
                    new UpdateDialog(SettingsActivity.this, appVersion).show(SettingsActivity.this.mo3155c0(), "updateDialog");
                } else {
                    TextView textView3 = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView3 != null) {
                        textView3.setText("发现新版本");
                    }
                }
                SettingsActivity.this.f21980u = true;
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5915b extends AbstractC5445c<HtmlEntiy> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5915b() {
            super(r2, true);
            SettingsActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                if (TextUtils.isEmpty(htmlEntiy.getContent())) {
                    C1465z.m7463e(SettingsActivity.this, "暂无协议");
                    return;
                }
                SettingsActivity settingsActivity = SettingsActivity.this;
                WebViewHtmlDataActivity.m25855I0(settingsActivity, settingsActivity.getString(R.string.user_paper), C7234l.m30623k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5916c extends AbstractC5445c<ConfigEntity> {

        /* renamed from: e */
        final /* synthetic */ DialogInterface f21987e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5916c(DialogInterface dialogInterface) {
            super(r1, false);
            SettingsActivity.this = r1;
            this.f21987e = dialogInterface;
        }

        /* renamed from: l */
        public static final void m26101l(ConfigEntity configEntity) {
            C5354k.f20744a.mo20829B(configEntity);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            C1465z.m7463e(SettingsActivity.this, "缓存清理成功");
            TextView textView = (TextView) SettingsActivity.this.findViewById(R$id.setting_size_pg_t);
            if (textView == null) {
                return;
            }
            textView.setText("0K");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: k */
        public void mo19264h(final ConfigEntity configEntity) {
            SettingsActivity.this.m26080K0();
            new Handler().postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.mine.i0
                @Override // java.lang.Runnable
                public final void run() {
                    SettingsActivity.C5916c.m26101l(configEntity);
                }
            }, 1500L);
            C1465z.m7463e(SettingsActivity.this, "缓存清理成功");
            this.f21987e.dismiss();
        }
    }

    /* renamed from: J0 */
    private final void m26079J0() {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21044k("2", C5520t.m24494a(ApplicationC5319b.f20658h) + "").mo24599k(C1459v.m7424f(this)).mo24598d(new C5914a(this.f21980u));
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: K0 */
    public final void m26080K0() {
        try {
            C1446k.m7381a(this);
            C1446k.m7382b(this);
            AgentWebConfig.clearDiskCache(this);
            TextView textView = (TextView) findViewById(R$id.setting_size_pg_t);
            if (textView == null) {
                return;
            }
            textView.setText("0K");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: L0 */
    private final void m26081L0() {
        new DialogInterfaceC0055b.C0056a(this).mo260e(getString(R.string.tip_clear)).setTitle(getString(R.string.clear_cache)).mo265i(getString(R.string.commit), new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.page.mine.g0
            {
                SettingsActivity.this = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.m26082M0(SettingsActivity.this, dialogInterface, i);
            }
        }).mo261f(getString(R.string.cancel), null).mo268l();
    }

    /* renamed from: M0 */
    public static final void m26082M0(SettingsActivity settingsActivity, DialogInterface dialogInterface, int i) {
        C7234l.m30617e(settingsActivity, "this$0");
        C7234l.m30617e(dialogInterface, "dialog");
        settingsActivity.m26094Y0(dialogInterface);
    }

    /* renamed from: N0 */
    private final void m26083N0() {
        TextView textView = (TextView) findViewById(R$id.setting_size_pg_t);
        if (textView != null) {
            textView.setText(C1446k.m7388h(this));
        }
        TextView textView2 = (TextView) findViewById(R$id.tv_version);
        if (textView2 != null) {
            textView2.setText(C5520t.m24495b(this));
        }
        m26079J0();
    }

    /* renamed from: O0 */
    private final void m26084O0() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.setting_usernameger_l);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(this);
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R$id.setting_clear_l);
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(this);
        }
        findViewById(R.id.relativeLayout4).setOnClickListener(this);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(R$id.setting_xieyi_l);
        if (relativeLayout3 != null) {
            relativeLayout3.setOnClickListener(this);
        }
        ((TextView) findViewById(R$id.tv_info)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.f0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m26085P0(SettingsActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_debug_click)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.h0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m26086Q0(SettingsActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btn_input_finish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.e0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m26087R0(SettingsActivity.this, view);
            }
        });
    }

    /* renamed from: P0 */
    public static final void m26085P0(SettingsActivity settingsActivity, View view) {
        C7234l.m30617e(settingsActivity, "this$0");
        int i = settingsActivity.f21982w + 1;
        settingsActivity.f21982w = i;
        if (i == 10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("渠道号：");
            stringBuffer.append(ApplicationC5319b.f20658h.mo12200c());
            stringBuffer.append("\n友盟渠道号：");
            stringBuffer.append(UMConfigure.sChannel);
            ((TextView) settingsActivity.findViewById(R$id.tv_info)).setText(stringBuffer.toString());
        }
    }

    /* renamed from: Q0 */
    public static final void m26086Q0(SettingsActivity settingsActivity, View view) {
        C7234l.m30617e(settingsActivity, "this$0");
        int i = settingsActivity.f21983x + 1;
        settingsActivity.f21983x = i;
        if (i == 20) {
            ((LinearLayout) settingsActivity.findViewById(R$id.ll_debug)).setVisibility(0);
            settingsActivity.m26095Z0();
        }
    }

    /* renamed from: R0 */
    public static final void m26087R0(SettingsActivity settingsActivity, View view) {
        C7234l.m30617e(settingsActivity, "this$0");
        String obj = ((EditText) settingsActivity.findViewById(R$id.et_input_channel)).getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m15311s("渠道号不能为空", new Object[0]);
            return;
        }
        C1443h.f6857a.mo6769g(settingsActivity, obj);
        ToastUtils.m15311s("重启生效！！！", new Object[0]);
    }

    /* renamed from: S0 */
    private final void m26088S0() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(this);
        } else {
            C5352i.m23812N(this, UserMangerActivity.class);
        }
    }

    /* renamed from: T0 */
    private final void m26089T0() {
        C5456i.m24297b().mo21065u0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5915b());
    }

    /* renamed from: Y0 */
    private final void m26094Y0(DialogInterface dialogInterface) {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21008P("2", C5520t.m24494a(ApplicationC5319b.f20658h) + "").mo24599k(C1459v.m7424f(this)).mo24598d(new C5916c(dialogInterface));
    }

    /* renamed from: Z0 */
    private final void m26095Z0() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("渠道号：");
        stringBuffer.append(ApplicationC5319b.f20658h.mo12200c());
        stringBuffer.append("\n域名：");
        stringBuffer.append(C5354k.m23868h());
        ((TextView) findViewById(R$id.tv_debug)).setText(stringBuffer.toString());
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        String m30304f;
        C7234l.m30617e(view, C6448am.f23976aE);
        switch (view.getId()) {
            case R.id.relativeLayout4 /* 2131362563 */:
                m26079J0();
                return;
            case R.id.setting_clear_l /* 2131362643 */:
                m26081L0();
                int i = this.f21981v + 1;
                this.f21981v = i;
                if (i != 3) {
                    return;
                }
                m30304f = C7086i.m30304f("\n     /" + ((Object) UMConfigure.sAppkey) + "/\n     /" + ((Object) UMConfigure.sChannel) + "/\n     /" + C1448l.m7389a() + "/\n     ");
                C1465z.m7463e(this, m30304f);
                return;
            case R.id.setting_usernameger_l /* 2131362645 */:
                m26088S0();
                return;
            case R.id.setting_xieyi_l /* 2131362646 */:
                m26089T0();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_setting);
        mo12187B0(findViewById(R.id.toolbar));
        m26084O0();
        m26083N0();
        mo12190F0(getString(R.string.sys_setting));
        C1463x.f6874a.mo6790g("mine_setting");
    }
}
