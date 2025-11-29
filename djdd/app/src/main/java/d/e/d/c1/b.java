package d.e.d.c1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.dj.App;
import com.duoduo.dj.DrivingActivity;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.duoduo.util.y;
import com.shoujiduoduo.dj.R;
import d.e.b.g.f;
import d.e.b.g.q;
import d.e.d.h1.e;
import d.e.d.o;
import java.io.File;

/* compiled from: SettingsFragment.java */
/* loaded from: classes.dex */
public class b extends e implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    private String[] B0;
    private TextView D0;
    private CheckBox E0;
    private CheckBox F0;
    private CheckBox G0;
    private CheckBox H0;
    private CheckBox I0;
    private CheckBox J0;
    private CheckBox K0;
    private long L0;
    private com.duoduo.util.a N0;
    private boolean C0 = true;
    private int M0 = 0;

    /* compiled from: SettingsFragment.java */
    /* loaded from: classes.dex */
    class a implements q.g {
        a() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            b.this.G0();
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingsFragment.java */
    /* renamed from: d.e.d.c1.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0216b implements d.e {
        C0216b() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            try {
                if (b.this.b() != null) {
                    Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                    intent.setData(Uri.parse("package:" + b.this.b().getPackageName()));
                    b.this.a(intent);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingsFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8299a;

        c(int i2) {
            this.f8299a = i2;
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            b.this.j(this.f8299a);
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SettingsFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.e {
        d() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            o.k(b.this.b());
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    public b() {
        this.f0 = k0.b((int) R.string.menu_settings);
    }

    private void F0() {
        int a2 = f.b().a("Upgrade", "LatestVersionCode", 0);
        if (com.duoduo.util.b.VERSION_CODE < a2) {
            int a3 = f.b().a("Upgrade", "MarketInstall", 1);
            if (!com.duoduo.util.f.b() || a3 == 0) {
                i(a2);
                return;
            }
            H0();
            n0.d(c((int) R.string.new_version_tips));
            return;
        }
        n0.d(c((int) R.string.is_new_version));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("注销提示");
        dVar.d("1.注销后所有的用户数据(评论、关注、收藏、上传、礼物等)将被全部删除且不可恢复\r\n2.VIP剩余天数将被作废\r\n3.连续包月服务需手动关闭，请在微信/支付宝支付管理内取消");
        dVar.a(new d());
        dVar.a(h(), "delAccountDialog");
    }

    private void H0() {
        try {
            a(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.shoujiduoduo.dj")));
        } catch (Exception e2) {
            e2.printStackTrace();
            n0.d(c((int) R.string.none_app_store));
        }
    }

    private void I0() {
        this.L0 = (p.e(i.a(7)) / 1024) / 1024;
        this.D0.setText(String.format(c((int) R.string.clean_cache), Long.valueOf(this.L0)));
    }

    private void h(int i2) {
        if (this.C0) {
            this.C0 = false;
            return;
        }
        d.e.b.a.CLOCK_EXIT_VALUE = i2;
        if (i2 == 0) {
            d.e.b.a.CLOCK_EXIT_MODE = 0;
            n0.d(g.TIP_CANCEL_CLOCK_EXIT);
            return;
        }
        d.e.b.a.CLOCK_EXIT_MODE = 1;
        n0.d(g.TIP_CANCEL_SLEEP_BEFORE + this.B0[i2]);
        d.e.d.u0.a.b().a();
    }

    private void i(int i2) {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("DJ多多升级提示");
        dVar.d("有新版本发布了，赶快去升级吧");
        dVar.a(new c(i2));
        dVar.a(h(), "upgradeDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application, com.duoduo.dj.App] */
    public void j(int i2) {
        String str = "/DJ_V" + i2 + ".apk";
        File file = new File(App.d().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), str);
        boolean a2 = f0.a("downloaded_" + str, false);
        if (!file.exists() || !a2) {
            String b2 = f.b().b("Upgrade", "DownloadUrl", "http://www.djduoduo.com/bin/upgrade.php");
            if (this.N0 == null) {
                this.N0 = new com.duoduo.util.a(b());
                this.N0.a(b2, str, "DJ多多", "正在升级");
                n0.a("开始下载");
                return;
            }
            return;
        }
        com.duoduo.util.a.a((Context) b(), file);
    }

    public void E0() {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.e("去开启");
        dVar.d("显示锁屏歌词需要先开启悬浮窗权限,是否开启?");
        dVar.a(new C0216b());
        dVar.a(h(), "overlay");
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // d.e.d.h1.e
    public void d(View view) {
        view.findViewById(R.id.app_about_us).setOnClickListener(this);
        view.findViewById(R.id.app_faq).setOnClickListener(this);
        view.findViewById(R.id.app_logout).setOnClickListener(this);
        view.findViewById(R.id.app_rate).setOnClickListener(this);
        view.findViewById(R.id.app_clear_cache).setOnClickListener(this);
        view.findViewById(R.id.app_sel_download_path).setOnClickListener(this);
        view.findViewById(R.id.app_play_onstart).setOnClickListener(this);
        view.findViewById(R.id.app_play_bluetooth).setOnClickListener(this);
        view.findViewById(R.id.app_play_animation).setOnClickListener(this);
        view.findViewById(R.id.app_check_update_for_new).setOnClickListener(this);
        view.findViewById(R.id.app_user_feedback).setOnClickListener(this);
        view.findViewById(R.id.app_duiba).setOnClickListener(this);
        view.findViewById(R.id.app_cache_mv_bydata).setOnClickListener(this);
        view.findViewById(R.id.app_save_data).setOnClickListener(this);
        view.findViewById(R.id.app_exit).setOnClickListener(this);
        view.findViewById(R.id.app_privacy_policy).setOnClickListener(this);
        if ("QQ".equals(com.duoduo.util.b.UMENG_CHANNEL)) {
            view.findViewById(R.id.app_service_policy_separator).setVisibility(0);
            view.findViewById(R.id.app_service_policy).setVisibility(0);
            view.findViewById(R.id.app_service_policy).setOnClickListener(this);
        }
        view.findViewById(R.id.app_setting_equalizer).setOnClickListener(this);
        view.findViewById(R.id.app_setting_vehicle_mounted).setOnClickListener(this);
        view.findViewById(R.id.app_lock_screen).setOnClickListener(this);
        view.findViewById(R.id.app_close_notification_dialog).setOnClickListener(this);
        view.findViewById(R.id.app_write_off).setOnClickListener(this);
        this.v0.setOnClickListener(this);
        this.D0 = (TextView) view.findViewById(R.id.app_tv_cache_size);
        I0();
        this.I0 = (CheckBox) view.findViewById(R.id.app_cb_lock_screen);
        this.I0.setChecked(f0.a(g.SP_LOCK_SCREEN, Build.VERSION.SDK_INT < 29));
        this.I0.setOnClickListener(this);
        this.G0 = (CheckBox) view.findViewById(R.id.app_cb_play_onstart);
        this.G0.setChecked(f0.a(g.SP_PLAY_ONSTART, false));
        this.G0.setOnClickListener(this);
        this.H0 = (CheckBox) view.findViewById(R.id.app_cb_play_bluetooth);
        this.H0.setChecked(f0.a(g.SP_PLAY_BLUETOOTH, true));
        this.H0.setOnClickListener(this);
        this.J0 = (CheckBox) view.findViewById(R.id.app_cb_play_animation);
        this.J0.setChecked(f0.a(g.SP_PLAY_WITH_ANIMATION, true));
        this.J0.setOnClickListener(this);
        this.E0 = (CheckBox) view.findViewById(R.id.app_cb_cache_mv_bydata);
        this.E0.setChecked(f0.a(g.SP_CACHE_MV_BY_DATA, false));
        this.E0.setOnClickListener(this);
        this.F0 = (CheckBox) view.findViewById(R.id.app_cb_save_data);
        this.F0.setChecked(f0.a(g.SP_SAVE_DATA, true));
        this.F0.setOnClickListener(this);
        this.K0 = (CheckBox) view.findViewById(R.id.app_cb_close_notification_dialog);
        this.K0.setChecked(f0.a(g.CLOSE_NOTIFI_DIALOG, false));
        this.K0.setOnClickListener(this);
        Spinner spinner = (Spinner) view.findViewById(R.id.spinner_clock_exit);
        this.B0 = x().getStringArray(R.array.clock_exit);
        ArrayAdapter arrayAdapter = new ArrayAdapter((Context) App.d(), 17367048, this.B0);
        arrayAdapter.setDropDownViewResource(17367049);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(this);
        spinner.setSelection(d.e.b.a.CLOCK_EXIT_VALUE);
        ((TextView) view.findViewById(R.id.app_tv_check_update_for_new)).setText(String.format(c((int) R.string.check_version_update), com.duoduo.util.b.VERSION_NAME, com.duoduo.util.b.UMENG_CHANNEL));
        this.C0 = true;
    }

    public void e0() {
        b.super.e0();
        o0.b("SettingsFragment");
    }

    public void f0() {
        b.super.f0();
        o0.c("SettingsFragment");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.app_about_us /* 2131296326 */:
                o.a(b(), c((int) R.string.settings_about_us), d.e.b.a.d() + "/content/about_us.html");
                return;
            case R.id.app_tv_sel_download_path /* 2131296367 */:
                break;
            case R.id.iv_left_btn /* 2131296716 */:
                o.b(b());
                return;
            case R.id.tv_fragment_title /* 2131297406 */:
                int i2 = this.M0 + 1;
                this.M0 = i2;
                if (i2 % 5 == 0) {
                    n0.d("^_^" + com.duoduo.util.b.VERSION_CODE + LoginConstants.UNDER_LINE + com.duoduo.util.b.UMENG_CHANNEL);
                    f0.b(g.SP_REPORT_BUG, 1);
                    return;
                }
                return;
            default:
                switch (id) {
                    case R.id.app_cache_mv_bydata /* 2131296328 */:
                    case R.id.app_cb_cache_mv_bydata /* 2131296329 */:
                        boolean a2 = true ^ f0.a(g.SP_CACHE_MV_BY_DATA, false);
                        f0.b(g.SP_CACHE_MV_BY_DATA, a2);
                        this.E0.setChecked(a2);
                        return;
                    case R.id.app_cb_close_notification_dialog /* 2131296330 */:
                    case R.id.app_close_notification_dialog /* 2131296338 */:
                        boolean a3 = true ^ f0.a(g.CLOSE_NOTIFI_DIALOG, false);
                        f0.b(g.CLOSE_NOTIFI_DIALOG, a3);
                        this.K0.setChecked(a3);
                        return;
                    case R.id.app_cb_lock_screen /* 2131296331 */:
                    case R.id.app_lock_screen /* 2131296342 */:
                        boolean z = !f0.a(g.SP_LOCK_SCREEN, Build.VERSION.SDK_INT < 29);
                        if (!z || Build.VERSION.SDK_INT < 29 || Settings.canDrawOverlays(i())) {
                            f0.b(g.SP_LOCK_SCREEN, z);
                            this.I0.setChecked(z);
                            return;
                        }
                        this.I0.setChecked(false);
                        E0();
                        return;
                    case R.id.app_cb_play_animation /* 2131296332 */:
                    case R.id.app_play_animation /* 2131296344 */:
                        boolean a4 = true ^ f0.a(g.SP_PLAY_WITH_ANIMATION, true);
                        f0.b(g.SP_PLAY_WITH_ANIMATION, a4);
                        this.J0.setChecked(a4);
                        return;
                    case R.id.app_cb_play_bluetooth /* 2131296333 */:
                    case R.id.app_play_bluetooth /* 2131296345 */:
                        boolean a5 = true ^ f0.a(g.SP_PLAY_BLUETOOTH, true);
                        f0.b(g.SP_PLAY_BLUETOOTH, a5);
                        this.H0.setChecked(a5);
                        return;
                    case R.id.app_cb_play_onstart /* 2131296334 */:
                    case R.id.app_play_onstart /* 2131296346 */:
                        boolean a6 = true ^ f0.a(g.SP_PLAY_ONSTART, false);
                        f0.b(g.SP_PLAY_ONSTART, a6);
                        this.G0.setChecked(a6);
                        return;
                    case R.id.app_cb_save_data /* 2131296335 */:
                    case R.id.app_save_data /* 2131296349 */:
                        boolean a7 = true ^ f0.a(g.SP_SAVE_DATA, true);
                        f0.b(g.SP_SAVE_DATA, a7);
                        f0.a(a7);
                        this.F0.setChecked(a7);
                        return;
                    case R.id.app_check_update_for_new /* 2131296336 */:
                        F0();
                        return;
                    case R.id.app_clear_cache /* 2131296337 */:
                        d.e.d.u0.c.b();
                        o0.a(this.L0);
                        I0();
                        return;
                    case R.id.app_duiba /* 2131296339 */:
                        o.b(b(), "");
                        return;
                    case R.id.app_exit /* 2131296340 */:
                        App.e().a();
                        return;
                    case R.id.app_faq /* 2131296341 */:
                        o.a(b(), c((int) R.string.settings_faq), d.e.b.a.d() + "/content/qa.html");
                        return;
                    case R.id.app_logout /* 2131296343 */:
                        if (q.k().f8060d) {
                            q.k().a((Activity) b());
                            o.b(b());
                            return;
                        }
                        n0.a(c((int) R.string.settings_not_login));
                        return;
                    case R.id.app_privacy_policy /* 2131296347 */:
                        o.a(b(), c((int) R.string.settings_privacy_policy), d.e.b.a.d() + "/content/private_policy_dj.php");
                        return;
                    case R.id.app_rate /* 2131296348 */:
                        y.b(b(), com.shoujiduoduo.dj.a.APPLICATION_ID);
                        return;
                    case R.id.app_sel_download_path /* 2131296350 */:
                        break;
                    case R.id.app_service_policy /* 2131296351 */:
                        o.a(b(), "用户协议", d.e.b.a.d() + "/content/service_policy_dj.html");
                        return;
                    default:
                        switch (id) {
                            case R.id.app_setting_equalizer /* 2131296353 */:
                                o.m(b());
                                return;
                            case R.id.app_setting_vehicle_mounted /* 2131296354 */:
                                a(new Intent((Context) b(), (Class<?>) DrivingActivity.class));
                                return;
                            default:
                                switch (id) {
                                    case R.id.app_user_feedback /* 2131296372 */:
                                        o.n(b());
                                        return;
                                    case R.id.app_write_off /* 2131296373 */:
                                        q.k().a((Activity) b(), (q.g) new a());
                                        return;
                                    default:
                                        return;
                                }
                        }
                }
        }
        o.t(b());
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (adapterView.getId() == R.id.spinner_clock_exit) {
            h(i2);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_settings;
    }
}
