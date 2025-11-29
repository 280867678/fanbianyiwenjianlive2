package cn.jiguang.p114dy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p092ay.C0998b;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p095ba.C1016b;
import cn.jiguang.p095ba.C1018c;
import cn.jiguang.p095ba.C1021f;
import cn.jiguang.p095ba.C1022g;
import cn.jiguang.p095ba.C1025j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.dy.c */
/* loaded from: classes.dex */
public class C1175c {

    /* renamed from: a */
    private static C1175c f6084a;

    /* renamed from: b */
    private Boolean f6085b;

    /* renamed from: c */
    private Boolean f6086c;

    /* renamed from: d */
    private Boolean f6087d;

    /* renamed from: e */
    private SharedPreferences f6088e;

    /* renamed from: f */
    private boolean f6089f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.dy.c$a */
    /* loaded from: classes.dex */
    public class RunnableC1176a implements Runnable {

        /* renamed from: b */
        private Context f6091b;

        /* renamed from: c */
        private C0998b f6092c;

        /* renamed from: d */
        private int f6093d;

        public RunnableC1176a(Context context, C0998b bVar, int i) {
            this.f6091b = context;
            this.f6092c = bVar;
            this.f6093d = i;
        }

        /* renamed from: a */
        private void m19548a(Context context) {
            try {
                C1001b.m20547b("PluginAnalytics", "[reportNow]:" + System.currentTimeMillis());
                File file = new File(C1018c.m20464a(context), "dy_analysis");
                if (!file.exists()) {
                    C1001b.m20547b("PluginAnalytics", "no event file to report");
                    return;
                }
                File[] listFiles = file.listFiles();
                if (!(listFiles == null || listFiles.length == 0)) {
                    for (File file2 : listFiles) {
                        if (!file2.getName().endsWith(".tmp")) {
                            C1001b.m20547b("PluginAnalytics", "read event from file:" + file2.getAbsolutePath());
                            String a = C1018c.m20460a(file2);
                            if (!TextUtils.isEmpty(a)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("itime", System.currentTimeMillis());
                                jSONObject.put("type", "sdk_stat");
                                jSONObject.put("events", new JSONArray(a));
                                C1021f.m20447a(context, JConstants.SDK_TYPE, 14, null, null, jSONObject.toString());
                                C1018c.m20459a(file2, "");
                            }
                        }
                    }
                    synchronized (C1175c.this.f6087d) {
                        for (File file3 : listFiles) {
                            String name = file3.getName();
                            if (name.endsWith(".tmp")) {
                                file3.renameTo(new File(file3.getParentFile(), name.substring(0, name.length() - 4)));
                            }
                        }
                        C1175c.this.m19557b(context);
                    }
                    return;
                }
                C1001b.m20547b("PluginAnalytics", "not found child event file to report");
            } catch (Throwable th) {
                C1001b.m20542g("PluginAnalytics", "report analysis error:" + th.getMessage());
            }
        }

        /* renamed from: a */
        private void m19547a(Context context, List<C0998b> list) {
            String g;
            String jSONArray;
            try {
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < list.size(); i++) {
                    jSONArray2.put(new JSONObject(list.get(i).m20555e()));
                }
                if (!C1175c.this.m19554c(context) || C1175c.this.f6089f) {
                    g = C1175c.this.m19549g(context);
                    jSONArray = jSONArray2.toString();
                } else {
                    g = C1175c.this.m19549g(context) + ".tmp";
                    jSONArray = jSONArray2.toString();
                }
                C1018c.m20462a(context, g, jSONArray);
                C1001b.m20547b("PluginAnalytics", "saveObjects finished");
            } catch (Throwable th) {
                C1001b.m20544e("PluginAnalytics", "[saveObjects] failed:" + th.getMessage());
            }
        }

