package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.SettingActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.ConfigBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.UpgradeDialog;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.CacheUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.VersionUtil;

/* loaded from: classes.dex */
public class SettingActivity extends AbsActivity {

    /* renamed from: b */
    public LinearLayout f774b;

    /* renamed from: c */
    public LinearLayout f775c;

    /* renamed from: d */
    public LinearLayout f776d;

    /* renamed from: e */
    public TextView f777e;

    /* renamed from: f */
    public LinearLayout f778f;

    /* renamed from: g */
    public TextView f779g;

    /* renamed from: h */
    public LinearLayout f780h;

    /* renamed from: i */
    public TextView f781i;

    /* renamed from: j */
    public UpgradeDialog f782j;

    /* renamed from: k */
    public UpgradeDialog.AbstractC4147b f783k = new C0670b();

    /* renamed from: com.blmvl.blvl.activity.SettingActivity$a */
    /* loaded from: classes.dex */
    public class C0669a extends CommonCallback<ConfigBean> {
        public C0669a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(ConfigBean configBean) {
            if (configBean == null) {
                return;
            }
            if (configBean.getVersion() == null || VersionUtil.m9097c(SettingActivity.this, configBean.getVersion().getVersion())) {
                ToastUtil.m9106a(SettingActivity.this, (int) R.string.str_version_latest);
                return;
            }
            if (SettingActivity.this.f782j == null) {
                SettingActivity settingActivity = SettingActivity.this;
                settingActivity.f782j = new UpgradeDialog(settingActivity, configBean.getVersion());
            }
            SettingActivity.this.f782j.m9892a(SettingActivity.this.f783k);
            SettingActivity settingActivity2 = SettingActivity.this;
            DialogUtil.m9457a(settingActivity2, settingActivity2.f782j);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SettingActivity$b */
    /* loaded from: classes.dex */
    public class C0670b implements UpgradeDialog.AbstractC4147b {
        public C0670b() {
        }

        @Override // p067e.p103c.p104a.p108f.UpgradeDialog.AbstractC4147b
        /* renamed from: a */
        public void mo9881a(String str) {
        }

        @Override // p067e.p103c.p104a.p108f.UpgradeDialog.AbstractC4147b
        public void onCancel() {
            DialogUtil.m9459a(SettingActivity.this.f782j);
        }
    }

    /* renamed from: G */
    public final void m20879G() {
        try {
            AppConfig.getInstance().getConfig(new C0669a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m20878N() {
        try {
            final Dialog a = DialogUtil.m9456a(this, getString(R.string.str_clear_cache_ing));
            DialogUtil.m9457a(this, a);
            CacheUtil.m9216a(this);
            new Handler().postDelayed(new Runnable() { // from class: e.c.a.c.b1
                @Override // java.lang.Runnable
                public final void run() {
                    SettingActivity.this.m20875a(a);
                }
            }, 2000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final String m20877Q() {
        return CacheUtil.m9214b(this);
    }

    /* renamed from: R */
    public final void m20876R() {
        this.f774b = (LinearLayout) findViewById(R.id.layout_exchange);
        this.f774b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m20873a(view);
            }
        });
        this.f775c = (LinearLayout) findViewById(R.id.layout_invite_code);
        this.f775c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m20870b(view);
            }
        });
        this.f776d = (LinearLayout) findViewById(R.id.layout_mod_pwd);
        this.f776d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m20869c(view);
            }
        });
        this.f777e = (TextView) findViewById(R.id.tv_cache_size);
        this.f778f = (LinearLayout) findViewById(R.id.layout_clear_cache);
        this.f778f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m20868d(view);
            }
        });
        this.f779g = (TextView) findViewById(R.id.str_version_code);
        this.f780h = (LinearLayout) findViewById(R.id.layout_version_check);
        this.f780h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m20867e(view);
            }
        });
        this.f781i = (TextView) findViewById(R.id.tv_invite_code);
    }

    /* renamed from: b */
    public /* synthetic */ void m20870b(View view) {
        if (AppUser.getInstance() != null && AppUser.getInstance().getUser() != null) {
            if (TextUtils.isEmpty(AppUser.getInstance().getUser().getInvite_by_code())) {
                WriteInviteCodeActivity.m20593a(this);
            } else {
                this.f781i.setText(AppUser.getInstance().getUser().getInvite_by_code());
            }
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m20869c(View view) {
        ModifyPwdActivity.m21021a(this);
    }

    /* renamed from: d */
    public /* synthetic */ void m20868d(View view) {
        m20878N();
    }

    /* renamed from: e */
    public /* synthetic */ void m20867e(View view) {
        m20879G();
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            this.f777e.setText(m20877Q());
            this.f779g.setText(String.format("V%s", VersionUtil.m9100a(this)));
            if (!(AppUser.getInstance() == null || AppUser.getInstance().getUser() == null)) {
                if (!TextUtils.isEmpty(AppUser.getInstance().getUser().getInvite_by_code())) {
                    this.f781i.setText(AppUser.getInstance().getUser().getInvite_by_code());
                } else {
                    this.f781i.setText("");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_setting;
    }

    /* renamed from: a */
    public static void m20874a(Context context) {
        IntentUtil.m9081a(context, SettingActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20876R();
        m21291d(getString(R.string.str_setting));
        LogUtil.m9410a("BL_SETTING_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20873a(View view) {
        WriteExchangeCodeActivity.m20600a(this);
    }

    /* renamed from: a */
    public /* synthetic */ void m20875a(Dialog dialog) {
        DialogUtil.m9459a(dialog);
        ToastUtil.m9106a(this, (int) R.string.str_clear_cached);
        this.f777e.setText(m20877Q());
    }
}
