package cn.jiguang.p091ax;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p092ay.C0997a;
import cn.jiguang.p092ay.C0999c;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p095ba.C1014a;
import cn.jiguang.p095ba.C1016b;
import cn.jiguang.p095ba.C1019d;
import cn.jiguang.p095ba.C1021f;
import cn.jiguang.p095ba.C1023h;
import cn.jiguang.p095ba.C1024i;
import cn.jiguang.p114dy.C1172a;
import cn.jiguang.p114dy.C1173b;
import cn.jiguang.p114dy.C1175c;
import java.io.File;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ax.c */
/* loaded from: classes.dex */
public class C0995c {

    /* renamed from: a */
    private static final String f5445a = "https://ce3e75d5.jpush.cn/wi/cjc4sa";

    /* renamed from: b */
    private static final String f5446b = "https://ce3e75d5.jpush.cn/wi/d8n3hj";

    /* renamed from: c */
    private static C0995c f5447c;

    /* renamed from: d */
    private boolean f5448d = true;

    /* renamed from: e */
    private String f5449e = new String(new byte[]{73, 55, 77, 85, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 88, 67, 80, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 87, 82, 70, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 65, 74, 83});

    /* renamed from: f */
    private String f5450f = "CBDHJXMDDVXH8THW";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.ax.c$a */
    /* loaded from: classes.dex */
    public class RunnableC0996a implements Runnable {

        /* renamed from: b */
        private int f5452b;

        /* renamed from: c */
        private String f5453c;

        /* renamed from: d */
        private Context f5454d;

        /* renamed from: e */
        private C1173b.AbstractC1174a f5455e;

