package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.text.style.TextAppearanceSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.p361b.C3498b;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import com.huawei.updatesdk.p353a.p363b.p365b.AsyncTaskC3507b;
import com.huawei.updatesdk.p353a.p363b.p365b.C3505a;
import com.huawei.updatesdk.p353a.p363b.p365b.p366a.C3506a;
import com.huawei.updatesdk.p353a.p363b.p367c.AbstractC3511a;
import com.huawei.updatesdk.p353a.p363b.p367c.C3512b;
import com.huawei.updatesdk.service.otaupdate.C3585e;
import com.huawei.updatesdk.service.p371b.p372a.C3527a;
import com.huawei.updatesdk.service.p373c.AbstractC3534b;
import com.huawei.updatesdk.service.p373c.C3535c;
import com.huawei.updatesdk.service.p374d.C3546g;
import com.huawei.updatesdk.service.p377f.C3553b;
import com.huawei.updatesdk.service.p377f.C3554c;
import com.huawei.updatesdk.service.p378g.AbstractC3563b;
import com.huawei.updatesdk.service.p378g.C3556a;
import java.io.Serializable;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class AppUpdateActivity extends Activity implements AbstractC3534b, AbstractC3584d {

    /* renamed from: b */
    private AlertDialog f16624b;

    /* renamed from: c */
    private C3556a f16625c;

    /* renamed from: d */
    private C3556a f16626d;

    /* renamed from: e */
    private ProgressBar f16627e;

    /* renamed from: f */
    private TextView f16628f;

    /* renamed from: l */
    private AsyncTaskC3507b f16634l;

    /* renamed from: q */
    private C3578d f16639q;

    /* renamed from: a */
    private String f16623a = "com.huawei.appmarket";

    /* renamed from: g */
    private boolean f16629g = false;

    /* renamed from: h */
    private boolean f16630h = false;

    /* renamed from: i */
    private C3527a f16631i = null;

    /* renamed from: j */
    private boolean f16632j = false;

    /* renamed from: k */
    private boolean f16633k = false;

    /* renamed from: m */
    private int f16635m = -99;

    /* renamed from: n */
    private int f16636n = -99;

    /* renamed from: o */
    private int f16637o = -99;

    /* renamed from: p */
    private Intent f16638p = null;

    /* renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$a */
    /* loaded from: classes.dex */
    public class C3575a implements C3585e.AbstractC3586a {
        public C3575a() {
        }

        @Override // com.huawei.updatesdk.service.otaupdate.C3585e.AbstractC3586a
        /* renamed from: a */
        public void mo7371a(Boolean bool) {
            if (bool.booleanValue()) {
                try {
                    Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateRemindAction");
                    intent.setPackage("com.huawei.appmarket");
                    AppUpdateActivity.this.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    C3484a.m7777d("AppUpdateActivity", "goHiappUpgrade error: " + e.toString());
                }
            }
            AppUpdateActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$b */
    /* loaded from: classes.dex */
    public static class DialogInterface$OnDismissListenerC3576b implements DialogInterface.OnDismissListener {
        private DialogInterface$OnDismissListenerC3576b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            Intent intent = new Intent();
            intent.putExtra("dialogstatus", 10001);
            C3588f.m7368a().m7364b(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$c */
    /* loaded from: classes.dex */
    public static class DialogInterface$OnShowListenerC3577c implements DialogInterface.OnShowListener {
        private DialogInterface$OnShowListenerC3577c() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            Intent intent = new Intent();
            intent.putExtra("dialogstatus", 10002);
            C3588f.m7368a().m7364b(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity$d */
    /* loaded from: classes.dex */
    public class C3578d extends AbstractC3511a {
        private C3578d() {
        }

        @Override // com.huawei.updatesdk.p353a.p363b.p367c.AbstractC3511a
        /* renamed from: a */
        public void mo7399a(Context context, C3512b bVar) {
            if (bVar.m7659d()) {
                if (AppUpdateActivity.this.f16625c != null) {
                    AppUpdateActivity.this.f16625c.m7446c();
                }
                AppUpdateActivity.this.m7408f();
                String b = bVar.m7662b();
                String dataString = bVar.m7660c().getDataString();
                if (dataString != null && dataString.length() >= 9) {
                    String substring = dataString.substring(8);
                    if ("android.intent.action.PACKAGE_ADDED".equals(b) && AppUpdateActivity.this.f16623a.equals(substring)) {
                        C3588f.m7368a().m7366a(AppUpdateActivity.this.m7442a(6, 0, -1));
                        C3546g.AsyncTaskC3547a.m7492a(substring, 1);
                        AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                        appUpdateActivity.m7430a(appUpdateActivity.f16631i.m7576g(), AppUpdateActivity.this.f16631i.m7559x());
                        if (AppUpdateActivity.this.f16632j) {
                            AppUpdateActivity appUpdateActivity2 = AppUpdateActivity.this;
                            appUpdateActivity2.m7414d(appUpdateActivity2.f16631i);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Intent m7442a(int i, int i2, int i3) {
        Intent intent = new Intent();
        intent.putExtra("downloadStatus", i3);
        intent.putExtra("installState", i);
        intent.putExtra("installType", i2);
        return intent;
    }

    /* renamed from: a */
    private void m7443a() {
        AbstractC3583c.m7377a(this, this.f16639q);
        C3535c.m7529b().mo7524b(this);
        AsyncTaskC3507b bVar = this.f16634l;
        if (bVar != null) {
            bVar.m7674b();
        }
        C3590h.m7353a((AbstractC3584d) null);
    }

    /* renamed from: a */
    private void m7440a(View view) {
        try {
            ScrollView scrollView = (ScrollView) view.findViewById(C3593i.m7346a(this, "scroll_layout"));
            if (Build.VERSION.SDK_INT >= 22) {
                TypedValue typedValue = new TypedValue();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getTheme().resolveAttribute(16843987, typedValue, true);
                ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, displayMetrics);
                scrollView.setPadding(complexToDimensionPixelSize, 0, complexToDimensionPixelSize, 0);
            }
        } catch (Exception e) {
            C3484a.m7777d("AppUpdateActivity", e.toString());
        }
    }

    /* renamed from: a */
    private void m7439a(C3512b bVar) {
        if (this.f16627e != null) {
            this.f16627e.setProgress(C3597k.m7329a(bVar.m7664a("download_apk_already", 0), bVar.m7664a("download_apk_size", 0)));
            this.f16628f.setText(C3597k.m7330a((int) ((this.f16627e.getProgress() / this.f16627e.getMax()) * 100.0f)));
        }
    }

    /* renamed from: a */
    private void m7438a(C3527a aVar, TextView textView) {
        if (textView != null) {
            if (aVar.m7574i() > 0) {
                String a = C3597k.m7328a(this, aVar.m7568o());
                SpannableString spannableString = new SpannableString(a);
                spannableString.setSpan(new StrikethroughSpan(), 0, a.length(), 33);
                spannableString.setSpan(new TextAppearanceSpan("HwChinese-medium", 0, (int) textView.getTextSize(), null, null), 0, spannableString.length(), 33);
                textView.setText(spannableString);
                return;
            }
            textView.setVisibility(8);
        }
    }

    /* renamed from: a */
    private void m7431a(String str) {
        Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateAction");
        intent.setPackage(this.f16623a);
        intent.putExtra("APP_PACKAGENAME", str);
        intent.putExtra("APP_MUST_UPDATE_BTN", this.f16633k);
        try {
            this.f16630h = false;
            startActivityForResult(intent, 1002);
        } catch (ActivityNotFoundException e) {
            C3484a.m7777d("AppUpdateActivity", "goHiappUpgrade error: " + e.toString());
            this.f16630h = true;
            Intent intent2 = new Intent();
            intent2.putExtra("status", 8);
            C3588f.m7368a().m7364b(intent2);
            m7414d(this.f16631i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7430a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.f16635m = 1;
            finish();
            return;
        }
        Intent intent = new Intent("com.huawei.appmarket.appmarket.intent.action.AppDetail.withdetailId");
        intent.setPackage(this.f16623a);
        intent.putExtra("appDetailId", str2);
        intent.putExtra("thirdId", str);
        intent.addFlags(268468224);
        try {
            startActivity(intent);
            if (!this.f16632j) {
                finish();
            }
        } catch (ActivityNotFoundException unused) {
            C3590h.m7353a(this);
            C3590h.m7352a(this.f16623a);
            Intent intent2 = new Intent();
            intent2.putExtra("status", 8);
            C3588f.m7368a().m7364b(intent2);
            C3556a aVar = this.f16626d;
            if (aVar != null) {
                aVar.m7446c();
            }
        }
    }

    /* renamed from: b */
    private void m7429b() {
        C3556a aVar = this.f16626d;
        if (aVar != null) {
            aVar.m7456a(new DialogInterface$OnDismissListenerC3576b());
            this.f16626d.m7454a(new DialogInterface$OnShowListenerC3577c());
        }
    }

    /* renamed from: b */
    private void m7428b(C3512b bVar) {
        Bundle a = bVar.m7667a();
        if (a != null) {
            int i = a.getInt("download_status_param", -1);
            C3588f.m7368a().m7366a(m7442a(-1, -1, i));
            if (!C3506a.m7681b(i)) {
                m7408f();
                if (C3506a.m7682a(i)) {
                    Toast.makeText(this, getString(C3593i.m7344b(this, "upsdk_third_app_dl_install_failed")), 0).show();
                    finish();
                }
            }
        }
    }

    /* renamed from: b */
    private void m7427b(final C3527a aVar) {
        final C3556a a = C3556a.m7457a(this, null, getString(C3593i.m7344b(this, "upsdk_install")));
        a.m7450a(new AbstractC3563b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.7
            @Override // com.huawei.updatesdk.service.p378g.AbstractC3563b
            /* renamed from: a */
            public void mo7402a() {
                if (!C3498b.m7718a(AppUpdateActivity.this)) {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    Toast.makeText(appUpdateActivity, C3593i.m7344b(appUpdateActivity, "upsdk_no_available_network_prompt_toast"), 0).show();
                    AppUpdateActivity.this.finish();
                    return;
                }
                AppUpdateActivity.this.m7410e(aVar);
                a.m7446c();
            }

            @Override // com.huawei.updatesdk.service.p378g.AbstractC3563b
            /* renamed from: b */
            public void mo7401b() {
                a.m7446c();
                if (AppUpdateActivity.this.f16632j) {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.m7414d(appUpdateActivity.f16631i);
                    return;
                }
                AppUpdateActivity.this.f16635m = 4;
                AppUpdateActivity.this.finish();
            }
        });
        String string = getString(C3593i.m7344b(this, "upsdk_app_download_info_new"));
        a.mo7444a(new C3556a.AbstractC3562b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.8
            @Override // com.huawei.updatesdk.service.p378g.C3556a.AbstractC3562b
            /* renamed from: a */
            public void mo7400a() {
                AppUpdateActivity.this.finish();
            }
        });
        a.m7452a(C3556a.EnumC3561a.CONFIRM, string);
        a.m7455a(new DialogInterface.OnKeyListener() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.9
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent.getAction() != 0) {
                    return false;
                }
                if (AppUpdateActivity.this.f16632j) {
                    a.m7446c();
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.m7414d(appUpdateActivity.f16631i);
                    return true;
                }
                AppUpdateActivity.this.f16635m = 4;
                AppUpdateActivity.this.finish();
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7423b(String str) {
        this.f16625c = C3556a.m7457a(this, null, getString(C3593i.m7344b(this, "upsdk_third_app_dl_cancel_download_prompt_ex")));
        this.f16625c.m7450a(new AbstractC3563b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.4
            @Override // com.huawei.updatesdk.service.p378g.AbstractC3563b
            /* renamed from: a */
            public void mo7402a() {
                AppUpdateActivity.this.f16627e.setProgress(0);
                AppUpdateActivity.this.f16627e.setMax(0);
                AppUpdateActivity.this.f16628f.setText("");
                AppUpdateActivity.this.m7408f();
                if (AppUpdateActivity.this.f16634l != null) {
                    AppUpdateActivity.this.f16634l.m7680a();
                }
                AppUpdateActivity.this.f16625c.m7446c();
                if (AppUpdateActivity.this.f16632j) {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    appUpdateActivity.m7414d(appUpdateActivity.f16631i);
                    return;
                }
                AppUpdateActivity.this.f16635m = 4;
                AppUpdateActivity.this.finish();
            }

            @Override // com.huawei.updatesdk.service.p378g.AbstractC3563b
            /* renamed from: b */
            public void mo7401b() {
                AppUpdateActivity.this.f16625c.m7446c();
            }
        });
        String string = getString(C3593i.m7344b(this, "upsdk_third_app_dl_sure_cancel_download"));
        this.f16625c.mo7444a(new C3556a.AbstractC3562b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.5
            @Override // com.huawei.updatesdk.service.p378g.C3556a.AbstractC3562b
            /* renamed from: a */
            public void mo7400a() {
                AppUpdateActivity.this.finish();
            }
        });
        this.f16625c.m7452a(C3556a.EnumC3561a.CONFIRM, string);
    }

    /* renamed from: c */
    private long m7419c(C3527a aVar) {
        return (aVar.m7581b() != 1 || aVar.m7580c() <= 0) ? aVar.m7574i() > 0 ? aVar.m7574i() : aVar.m7568o() : aVar.m7580c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7422c() {
        if (!C3554c.m7468a(this, this.f16623a)) {
            if (C3504a.m7692a() == null) {
                C3504a.m7691a(this);
            }
            C3590h.m7353a(this);
            C3590h.m7352a(this.f16623a);
            this.f16626d.m7446c();
            return;
        }
        m7430a(this.f16631i.m7576g(), this.f16631i.m7559x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7421c(int i) {
        if (i == 5 || i == 4) {
            Toast.makeText(this, getString(C3593i.m7344b(this, "upsdk_third_app_dl_install_failed")), 0).show();
            C3546g.AsyncTaskC3547a.m7492a(this.f16623a, -1000001);
            finish();
        }
        if (i == 7) {
            C3546g.AsyncTaskC3547a.m7492a(this.f16623a, -1000001);
            if (this.f16629g) {
                m7414d(this.f16631i);
            } else {
                finish();
            }
        }
    }

    /* renamed from: c */
    private void m7420c(final C3512b bVar) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.1
            @Override // java.lang.Runnable
            public void run() {
                Bundle a = bVar.m7667a();
                if (a != null) {
                    int i = a.getInt("INSTALL_STATE");
                    C3588f.m7368a().m7366a(AppUpdateActivity.this.m7442a(i, a.getInt("INSTALL_TYPE"), -1));
                    AppUpdateActivity.this.m7421c(i);
                }
            }
        });
    }

    /* renamed from: c */
    private void m7416c(final String str) {
        AlertDialog alertDialog = this.f16624b;
        if (alertDialog == null || !alertDialog.isShowing()) {
            this.f16624b = new AlertDialog.Builder(this).create();
            View inflate = LayoutInflater.from(this).inflate(C3593i.m7342d(this, "upsdk_app_dl_progress_dialog"), (ViewGroup) null);
            this.f16627e = (ProgressBar) inflate.findViewById(C3593i.m7346a(this, "third_app_dl_progressbar"));
            this.f16627e.setMax(100);
            this.f16628f = (TextView) inflate.findViewById(C3593i.m7346a(this, "third_app_dl_progress_text"));
            inflate.findViewById(C3593i.m7346a(this, "cancel_bg")).setOnClickListener(new View.OnClickListener() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    AppUpdateActivity.this.m7423b(str);
                }
            });
            this.f16624b.setView(inflate);
            this.f16624b.setCancelable(false);
            this.f16624b.setCanceledOnTouchOutside(false);
            if (!AbstractC3583c.m7378a(this)) {
                this.f16624b.show();
            }
            this.f16628f.setText(C3597k.m7330a(0));
        }
    }

    /* renamed from: d */
    private void m7415d() {
        int b = C3553b.m7475a().m7473b();
        if (b >= 11 && b < 17) {
            this.f16626d.m7458a(C3593i.m7341e(this, "upsdk_update_all_button"), C3593i.m7340f(this, "upsdk_white"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7414d(C3527a aVar) {
        if (aVar == null) {
            finish();
            return;
        }
        String string = getString(C3593i.m7344b(this, "upsdk_ota_title"));
        String string2 = getString(C3593i.m7344b(this, "upsdk_ota_notify_updatebtn"));
        String string3 = getString(C3593i.m7344b(this, "upsdk_ota_cancel"));
        m7412d(string);
        if (1 == aVar.m7558y()) {
            string3 = getString(C3593i.m7344b(this, "upsdk_ota_force_cancel_new"));
            if (this.f16633k) {
                this.f16626d.m7459a();
            }
            this.f16629g = true;
        }
        this.f16626d.m7450a(new AbstractC3563b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.10
            @Override // com.huawei.updatesdk.service.p378g.AbstractC3563b
            /* renamed from: a */
            public void mo7402a() {
                AppUpdateActivity.this.f16637o = 101;
                if (!C3498b.m7718a(AppUpdateActivity.this)) {
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    Toast.makeText(appUpdateActivity, C3593i.m7344b(appUpdateActivity, "upsdk_no_available_network_prompt_toast"), 0).show();
                    AppUpdateActivity.this.f16635m = 2;
                    AppUpdateActivity.this.finish();
                    return;
                }
                AppUpdateActivity.this.m7422c();
            }

            @Override // com.huawei.updatesdk.service.p378g.AbstractC3563b
            /* renamed from: b */
            public void mo7401b() {
                AppUpdateActivity.this.f16626d.m7446c();
                AppUpdateActivity.this.f16635m = 4;
                AppUpdateActivity.this.f16637o = 100;
                if (!AppUpdateActivity.this.f16632j) {
                    C3585e eVar = new C3585e();
                    AppUpdateActivity appUpdateActivity = AppUpdateActivity.this;
                    eVar.m7372a(appUpdateActivity, new C3575a());
                    return;
                }
                AppUpdateActivity.this.finish();
            }
        });
        m7429b();
        this.f16626d.mo7444a(new C3556a.AbstractC3562b() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.2
            @Override // com.huawei.updatesdk.service.p378g.C3556a.AbstractC3562b
            /* renamed from: a */
            public void mo7400a() {
                AppUpdateActivity.this.finish();
            }
        });
        if (this.f16629g) {
            this.f16626d.m7449a(false);
        } else {
            this.f16626d.m7455a(new DialogInterface.OnKeyListener() { // from class: com.huawei.updatesdk.service.otaupdate.AppUpdateActivity.3
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4 || keyEvent.getAction() != 0) {
                        return false;
                    }
                    AppUpdateActivity.this.f16635m = 4;
                    AppUpdateActivity.this.finish();
                    return true;
                }
            });
        }
        this.f16626d.m7452a(C3556a.EnumC3561a.CONFIRM, string2);
        this.f16626d.m7452a(C3556a.EnumC3561a.CANCEL, string3);
        m7415d();
    }

    /* renamed from: d */
    private void m7412d(String str) {
        View inflate = LayoutInflater.from(this).inflate(C3593i.m7342d(this, "upsdk_ota_update_view"), (ViewGroup) null);
        ((TextView) inflate.findViewById(C3593i.m7346a(this, "content_textview"))).setText(TextUtils.isEmpty(this.f16631i.m7562u()) ? getString(C3593i.m7344b(this, "upsdk_choice_update")) : this.f16631i.m7562u());
        ((TextView) inflate.findViewById(C3593i.m7346a(this, "version_textview"))).setText(this.f16631i.m7575h());
        ((TextView) inflate.findViewById(C3593i.m7346a(this, "appsize_textview"))).setText(C3597k.m7328a(this, m7419c(this.f16631i)));
        ((TextView) inflate.findViewById(C3593i.m7346a(this, "name_textview"))).setText(this.f16631i.m7577f());
        m7438a(this.f16631i, (TextView) inflate.findViewById(C3593i.m7346a(this, "allsize_textview")));
        m7440a(inflate);
        this.f16626d = C3556a.m7457a(this, str, null);
        this.f16626d.m7453a(inflate);
    }

    /* renamed from: e */
    private void m7411e() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        this.f16639q = new C3578d();
        AbstractC3583c.m7376a(this, intentFilter, this.f16639q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m7410e(C3527a aVar) {
        m7411e();
        m7416c(aVar.m7576g());
        this.f16634l = new AsyncTaskC3507b(new C3505a(aVar.m7563t(), aVar.m7568o(), aVar.m7583B()));
        this.f16634l.executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m7408f() {
        try {
            if (this.f16624b != null && this.f16624b.isShowing()) {
                this.f16624b.dismiss();
                this.f16624b = null;
            }
        } catch (IllegalArgumentException unused) {
            C3484a.m7781a("AppUpdateActivity", "progressDialog dismiss IllegalArgumentException");
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3584d
    /* renamed from: a */
    public void mo7375a(int i) {
        Toast.makeText(this, getString(C3593i.m7344b(this, "upsdk_connect_server_fail_prompt_toast")), 0).show();
        C3588f.m7368a().m7367a(i);
        finish();
    }

    @Override // com.huawei.updatesdk.service.p373c.AbstractC3534b
    /* renamed from: a */
    public void mo7441a(int i, C3512b bVar) {
        if (bVar != null) {
            if (i == 0) {
                m7428b(bVar);
            } else if (1 == i) {
                m7439a(bVar);
            } else if (2 == i) {
                m7420c(bVar);
            }
        }
    }

    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3584d
    /* renamed from: a */
    public void mo7374a(C3527a aVar) {
        if (aVar != null) {
            C3535c.m7529b().mo7525a(this);
            m7427b(aVar);
            return;
        }
        Toast.makeText(this, getString(C3593i.m7344b(this, "upsdk_getting_message_fail_prompt_toast")), 0).show();
        finish();
    }

    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3584d
    /* renamed from: b */
    public void mo7373b(int i) {
        Toast.makeText(this, getString(C3593i.m7344b(this, "upsdk_getting_message_fail_prompt_toast")), 0).show();
        C3588f.m7368a().m7367a(i);
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.f16629g) {
            overridePendingTransition(0, 0);
        }
        this.f16638p = new Intent();
        this.f16638p.putExtra("status", this.f16635m);
        this.f16638p.putExtra("failcause", this.f16636n);
        this.f16638p.putExtra("compulsoryUpdateCancel", this.f16629g);
        this.f16638p.putExtra("buttonstatus", this.f16637o);
        C3588f.m7368a().m7364b(this.f16638p);
        super.finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1002) {
            if (intent != null) {
                C3512b a = C3512b.m7666a(intent);
                this.f16635m = i2;
                this.f16636n = a.m7661b("installResultCode", -99);
                if (this.f16631i.m7558y() == 1) {
                    this.f16629g = a.m7663a("compulsoryUpdateCancel", false);
                }
            }
            if (this.f16631i.m7558y() == 1 && i2 == 4) {
                this.f16629g = true;
            }
            this.f16637o = i2 == 4 ? 100 : 101;
            if (!this.f16630h) {
                finish();
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        Bundle a = C3512b.m7666a(getIntent()).m7667a();
        if (a == null) {
            super.finish();
            return;
        }
        Serializable serializable = a.getSerializable("app_update_parm");
        if (serializable == null || !(serializable instanceof C3527a)) {
            this.f16635m = 3;
            finish();
            return;
        }
        this.f16631i = (C3527a) serializable;
        this.f16633k = a.getBoolean("app_must_btn", false);
        if (this.f16631i.m7558y() == 1) {
            this.f16632j = true;
        }
        if (!TextUtils.isEmpty(C3594j.m7339a().m7336b())) {
            this.f16623a = C3594j.m7339a().m7336b();
        }
        if (this.f16631i.m7584A() == 1 && C3554c.m7469a(this) == C3554c.EnumC3555a.INSTALLED) {
            m7431a(this.f16631i.m7576g());
        } else {
            m7414d(this.f16631i);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        C3556a aVar = this.f16625c;
        if (aVar != null) {
            aVar.m7446c();
            this.f16625c = null;
        }
        C3556a aVar2 = this.f16626d;
        if (aVar2 != null) {
            aVar2.m7446c();
            this.f16626d = null;
        }
        m7408f();
        m7443a();
        super.onDestroy();
        finishActivity(1002);
    }
}
