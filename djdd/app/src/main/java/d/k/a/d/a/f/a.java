package d.k.a.d.a.f;

import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.login.LoginConstants;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.q;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.d.e0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DownloadMonitorHelper.java */
/* loaded from: classes.dex */
public class a {
    public static void a(e0 e0Var, c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) {
        if (e0Var != null) {
            try {
                JSONObject a2 = a(e0Var.b(), cVar, aVar, i2);
                if (a2 == null) {
                    a2 = new JSONObject();
                }
                e0Var.a(a2);
            } catch (Throwable unused) {
            }
        }
    }

    private static JSONObject a(String str, c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i2) {
        JSONObject jSONObject;
        JSONException e2;
        String str2;
        String str3;
        String str4;
        int i3;
        try {
            jSONObject = new JSONObject();
            try {
                q j2 = b.j();
                String str5 = "";
                if (j2 != null) {
                    str4 = j2.b();
                    try {
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (TextUtils.isDigitsOnly(str4)) {
                        str3 = String.valueOf(Long.valueOf(str4).longValue() % 100);
                        str2 = j2.a();
                        i3 = j2.c();
                    }
                    str3 = str5;
                    str2 = j2.a();
                    i3 = j2.c();
                } else {
                    str4 = str5;
                    str3 = str4;
                    str2 = str3;
                    i3 = 0;
                }
                jSONObject.put("event_page", str);
                jSONObject.put(LoginConstants.APP_ID, str2);
                jSONObject.put("device_id", str4);
                jSONObject.put("device_id_postfix", str3);
                jSONObject.put("update_version", i3);
                jSONObject.put("download_status", i2);
                if (cVar != null) {
                    jSONObject.put("download_id", cVar.q0());
                    jSONObject.put("name", cVar.r0());
                    jSONObject.put(Constants.URL, cVar.t0());
                    jSONObject.put("download_time", cVar.W());
                    jSONObject.put("cur_bytes", cVar.q());
                    jSONObject.put("total_bytes", cVar.s());
                    jSONObject.put("network_quality", cVar.u());
                    int i4 = 1;
                    jSONObject.put("only_wifi", cVar.H0() ? 1 : 0);
                    jSONObject.put("need_https_degrade", cVar.L() ? 1 : 0);
                    jSONObject.put("https_degrade_retry_used", cVar.D0() ? 1 : 0);
                    jSONObject.put("md5", cVar.a());
                    jSONObject.put("chunk_count", cVar.K());
                    jSONObject.put("is_force", cVar.p() ? 1 : 0);
                    jSONObject.put("retry_count", cVar.d());
                    jSONObject.put("cur_retry_time", cVar.N());
                    jSONObject.put("need_retry_delay", cVar.M() ? 1 : 0);
                    jSONObject.put("need_reuse_first_connection", cVar.j() ? 1 : 0);
                    jSONObject.put("default_http_service_backup", cVar.y0() ? 1 : 0);
                    jSONObject.put("retry_delay_status", cVar.Q().ordinal());
                    jSONObject.put("backup_url_used", cVar.g() ? 1 : 0);
                    jSONObject.put("download_byte_error_retry_status", cVar.r().ordinal());
                    jSONObject.put("forbidden_handler_status", cVar.R().ordinal());
                    jSONObject.put("need_independent_process", cVar.k() ? 1 : 0);
                    jSONObject.put("head_connection_error_msg", cVar.m0() != null ? cVar.m0() : str5);
                    if (cVar.I0() != null) {
                        str5 = cVar.I0();
                    }
                    jSONObject.put("extra", str5);
                    if (!cVar.o()) {
                        i4 = 0;
                    }
                    jSONObject.put("add_listener_to_same_task", i4);
                    if (cVar.b0() != null) {
                        jSONObject.put("backup_url_count", cVar.b0().size());
                        jSONObject.put("cur_backup_url_index", cVar.C0());
                    }
                    if (cVar.e() != null) {
                        jSONObject.put("forbidden_urls", cVar.e().toString());
                    }
                }
                if (aVar != null) {
                    jSONObject.put("error_code", aVar.a());
                    jSONObject.put("error_msg", aVar.b());
                }
            } catch (JSONException e4) {
                e2 = e4;
                e2.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e5) {
            e2 = e5;
            jSONObject = null;
        }
        return jSONObject;
    }
}