        public RunnableC0996a(Context context, int i, String str, C1173b.AbstractC1174a aVar) {
            this.f5454d = context;
            this.f5452b = i;
            this.f5453c = str;
            this.f5455e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(this.f5453c)) {
                    this.f5453c = C0995c.this.f5448d ? C0995c.f5446b : C0995c.f5445a;
                }
                if (C1021f.m20444c() && !TextUtils.isEmpty(C1021f.m20442e())) {
                    this.f5453c = C1021f.m20442e();
                }
                File a = C0995c.this.m20576a(this.f5454d, this.f5452b, this.f5453c);
                if (a == null) {
                    C1001b.m20547b("UPM", "pluginFile is null");
                }
                if (this.f5455e == null || this.f5455e.m19564a(a)) {
                    C0995c.this.m20577a(this.f5454d, this.f5452b, System.currentTimeMillis());
                }
            } catch (Throwable th) {
                C1001b.m20544e("UPM", "UpdateAction failed:" + th.getMessage());
            }
        }
    }

    private C0995c() {
    }

    /* renamed from: a */
    public static C0995c m20580a() {
        if (f5447c == null) {
            synchronized (C0995c.class) {
                if (f5447c == null) {
                    f5447c = new C0995c();
                }
            }
        }
        return f5447c;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File m20578a(android.content.Context r16, int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p091ax.C0995c.m20578a(android.content.Context, int, int, java.lang.String):java.io.File");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m20576a(Context context, int i, String str) {
        int i2;
        Throwable th;
        String str2;
        StringBuilder sb;
        int a;
        JSONObject jSONObject;
        String a2;
        String str3;
        StringBuilder sb2;
        try {
            C1001b.m20547b("UPM", "u p:" + i + ",url:" + str);
            a = m20579a(context, i);
            try {
                jSONObject = new JSONObject();
                jSONObject.put(C1172a.f6077h, i);
                jSONObject.put(C1172a.f6078i, a);
                a2 = C0993a.m20592a(i, 4);
                try {
                } catch (Throwable th2) {
                    th = th2;
                    i2 = a;
                    try {
                        C1001b.m20543f("UPM", "sU error:" + th.getMessage());
                        C1175c.m19563a().m19561a(context, i, i2, C0997a.f5462g, 2, th.getMessage());
                        str2 = "UPM";
                        sb = new StringBuilder();
                        sb.append("pI:");
                        sb.append(i);
                        sb.append(" u finish");
                        C1001b.m20547b(str2, sb.toString());
                        return null;
                    } catch (Throwable th3) {
                        C1001b.m20547b("UPM", "pI:" + i + " u finish");
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            i2 = -1;
        }
        if (!TextUtils.isEmpty(a2)) {
            jSONObject.put(C1172a.f6079j, Integer.parseInt(a2));
            C1175c.m19563a().m19561a(context, i, a, C0997a.f5462g, 0, null);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            long a3 = C1021f.m20448a(context);
            String a4 = C1023h.m20434a(context);
            String b = C1023h.m20432b(context);
            String str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String str5 = "";
            if (applicationInfo != null) {
                str5 = context.getPackageManager().getApplicationLabel(applicationInfo).toString();
            }
            Object a5 = C1014a.m20479a(context);
            if (a5 == null) {
                a5 = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C1172a.f6080k, jSONArray);
            jSONObject2.put(C1172a.f6070a, System.currentTimeMillis());
            String str6 = C1172a.f6071b;
            if (a4 == null) {
                a4 = "";
            }
            jSONObject2.put(str6, a4);
            jSONObject2.put(C1172a.f6072c, a3);
            String str7 = C1172a.f6073d;
            if (b == null) {
                b = "";
            }
            jSONObject2.put(str7, b);
            String str8 = C1172a.f6074e;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject2.put(str8, str4);
            jSONObject2.put(C1172a.f6075f, str5);
            jSONObject2.put(C1172a.f6076g, context.getPackageName());
            String str9 = C1172a.f6081l;
            if (a5 == null) {
                a5 = "";
            }
            jSONObject2.put(str9, a5);
            C1001b.m20547b("UPM", "u:" + str);
            String jSONObject3 = jSONObject2.toString();
            C1001b.m20547b("UPM", "request p :" + jSONObject3);
            if (this.f5448d) {
                jSONObject3 = C1024i.m20426a(jSONObject2.toString().getBytes(), this.f5449e, this.f5450f);
                C1001b.m20547b("UPM", "request p after :" + jSONObject3);
                if (TextUtils.isEmpty(jSONObject3)) {
                    str3 = "UPM";
                    sb2 = new StringBuilder();
                }
            }
            String a6 = m20568a(str, jSONObject3);
            C1001b.m20547b("UPM", "request http response:" + a6);
            if (this.f5448d && !TextUtils.isEmpty(a6)) {
                String str10 = new String(C1024i.m20428a(a6, this.f5449e, this.f5450f));
                C1001b.m20547b("UPM", "request http response after:" + str10);
                a6 = str10;
            }
            if (!TextUtils.isEmpty(a6)) {
                File a7 = m20578a(context, i, a, a6);
                C1001b.m20547b("UPM", "pI:" + i + " u finish");
                return a7;
            }
            C1175c.m19563a().m19561a(context, i, a, C0997a.f5462g, 2, "config response is empty");
            str2 = "UPM";
            sb = new StringBuilder();
            sb.append("pI:");
            sb.append(i);
            sb.append(" u finish");
            C1001b.m20547b(str2, sb.toString());
            return null;
        }
        C1001b.m20547b("UPM", "get l_version is null");
        str3 = "UPM";
        sb2 = new StringBuilder();
        sb2.append("pI:");
        sb2.append(i);
        sb2.append(" u finish");
        C1001b.m20547b(str3, sb2.toString());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x011d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.io.File m20574a(android.content.Context r10, cn.jiguang.p092ay.C0999c r11) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p091ax.C0995c.m20574a(android.content.Context, cn.jiguang.ay.c):java.io.File");
    }

    /* renamed from: a */
    private String m20568a(String str, String str2) {
        return C1019d.m20454a(str, 10000, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20577a(Context context, int i, long j) {
        try {
            SharedPreferences.Editor edit = context.getSharedPreferences("cn.jiguang.prefs", 0).edit();
            edit.putLong("plugin_update_time_" + i, j).apply();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m20569a(File file) {
        if (file != null && file.exists()) {
            file.delete();
        }
    }

    /* renamed from: a */
    private boolean m20570a(C0999c cVar, Context context) {
        C1001b.m20547b("UPM", "c nU l p...");
        File a = C0993a.m20588a(context, cVar, true);
        C1001b.m20547b("UPM", "pII:" + a);
        if (a == null) {
            return true;
        }
        C0993a.m20590a(context, cVar.f5491m, cVar.f5502x, false);
        C1001b.m20547b("UPM", "p has exist, p is:" + a.getAbsolutePath());
        return false;
    }

    /* renamed from: b */
    private boolean m20566b(Context context, int i) {
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.prefs", 0);
        long j = sharedPreferences.getLong("plugin_update_time_" + i, 0L);
        long j2 = sharedPreferences.getLong("plugin_update_interval_" + i, JConstants.DAY);
        if (j <= 0 || System.currentTimeMillis() > j2 + j) {
            z = true;
        }
        if (!z) {
            C1001b.m20547b("UPM", "no need update, last is " + C1016b.m20467a(j));
        }
        return z;
    }

    /* renamed from: c */
    private void m20564c(Context context, int i) {
        m20569a(C0993a.m20591a(context, i));
    }

    /* renamed from: a */
    public int m20579a(Context context, int i) {
        C0999c b = C0993a.m20587b(context, i);
        if (C0993a.m20591a(context, i) != null) {
            return b.f5493o;
        }
        try {
            return Integer.parseInt(C0993a.m20592a(i, 4));
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public void m20575a(Context context, int i, String str, C1173b.AbstractC1174a aVar) {
        if (m20566b(context, i)) {
            C1021f.m20447a(context, JConstants.SDK_TYPE, 76, null, null, new RunnableC0996a(context, i, str, aVar));
        }
    }
}
