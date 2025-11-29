package com.ss.android.downloadlib.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.app.ActivityCompat;
import com.ss.android.download.api.config.k;
import com.ss.android.download.api.config.s;
import com.ss.android.download.api.constant.BaseConstants;
import com.ss.android.download.api.model.b;
import com.ss.android.downloadad.api.a.b;
import com.ss.android.downloadlib.addownload.a.d;
import com.ss.android.downloadlib.addownload.b.f;
import com.ss.android.downloadlib.addownload.j;
import com.ss.android.downloadlib.addownload.l;
import com.ss.android.downloadlib.g;
import com.ss.android.downloadlib.g.h;
import com.ss.android.downloadlib.guide.install.a;
import com.ss.android.socialbase.appdownloader.c;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.umeng.analytics.pro.am;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class TTDelegateActivity extends Activity implements ActivityCompat.OnRequestPermissionsResultCallback {
    private static a d;

    /* renamed from: a  reason: collision with root package name */
    protected Intent f4169a = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4170b;
    private b c;

    public static void a(String str, String[] strArr) {
        Intent intent = new Intent(j.getContext(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (j.getContext() != null) {
            j.getContext().startActivity(intent);
        }
    }

    public static void a(String str, com.ss.android.downloadad.api.a.a aVar) {
        Intent c = c(aVar);
        c.addFlags(268435456);
        c.putExtra("type", 2);
        c.putExtra("open_url", str);
        if (j.getContext() != null) {
            j.getContext().startActivity(c);
        }
    }

    public static void b(String str, com.ss.android.downloadad.api.a.a aVar) {
        Intent c = c(aVar);
        c.addFlags(268435456);
        c.putExtra("type", 11);
        c.putExtra(am.o, str);
        if (j.getContext() != null) {
            j.getContext().startActivity(c);
        }
    }

    public static void a(com.ss.android.downloadad.api.a.a aVar) {
        Intent c = c(aVar);
        c.addFlags(268435456);
        c.putExtra("type", 4);
        c.putExtra("model_id", aVar.b());
        if (j.getContext() != null) {
            j.getContext().startActivity(c);
        }
    }

    public static void a(com.ss.android.downloadad.api.a.a aVar, a aVar2) {
        Intent c = c(aVar);
        c.addFlags(268435456);
        c.putExtra("type", 9);
        d = aVar2;
        if (j.getContext() != null) {
            j.getContext().startActivity(c);
        }
    }

    public static void a(long j) {
        Intent intent = new Intent(j.getContext(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 10);
        intent.putExtra("app_info_id", j);
        if (j.getContext() != null) {
            j.getContext().startActivity(intent);
        }
    }

    public static void a(String str, long j, String str2, JSONObject jSONObject) {
        Intent intent = new Intent(j.getContext(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 12);
        intent.putExtra(am.o, str);
        intent.putExtra("model_id", j);
        intent.putExtra("param", str2);
        intent.putExtra("ext_json", jSONObject.toString());
        if (j.getContext() != null) {
            j.getContext().startActivity(intent);
        }
    }

    private static Intent c(com.ss.android.downloadad.api.a.a aVar) {
        return new Intent(j.getContext(), TTDelegateActivity.class);
    }

    public static void b(com.ss.android.downloadad.api.a.a aVar) {
        a(aVar, 5, "", "", "");
    }

    public static void a(com.ss.android.downloadad.api.a.a aVar, String str, String str2, String str3) {
        a(aVar, 8, str, str2, str3);
    }

    public static void b(com.ss.android.downloadad.api.a.a aVar, String str, String str2, String str3) {
        a(aVar, 7, str, str2, str3);
    }

    private static void a(com.ss.android.downloadad.api.a.a aVar, int i, String str, String str2, String str3) {
        Intent c = c(aVar);
        c.addFlags(268435456);
        c.putExtra("type", i);
        if (!TextUtils.isEmpty(str2)) {
            c.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            c.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str)) {
            c.putExtra("message_text", str);
        }
        c.putExtra("model_id", aVar.b());
        if (j.getContext() != null) {
            j.getContext().startActivity(c);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b();
        this.f4169a = getIntent();
        j.b(this);
        a();
    }

    private void b() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f4169a = intent;
        j.b(this);
        a();
    }

    @Override // android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        j.e().a(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onStop() {
        DownloadInfo a2;
        super.onStop();
        if (!this.f4170b || this.c == null || (a2 = g.a((Context) null).a(this.c.a())) == null || a2.getCurBytes() < a2.getTotalBytes() || isFinishing()) {
            return;
        }
        finish();
    }

    protected void a() {
        Intent intent = this.f4169a;
        if (intent == null) {
            return;
        }
        switch (intent.getIntExtra("type", 0)) {
            case 1:
                b(this.f4169a.getStringExtra("permission_id_key"), this.f4169a.getStringArrayExtra("permission_content_key"));
                break;
            case 2:
                a(this.f4169a.getStringExtra("open_url"));
                break;
            case 3:
            case 6:
            default:
                c.a((Activity) this);
                break;
            case 4:
                c(this.f4169a.getLongExtra("model_id", 0L));
                break;
            case 5:
                b(this.f4169a.getLongExtra("model_id", 0L));
                break;
            case 7:
            case 8:
                c();
                break;
            case 9:
                a aVar = d;
                if (aVar != null) {
                    aVar.a();
                }
                c.a((Activity) this);
                break;
            case 10:
                d(this.f4169a.getLongExtra("app_info_id", 0L));
                break;
            case 11:
                b(this.f4169a.getStringExtra(am.o));
                break;
            case 12:
                h.a(this, this.f4169a.getStringExtra(am.o), this.f4169a.getLongExtra("model_id", 0L), this.f4169a.getStringExtra("param"), this.f4169a.getStringExtra("ext_json"));
                c.a((Activity) this);
                break;
        }
        this.f4169a = null;
    }

    private void c() {
        String str;
        long longExtra = this.f4169a.getLongExtra("model_id", 0L);
        String stringExtra = this.f4169a.getStringExtra("message_text");
        String stringExtra2 = this.f4169a.getStringExtra("positive_button_text");
        String stringExtra3 = this.f4169a.getStringExtra("negative_button_text");
        int intExtra = this.f4169a.getIntExtra("type", 0);
        b d2 = f.a().d(longExtra);
        d.a c = new d.a(this).a(false).a(stringExtra).b(stringExtra2).c(stringExtra3);
        if (intExtra == 7) {
            if (com.ss.android.downloadlib.addownload.d.b.a() == null) {
                return;
            }
            c.a(com.ss.android.downloadlib.addownload.d.b.a());
            c.a().show();
            str = "download_percent";
        } else if (intExtra != 8) {
            str = "";
        } else if (com.ss.android.downloadlib.addownload.d.a.a() == null) {
            return;
        } else {
            c.a(com.ss.android.downloadlib.addownload.d.a.a());
            c.a().show();
            str = "apk_size";
        }
        if (!TextUtils.isEmpty(str)) {
            this.f4170b = true;
            this.c = d2;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("pause_optimise_type", str);
                jSONObject.putOpt("pause_optimise_action", "show_dialog");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            com.ss.android.downloadlib.d.a.a().a("pause_optimise", jSONObject, d2);
        }
    }

    private void b(long j) {
        if (l.a() == null) {
            return;
        }
        b d2 = f.a().d(j);
        if (d2 != null) {
            DownloadInfo downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(d2.s());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - d2.T()));
                jSONObject.putOpt("click_download_size", Long.valueOf(d2.U()));
                if (downloadInfo != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
                    jSONObject.putOpt("download_percent", Long.valueOf(downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.ss.android.downloadlib.d.a.a().b("pause_reserve_wifi_dialog_show", jSONObject, d2);
        }
        new d.a(this).a(false).a(l.a()).a().show();
        this.f4170b = true;
        this.c = d2;
    }

    private void b(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            c.a((Activity) this);
            return;
        }
        s sVar = new s() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.1
            private WeakReference<Activity> c;

            {
                this.c = new WeakReference<>(TTDelegateActivity.this);
            }

            @Override // com.ss.android.download.api.config.s
            public void a() {
                com.ss.android.downloadlib.g.j.a(str);
                c.a(this.c.get());
            }

            @Override // com.ss.android.download.api.config.s
            public void a(String str2) {
                com.ss.android.downloadlib.g.j.a(str, str2);
                c.a(this.c.get());
            }
        };
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                j.e().a(this, strArr, sVar);
                return;
            } catch (Exception e) {
                j.s().a(e, "requestPermission");
                sVar.a();
                return;
            }
        }
        sVar.a();
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                Uri parse = Uri.parse(str);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                intent.putExtra("open_url", str);
                intent.addFlags(268435456);
                if (com.ss.android.socialbase.downloader.g.a.c().a("fix_app_link_flag")) {
                    intent.addFlags(67108864);
                }
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            c.a((Activity) this);
        }
    }

    private void b(String str) {
        Intent f = com.ss.android.downloadlib.g.l.f(this, str);
        if (f == null) {
            return;
        }
        try {
            try {
                f.addFlags(268435456);
                f.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                startActivity(f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            c.a((Activity) this);
        }
    }

    private void c(long j) {
        final b d2 = f.a().d(j);
        if (d2 == null) {
            com.ss.android.downloadlib.e.c.a().a("showOpenAppDialogInner nativeModel null");
            c.a((Activity) this);
            return;
        }
        k c = j.c();
        b.a a2 = new b.a(this).a("已安装完成");
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(d2.N()) ? "刚刚下载的应用" : d2.N();
        c.b(a2.b(String.format("%1$s已安装完成，是否立即打开？", objArr)).c("打开").d("取消").a(false).a(com.ss.android.downloadlib.g.l.c(this, d2.e())).a(new b.AbstractC0350b() { // from class: com.ss.android.downloadlib.activity.TTDelegateActivity.2
            @Override // com.ss.android.download.api.model.b.AbstractC0350b
            public void a(DialogInterface dialogInterface) {
                com.ss.android.downloadlib.b.a.b(d2);
                dialogInterface.dismiss();
                c.a((Activity) TTDelegateActivity.this);
            }

            @Override // com.ss.android.download.api.model.b.AbstractC0350b
            public void b(DialogInterface dialogInterface) {
                com.ss.android.downloadlib.d.a.a().b("market_openapp_cancel", d2);
                dialogInterface.dismiss();
                c.a((Activity) TTDelegateActivity.this);
            }

            @Override // com.ss.android.download.api.model.b.AbstractC0350b
            public void c(DialogInterface dialogInterface) {
                c.a((Activity) TTDelegateActivity.this);
            }
        }).a(2).a());
        com.ss.android.downloadlib.d.a.a().b("market_openapp_window_show", d2);
    }

    private void d(long j) {
        new com.ss.android.downloadlib.addownload.compliance.a(this, j).show();
    }
}
