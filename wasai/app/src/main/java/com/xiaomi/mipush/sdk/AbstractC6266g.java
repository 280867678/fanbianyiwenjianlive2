package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import com.xiaomi.mipush.sdk.C6280p;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6190a;
import com.xiaomi.p449b.p451b.C6196a;
import com.xiaomi.p449b.p451b.C6197b;
import com.xiaomi.push.AbstractC6615n;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6347bm;
import com.xiaomi.push.C6410dj;
import com.xiaomi.push.C6448ei;
import com.xiaomi.push.C6449ej;
import com.xiaomi.push.C6450ek;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6564hz;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6571if;
import com.xiaomi.push.C6575ij;
import com.xiaomi.push.C6577il;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.C6620r;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.EnumC6463ev;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.EnumC6558ht;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6669at;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.xiaomi.mipush.sdk.g */
/* loaded from: classes2.dex */
public abstract class AbstractC6266g {

    /* renamed from: a */
    private static Context f23910a;

    /* renamed from: b */
    private static long f23911b = System.currentTimeMillis();

    /* renamed from: com.xiaomi.mipush.sdk.g$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6267a<R> {
        /* renamed from: a */
        void m2804a(R r);
    }

    @Deprecated
    /* renamed from: com.xiaomi.mipush.sdk.g$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6268b {

        /* renamed from: a */
        private String f23912a;

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public String m2803a() {
            return this.f23912a;
        }

        /* renamed from: a */
        public void m2802a(long j, String str, String str2) {
        }

        /* renamed from: a */
        public void m2801a(C6279o oVar) {
        }

        /* renamed from: a */
        public void m2800a(String str, long j, String str2, List<String> list) {
        }

        /* renamed from: a */
        public void m2799a(String str, String str2, String str3, boolean z) {
        }

        /* renamed from: b */
        public void m2798b(long j, String str, String str2) {
        }

        /* renamed from: c */
        public void m2797c(long j, String str, String str2) {
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.g$c */
    /* loaded from: classes2.dex */
    public static class C6269c {

        /* renamed from: a */
        private String f23913a = null;

        /* renamed from: b */
        private long f23914b = -1;

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void m2796a(long j) {
            this.f23914b = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void m2795a(String str) {
            this.f23913a = str;
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.g$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6270d extends AbstractC6267a<C6269c> {
    }

    /* renamed from: A */
    private static void m2866A(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.putLong("last_pull_notification", System.currentTimeMillis());
        C6620r.m912a(edit);
    }

    /* renamed from: B */
    private static boolean m2865B(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > 300000;
    }

    /* renamed from: C */
    private static void m2864C(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.putLong("last_reg_request", System.currentTimeMillis());
        C6620r.m912a(edit);
    }

    /* renamed from: D */
    private static boolean m2863D(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > 5000;
    }

    /* renamed from: E */
    private static void m2862E(Context context) {
        C6450ek.m2042a(new C6274k());
        C6190a a = C6450ek.m2051a(context);
        C6197b.m3125a(context).m3117a("3_8_5");
        C6196a.m3130a(context, a, new C6448ei(context), new C6449ej(context));
        C6285s.m2724a(context);
        C6252bf.m2891a(context, a);
        C6665aq.m676a(context).m674a(new C6275l(100, "perf event job update", context));
    }

    /* renamed from: F */
    private static void m2861F(Context context) {
        if ("syncing".equals(C6290x.m2723a(f23910a).m2722a(EnumC6229al.DISABLE_PUSH))) {
            m2825h(f23910a);
        }
        if ("syncing".equals(C6290x.m2723a(f23910a).m2722a(EnumC6229al.ENABLE_PUSH))) {
            m2823i(f23910a);
        }
        if ("syncing".equals(C6290x.m2723a(f23910a).m2722a(EnumC6229al.UPLOAD_HUAWEI_TOKEN))) {
            m2821j(f23910a);
        }
        if ("syncing".equals(C6290x.m2723a(f23910a).m2722a(EnumC6229al.UPLOAD_FCM_TOKEN))) {
            m2820k(f23910a);
        }
        if ("syncing".equals(C6290x.m2723a(f23910a).m2722a(EnumC6229al.UPLOAD_COS_TOKEN))) {
            m2819l(context);
        }
        if ("syncing".equals(C6290x.m2723a(f23910a).m2722a(EnumC6229al.UPLOAD_FTOS_TOKEN))) {
            m2818m(context);
        }
    }

    /* renamed from: a */
    public static void m2858a(Context context, int i) {
        C6222af.m3023a(context).m3025a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2857a(Context context, EnumC6558ht htVar) {
        AbstractC6188c.m3161f("re-register reason: " + htVar);
        String a = C6347bm.m2522a(6);
        String c = C6232ao.m2965a(context).m2956c();
        String d = C6232ao.m2965a(context).m2955d();
        C6232ao.m2965a(context).m2951h();
        m2817n(context);
        C6232ao.m2965a(context).m2966a(C6262c.m2878a());
        C6232ao.m2965a(context).m2961a(c, d, a);
        C6571if ifVar = new C6571if();
        ifVar.m1229a(C6669at.m663a());
        ifVar.m1224b(c);
        ifVar.m1213e(d);
        ifVar.m1210f(a);
        ifVar.m1216d(context.getPackageName());
        ifVar.m1219c(C6501g.m1805a(context, context.getPackageName()));
        ifVar.m1225b(C6501g.m1808a(context, context.getPackageName()));
        ifVar.m1204h("3_8_5");
        ifVar.m1233a(30805);
        ifVar.m1232a(htVar);
        int a2 = C6565i.m1369a();
        if (a2 >= 0) {
            ifVar.m1220c(a2);
        }
        C6222af.m3023a(context).m3015a(ifVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m2856a(Context context, String str) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("alias_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2855a(Context context, String str, C6557hs hsVar, String str2) {
        C6570ie ieVar = new C6570ie();
        if (TextUtils.isEmpty(str2)) {
            if (C6232ao.m2965a(context).m2959b()) {
                str2 = C6232ao.m2965a(context).m2956c();
            } else {
                AbstractC6188c.m3163d("do not report clicked message");
                return;
            }
        }
        ieVar.m1258b(str2);
        ieVar.m1254c("bar:click");
        ieVar.m1267a(str);
        ieVar.m1263a(false);
        C6222af.m3023a(context).m3011a((C6222af) ieVar, EnumC6544hf.Notification, false, hsVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m2854a(Context context, String str, C6557hs hsVar, String str2, String str3) {
        C6570ie ieVar = new C6570ie();
        if (TextUtils.isEmpty(str3)) {
            AbstractC6188c.m3163d("do not report clicked message");
            return;
        }
        ieVar.m1258b(str3);
        ieVar.m1254c("bar:click");
        ieVar.m1267a(str);
        ieVar.m1263a(false);
        C6222af.m3023a(context).m3008a(ieVar, EnumC6544hf.Notification, false, true, hsVar, true, str2, str3);
    }

    /* renamed from: a */
    public static void m2853a(Context context, String str, String str2) {
        m2851a(context, str, str2, new C6283q());
    }

    /* renamed from: a */
    public static void m2851a(Context context, String str, String str2, C6283q qVar) {
        m2850a(context, str, str2, qVar, (String) null, (AbstractC6267a) null);
    }

    /* renamed from: a */
    private static void m2850a(Context context, String str, String str2, C6283q qVar, String str3, AbstractC6267a aVar) {
        m2847a((Object) context, "context");
        m2847a(str, "appID");
        m2847a(str2, "appToken");
        f23910a = context.getApplicationContext();
        if (f23910a == null) {
            f23910a = context;
        }
        Context context2 = f23910a;
        C6749t.m419a(context2);
        if (!NetworkStatusReceiver.m442a()) {
            m2806y(f23910a);
        }
        C6237as.m2930a(f23910a).m2925a(qVar);
        C6302ai.m2687a(context2).m2678a(new RunnableC6271h(str, str2, str3, aVar));
    }

    /* renamed from: a */
    protected static void m2849a(Context context, String str, String str2, String str3) {
        StringBuilder sb;
        String str4;
        EnumC6463ev evVar;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (!EnumC6463ev.COMMAND_SET_ALIAS.f24478a.equalsIgnoreCase(str) || Math.abs(System.currentTimeMillis() - m2822i(context, str2)) >= JConstants.DAY) {
            if (EnumC6463ev.COMMAND_UNSET_ALIAS.f24478a.equalsIgnoreCase(str) && m2822i(context, str2) < 0) {
                sb = new StringBuilder();
                str4 = "Don't cancel alias for ";
            } else if (EnumC6463ev.COMMAND_SET_ACCOUNT.f24478a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - m2824h(context, str2)) < JConstants.HOUR) {
                if (1 != C6284r.m2731a(context)) {
                    evVar = EnumC6463ev.COMMAND_SET_ACCOUNT;
                    C6284r.m2729a(context, C6284r.m2727a(evVar.f24478a, arrayList, 0L, null, str3));
                    return;
                }
                PushMessageHandler.m3055a(context, str3, str, 0L, null, arrayList);
            } else if (!EnumC6463ev.COMMAND_UNSET_ACCOUNT.f24478a.equalsIgnoreCase(str) || m2824h(context, str2) >= 0) {
                m2848a(context, str, arrayList, str3);
                return;
            } else {
                sb = new StringBuilder();
                str4 = "Don't cancel account for ";
            }
            sb.append(str4);
            sb.append(C6347bm.m2518a(arrayList.toString(), 3));
            sb.append(" is unseted");
            AbstractC6188c.m3173a(sb.toString());
            return;
        }
        if (1 != C6284r.m2731a(context)) {
            evVar = EnumC6463ev.COMMAND_SET_ALIAS;
            C6284r.m2729a(context, C6284r.m2727a(evVar.f24478a, arrayList, 0L, null, str3));
            return;
        }
        PushMessageHandler.m3055a(context, str3, str, 0L, null, arrayList);
    }

    /* renamed from: a */
    protected static void m2848a(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (!TextUtils.isEmpty(C6232ao.m2965a(context).m2956c())) {
            C6564hz hzVar = new C6564hz();
            String a = C6669at.m663a();
            hzVar.m1388a(a);
            hzVar.m1383b(C6232ao.m2965a(context).m2956c());
            hzVar.m1380c(str);
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                hzVar.m1387a(it2.next());
            }
            hzVar.m1375e(str2);
            hzVar.m1377d(context.getPackageName());
            AbstractC6188c.m3161f("cmd:" + str + ", " + a);
            C6222af.m3023a(context).m3013a((C6222af) hzVar, EnumC6544hf.Command, (C6557hs) null);
        }
    }

    /* renamed from: a */
    private static void m2847a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException("param " + str + " is not nullable");
        }
    }

    /* renamed from: a */
    public static boolean m2859a(Context context) {
        return C6222af.m3023a(context).m2997c();
    }

    /* renamed from: b */
    public static List<String> m2845b(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private static void m2846b() {
        C6302ai.m2687a(f23910a).m2683a(new C6289w(f23910a), C6665aq.m676a(f23910a).m679a(EnumC6549hk.OcVersionCheckFrequency.m1596a(), 86400), 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static synchronized void m2844b(Context context, String str) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("alias_" + str).commit();
        }
    }

    /* renamed from: b */
    public static void m2843b(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            m2849a(context, EnumC6463ev.COMMAND_SET_ALIAS.f24478a, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2842b(Context context, String str, String str2, AbstractC6268b bVar, String str3, AbstractC6267a aVar) {
        try {
            AbstractC6188c.m3176a(context.getApplicationContext());
            AbstractC6188c.m3161f("sdk_version = 3_8_5");
            if (bVar != null) {
                PushMessageHandler.m3053a(bVar);
            }
            if (aVar != null) {
                PushMessageHandler.m3054a(aVar);
            }
            if (C6749t.m418a(f23910a)) {
                C6254bh.m2890a(f23910a);
            }
            boolean z = C6232ao.m2965a(f23910a).m2946m() != C6262c.m2878a();
            if (z || m2863D(f23910a)) {
                if (z || !C6232ao.m2965a(f23910a).m2962a(str, str2) || C6232ao.m2965a(f23910a).m2945n()) {
                    String a = C6347bm.m2522a(6);
                    C6232ao.m2965a(f23910a).m2951h();
                    C6232ao.m2965a(f23910a).m2966a(C6262c.m2878a());
                    C6232ao.m2965a(f23910a).m2961a(str, str2, a);
                    C6280p.C6281a.m2753a().m2749a("com.xiaomi.xmpushsdk.tinydataPending.appId");
                    m2833e(f23910a);
                    m2817n(context);
                    C6571if ifVar = new C6571if();
                    ifVar.m1229a(C6669at.m663a());
                    ifVar.m1224b(str);
                    ifVar.m1213e(str2);
                    ifVar.m1216d(f23910a.getPackageName());
                    ifVar.m1210f(a);
                    ifVar.m1219c(C6501g.m1805a(f23910a, f23910a.getPackageName()));
                    ifVar.m1225b(C6501g.m1808a(f23910a, f23910a.getPackageName()));
                    ifVar.m1204h("3_8_5");
                    ifVar.m1233a(30805);
                    ifVar.m1232a(EnumC6558ht.Init);
                    if (!TextUtils.isEmpty(str3)) {
                        ifVar.m1207g(str3);
                    }
                    if (!C6613l.m925d()) {
                        String g = C6565i.m1340g(f23910a);
                        if (!TextUtils.isEmpty(g)) {
                            ifVar.m1201i(C6347bm.m2521a(g) + "," + C6565i.m1337j(f23910a));
                        }
                    }
                    int a2 = C6565i.m1369a();
                    if (a2 >= 0) {
                        ifVar.m1220c(a2);
                    }
                    C6222af.m3023a(f23910a).m3015a(ifVar, z);
                    f23910a.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
                } else {
                    if (1 == C6284r.m2731a(f23910a)) {
                        m2847a(bVar, "callback");
                        bVar.m2802a(0L, null, C6232ao.m2965a(f23910a).m2954e());
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(C6232ao.m2965a(f23910a).m2954e());
                        C6284r.m2729a(f23910a, C6284r.m2727a(EnumC6463ev.COMMAND_REGISTER.f24478a, arrayList, 0L, null, null));
                    }
                    C6222af.m3023a(f23910a).m3026a();
                    if (C6232ao.m2965a(f23910a).m2967a()) {
                        C6570ie ieVar = new C6570ie();
                        ieVar.m1258b(C6232ao.m2965a(f23910a).m2956c());
                        ieVar.m1254c(EnumC6554hp.ClientInfoUpdate.f25135a);
                        ieVar.m1267a(C6669at.m663a());
                        ieVar.f25408a = new HashMap();
                        ieVar.f25408a.put("app_version", C6501g.m1805a(f23910a, f23910a.getPackageName()));
                        ieVar.f25408a.put("app_version_code", Integer.toString(C6501g.m1808a(f23910a, f23910a.getPackageName())));
                        ieVar.f25408a.put("push_sdk_vn", "3_8_5");
                        ieVar.f25408a.put("push_sdk_vc", Integer.toString(30805));
                        C6565i.m1361a(f23910a, ieVar.f25408a);
                        String g2 = C6232ao.m2965a(f23910a).m2952g();
                        if (!TextUtils.isEmpty(g2)) {
                            ieVar.f25408a.put("deviceid", g2);
                        }
                        C6222af.m3023a(f23910a).m3011a((C6222af) ieVar, EnumC6544hf.Notification, false, (C6557hs) null);
                    }
                    if (!AbstractC6615n.m921a(f23910a, "update_devId", false)) {
                        m2837d();
                        AbstractC6615n.m922a(f23910a, "update_devId", true);
                    }
                    String c = C6565i.m1348c(f23910a);
                    if (!TextUtils.isEmpty(c)) {
                        C6564hz hzVar = new C6564hz();
                        hzVar.m1388a(C6669at.m663a());
                        hzVar.m1383b(str);
                        hzVar.m1380c(EnumC6463ev.COMMAND_CHK_VDEVID.f24478a);
                        ArrayList arrayList2 = new ArrayList();
                        String b = C6565i.m1354b(f23910a);
                        if (!TextUtils.isEmpty(b)) {
                            arrayList2.add(b);
                        }
                        if (c == null) {
                            c = "";
                        }
                        arrayList2.add(c);
                        arrayList2.add(Build.MODEL != null ? Build.MODEL : "");
                        arrayList2.add(Build.BOARD != null ? Build.BOARD : "");
                        hzVar.m1386a(arrayList2);
                        C6222af.m3023a(f23910a).m3011a((C6222af) hzVar, EnumC6544hf.Command, false, (C6557hs) null);
                    }
                    if (m2859a(f23910a) && m2865B(f23910a)) {
                        C6570ie ieVar2 = new C6570ie();
                        ieVar2.m1258b(C6232ao.m2965a(f23910a).m2956c());
                        ieVar2.m1254c(EnumC6554hp.PullOfflineMessage.f25135a);
                        ieVar2.m1267a(C6669at.m663a());
                        ieVar2.m1263a(false);
                        C6222af.m3023a(f23910a).m3010a((C6222af) ieVar2, EnumC6544hf.Notification, false, (C6557hs) null, false);
                        m2866A(f23910a);
                    }
                }
                m2864C(f23910a);
                m2846b();
                m2805z(f23910a);
                m2862E(f23910a);
                C6230am.m2974a(f23910a);
                if (!f23910a.getPackageName().equals("com.xiaomi.xmsf")) {
                    if (C6265f.m2870a() != null) {
                        C6265f.m2868a(f23910a, C6265f.m2870a());
                    }
                    AbstractC6188c.m3180a(2);
                }
                m2861F(context);
                return;
            }
            C6222af.m3023a(f23910a).m3026a();
            AbstractC6188c.m3173a("Could not send  register message within 5s repeatly .");
        } catch (Throwable th) {
            AbstractC6188c.m3170a(th);
        }
    }

    /* renamed from: c */
    public static List<String> m2840c(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static synchronized void m2839c(Context context, String str) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("account_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: c */
    public static void m2838c(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            m2849a(context, EnumC6463ev.COMMAND_SET_ACCOUNT.f24478a, str, str2);
        }
    }

    /* renamed from: c */
    private static boolean m2841c() {
        return C6613l.m928b();
    }

    /* renamed from: d */
    public static List<String> m2836d(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    private static void m2837d() {
        new Thread(new RunnableC6273j()).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static synchronized void m2835d(Context context, String str) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("account_" + str).commit();
        }
    }

    /* renamed from: d */
    public static void m2834d(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(C6232ao.m2965a(context).m2956c()) && !TextUtils.isEmpty(str)) {
            if (Math.abs(System.currentTimeMillis() - m2826g(context, str)) > JConstants.DAY) {
                C6575ij ijVar = new C6575ij();
                String a = C6669at.m663a();
                ijVar.m1116a(a);
                ijVar.m1114b(C6232ao.m2965a(context).m2956c());
                ijVar.m1112c(str);
                ijVar.m1110d(context.getPackageName());
                ijVar.m1108e(str2);
                AbstractC6188c.m3161f("cmd:" + EnumC6463ev.COMMAND_SUBSCRIBE_TOPIC + ", " + a);
                C6222af.m3023a(context).m3013a((C6222af) ijVar, EnumC6544hf.Subscription, (C6557hs) null);
            } else if (1 == C6284r.m2731a(context)) {
                PushMessageHandler.m3056a(context, str2, 0L, null, str);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                C6284r.m2729a(context, C6284r.m2727a(EnumC6463ev.COMMAND_SUBSCRIBE_TOPIC.f24478a, arrayList, 0L, null, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public static void m2833e(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
        edit.clear();
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static synchronized void m2832e(Context context, String str) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putLong("topic_" + str, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: e */
    public static void m2831e(Context context, String str, String str2) {
        C6222af.m3023a(context).m3004a(str, str2);
    }

    /* renamed from: f */
    public static void m2830f(Context context) {
        C6222af.m3023a(context).m2988f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static synchronized void m2829f(Context context, String str) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("topic_" + str).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static synchronized void m2828f(Context context, String str, String str2) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.putString("accept_time", str + "," + str2);
            C6620r.m912a(edit);
        }
    }

    /* renamed from: g */
    public static long m2826g(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("topic_" + str, -1L);
    }

    /* renamed from: g */
    public static void m2827g(Context context) {
        C6240av.m2910c(context);
        C6665aq.m676a(context).m681a();
        if (C6232ao.m2965a(context).m2959b()) {
            C6577il ilVar = new C6577il();
            ilVar.m1084a(C6669at.m663a());
            ilVar.m1081b(C6232ao.m2965a(context).m2956c());
            ilVar.m1078c(C6232ao.m2965a(context).m2954e());
            ilVar.m1074e(C6232ao.m2965a(context).m2955d());
            ilVar.m1076d(context.getPackageName());
            C6222af.m3023a(context).m3014a(ilVar);
            PushMessageHandler.m3051b();
            PushMessageHandler.m3047c();
            C6232ao.m2965a(context).m2948k();
            m2830f(context);
            m2817n(context);
            m2833e(context);
        }
    }

    /* renamed from: h */
    public static long m2824h(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("account_" + str, -1L);
    }

    /* renamed from: h */
    public static void m2825h(Context context) {
        C6222af.m3023a(context).m3003a(true);
    }

    /* renamed from: i */
    public static long m2822i(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        return sharedPreferences.getLong("alias_" + str, -1L);
    }

    /* renamed from: i */
    public static void m2823i(Context context) {
        C6222af.m3023a(context).m3003a(false);
    }

    /* renamed from: j */
    public static void m2821j(Context context) {
        C6222af.m3023a(context).m3006a((String) null, EnumC6229al.UPLOAD_HUAWEI_TOKEN, EnumC6236ar.ASSEMBLE_PUSH_HUAWEI);
    }

    /* renamed from: k */
    public static void m2820k(Context context) {
        C6222af.m3023a(context).m3006a((String) null, EnumC6229al.UPLOAD_FCM_TOKEN, EnumC6236ar.ASSEMBLE_PUSH_FCM);
    }

    /* renamed from: l */
    public static void m2819l(Context context) {
        C6222af.m3023a(context).m3006a((String) null, EnumC6229al.UPLOAD_COS_TOKEN, EnumC6236ar.ASSEMBLE_PUSH_COS);
    }

    /* renamed from: m */
    public static void m2818m(Context context) {
        C6222af.m3023a(context).m3006a((String) null, EnumC6229al.UPLOAD_FTOS_TOKEN, EnumC6236ar.ASSEMBLE_PUSH_FTOS);
    }

    /* renamed from: n */
    public static void m2817n(Context context) {
        C6222af.m3023a(context).m3025a(-1);
    }

    /* renamed from: o */
    public static String m2816o(Context context) {
        if (C6232ao.m2965a(context).m2950i()) {
            return C6232ao.m2965a(context).m2954e();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public static boolean m2815p(Context context) {
        m2847a((Object) context, "context");
        return C6237as.m2930a(context).m2919d(EnumC6236ar.ASSEMBLE_PUSH_HUAWEI);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public static boolean m2814q(Context context) {
        m2847a((Object) context, "context");
        return C6237as.m2930a(context).m2919d(EnumC6236ar.ASSEMBLE_PUSH_FCM);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public static boolean m2813r(Context context) {
        m2847a((Object) context, "context");
        return C6237as.m2930a(context).m2919d(EnumC6236ar.ASSEMBLE_PUSH_COS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public static boolean m2812s(Context context) {
        return C6237as.m2930a(context).m2919d(EnumC6236ar.ASSEMBLE_PUSH_FTOS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public static synchronized void m2811t(Context context) {
        synchronized (AbstractC6266g.class) {
            for (String str : m2845b(context)) {
                m2844b(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public static synchronized void m2810u(Context context) {
        synchronized (AbstractC6266g.class) {
            for (String str : m2836d(context)) {
                m2835d(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public static synchronized void m2809v(Context context) {
        synchronized (AbstractC6266g.class) {
            for (String str : m2840c(context)) {
                m2829f(context, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public static synchronized void m2808w(Context context) {
        synchronized (AbstractC6266g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("mipush_extra", 0).edit();
            edit.remove("accept_time");
            C6620r.m912a(edit);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public static String m2807x(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString("accept_time", "00:00-23:59");
    }

    /* renamed from: y */
    private static void m2806y(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            context.getApplicationContext().registerReceiver(new NetworkStatusReceiver(null), intentFilter);
        } catch (Throwable th) {
            AbstractC6188c.m3170a(th);
        }
    }

    /* renamed from: z */
    private static void m2805z(Context context) {
        if (C6665aq.m676a(f23910a).m677a(EnumC6549hk.DataCollectionSwitch.m1596a(), m2841c())) {
            C6410dj.m2273a().m2272a(new C6251be(context));
            C6302ai.m2687a(f23910a).m2677a(new RunnableC6272i(), 10);
        }
    }
}
