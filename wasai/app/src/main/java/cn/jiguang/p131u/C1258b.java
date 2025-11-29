package cn.jiguang.p131u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p069ab.C0913a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p135y.C1282b;
import cn.jiguang.p135y.C1287f;
import cn.jiguang.p135y.C1289h;
import com.p416ut.device.AidConstants;
import io.agora.rtc.Constants;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: cn.jiguang.u.b */
/* loaded from: classes.dex */
public class C1258b extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1258b f6356c;

    /* renamed from: a */
    private Context f6357a;

    /* renamed from: b */
    private JSONObject f6358b;

    /* renamed from: d */
    private String f6359d;

    /* renamed from: cn.jiguang.u.b$a */
    /* loaded from: classes.dex */
    public static class C1260a extends AbstractRunnableC1233e {

        /* renamed from: a */
        private Context f6360a;

        private C1260a(Context context) {
            this.f6360a = context;
            this.f6278b = "JDevice#RegisterAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            try {
                C1282b.m18903a(this.f6360a, C1282b.m18889f(this.f6360a));
            } catch (Throwable th) {
                C0972a.m20675e("JDevice", "RegisterAction failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static C1258b m18995a() {
        if (f6356c == null) {
            synchronized (C1258b.class) {
                if (f6356c == null) {
                    f6356c = new C1258b();
                }
            }
        }
        return f6356c;
    }

    /* renamed from: f */
    private JSONObject m18991f(Context context) {
        String str;
        StringBuilder sb;
        String str2;
        JSONObject a;
        String str3;
        StringBuilder sb2;
        if (context == null) {
            C0972a.m20675e("JDevice", "when getDeviceInfo, context can't be null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (C1199a.m19304a().m19303a(1005)) {
                String a2 = C1282b.m18906a();
                if (TextUtils.isEmpty(a2)) {
                    a2 = "";
                }
                jSONObject.put("cpu_info", a2);
            }
            if (C1199a.m19304a().m19303a(1003)) {
                jSONObject.put("cpu_count", C1282b.m18896c());
            }
            if (C1199a.m19304a().m19303a(1006)) {
                jSONObject.put("cpu_max_freq", C1282b.m18893d());
            }
            if (C1199a.m19304a().m19303a(1004)) {
                jSONObject.put("cpu_hardware", C1282b.m18899b());
            }
            if (C1199a.m19304a().m19303a(1016)) {
                jSONObject.put("ram", C1282b.m18895c(context));
            }
            if (C1199a.m19304a().m19303a(1018)) {
                jSONObject.put("rom", C1282b.m18892d(context));
            }
            if (C1199a.m19304a().m19303a(1017)) {
                String a3 = C1282b.m18905a(context);
                if (TextUtils.isEmpty(a3)) {
                    a3 = "";
                }
                jSONObject.put("resolution", a3);
            }
            if (C1199a.m19304a().m19303a(Constants.WARN_ADM_PLAYOUT_ABNORMAL_FREQUENCY)) {
                String format = String.format(Locale.ENGLISH, "%.1f", Double.valueOf(C1282b.m18898b(context)));
                if (TextUtils.isEmpty(format)) {
                    format = "";
                }
                jSONObject.put("screensize", format);
            }
            if (C1199a.m19304a().m19303a(1014)) {
                String format2 = String.format(Locale.ENGLISH, Build.VERSION.RELEASE, new Object[0]);
                if (TextUtils.isEmpty(format2)) {
                    format2 = "";
                }
                jSONObject.put("os_version", format2);
            }
            if (C1199a.m19304a().m19303a(1013)) {
                String format3 = String.format(Locale.ENGLISH, Build.MODEL, new Object[0]);
                if (TextUtils.isEmpty(format3)) {
                    format3 = "";
                }
                jSONObject.put("model", format3);
            }
            if (C1199a.m19304a().m19303a(1002)) {
                String format4 = String.format(Locale.ENGLISH, Build.BRAND, new Object[0]);
                if (TextUtils.isEmpty(format4)) {
                    format4 = "";
                }
                jSONObject.put("brand", format4);
            }
            if (C1199a.m19304a().m19303a(1015)) {
                String format5 = String.format(Locale.ENGLISH, Build.PRODUCT, new Object[0]);
                if (TextUtils.isEmpty(format5)) {
                    format5 = "";
                }
                jSONObject.put("product", format5);
            }
            if (C1199a.m19304a().m19303a(1021)) {
                String format6 = !C1232d.m19121a(context, false, "won't get serial") ? String.format(Locale.ENGLISH, Build.SERIAL, new Object[0]) : "";
                if (TextUtils.isEmpty(format6)) {
                    format6 = "";
                }
                jSONObject.put("serial", format6);
            }
            if (C1199a.m19304a().m19303a(1007)) {
                String format7 = String.format(Locale.ENGLISH, Build.FINGERPRINT, new Object[0]);
                if (TextUtils.isEmpty(format7)) {
                    format7 = "";
                }
                jSONObject.put("fingerprint", format7);
            }
            if (C1199a.m19304a().m19303a(1009)) {
                String locale = context.getResources().getConfiguration().locale.toString();
                if (TextUtils.isEmpty(locale)) {
                    locale = "";
                }
                jSONObject.put("language", locale);
            }
            if (C1199a.m19304a().m19303a(1011)) {
                String format8 = String.format(Locale.ENGLISH, AbstractC1230c.C1231a.f6271b, new Object[0]);
                if (TextUtils.isEmpty(format8)) {
                    format8 = "";
                }
                jSONObject.put("manufacturer", format8);
            }
            if (C1199a.m19304a().m19303a(1026)) {
                long rawOffset = TimeZone.getDefault().getRawOffset() / JConstants.HOUR;
                int i = (rawOffset > 0L ? 1 : (rawOffset == 0L ? 0 : -1));
                if (i > 0) {
                    sb2 = new StringBuilder();
                    sb2.append(Marker.ANY_NON_NULL_MARKER);
                    sb2.append(rawOffset);
                } else if (i < 0) {
                    sb2 = new StringBuilder();
                    sb2.append("-");
                    sb2.append(rawOffset);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("");
                    sb2.append(rawOffset);
                }
                String sb3 = sb2.toString();
                if (TextUtils.isEmpty(sb3)) {
                    sb3 = "";
                }
                jSONObject.put("timezone", sb3);
            }
            if (C1199a.m19304a().m19303a(1019)) {
                String a4 = C1289h.m18835a();
                if (TextUtils.isEmpty(a4)) {
                    a4 = "";
                }
                jSONObject.put("romversion", a4);
            }
            if (C1199a.m19304a().m19303a(1010)) {
                String c = C1232d.m19105c(context, "");
                if (TextUtils.isEmpty(c)) {
                    c = "";
                }
                jSONObject.put("mac", c);
            }
            if (C1199a.m19304a().m19303a(1012)) {
                if (System.currentTimeMillis() - C1229b.m19146t(context) < JConstants.DAY) {
                    str3 = C1229b.m19148s(context);
                } else {
                    str3 = C1287f.m18856a(context);
                    C1229b.m19204C(context, str3);
                    C1229b.m19182c(context, System.currentTimeMillis());
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = "";
                }
                jSONObject.put("meid", str3);
            }
            if (C1199a.m19304a().m19303a(1022)) {
                jSONObject.put("sim_slots", C1282b.m18890e(context));
            }
            if (C1199a.m19304a().m19303a(1001)) {
                String l = C1232d.m19082l(context);
                if (TextUtils.isEmpty(l)) {
                    l = "";
                }
                jSONObject.put("android_id", l);
            }
            if (C1199a.m19304a().m19303a(1008) && (a = C0913a.m20872a(context)) != null) {
                jSONObject.put("ids", a);
            }
            jSONObject.put("android_ver", Build.VERSION.SDK_INT);
            jSONObject.put("android_target_ver", context.getApplicationInfo().targetSdkVersion);
            return jSONObject;
        } catch (JSONException e) {
            str2 = "JDevice";
            sb = new StringBuilder();
            sb.append("package json exception: ");
            str = e.getMessage();
            sb.append(str);
            C0972a.m20675e(str2, sb.toString());
            return null;
        } catch (Throwable th) {
            str2 = "JDevice";
            sb = new StringBuilder();
            sb.append("getDeviceInfo exception: ");
            str = th.getMessage();
            sb.append(str);
            C0972a.m20675e(str2, sb.toString());
            return null;
        }
    }

    /* renamed from: g */
    private static String m18990g(Context context) {
        try {
            String a = C1232d.m19131a(context);
            String b = C1232d.m19111b(context);
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            String str = packageInfo == null ? "" : packageInfo.versionName;
            String valueOf = packageInfo == null ? "" : String.valueOf(packageInfo.versionCode);
            String a2 = C1232d.m19133a();
            String valueOf2 = String.valueOf(C1232d.m19113b());
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(",");
            if (TextUtils.isEmpty(b)) {
                b = "";
            }
            sb.append(b);
            sb.append(",");
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            sb.append(str);
            sb.append(",");
            if (TextUtils.isEmpty(valueOf)) {
                valueOf = "";
            }
            sb.append(valueOf);
            sb.append(",");
            if (TextUtils.isEmpty(a2)) {
                a2 = "";
            }
            sb.append(a2);
            sb.append(",");
            if (TextUtils.isEmpty(valueOf2)) {
                valueOf2 = "";
            }
            sb.append(valueOf2);
            sb.append(",");
            if (TextUtils.isEmpty(packageName)) {
                packageName = "";
            }
            sb.append(packageName);
            return sb.toString();
        } catch (Throwable th) {
            C0972a.m20675e("JDevice", "getCurrentCondition throwable: " + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6357a = context;
        return "JDevice";
    }

    /* renamed from: b */
    public void m18994b(Context context, int i) {
        C1232d.m19116a(new C1260a(context), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        if (!C1229b.m19181c(context, str)) {
            return false;
        }
        JSONObject jSONObject = this.f6358b;
        if (jSONObject == null) {
            C0972a.m20675e("JDevice", "there are no data to report");
            return false;
        }
        String jSONObject2 = jSONObject.toString();
        if (TextUtils.isEmpty(jSONObject2)) {
            return false;
        }
        this.f6359d = C1232d.m19100d(jSONObject2 + m18990g(context));
        String i = C1229b.m19168i(context);
        if (TextUtils.isEmpty(this.f6359d) || TextUtils.equals(this.f6359d, i)) {
            C0972a.m20678b("JDevice", "device detail is not change");
            return false;
        }
        C0972a.m20678b("JDevice", "device detail is change");
        return super.mo18993b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (!C1199a.m19304a().m19303a(AidConstants.EVENT_REQUEST_STARTED)) {
            C0972a.m20678b("JDevice", "will not report");
            return;
        }
        this.f6358b = m18991f(context);
        if (this.f6358b != null) {
            C0972a.m20678b("JDevice", "collect success:" + this.f6358b);
            super.mo18962c(context, str);
            return;
        }
        C0972a.m20675e("JDevice", "collect failed");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        JSONObject jSONObject = this.f6358b;
        if (jSONObject == null) {
            C0972a.m20678b("JDevice", "there are no data to report");
            return;
        }
        C1232d.m19122a(context, jSONObject, "device_info");
        C1232d.m19126a(context, this.f6358b, new C1257a(context, this.f6359d, str));
        this.f6358b = null;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: e */
    public Object mo18992e(Context context) {
        return m18991f(context);
    }
}
