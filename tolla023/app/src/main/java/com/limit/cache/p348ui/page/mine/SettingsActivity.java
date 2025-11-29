package com.limit.cache.p348ui.page.mine;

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
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.dialog.UpdateDialog;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5689y;
import com.limit.cache.p348ui.page.main.UserMangerActivity;
import com.limit.cache.p348ui.page.main.WebViewHtmlDataActivity;
import com.limit.cache.p348ui.page.mine.SettingsActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.UMConfigure;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1476h;
import p063c.p089d.p090a.p093l.C1480l;
import p063c.p089d.p090a.p093l.C1482m;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.p429c0.C7455i;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.SettingsActivity */
/* loaded from: classes.dex */
public final class SettingsActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: u */
    private boolean f24780u;

    /* renamed from: v */
    private int f24781v;

    /* renamed from: w */
    private int f24782w;

    /* renamed from: x */
    private int f24783x;

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$a */
    /* loaded from: classes.dex */
    public static final class C6234a extends AbstractC5583c<AppVersion> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6234a(boolean z) {
            super(r1, z);
            SettingsActivity.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(AppVersion appVersion) {
            if (appVersion != null) {
                if (appVersion.getIs_new() != 1) {
                    TextView textView = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView != null) {
                        textView.setText("最新版本");
                    }
                    if (SettingsActivity.this.f24780u) {
                        C1467b0.m21713e(SettingsActivity.this, "当前已是最新版本");
                    }
                } else if (SettingsActivity.this.f24780u) {
                    TextView textView2 = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView2 != null) {
                        textView2.setTextColor(C0464b.m25682b(SettingsActivity.this, R.color.white));
                    }
                    new UpdateDialog(SettingsActivity.this, appVersion).show(SettingsActivity.this.m25370m0(), "updateDialog");
                } else {
                    TextView textView3 = (TextView) SettingsActivity.this.findViewById(R$id.tv_isUpdate);
                    if (textView3 != null) {
                        textView3.setText("发现新版本");
                    }
                }
                SettingsActivity.this.f24780u = true;
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$b */
    /* loaded from: classes.dex */
    public static final class C6235b extends AbstractC5583c<HtmlEntiy> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6235b() {
            super(r2, true);
            SettingsActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                if (TextUtils.isEmpty(htmlEntiy.getContent())) {
                    C1467b0.m21713e(SettingsActivity.this, "暂无协议");
                    return;
                }
                SettingsActivity settingsActivity = SettingsActivity.this;
                WebViewHtmlDataActivity.m6186S0(settingsActivity, settingsActivity.getString(R.string.user_paper), C7603l.m1974k(htmlEntiy.getContent(), ""));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.SettingsActivity$c */
    /* loaded from: classes.dex */
    public static final class C6236c extends AbstractC5583c<ConfigEntity> {

        /* renamed from: e */
        final /* synthetic */ DialogInterface f24787e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6236c(DialogInterface dialogInterface) {
            super(r1, false);
            SettingsActivity.this = r1;
            this.f24787e = dialogInterface;
        }

        /* renamed from: m */
        public static final void m5976m(ConfigEntity configEntity) {
            C5479l.f23177a.m8272F(configEntity);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            C1467b0.m21713e(SettingsActivity.this, "缓存清理成功");
            TextView textView = (TextView) SettingsActivity.this.findViewById(R$id.setting_size_pg_t);
            if (textView == null) {
                return;
            }
            textView.setText("0K");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: l */
        public void mo5480i(final ConfigEntity configEntity) {
            SettingsActivity.this.m5996U0();
            new Handler().postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.mine.i0
                @Override // java.lang.Runnable
                public final void run() {
                    SettingsActivity.C6236c.m5976m(configEntity);
                }
            }, 1500L);
            C1467b0.m21713e(SettingsActivity.this, "缓存清理成功");
            this.f24787e.dismiss();
        }
    }

    /* renamed from: T0 */
    private final void m5997T0() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7892k("2", C5689y.m7605a(ApplicationC5437b.f23061h) + "").m2583k(C1493w.m21634f(this)).mo2505d(new C6234a(this.f24780u));
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: U0 */
    public final void m5996U0() {
        try {
            C1480l.m21676a(this);
            C1480l.m21675b(this);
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
    /* renamed from: V0 */
    private final void m5995V0() {
        new DialogInterfaceC0065b.C0066a(this).m27460e(getString(R.string.tip_clear)).setTitle(getString(R.string.clear_cache)).m27456i(getString(R.string.commit), new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.page.mine.g0
            {
                SettingsActivity.this = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.m5994W0(SettingsActivity.this, dialogInterface, i);
            }
        }).m27459f(getString(R.string.cancel), null).m27453l();
    }

    /* renamed from: W0 */
    public static final void m5994W0(SettingsActivity settingsActivity, DialogInterface dialogInterface, int i) {
        C7603l.m1980e(settingsActivity, "this$0");
        C7603l.m1980e(dialogInterface, "dialog");
        settingsActivity.m5982i1(dialogInterface);
    }

    /* renamed from: X0 */
    private final void m5993X0() {
        TextView textView = (TextView) findViewById(R$id.setting_size_pg_t);
        if (textView != null) {
            textView.setText(C1480l.m21669h(this));
        }
        TextView textView2 = (TextView) findViewById(R$id.tv_version);
        if (textView2 != null) {
            textView2.setText(C5689y.m7604b(this));
        }
        m5997T0();
    }

    /* renamed from: Y0 */
    private final void m5992Y0() {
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
                SettingsActivity.m5991Z0(SettingsActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_debug_click)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.h0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m5990a1(SettingsActivity.this, view);
            }
        });
        ((Button) findViewById(R$id.btn_input_finish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.e0
            {
                SettingsActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.m5989b1(SettingsActivity.this, view);
            }
        });
    }

    /* renamed from: Z0 */
    public static final void m5991Z0(SettingsActivity settingsActivity, View view) {
        C7603l.m1980e(settingsActivity, "this$0");
        int i = settingsActivity.f24782w + 1;
        settingsActivity.f24782w = i;
        if (i == 10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("渠道号：");
            stringBuffer.append(ApplicationC5437b.f23061h.m15543c());
            stringBuffer.append("\n友盟渠道号：");
            stringBuffer.append(UMConfigure.sChannel);
            ((TextView) settingsActivity.findViewById(R$id.tv_info)).setText(stringBuffer.toString());
        }
    }

    /* renamed from: a1 */
    public static final void m5990a1(SettingsActivity settingsActivity, View view) {
        C7603l.m1980e(settingsActivity, "this$0");
        int i = settingsActivity.f24783x + 1;
        settingsActivity.f24783x = i;
        if (i == 20) {
            ((LinearLayout) settingsActivity.findViewById(R$id.ll_debug)).setVisibility(0);
            settingsActivity.m5981j1();
        }
    }

    /* renamed from: b1 */
    public static final void m5989b1(SettingsActivity settingsActivity, View view) {
        C7603l.m1980e(settingsActivity, "this$0");
        String obj = ((EditText) settingsActivity.findViewById(R$id.et_input_channel)).getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m15411t("渠道号不能为空", new Object[0]);
            return;
        }
        C1476h.f6867a.m21694g(settingsActivity, obj);
        ToastUtils.m15411t("重启生效！！！", new Object[0]);
    }

    /* renamed from: c1 */
    private final void m5988c1() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(this);
        } else {
            C5477j.m8322U(this, UserMangerActivity.class);
        }
    }

    /* renamed from: d1 */
    private final void m5987d1() {
        C5594i.m7839b().m7945O0().m2583k(C1493w.m21634f(this)).mo2505d(new C6235b());
    }

    /* renamed from: i1 */
    private final void m5982i1(DialogInterface dialogInterface) {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7924Z("2", C5689y.m7605a(ApplicationC5437b.f23061h) + "").m2583k(C1493w.m21634f(this)).mo2505d(new C6236c(dialogInterface));
    }

    /* renamed from: j1 */
    private final void m5981j1() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("渠道号：");
        stringBuffer.append(ApplicationC5437b.f23061h.m15543c());
        stringBuffer.append("\n域名：");
        stringBuffer.append(C5479l.m8254h());
        ((TextView) findViewById(R$id.tv_debug)).setText(stringBuffer.toString());
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onClick(View view) {
        String m2281f;
        C7603l.m1980e(view, C6817am.f26895aE);
        switch (view.getId()) {
            case R.id.relativeLayout4 /* 2131362706 */:
                m5997T0();
                return;
            case R.id.setting_clear_l /* 2131362815 */:
                m5995V0();
                int i = this.f24781v + 1;
                this.f24781v = i;
                if (i != 3) {
                    return;
                }
                m2281f = C7455i.m2281f("\n     /" + ((Object) UMConfigure.sAppkey) + "/\n     /" + ((Object) UMConfigure.sChannel) + "/\n     /" + C1482m.m21668a() + "/\n     ");
                C1467b0.m21713e(this, m2281f);
                return;
            case R.id.setting_usernameger_l /* 2131362817 */:
                m5988c1();
                return;
            case R.id.setting_xieyi_l /* 2131362818 */:
                m5987d1();
                return;
            default:
                return;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_setting);
        m15552L0(findViewById(R.id.toolbar));
        m5992Y0();
        m5993X0();
        m15548P0(getString(R.string.sys_setting));
        C1498z.f6887a.m21614g("mine_setting");
    }
}
