package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.provider.FontsContractCompat;
import com.ss.android.download.api.constant.BaseConstants;
import com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity;
import com.ss.android.socialbase.downloader.a.a;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.h.h;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AhUtils.java */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a */
    private static final String f4443a = "b";

    /* renamed from: b */
    private static c f4444b;
    private static a c;

    /* compiled from: AhUtils.java */
    /* renamed from: com.ss.android.socialbase.appdownloader.b$b */
    /* loaded from: classes6.dex */
    public interface AbstractC0365b {
        boolean a(Context context);
    }

    /* compiled from: AhUtils.java */
    /* loaded from: classes6.dex */
    public interface c {
        void a(DownloadInfo downloadInfo, com.ss.android.socialbase.appdownloader.a aVar);
    }

    public static boolean a(Context context, DownloadInfo downloadInfo, Intent intent, boolean z) {
        JSONArray e2 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId()).e("ah_plans");
        if (e2 != null) {
            int length = e2.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = e2.optJSONObject(i);
                if (com.ss.android.socialbase.appdownloader.f.a.a(optJSONObject) && a(context, downloadInfo, intent, optJSONObject, z)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(Context context, DownloadInfo downloadInfo, Intent intent, JSONObject jSONObject, boolean z) {
        char c2;
        com.ss.android.socialbase.appdownloader.a a2;
        boolean a3;
        boolean z2 = false;
        if (jSONObject != null && downloadInfo != null) {
            com.ss.android.socialbase.appdownloader.a aVar = new com.ss.android.socialbase.appdownloader.a();
            String optString = jSONObject.optString("type");
            if (!TextUtils.isEmpty(optString)) {
                com.ss.android.socialbase.downloader.g.a a4 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo);
                aVar.f4439a = optString;
                optString.hashCode();
                boolean z3 = true;
                switch (optString.hashCode()) {
                    case -985763637:
                        if (optString.equals("plan_a")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763636:
                        if (optString.equals("plan_b")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763635:
                        if (optString.equals("plan_c")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763634:
                        if (optString.equals("plan_d")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763633:
                        if (optString.equals("plan_e")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763632:
                        if (optString.equals("plan_f")) {
                            c2 = 5;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763631:
                        if (optString.equals("plan_g")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -985763630:
                        if (optString.equals("plan_h")) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                    case 4:
                        if (!downloadInfo.isSavePathRedirected()) {
                            aVar.f4440b = downloadInfo.getAntiHijackErrorCode(-1);
                            break;
                        }
                        a2 = a(jSONObject, a4);
                        if (a2.f4440b == 0) {
                            if (optString.equals("plan_f") && TextUtils.isEmpty(downloadInfo.getDBJsonString("file_content_uri"))) {
                                aVar.f4440b = downloadInfo.getAntiHijackErrorCode(10);
                                break;
                            } else {
                                a3 = a(context, downloadInfo, jSONObject, aVar);
                                z2 = a3;
                                break;
                            }
                        }
                        aVar = a2;
                        break;
                    case 1:
                        a2 = a(jSONObject, a4);
                        if (a2.f4440b == 0) {
                            if (!downloadInfo.isSavePathRedirected()) {
                                aVar.f4440b = downloadInfo.getAntiHijackErrorCode(-1);
                                break;
                            } else {
                                a3 = b(context, downloadInfo, jSONObject, aVar);
                                z2 = a3;
                                break;
                            }
                        }
                        aVar = a2;
                        break;
                    case 2:
                        if (Build.VERSION.SDK_INT >= 26 || com.ss.android.socialbase.appdownloader.f.d.b()) {
                            if ((jSONObject.optInt("enable_for_all", 0) == 1) || z) {
                                if (jSONObject.optInt("show_unknown_source_on_startup") != 1) {
                                    z3 = false;
                                }
                                if (!z3) {
                                    a3 = a(context, intent, jSONObject, downloadInfo.getId(), aVar);
                                    z2 = a3;
                                    break;
                                }
                            }
                        }
                        break;
                    case 3:
                        aVar.f4439a = "plan_d";
                        if (!com.ss.android.socialbase.appdownloader.f.d.c()) {
                            aVar.f4440b = 2;
                            break;
                        } else {
                            try {
                                com.ss.android.socialbase.appdownloader.c.a(context, intent);
                                aVar.f4440b = 0;
                                z2 = true;
                                break;
                            } catch (Throwable th) {
                                aVar.f4440b = 4;
                                aVar.c = th.toString();
                                break;
                            }
                        }
                    case 5:
                        a2 = a(jSONObject, a4);
                        if (a2.f4440b == 0) {
                        }
                        aVar = a2;
                        break;
                    case 6:
                        a2 = b(jSONObject, a4);
                        if (a2.f4440b == 0) {
                            a3 = a(context, downloadInfo, jSONObject, aVar, a4);
                            z2 = a3;
                            break;
                        }
                        aVar = a2;
                        break;
                    case 7:
                        String a5 = com.ss.android.socialbase.appdownloader.f.c.a(a4.c("bh"), a4.c("s"));
                        com.ss.android.socialbase.appdownloader.a a6 = a(jSONObject, a5, context, a4);
                        if (a6.f4440b == 0) {
                            String packageName = context.getPackageName();
                            if (com.ss.android.socialbase.appdownloader.f.a.a(com.ss.android.socialbase.downloader.g.a.b(), context, a5)) {
                                try {
                                    com.ss.android.socialbase.appdownloader.c.a(context, intent);
                                    aVar.f4440b = 0;
                                    z2 = true;
                                    break;
                                } catch (Throwable th2) {
                                    try {
                                        aVar.f4440b = 1;
                                        aVar.c = th2.toString();
                                        break;
                                    } finally {
                                        com.ss.android.socialbase.appdownloader.f.a.a(com.ss.android.socialbase.downloader.g.a.b(), context, packageName);
                                    }
                                }
                            } else {
                                aVar.f4440b = 11;
                                break;
                            }
                        } else {
                            aVar = a6;
                            break;
                        }
                }
                if (z2) {
                    downloadInfo.getTempCacheData().put("ah_attempt", aVar.a());
                }
                if (f4444b != null) {
                    downloadInfo.getTempCacheData().put("intent", intent);
                    f4444b.a(downloadInfo, aVar);
                }
            }
        }
        return z2;
    }

    private static boolean a(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, com.ss.android.socialbase.appdownloader.a aVar, com.ss.android.socialbase.downloader.g.a aVar2) {
        boolean z;
        String optString = jSONObject.optString("type");
        aVar.f4439a = optString;
        Intent b2 = com.ss.android.socialbase.appdownloader.a.d.a(context, "vbi", jSONObject, downloadInfo).b();
        StringBuilder sb = new StringBuilder();
        try {
            z = b(context, b2);
        } catch (Throwable th) {
            sb.append(optString);
            sb.append(" startActivity failed : ");
            sb.append(a(th));
            a(aVar, 1);
            z = false;
        }
        if (!z) {
            aVar.c = sb.toString();
        } else {
            aVar.f4440b = 0;
        }
        return true;
    }

    private static boolean a(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, com.ss.android.socialbase.appdownloader.a aVar) {
        boolean z;
        if (context != null && jSONObject != null) {
            String optString = jSONObject.optString("device_plans");
            aVar.e = optString;
            if (!TextUtils.isEmpty(optString)) {
                String[] split = optString.split(",");
                String savePath = downloadInfo.getSavePath();
                if (TextUtils.isEmpty(savePath)) {
                    return false;
                }
                File file = new File(savePath);
                StringBuilder sb = new StringBuilder();
                String str = null;
                int length = split.length;
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    String str2 = split[i];
                    com.ss.android.socialbase.appdownloader.a.a a2 = com.ss.android.socialbase.appdownloader.a.d.a(context, str2, jSONObject, downloadInfo);
                    if (a2 != null) {
                        Intent b2 = a2.b();
                        if (b2 != null) {
                            if (a(file, downloadInfo, jSONObject)) {
                                try {
                                    a(context, b2, false);
                                    str = str2;
                                    break;
                                } catch (Throwable th) {
                                    sb.append(str2);
                                    sb.append(" startActivity failed : ");
                                    sb.append(a(th));
                                    a(aVar, 1);
                                }
                            } else {
                                a(aVar, 6);
                                sb.append(str2);
                                sb.append(" createDescFile failed! ");
                            }
                        } else {
                            a(aVar, 3);
                            sb.append(str2);
                            sb.append(" resolveActivity failed! ");
                        }
                    }
                    sb.append("  ");
                    i++;
                }
                if (!z) {
                    aVar.c = sb.toString();
                } else {
                    aVar.d = str;
                    aVar.f4440b = 0;
                }
                return z;
            }
        }
        return false;
    }

    private static boolean b(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, com.ss.android.socialbase.appdownloader.a aVar) {
        if (context != null && jSONObject != null) {
            String savePath = downloadInfo.getSavePath();
            if (TextUtils.isEmpty(savePath)) {
                return false;
            }
            aVar.d = SchedulerSupport.CUSTOM;
            com.ss.android.socialbase.appdownloader.a.a a2 = com.ss.android.socialbase.appdownloader.a.d.a(context, SchedulerSupport.CUSTOM, jSONObject, downloadInfo);
            if (a2 == null || !a2.a()) {
                aVar.f4440b = 3;
            } else {
                Intent b2 = a2.b();
                if (b2 == null) {
                    return false;
                }
                if (a(new File(savePath), downloadInfo, jSONObject)) {
                    if (b(context, b2)) {
                        aVar.f4440b = 0;
                        return true;
                    }
                    aVar.f4440b = 1;
                } else {
                    aVar.f4440b = 6;
                }
                return false;
            }
        }
        return false;
    }

    public static int a(com.ss.android.socialbase.downloader.g.a aVar) {
        int i;
        JSONObject d2 = aVar.d("download_dir");
        if (!(d2 != null ? !TextUtils.isEmpty(d2.optString("dir_name")) : false)) {
            return 5;
        }
        if (!com.ss.android.socialbase.downloader.g.a.c().a("get_download_info_by_list")) {
            return 4;
        }
        JSONArray e2 = aVar.e("ah_plans");
        int i2 = -1;
        if (e2 != null) {
            int length = e2.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject optJSONObject = e2.optJSONObject(i3);
                if (com.ss.android.socialbase.appdownloader.f.a.a(optJSONObject)) {
                    String optString = optJSONObject.optString("type");
                    if ("plan_a".equals(optString) || "plan_b".equals(optString) || "plan_e".equals(optString) || "plan_f".equals(optString)) {
                        com.ss.android.socialbase.appdownloader.a a2 = a(optJSONObject, aVar);
                        i = a2.f4440b;
                        if (a2.f4440b == 0) {
                            return 0;
                        }
                    } else {
                        if (!"plan_d".equalsIgnoreCase(optString) && !"plan_h".equalsIgnoreCase(optString)) {
                            if ("plan_g".equalsIgnoreCase(optString)) {
                                com.ss.android.socialbase.appdownloader.a b2 = b(optJSONObject, aVar);
                                i = b2.f4440b;
                                if (b2.f4440b == 0) {
                                }
                            } else {
                                continue;
                            }
                        }
                        return 0;
                    }
                    i2 = i;
                }
            }
        }
        return i2;
    }

    public static com.ss.android.socialbase.appdownloader.a a(JSONObject jSONObject, com.ss.android.socialbase.downloader.g.a aVar) {
        com.ss.android.socialbase.appdownloader.a aVar2 = new com.ss.android.socialbase.appdownloader.a();
        if (jSONObject == null) {
            return aVar2;
        }
        String optString = jSONObject.optString("type");
        aVar2.f4439a = optString;
        if ("plan_b".equals(optString)) {
            aVar2.e = SchedulerSupport.CUSTOM;
            if (com.ss.android.socialbase.appdownloader.a.d.a(com.ss.android.socialbase.downloader.downloader.c.N(), SchedulerSupport.CUSTOM, jSONObject, aVar)) {
                aVar2.f4440b = 0;
                return aVar2;
            }
            a(aVar2, 3);
        } else {
            String optString2 = jSONObject.optString("device_plans");
            aVar2.e = optString2;
            if (!TextUtils.isEmpty(optString2)) {
                for (String str : optString2.split(",")) {
                    if (com.ss.android.socialbase.appdownloader.a.d.a(com.ss.android.socialbase.downloader.downloader.c.N(), str, jSONObject, aVar)) {
                        aVar2.f4440b = 0;
                        return aVar2;
                    }
                    a(aVar2, 3);
                }
            }
        }
        return aVar2;
    }

    public static com.ss.android.socialbase.appdownloader.a b(JSONObject jSONObject, com.ss.android.socialbase.downloader.g.a aVar) {
        com.ss.android.socialbase.appdownloader.a aVar2 = new com.ss.android.socialbase.appdownloader.a();
        if (jSONObject == null) {
            return aVar2;
        }
        aVar2.f4439a = jSONObject.optString("type");
        aVar2.e = "vbi";
        if (com.ss.android.socialbase.appdownloader.a.d.a(com.ss.android.socialbase.downloader.downloader.c.N(), "vbi", jSONObject, aVar)) {
            aVar2.f4440b = 0;
        } else {
            a(aVar2, 3);
        }
        return aVar2;
    }

    public static com.ss.android.socialbase.appdownloader.a a(JSONObject jSONObject, String str, Context context, com.ss.android.socialbase.downloader.g.a aVar) {
        com.ss.android.socialbase.appdownloader.a aVar2 = new com.ss.android.socialbase.appdownloader.a();
        if (jSONObject != null && com.ss.android.socialbase.appdownloader.f.d.b()) {
            aVar2.f4439a = jSONObject.optString("type");
            if (aVar.a("bi", 0) == 1) {
                aVar2.f4440b = 0;
                return aVar2;
            } else if (a(context)) {
                aVar2.f4440b = 2;
            } else if (com.ss.android.socialbase.appdownloader.f.a.a(str) != null) {
                aVar2.f4440b = 0;
            } else {
                aVar2.f4440b = 9;
            }
        }
        return aVar2;
    }

    private static void a(com.ss.android.socialbase.appdownloader.a aVar, int i) {
        if (aVar.f4440b != -1) {
            aVar.f4440b = (aVar.f4440b * 10) + i;
        } else {
            aVar.f4440b = i;
        }
    }

    private static boolean a(File file, DownloadInfo downloadInfo, JSONObject jSONObject) {
        if (file == null) {
            return false;
        }
        String path = file.getPath();
        JSONObject d2 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId()).d("download_dir");
        File file2 = null;
        String optString = d2 != null ? d2.optString("ins_desc") : null;
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString)) {
            file2 = new File(path + File.separator + optString);
        }
        if (file2 == null) {
            return true;
        }
        try {
            if (!file2.createNewFile()) {
                return true;
            }
            file2.deleteOnExit();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean a(Context context, Intent intent, JSONObject jSONObject, int i, com.ss.android.socialbase.appdownloader.a aVar) {
        if (context != null && jSONObject != null) {
            long optLong = jSONObject.optLong("jump_interval", 0L);
            if (optLong <= 0) {
                return false;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("sp_ah_config", 0);
            if ((System.currentTimeMillis() - sharedPreferences.getLong("last_jump_unknown_source_time", 0L)) / 60000 >= optLong && !a(context)) {
                sharedPreferences.edit().putLong("last_jump_unknown_source_time", System.currentTimeMillis()).apply();
                if (jSONObject.optInt("show_unknown_source_dialog", 0) == 1) {
                    Intent intent2 = new Intent(context, JumpUnknownSourceActivity.class);
                    intent2.addFlags(268435456);
                    intent2.putExtra("intent", intent);
                    intent2.putExtra("config", jSONObject.toString());
                    intent2.putExtra("id", i);
                    try {
                        if (a(context, intent2, false)) {
                            d(i, jSONObject);
                        }
                        return true;
                    } catch (Throwable th) {
                        if (aVar != null) {
                            aVar.f4440b = 1;
                            aVar.c = "tryShowUnknownSourceDialog" + a(th);
                        }
                        return false;
                    }
                }
                if (a(context, intent, i, jSONObject)) {
                    c(i, jSONObject);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean a(Context context, Intent intent, int i, JSONObject jSONObject) {
        try {
            if (com.ss.android.socialbase.appdownloader.f.d.b() && Build.VERSION.SDK_INT < 26 && !d(context)) {
                com.ss.android.socialbase.appdownloader.a.f fVar = new com.ss.android.socialbase.appdownloader.a.f(context);
                if (fVar.a()) {
                    a(context, intent, i, jSONObject, new AbstractC0365b() { // from class: com.ss.android.socialbase.appdownloader.b.1
                        @Override // com.ss.android.socialbase.appdownloader.b.AbstractC0365b
                        public boolean a(Context context2) {
                            return b.d(context2);
                        }
                    });
                    return b(context, fVar.b());
                }
            } else if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26 && !e(context)) {
                com.ss.android.socialbase.appdownloader.a.b bVar = new com.ss.android.socialbase.appdownloader.a.b(context);
                if (bVar.a()) {
                    a(context, intent, i, jSONObject, new AbstractC0365b() { // from class: com.ss.android.socialbase.appdownloader.b.2
                        @Override // com.ss.android.socialbase.appdownloader.b.AbstractC0365b
                        public boolean a(Context context2) {
                            return b.e(context2);
                        }
                    });
                    return b(context, bVar.b());
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean a(Context context) {
        if (context == null) {
            return true;
        }
        if (com.ss.android.socialbase.appdownloader.f.d.b() && Build.VERSION.SDK_INT < 26) {
            return d(context);
        }
        if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26) {
            return e(context);
        }
        return true;
    }

    public static boolean d(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 1) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean e(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean a() {
        return e.f4450a == 1;
    }

    private static void d(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put("scene", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.ss.android.socialbase.downloader.downloader.c.P().b(i, "guide_auth_dialog_show", jSONObject2);
    }

    public static void a(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put("scene", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.ss.android.socialbase.downloader.downloader.c.P().b(i, "guide_auth_dialog_confirm", jSONObject2);
    }

    public static void b(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put("scene", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.ss.android.socialbase.downloader.downloader.c.P().b(i, "guide_auth_dialog_cancel", jSONObject2);
    }

    public static void c(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put("scene", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.ss.android.socialbase.downloader.downloader.c.P().b(i, "guide_auth_open_setting", jSONObject2);
    }

    public static void b(int i, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        int i2 = 1;
        try {
            jSONObject.put("scene", z ? 1 : 2);
            if (!z2) {
                i2 = 2;
            }
            jSONObject.put(FontsContractCompat.Columns.RESULT_CODE, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.ss.android.socialbase.downloader.downloader.c.P().b(i, "guide_auth_result", jSONObject);
    }

    private static void a(Context context, Intent intent, int i, JSONObject jSONObject, AbstractC0365b abstractC0365b) {
        if (c != null) {
            com.ss.android.socialbase.downloader.a.a.a().b(c);
            c = null;
        }
        c = new a(context, intent, i, jSONObject, abstractC0365b);
        com.ss.android.socialbase.downloader.a.a.a().a(c);
    }

    public static boolean b(Context context, Intent intent) {
        return a(context, intent, true);
    }

    public static boolean a(Context context, Intent intent, boolean z) {
        if (context == null || intent == null) {
            return false;
        }
        if (z) {
            try {
                intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
                context.startActivity(intent);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        context.startActivity(intent);
        return true;
    }

    public static String a(Throwable th) {
        String th2 = th.toString();
        return th2.length() > 800 ? th2.substring(0, 500) : th2;
    }

    /* compiled from: AhUtils.java */
    /* loaded from: classes6.dex */
    private static class d implements Callable<Boolean> {

        /* renamed from: a */
        private final Context f4448a;

        /* renamed from: b */
        private final AbstractC0365b f4449b;
        private final Handler c;
        private final long d;

        public d(Handler handler, Context context, AbstractC0365b abstractC0365b, long j) {
            this.f4448a = context;
            this.f4449b = abstractC0365b;
            this.c = handler;
            this.d = j;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call */
        public Boolean mo2361call() throws Exception {
            AbstractC0365b abstractC0365b;
            try {
                abstractC0365b = this.f4449b;
            } catch (Throwable unused) {
            }
            if (abstractC0365b != null) {
                long j = this.d;
                if (j > 0 && j <= 10000) {
                    Context context = this.f4448a;
                    boolean a2 = context != null ? abstractC0365b.a(context) : false;
                    Message obtain = Message.obtain();
                    if (a2) {
                        obtain.what = 2;
                        this.c.sendMessage(obtain);
                    } else {
                        obtain.what = 1;
                        this.c.sendMessageDelayed(obtain, this.d);
                    }
                    return false;
                }
            }
            return false;
        }
    }

    public static void a(c cVar) {
        f4444b = cVar;
    }

    /* compiled from: AhUtils.java */
    /* loaded from: classes6.dex */
    public static class a implements a.AbstractC0368a {

        /* renamed from: a */
        private final e f4445a;

        /* renamed from: b */
        private final int f4446b;
        private JSONObject c;

        public a(Context context, Intent intent, int i, JSONObject jSONObject, AbstractC0365b abstractC0365b) {
            this.c = jSONObject;
            int optInt = jSONObject.optInt("query_interval", 1000);
            this.f4446b = optInt;
            this.f4445a = new e(context, intent, i, abstractC0365b, optInt);
        }

        @Override // com.ss.android.socialbase.downloader.a.a.AbstractC0368a
        public void b() {
            if (!this.f4445a.i) {
                Message obtain = Message.obtain();
                obtain.what = 2;
                this.f4445a.f.sendMessage(obtain);
            }
            com.ss.android.socialbase.downloader.a.a.a().b(this);
            a unused = b.c = null;
        }

        @Override // com.ss.android.socialbase.downloader.a.a.AbstractC0368a
        public void c() {
            int optInt = this.c.optInt("time_out_second", 20);
            Message obtain = Message.obtain();
            obtain.what = 1;
            this.f4445a.f.sendMessage(obtain);
            if (optInt <= 0 || optInt >= 60) {
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 2;
            this.f4445a.f.sendMessageDelayed(obtain2, optInt * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AhUtils.java */
    /* loaded from: classes6.dex */
    public static class e implements h.a {

        /* renamed from: a */
        public static int f4450a;

        /* renamed from: b */
        private static int f4451b;
        private final Context c;
        private final Intent d;
        private final AbstractC0365b e;
        private final long g;
        private Future<Boolean> h;
        private boolean i = false;
        private final Handler f = new com.ss.android.socialbase.downloader.h.h(Looper.getMainLooper(), this);

        public e(Context context, Intent intent, int i, AbstractC0365b abstractC0365b, long j) {
            this.c = context;
            this.d = intent;
            f4451b = i;
            this.e = abstractC0365b;
            this.g = j;
        }

        @Override // com.ss.android.socialbase.downloader.h.h.a
        public void a(Message message) {
            if (message != null) {
                boolean z = true;
                if (message.what == 1) {
                    long j = this.g;
                    if (j <= 0 || j > 10000) {
                        return;
                    }
                    f4450a = 1;
                    this.h = com.ss.android.socialbase.downloader.downloader.c.l().submit(new d(this.f, this.c, this.e, this.g));
                } else if (message.what != 2) {
                } else {
                    f4450a = 2;
                    this.f.removeMessages(2);
                    this.f.removeMessages(1);
                    Future<Boolean> future = this.h;
                    if (future != null) {
                        future.cancel(true);
                    }
                    if (!this.i && (Build.VERSION.SDK_INT < 29 || com.ss.android.socialbase.downloader.a.a.a().b())) {
                        Intent intent = this.d;
                        if (intent != null) {
                            b.b(this.c, intent);
                        } else {
                            DownloadInfo downloadInfo = Downloader.getInstance(this.c).getDownloadInfo(f4451b);
                            if (downloadInfo != null && downloadInfo.isDownloadOverStatus()) {
                                com.ss.android.socialbase.appdownloader.c.b(this.c, f4451b, false);
                            }
                        }
                        this.i = true;
                    }
                    if (this.d != null) {
                        z = false;
                    }
                    b.b(f4451b, z, b.a(this.c));
                }
            }
        }
    }
}