        /* renamed from: b */
        private List<C0998b> m19546b(Context context) {
            Throwable th;
            ArrayList arrayList = null;
            try {
                C1001b.m20547b("PluginAnalytics", "loadObjects start");
                String a = C1018c.m20463a(context, (!C1175c.this.m19554c(context) || C1175c.this.f6089f) ? C1175c.this.m19549g(context) : C1175c.this.m19549g(context) + ".tmp");
                if (TextUtils.isEmpty(a)) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(a);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            C0998b bVar = new C0998b();
                            bVar.m20559a(jSONObject);
                            arrayList2.add(bVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        arrayList = arrayList2;
                        C1001b.m20544e("PluginAnalytics", "[loadObjects] failed:" + th.getMessage());
                        C1018c.m20462a(context, C1175c.this.m19549g(context), "");
                        return arrayList;
                    }
                } catch (Throwable unused) {
                    C1018c.m20462a(context, C1175c.this.m19549g(context), "");
                }
                return arrayList2;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f6091b != null) {
                    if (this.f6093d == 0 && this.f6092c == null) {
                        C1001b.m20544e("PluginAnalytics", "save event info is null");
                    } else if (this.f6093d != 1) {
                        synchronized (C1175c.this.f6087d) {
                            List<C0998b> b = m19546b(this.f6091b);
                            if (b == null) {
                                b = new ArrayList<>();
                            }
                            C1001b.m20547b("PluginAnalytics", "will save event info:" + this.f6092c.m20555e());
                            if (b.contains(this.f6092c)) {
                                C0998b bVar = b.get(b.indexOf(this.f6092c));
                                bVar.m20561a(this.f6092c);
                                C1001b.m20547b("PluginAnalytics", "just update,need not add:" + bVar.m20555e());
                            } else {
                                b.add(this.f6092c);
                            }
                            if (b.size() >= 200) {
                                b.remove(0);
                            }
                            m19547a(this.f6091b, b);
                        }
                    } else if (C1175c.this.f6089f) {
                        C1001b.m20547b("PluginAnalytics", "first need not report");
                    } else if (C1175c.this.m19554c(this.f6091b)) {
                        m19548a(this.f6091b);
                    }
                }
            } catch (Throwable th) {
                C1001b.m20544e("PluginAnalytics", "saveAction failed:" + th.getMessage());
            }
        }
    }

    private C1175c() {
        this.f6087d = Boolean.TRUE;
        try {
            if (Class.forName("cn.jiguang.dy.FileLocker") != null) {
                this.f6087d = FileLocker.fileLock;
            }
        } catch (Throwable unused) {
            C1001b.m20544e("PluginAnalytics", "FileLocker not exist");
        }
    }

    /* renamed from: a */
    public static C1175c m19563a() {
        if (f6084a == null) {
            synchronized (C1175c.class) {
                if (f6084a == null) {
                    f6084a = new C1175c();
                }
            }
        }
        return f6084a;
    }

    /* renamed from: c */
    private boolean m19553c(Context context, boolean z) {
        SharedPreferences f = m19550f(context);
        boolean z2 = f.getBoolean("first_" + z, true);
        if (z2) {
            this.f6089f = true;
            SharedPreferences.Editor edit = m19550f(context).edit();
            edit.putBoolean("first_" + z, false).apply();
        }
        return z2;
    }

    /* renamed from: d */
    private boolean m19552d(Context context) {
        m19553c(context, C1022g.m20437b(context));
        boolean z = m19550f(context).getBoolean("plugin_report_switch", false);
        if (z) {
            return z;
        }
        Boolean bool = this.f6085b;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.f6085b = Boolean.valueOf(m19550f(context).getBoolean("need_report", false));
        return this.f6085b.booleanValue();
    }

    /* renamed from: e */
    private boolean m19551e(Context context) {
        boolean z = m19550f(context).getBoolean("plugin_multi_switch", false);
        if (z) {
            return z;
        }
        Boolean bool = this.f6086c;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.f6086c = Boolean.valueOf(m19550f(context).getBoolean("multi_process", false));
        return this.f6086c.booleanValue();
    }

    /* renamed from: f */
    private SharedPreferences m19550f(Context context) {
        if (this.f6088e == null) {
            this.f6088e = context.getSharedPreferences("cn.jiguang.prefs", 0);
        }
        return this.f6088e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public String m19549g(Context context) {
        String d = C1025j.m20419d(C1022g.m20441a(context));
        if (TextUtils.isEmpty(d)) {
            return "dy_analysis" + File.separator + Process.myPid();
        }
        return "dy_analysis" + File.separator + d;
    }

    /* renamed from: a */
    public void m19562a(Context context) {
        try {
            C1001b.m20547b("PluginAnalytics", "will [report]");
            if (!m19552d(context)) {
                C1001b.m20547b("PluginAnalytics", "need not report");
            } else {
                C1021f.m20447a(context, JConstants.SDK_TYPE, 76, null, null, new RunnableC1176a(context, null, 1));
            }
        } catch (Throwable th) {
            C1001b.m20547b("PluginAnalytics", "[report] failed:" + th.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        r1.m20557c();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m19561a(android.content.Context r7, int r8, int r9, cn.jiguang.p092ay.C0997a r10, int r11, java.lang.String r12) {
        /*
            r6 = this;
            boolean r0 = r6.m19552d(r7)     // Catch: Throwable -> 0x0085
            if (r0 == 0) goto L_0x0080
            r0 = 4
            java.lang.String r0 = cn.jiguang.p091ax.C0993a.m20592a(r8, r0)     // Catch: Throwable -> 0x0085
            r1 = 2147483647(0x7fffffff, float:NaN)
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: Throwable -> 0x0085
            if (r2 != 0) goto L_0x0018
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: Throwable -> 0x0018
        L_0x0018:
            r0 = 1
            if (r9 > r1) goto L_0x0029
            int r1 = r10.f5466k     // Catch: Throwable -> 0x0085
            int r1 = r1 / 1000
            if (r1 != r0) goto L_0x0029
            java.lang.String r7 = "PluginAnalytics"
            java.lang.String r8 = "no plugin ,need not save event"
            cn.jiguang.p093az.C1001b.m20547b(r7, r8)     // Catch: Throwable -> 0x0085
            return
        L_0x0029:
            if (r10 == 0) goto L_0x00a0
            cn.jiguang.ay.b r1 = new cn.jiguang.ay.b     // Catch: Throwable -> 0x0085
            r1.<init>(r7, r10, r8, r9)     // Catch: Throwable -> 0x0085
            boolean r8 = r1.m20558b()     // Catch: Throwable -> 0x0085
            if (r8 == 0) goto L_0x0058
            boolean r8 = r6.m19551e(r7)     // Catch: Throwable -> 0x0085
            if (r8 == 0) goto L_0x003d
            goto L_0x0058
        L_0x003d:
            java.lang.String r7 = "PluginAnalytics"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0085
            r8.<init>()     // Catch: Throwable -> 0x0085
            java.lang.String r9 = "need not save event in sub process:"
            r8.append(r9)     // Catch: Throwable -> 0x0085
            java.lang.String r9 = r1.m20554f()     // Catch: Throwable -> 0x0085
            r8.append(r9)     // Catch: Throwable -> 0x0085
            java.lang.String r8 = r8.toString()     // Catch: Throwable -> 0x0085
        L_0x0054:
            cn.jiguang.p093az.C1001b.m20547b(r7, r8)     // Catch: Throwable -> 0x0085
            goto L_0x00a0
        L_0x0058:
            if (r11 != 0) goto L_0x005e
            r1.m20557c()     // Catch: Throwable -> 0x0085
            goto L_0x006a
        L_0x005e:
            if (r11 != r0) goto L_0x0064
            r1.m20556d()     // Catch: Throwable -> 0x0085
            goto L_0x006a
        L_0x0064:
            r8 = 2
            if (r11 != r8) goto L_0x006a
            r1.m20560a(r12)     // Catch: Throwable -> 0x0085
        L_0x006a:
            java.lang.String r8 = "JCore"
            r2 = 76
            r3 = 0
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch: Throwable -> 0x0085
            cn.jiguang.dy.c$a r9 = new cn.jiguang.dy.c$a     // Catch: Throwable -> 0x0085
            r10 = 0
            r9.<init>(r7, r1, r10)     // Catch: Throwable -> 0x0085
            r5[r10] = r9     // Catch: Throwable -> 0x0085
            r0 = r7
            r1 = r8
            cn.jiguang.p095ba.C1021f.m20447a(r0, r1, r2, r3, r4, r5)     // Catch: Throwable -> 0x0085
            goto L_0x00a0
        L_0x0080:
            java.lang.String r7 = "PluginAnalytics"
            java.lang.String r8 = "need not save event"
            goto L_0x0054
        L_0x0085:
            r7 = move-exception
            java.lang.String r8 = "PluginAnalytics"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "onEvent:"
            r9.append(r10)
            java.lang.String r7 = r7.getMessage()
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            cn.jiguang.p093az.C1001b.m20547b(r8, r7)
        L_0x00a0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p114dy.C1175c.m19561a(android.content.Context, int, int, cn.jiguang.ay.a, int, java.lang.String):void");
    }

    /* renamed from: a */
    public void m19560a(Context context, boolean z) {
        C1001b.m20547b("PluginAnalytics", "[setNeedReport] enable:" + z);
        this.f6085b = Boolean.valueOf(z);
        m19550f(context).edit().putBoolean("need_report", z).apply();
    }

    /* renamed from: b */
    public void m19557b(Context context) {
        m19550f(context).edit().putLong("plugin_report_time_", System.currentTimeMillis()).apply();
    }

    /* renamed from: b */
    public void m19556b(Context context, boolean z) {
        C1001b.m20547b("PluginAnalytics", "[setMultiProcessOpen] enable:" + z);
        this.f6086c = Boolean.valueOf(z);
        m19550f(context).edit().putBoolean("multi_process", z).apply();
    }

    /* renamed from: c */
    public boolean m19554c(Context context) {
        long j = m19550f(context).getLong("plugin_report_time_", 0L);
        boolean z = j <= 0 || System.currentTimeMillis() > m19550f(context).getLong("plugin_report_interval_", JConstants.DAY) + j;
        if (!z) {
            C1001b.m20547b("PluginAnalytics", "no need report, last is " + C1016b.m20467a(j));
        }
        return z;
    }
}
