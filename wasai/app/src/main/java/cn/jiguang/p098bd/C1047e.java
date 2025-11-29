package cn.jiguang.p098bd;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1102e;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p136z.C1290a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bd.e */
/* loaded from: classes.dex */
public class C1047e {

    /* renamed from: a */
    private static C1049a f5622a;

    /* renamed from: b */
    private static volatile FutureTask<?> f5623b;

    /* renamed from: c */
    private static final Object f5624c = new Object();

    /* renamed from: d */
    private static final LinkedHashSet<String> f5625d = new LinkedHashSet<>();

    /* renamed from: e */
    private static final String f5626e = C1290a.m18826b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 68, 83, 112, 123, 56, 123, 64, 85, 106, 96, 56, 114, 94});

    /* renamed from: f */
    private static final LinkedHashSet<String> f5627f = new LinkedHashSet<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.bd.e$a */
    /* loaded from: classes.dex */
    public static class C1049a extends AbstractRunnableC1142b {

        /* renamed from: a */
        private final Context f5628a;

        private C1049a(Context context) {
            this.f5628a = context;
            this.f5980h = "SisTask";
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            try {
                String c = C1047e.m20290c(this.f5628a);
                LinkedHashSet d = C1047e.m20289d(this.f5628a);
                d.addAll(C1047e.m20296a());
                C1037c.m20344c("ReportSis", "sis urls=" + d.toString() + " post json=" + c);
                if (!C1180a.m19486d(this.f5628a)) {
                    C1037c.m20337g("ReportSis", "give up sis, because network is not connected");
                    return;
                }
                Iterator it2 = d.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!TextUtils.isEmpty(str)) {
                        if (Build.VERSION.SDK_INT >= 28 && !str.startsWith(AbstractC1230c.C1231a.f6273d)) {
                            C1037c.m20337g("ReportSis", "won't use http at device since 28");
                        } else if (C1047e.m20291b(this.f5628a, str, c)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    static {
        f5625d.add(f5626e);
    }

    /* renamed from: a */
    public static LinkedHashSet<String> m20296a() {
        return (!JConstants.isTestEnv() || f5627f.isEmpty()) ? f5625d : f5627f;
    }

    /* renamed from: a */
    public static void m20293a(Context context, boolean z) {
        String str;
        Object th;
        StringBuilder sb;
        if (f5622a == null) {
            f5622a = new C1049a(context);
        }
        if (f5623b == null || f5623b.isCancelled() || f5623b.isDone()) {
            synchronized (f5624c) {
                if (f5623b == null || f5623b.isCancelled() || f5623b.isDone()) {
                    f5623b = new FutureTask<>(f5622a, null);
                    C1146d.m19769a("FUTURE_TASK", f5623b);
                }
            }
        }
        if (z) {
            try {
                f5623b.get(10L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                th = e;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(th);
                C1037c.m20337g(str, sb.toString());
            } catch (ExecutionException e2) {
                th = e2;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(th);
                C1037c.m20337g(str, sb.toString());
            } catch (TimeoutException e3) {
                th = e3;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(th);
                C1037c.m20337g(str, sb.toString());
            } catch (Throwable th2) {
                th = th2;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(th);
                C1037c.m20337g(str, sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m20291b(Context context, String str, String str2) {
        C1052g a = C1039b.m20322a(str, str2, context, true, 3, 2);
        C1037c.m20344c("ReportSis", "report sis code[" + a.m20259a() + "] from url=" + str + "\n body=" + a.m20258b());
        if (a.m20259a() != 0) {
            return false;
        }
        String b = a.m20258b();
        if (TextUtils.isEmpty(b)) {
            return false;
        }
        try {
            C1038a.m20333a().m20331a(context, new JSONObject(b).getJSONObject("ret"));
            return true;
        } catch (Throwable th) {
            C1037c.m20337g("ReportSis", "getUrls e:" + th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m20290c(Context context) {
        long j;
        Object a;
        double d;
        JSONObject jSONObject = new JSONObject();
        try {
            String e = C1170a.m19588e(context);
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue();
            int a2 = C1190h.m19405a(context);
            String b = C1190h.m19401b(context);
            jSONObject.put("type", a2);
            jSONObject.put("appkey", e);
            jSONObject.put("sdkver", C0909a.f5192b);
            jSONObject.put("platform", 0);
            j = 0;
            if (longValue != 0) {
                jSONObject.put("uid", longValue);
            }
            if (b != null) {
                jSONObject.put("opera", b);
            }
            a = C1102e.m19972a(context, "get_loc_info", null);
            d = 200.0d;
        } catch (Throwable unused) {
        }
        if (a instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) a;
                d = bundle.getDouble("lat");
                try {
                    d = bundle.getDouble("lot");
                    j = bundle.getLong("time");
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
            }
            if (d > -90.0d && d < 90.0d && d > -180.0d && d < 180.0d) {
                jSONObject.put("lat", d);
                jSONObject.put("lng", d);
                jSONObject.put("time", j);
            }
            return jSONObject.toString();
        }
        d = 200.0d;
        if (d > -90.0d) {
            jSONObject.put("lat", d);
            jSONObject.put("lng", d);
            jSONObject.put("time", j);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static LinkedHashSet<String> m20289d(Context context) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        String str = (String) C1193b.m19325a(context, C1192a.m19330w());
        if (TextUtils.isEmpty(str)) {
            return linkedHashSet;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                linkedHashSet.add(jSONArray.optString(i));
            }
        } catch (JSONException unused) {
        }
        return linkedHashSet;
    }
}
