package com.limit.cache.p342ui.page.mine;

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
import androidx.appcompat.app.DialogInterfaceC0065b;
import androidx.core.content.C0464b;
import com.basics.frame.base.BaseActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.just.agentweb.AgentWebConfig;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.dialog.UpdateDialog;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5546t;
import com.limit.cache.p342ui.page.main.UserMangerActivity;
import com.limit.cache.p342ui.page.main.WebViewHtmlDataActivity;
import com.limit.cache.p342ui.page.mine.SettingsActivity;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.UMConfigure;
import p063c.p089d.p090a.p093l.C1461h;
import p063c.p089d.p090a.p093l.C1464k;
import p063c.p089d.p090a.p093l.C1466l;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p424c0.C7113i;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.SettingsActivity */
/* loaded from: classes.dex */
public final class SettingsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private boolean f24132u;

    /* renamed from: v */
    private int f24133v;

    /* renamed from: w */
    private int f24134w;

    /* renamed from: x */
    private int f24135x;

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$a */
    /* loaded from: classes.dex */
    public static final class C5941a extends AbstractC5471c<AppVersion> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5941a(boolean z) {
            super(r1, z);
            SettingsActivity.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(AppVersion appVersion) {
            if (appVersion != null) {
                if (appVersion.getIs_new() != 1) {
                    TextView textView = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView != null) {
                        textView.setText("最新版本");
                    }
                    if (SettingsActivity.this.f24132u) {
                        C1483z.m20581e(SettingsActivity.this, "当前已是最新版本");
                    }
                } else if (SettingsActivity.this.f24132u) {
                    TextView textView2 = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView2 != null) {
                        textView2.setTextColor(C0464b.m24647b(SettingsActivity.this, R.color.white));
                    }
                    new UpdateDialog(SettingsActivity.this, appVersion).show(SettingsActivity.this.m24335c0(), "updateDialog");
                } else {
                    TextView textView3 = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView3 != null) {
                        textView3.setText("发现新版本");
                    }
                }
                SettingsActivity.this.f24132u = true;
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$b */
    /* loaded from: classes.dex */
    public static final class C5942b extends AbstractC5471c<HtmlEntiy> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5942b() {
            super(r2, true);
            SettingsActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                if (TextUtils.isEmpty(htmlEntiy.getContent())) {
                    C1483z.m20581e(SettingsActivity.this, "暂无协议");
                    return;
                }
                SettingsActivity settingsActivity = SettingsActivity.this;
                WebViewHtmlDataActivity.m5911I0(settingsActivity, settingsActivity.getString(R.string.user_paper), C7261l.m1857k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$c */
    /* loaded from: classes.dex */
    public static final class C5943c extends AbstractC5471c<ConfigEntity> {

        /* renamed from: e */
        final /* synthetic */ DialogInterface f24139e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5943c(DialogInterface dialogInterface) {
            super(r1, false);
            SettingsActivity.this = r1;
            this.f24139e = dialogInterface;
        }

        /* renamed from: l */
        public static final void m5710l(ConfigEntity configEntity) {
            C5379k.f22897a.m7477B(configEntity);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            C1483z.m20581e(SettingsActivity.this, "缓存清理成功");
            TextView textView = (TextView) SettingsActivity.this.findViewById(R$id.setting_size_pg_t);
            if (textView == null) {
                return;
            }
            textView.setText("0K");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: k */
        public void mo5349h(final ConfigEntity configEntity) {
            SettingsActivity.this.m5730K0();
            new Handler().postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.mine.i0
                @Override // java.lang.Runnable
                public final void run() {
                    SettingsActivity.C5943c.m5710l(configEntity);
                }
            }, 1500L);
            C1483z.m20581e(SettingsActivity.this, "缓存清理成功");
            this.f24139e.dismiss();
        }
    }

    /* renamed from: J0 */
    private final void m5731J0() {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7147k("2", C5546t.m6950a(ApplicationC5344b.f22811h) + "").m2454k(C1477v.m20621f(this)).mo2376d(new C5941a(this.f24132u));
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: K0 */
    public final void m5730K0() {
        try {
            C1464k.m20659a(this);
            C1464k.m20658b(this);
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
    private final void m5729L0() {
        new DialogInterfaceC0065b.C0066a(this).m26425e(getString(R.string.tip_clear)).setTitle(getString(R.string.clear_cache)).m26421i(getString(R.string.commit), new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.page.mine.g0
            {
                SettingsActivity.this = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.m5728M0(SettingsActivity.this, dialogInterface, i);
            }
        }).m26424f(getString(R.string.cancel), null).m26418l();
    }

    /* renamed from: M0 */
    public static final void m5728M0(SettingsActivity settingsActivity, DialogInterface dialogInterface, int i) {
        C7261l.m1863e(settingsActivity, "this$0");
        C7261l.m1863e(dialogInterface, "dialog");
        settingsActivity.m5716Y0(dialogInterface);
    }

    /* renamed from: N0 */
    private final void m5727N0() {
        TextView textView = (TextView) findViewById(R$id.setting_size_pg_t);
        if (textView != null) {
            textView.setText(C1464k.m20652h(this));
        }
        TextView textView2 = (TextView) findViewById(R$id.tv_version);
        if (textView2 != null) {
            textView2.setText(C5546t.m6949b(this));
        }
        m5731J0();
    }

    /* renamed from: O0 */
    private final void m5726O0() {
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
                SettingsActivity.m5725P0(SettingsActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_debug_click)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.h0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m5724Q0(SettingsActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btn_input_finish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.e0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m5723R0(SettingsActivity.this, view);
            }
        });
    }

    /* renamed from: P0 */
    public static final void m5725P0(SettingsActivity settingsActivity, View view) {
        C7261l.m1863e(settingsActivity, "this$0");
        int i = settingsActivity.f24134w + 1;
        settingsActivity.f24134w = i;
        if (i == 10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("渠道号：");
            stringBuffer.append(ApplicationC5344b.f22811h.m14606c());
            stringBuffer.append("\n友盟渠道号：");
            stringBuffer.append(UMConfigure.sChannel);
            ((TextView) settingsActivity.findViewById(R$id.tv_info)).setText(stringBuffer.toString());
        }
    }

    /* renamed from: Q0 */
    public static final void m5724Q0(SettingsActivity settingsActivity, View view) {
        C7261l.m1863e(settingsActivity, "this$0");
        int i = settingsActivity.f24135x + 1;
        settingsActivity.f24135x = i;
        if (i == 20) {
            ((LinearLayout) settingsActivity.findViewById(R$id.ll_debug)).setVisibility(0);
            settingsActivity.m5715Z0();
        }
    }

    /* renamed from: R0 */
    public static final void m5723R0(SettingsActivity settingsActivity, View view) {
        C7261l.m1863e(settingsActivity, "this$0");
        String obj = ((EditText) settingsActivity.findViewById(R$id.et_input_channel)).getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m14501s("渠道号不能为空", new Object[0]);
            return;
        }
        C1461h.f6863a.m20673g(settingsActivity, obj);
        ToastUtils.m14501s("重启生效！！！", new Object[0]);
    }

    /* renamed from: S0 */
    private final void m5722S0() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(this);
        } else {
            C5377i.m7524N(this, UserMangerActivity.class);
        }
    }

    /* renamed from: T0 */
    private final void m5721T0() {
        C5482i.m7101b().m7126u0().m2454k(C1477v.m20621f(this)).mo2376d(new C5942b());
    }

    /* renamed from: Y0 */
    private final void m5716Y0(DialogInterface dialogInterface) {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7183P("2", C5546t.m6950a(ApplicationC5344b.f22811h) + "").m2454k(C1477v.m20621f(this)).mo2376d(new C5943c(dialogInterface));
    }

    /* renamed from: Z0 */
    private final void m5715Z0() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("渠道号：");
        stringBuffer.append(ApplicationC5344b.f22811h.m14606c());
        stringBuffer.append("\n域名：");
        stringBuffer.append(C5379k.m7462h());
        ((TextView) findViewById(R$id.tv_debug)).setText(stringBuffer.toString());
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        String m2154f;
        C7261l.m1863e(view, C6475am.f26137aE);
        switch (view.getId()) {
            case R.id.relativeLayout4 /* 2131362563 */:
                m5731J0();
                return;
            case R.id.setting_clear_l /* 2131362643 */:
                m5729L0();
                int i = this.f24133v + 1;
                this.f24133v = i;
                if (i != 3) {
                    return;
                }
                m2154f = C7113i.m2154f("\n     /" + ((Object) UMConfigure.sAppkey) + "/\n     /" + ((Object) UMConfigure.sChannel) + "/\n     /" + C1466l.m20651a() + "/\n     ");
                C1483z.m20581e(this, m2154f);
                return;
            case R.id.setting_usernameger_l /* 2131362645 */:
                m5722S0();
                return;
            case R.id.setting_xieyi_l /* 2131362646 */:
                m5721T0();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_setting);
        m14616B0(findViewById(R.id.toolbar));
        m5726O0();
        m5727N0();
        m14612F0(getString(R.string.sys_setting));
        C1481x.f6880a.m20602g("mine_setting");
    }
}
