package cn.jiguang.p130t;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p107bm.AbstractC1126a;
import cn.jiguang.p107bm.C1127b;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1229b;
import com.tencent.open.SocialConstants;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.tencent.tauth.AuthActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.t.b */
/* loaded from: classes.dex */
public class C1253b {

    /* renamed from: a */
    private static C1253b f6342a;

    /* renamed from: b */
    private static Object f6343b;

    /* renamed from: c */
    private static String f6344c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.t.b$a */
    /* loaded from: classes.dex */
    public static class C1254a {

        /* renamed from: a */
        long f6345a;

        /* renamed from: b */
        long f6346b;

        /* renamed from: c */
        int f6347c;

        C1254a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.t.b$b */
    /* loaded from: classes.dex */
    public static class C1255b {

        /* renamed from: a */
        String f6348a;

        /* renamed from: b */
        String f6349b;

        /* renamed from: c */
        long f6350c;

        /* renamed from: d */
        long f6351d;

        C1255b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.t.b$c */
    /* loaded from: classes.dex */
    public static class C1256c extends AbstractC1126a {

        /* renamed from: a */
        private Context f6352a;

        public C1256c(Context context) {
            this.f6352a = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x007c A[Catch: Throwable -> 0x00b6, TryCatch #0 {Throwable -> 0x00b6, blocks: (B:5:0x000d, B:7:0x0018, B:9:0x0020, B:11:0x002a, B:13:0x003a, B:14:0x0045, B:15:0x0049, B:16:0x0064, B:18:0x006a, B:19:0x0076, B:21:0x007c, B:23:0x008c, B:24:0x009b), top: B:29:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
        @Override // cn.jiguang.p107bm.AbstractC1126a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo18996a(android.os.Message r10) {
            /*
                r9 = this;
                int r10 = r10.what
                switch(r10) {
                    case 2003: goto L_0x00ce;
                    case 2004: goto L_0x000d;
                    case 2005: goto L_0x0007;
                    default: goto L_0x0005;
                }
            L_0x0005:
                goto L_0x00d3
            L_0x0007:
                r10 = 0
                cn.jiguang.p130t.C1253b.m19003d(r10)
                goto L_0x00d3
            L_0x000d:
                java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00b6
                android.content.Context r10 = r9.f6352a     // Catch: Throwable -> 0x00b6
                cn.jiguang.t.b$a r10 = cn.jiguang.p130t.C1253b.m19002e(r10)     // Catch: Throwable -> 0x00b6
                if (r10 != 0) goto L_0x0020
                java.lang.String r10 = "CopyManager"
                java.lang.String r0 = "collect disabled"
                cn.jiguang.p085ar.C0972a.m20678b(r10, r0)     // Catch: Throwable -> 0x00b6
                return
            L_0x0020:
                long r0 = r10.f6345a     // Catch: Throwable -> 0x00b6
                r2 = 1000(0x3e8, double:4.94E-321)
                r4 = 0
                int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r6 <= 0) goto L_0x0064
                android.content.Context r0 = r9.f6352a     // Catch: Throwable -> 0x00b6
                long r0 = cn.jiguang.p125o.C1229b.m19162l(r0)     // Catch: Throwable -> 0x00b6
                long r6 = r10.f6345a     // Catch: Throwable -> 0x00b6
                long r6 = r6 * r2
                boolean r6 = cn.jiguang.p136z.C1298f.m18801a(r0, r6)     // Catch: Throwable -> 0x00b6
                if (r6 == 0) goto L_0x0049
                android.content.Context r0 = r9.f6352a     // Catch: Throwable -> 0x00b6
                long r6 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00b6
                cn.jiguang.p125o.C1229b.m19199a(r0, r6)     // Catch: Throwable -> 0x00b6
                android.content.Context r0 = r9.f6352a     // Catch: Throwable -> 0x00b6
            L_0x0045:
                cn.jiguang.p130t.C1253b.m19003d(r0)     // Catch: Throwable -> 0x00b6
                goto L_0x0076
            L_0x0049:
                java.lang.String r6 = "CopyManager"
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00b6
                r7.<init>()     // Catch: Throwable -> 0x00b6
                java.lang.String r8 = "won't collect, last at "
                r7.append(r8)     // Catch: Throwable -> 0x00b6
                java.lang.String r0 = cn.jiguang.p136z.C1298f.m18802a(r0)     // Catch: Throwable -> 0x00b6
                r7.append(r0)     // Catch: Throwable -> 0x00b6
                java.lang.String r0 = r7.toString()     // Catch: Throwable -> 0x00b6
                cn.jiguang.p085ar.C0972a.m20678b(r6, r0)     // Catch: Throwable -> 0x00b6
                goto L_0x0076
            L_0x0064:
                long r0 = r10.f6345a     // Catch: Throwable -> 0x00b6
                int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r6 != 0) goto L_0x0076
                android.content.Context r0 = r9.f6352a     // Catch: Throwable -> 0x00b6
                long r6 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00b6
                cn.jiguang.p125o.C1229b.m19199a(r0, r6)     // Catch: Throwable -> 0x00b6
                android.content.Context r0 = r9.f6352a     // Catch: Throwable -> 0x00b6
                goto L_0x0045
            L_0x0076:
                long r0 = r10.f6346b     // Catch: Throwable -> 0x00b6
                int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r6 <= 0) goto L_0x00d3
                android.content.Context r0 = r9.f6352a     // Catch: Throwable -> 0x00b6
                long r0 = cn.jiguang.p125o.C1229b.m19160m(r0)     // Catch: Throwable -> 0x00b6
                long r4 = r10.f6346b     // Catch: Throwable -> 0x00b6
                long r4 = r4 * r2
                boolean r10 = cn.jiguang.p136z.C1298f.m18801a(r0, r4)     // Catch: Throwable -> 0x00b6
                if (r10 == 0) goto L_0x009b
                android.content.Context r10 = r9.f6352a     // Catch: Throwable -> 0x00b6
                long r0 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00b6
                cn.jiguang.p125o.C1229b.m19189b(r10, r0)     // Catch: Throwable -> 0x00b6
                android.content.Context r10 = r9.f6352a     // Catch: Throwable -> 0x00b6
                cn.jiguang.p130t.C1253b.m19001f(r10)     // Catch: Throwable -> 0x00b6
                goto L_0x00d3
            L_0x009b:
                java.lang.String r10 = "CopyManager"
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00b6
                r2.<init>()     // Catch: Throwable -> 0x00b6
                java.lang.String r3 = "won't report, last at "
                r2.append(r3)     // Catch: Throwable -> 0x00b6
                java.lang.String r0 = cn.jiguang.p136z.C1298f.m18802a(r0)     // Catch: Throwable -> 0x00b6
                r2.append(r0)     // Catch: Throwable -> 0x00b6
                java.lang.String r0 = r2.toString()     // Catch: Throwable -> 0x00b6
                cn.jiguang.p085ar.C0972a.m20678b(r10, r0)     // Catch: Throwable -> 0x00b6
                goto L_0x00d3
            L_0x00b6:
                r10 = move-exception
                java.lang.String r0 = "CopyManager"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "onHeartbeat e:"
                r1.append(r2)
                r1.append(r10)
                java.lang.String r10 = r1.toString()
                cn.jiguang.p085ar.C0972a.m20675e(r0, r10)
                goto L_0x00d3
            L_0x00ce:
                android.content.Context r10 = r9.f6352a
                cn.jiguang.p130t.C1253b.m19000g(r10)
            L_0x00d3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p130t.C1253b.C1256c.mo18996a(android.os.Message):void");
        }
    }

    private C1253b() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[Catch: Throwable -> 0x00ac, TryCatch #2 {Throwable -> 0x00ac, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001a, B:11:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x0041, B:20:0x0049, B:22:0x0051, B:28:0x007e, B:30:0x0084, B:31:0x0092, B:34:0x009a, B:38:0x00a4, B:39:0x00a8), top: B:50:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4 A[Catch: Throwable -> 0x00ac, TryCatch #2 {Throwable -> 0x00ac, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001a, B:11:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x0041, B:20:0x0049, B:22:0x0051, B:28:0x007e, B:30:0x0084, B:31:0x0092, B:34:0x009a, B:38:0x00a4, B:39:0x00a8), top: B:50:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static cn.jiguang.p130t.C1253b.C1255b m19011a(android.content.Context r9, java.lang.Object r10, boolean r11) {
        /*
            r0 = 0
            if (r10 == 0) goto L_0x00c3
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x00ac
            r2 = 11
            if (r1 <= r2) goto L_0x00c3
            r4 = 0
            r5 = 20
            r6 = 0
            r7 = 0
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch: Throwable -> 0x00ac
            r3 = r9
            java.lang.Object r1 = cn.jiguang.api.JCoreManager.onEvent(r3, r4, r5, r6, r7, r8)     // Catch: Throwable -> 0x00ac
            boolean r2 = r1 instanceof java.lang.Long     // Catch: Throwable -> 0x00ac
            if (r2 == 0) goto L_0x00ab
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: Throwable -> 0x00ac
            long r1 = r1.longValue()     // Catch: Throwable -> 0x00ac
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0028
            goto L_0x00ab
        L_0x0028:
            java.lang.String r9 = cn.jiguang.p130t.C1252a.m19019a(r9, r10)     // Catch: Throwable -> 0x00ac
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch: Throwable -> 0x00ac
            if (r1 == 0) goto L_0x0033
            return r0
        L_0x0033:
            java.lang.String r1 = cn.jiguang.p116f.C1189g.m19415d(r9)     // Catch: Throwable -> 0x00ac
            if (r11 == 0) goto L_0x0051
            java.lang.String r11 = cn.jiguang.p130t.C1253b.f6344c     // Catch: Throwable -> 0x00ac
            boolean r11 = android.text.TextUtils.isEmpty(r11)     // Catch: Throwable -> 0x00ac
            if (r11 != 0) goto L_0x0051
            java.lang.String r11 = cn.jiguang.p130t.C1253b.f6344c     // Catch: Throwable -> 0x00ac
            boolean r11 = r11.equals(r1)     // Catch: Throwable -> 0x00ac
            if (r11 == 0) goto L_0x0051
            java.lang.String r9 = "CopyManager"
            java.lang.String r10 = "same as last, skip"
            cn.jiguang.p085ar.C0972a.m20678b(r9, r10)     // Catch: Throwable -> 0x00ac
            return r0
        L_0x0051:
            cn.jiguang.p130t.C1253b.f6344c = r1     // Catch: Throwable -> 0x00ac
            java.security.SecureRandom r11 = new java.security.SecureRandom     // Catch: Throwable -> 0x00ac
            r11.<init>()     // Catch: Throwable -> 0x00ac
            long r1 = r11.nextLong()     // Catch: Throwable -> 0x00ac
            byte[] r9 = r9.getBytes()     // Catch: Throwable -> 0x00ac
            byte[] r9 = cn.jiguang.p136z.C1298f.m18798a(r9)     // Catch: Throwable -> 0x00ac
            java.lang.String r9 = cn.jiguang.p111bq.C1150d.m19731a(r9, r1)     // Catch: Throwable -> 0x00ac
            cn.jiguang.t.b$b r11 = new cn.jiguang.t.b$b     // Catch: Throwable -> 0x00ac
            r11.<init>()     // Catch: Throwable -> 0x00ac
            r11.f6350c = r1     // Catch: Throwable -> 0x00ac
            r11.f6348a = r9     // Catch: Throwable -> 0x00ac
            java.lang.Object r9 = cn.jiguang.p130t.C1252a.m19017a(r10)     // Catch: Throwable -> 0x007c
            if (r9 == 0) goto L_0x007d
            java.lang.String r10 = r9.toString()     // Catch: Throwable -> 0x007d
            goto L_0x007e
        L_0x007c:
            r9 = r0
        L_0x007d:
            r10 = r0
        L_0x007e:
            boolean r5 = android.text.TextUtils.isEmpty(r10)     // Catch: Throwable -> 0x00ac
            if (r5 != 0) goto L_0x0092
            byte[] r10 = r10.getBytes()     // Catch: Throwable -> 0x00ac
            byte[] r10 = cn.jiguang.p136z.C1298f.m18798a(r10)     // Catch: Throwable -> 0x00ac
            java.lang.String r10 = cn.jiguang.p111bq.C1150d.m19731a(r10, r1)     // Catch: Throwable -> 0x00ac
            r11.f6349b = r10     // Catch: Throwable -> 0x00ac
        L_0x0092:
            int r10 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x00ac
            r1 = 26
            if (r10 < r1) goto L_0x009f
            if (r9 == 0) goto L_0x009f
            long r9 = cn.jiguang.p130t.C1252a.m19016b(r9)     // Catch: Throwable -> 0x00ac
            goto L_0x00a0
        L_0x009f:
            r9 = r3
        L_0x00a0:
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x00a8
            long r9 = java.lang.System.currentTimeMillis()     // Catch: Throwable -> 0x00ac
        L_0x00a8:
            r11.f6351d = r9     // Catch: Throwable -> 0x00ac
            return r11
        L_0x00ab:
            return r0
        L_0x00ac:
            r9 = move-exception
            java.lang.String r10 = "CopyManager"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r1 = "convert e:"
            r11.append(r1)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r10, r9)
        L_0x00c3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p130t.C1253b.m19011a(android.content.Context, java.lang.Object, boolean):cn.jiguang.t.b$b");
    }

    /* renamed from: a */
    private static C1255b m19008a(Context context, boolean z) {
        Object d;
        if (Build.VERSION.SDK_INT < 11) {
            return null;
        }
        try {
            Object a = m19012a(context);
            if (!(a == null || (d = C1252a.m19014d(a)) == null)) {
                return m19011a(context, d, z);
            }
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "get Current copy e:" + th);
        }
        return null;
    }

    /* renamed from: a */
    public static C1253b m19013a() {
        if (f6342a == null) {
            synchronized (C1253b.class) {
                if (f6342a == null) {
                    f6342a = new C1253b();
                }
            }
        }
        return f6342a;
    }

    /* renamed from: a */
    public static Object m19012a(Context context) {
        if (Build.VERSION.SDK_INT >= 11 && f6343b == null && context != null) {
            synchronized (C1253b.class) {
                if (f6343b == null) {
                    f6343b = C1252a.m19020a(context);
                }
            }
        }
        return f6343b;
    }

    /* renamed from: a */
    private static JSONObject m19007a(C1255b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("board", bVar.f6348a);
            jSONObject.put(SocialConstants.PARAM_APP_DESC, bVar.f6349b);
            jSONObject.put("time", bVar.f6351d);
            jSONObject.put("seed", bVar.f6350c);
            return jSONObject;
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "convert e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    private static void m19010a(Context context, JSONArray jSONArray) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TUIKitConstants.Selection.LIST, jSONArray);
            Object onEvent = JCoreManager.onEvent(context, JConstants.SDK_TYPE, 26, null, null, jSONObject, "board");
            if (onEvent instanceof JSONObject) {
                jSONObject = (JSONObject) onEvent;
            }
            JCoreManager.onEvent(context, JConstants.SDK_TYPE, 39, null, null, jSONObject);
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "report e:" + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m19003d(android.content.Context r7) {
        /*
            android.content.Context r7 = cn.jiguang.api.JCoreManager.getAppContext(r7)
            if (r7 != 0) goto L_0x0007
            return
        L_0x0007:
            cn.jiguang.t.b$a r0 = m18997j(r7)
            if (r0 != 0) goto L_0x000e
            return
        L_0x000e:
            r1 = 1
            cn.jiguang.t.b$b r2 = m19008a(r7, r1)
            if (r2 != 0) goto L_0x0016
            return
        L_0x0016:
            java.lang.String r3 = cn.jiguang.p125o.C1229b.m19164k(r7)
            r4 = 0
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L_0x0067
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: Throwable -> 0x0050
            r5.<init>(r3)     // Catch: Throwable -> 0x0050
            int r3 = r5.length()     // Catch: Throwable -> 0x004d
            if (r3 <= 0) goto L_0x004b
            int r3 = r5.length()     // Catch: Throwable -> 0x004d
            int r3 = r3 - r1
            org.json.JSONObject r1 = r5.getJSONObject(r3)     // Catch: Throwable -> 0x004d
            java.lang.String r3 = "board"
            java.lang.String r1 = r1.getString(r3)     // Catch: Throwable -> 0x004d
            java.lang.String r3 = r2.f6348a     // Catch: Throwable -> 0x004d
            boolean r1 = r1.equals(r3)     // Catch: Throwable -> 0x004d
            if (r1 == 0) goto L_0x004b
            java.lang.String r1 = "CopyManager"
            java.lang.String r3 = "same as last, won't update"
            cn.jiguang.p085ar.C0972a.m20678b(r1, r3)     // Catch: Throwable -> 0x004d
            return
        L_0x004b:
            r4 = r5
            goto L_0x0067
        L_0x004d:
            r1 = move-exception
            r4 = r5
            goto L_0x0051
        L_0x0050:
            r1 = move-exception
        L_0x0051:
            java.lang.String r3 = "CopyManager"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "deal history e:"
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r3, r1)
        L_0x0067:
            org.json.JSONObject r1 = m19007a(r2)
            if (r1 == 0) goto L_0x00e6
            if (r4 != 0) goto L_0x0074
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
        L_0x0074:
            org.json.JSONArray r1 = r4.put(r1)
            int r2 = r0.f6347c
            r3 = -1
            if (r2 < r3) goto L_0x0081
            int r2 = r0.f6347c
            if (r2 != 0) goto L_0x0085
        L_0x0081:
            r2 = 20
            r0.f6347c = r2
        L_0x0085:
            int r2 = r0.f6347c
            if (r2 == r3) goto L_0x00c4
            int r2 = r4.length()
            int r3 = r0.f6347c
            if (r2 <= r3) goto L_0x00c4
            int r2 = r4.length()     // Catch: Throwable -> 0x00c4
            int r0 = r0.f6347c     // Catch: Throwable -> 0x00c4
            int r2 = r2 - r0
            java.lang.String r0 = "CopyManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00c4
            r3.<init>()     // Catch: Throwable -> 0x00c4
            java.lang.String r5 = "need remove first "
            r3.append(r5)     // Catch: Throwable -> 0x00c4
            r3.append(r2)     // Catch: Throwable -> 0x00c4
            java.lang.String r3 = r3.toString()     // Catch: Throwable -> 0x00c4
            cn.jiguang.p085ar.C0972a.m20678b(r0, r3)     // Catch: Throwable -> 0x00c4
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: Throwable -> 0x00c4
            r0.<init>()     // Catch: Throwable -> 0x00c4
        L_0x00b3:
            int r1 = r4.length()     // Catch: Throwable -> 0x00c3
            if (r2 >= r1) goto L_0x00c3
            java.lang.Object r1 = r4.get(r2)     // Catch: Throwable -> 0x00c3
            r0.put(r1)     // Catch: Throwable -> 0x00c3
            int r2 = r2 + 1
            goto L_0x00b3
        L_0x00c3:
            r1 = r0
        L_0x00c4:
            java.lang.String r0 = r1.toString()
            java.lang.String r2 = "CopyManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: JSONException -> 0x00e3
            r3.<init>()     // Catch: JSONException -> 0x00e3
            java.lang.String r4 = "save history="
            r3.append(r4)     // Catch: JSONException -> 0x00e3
            r4 = 2
            java.lang.String r1 = r1.toString(r4)     // Catch: JSONException -> 0x00e3
            r3.append(r1)     // Catch: JSONException -> 0x00e3
            java.lang.String r1 = r3.toString()     // Catch: JSONException -> 0x00e3
            cn.jiguang.p085ar.C0972a.m20678b(r2, r1)     // Catch: JSONException -> 0x00e3
        L_0x00e3:
            cn.jiguang.p125o.C1229b.m19137x(r7, r0)
        L_0x00e6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p130t.C1253b.m19003d(android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m18999h(Context context) {
        try {
            String k = C1229b.m19164k(context);
            if (!TextUtils.isEmpty(k)) {
                JSONArray jSONArray = new JSONArray(k);
                C1229b.m19137x(context, null);
                m19010a(context, jSONArray);
                C0972a.m20678b("CopyManager", "report history=" + jSONArray.toString(2));
            }
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "reportHistory e:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m18998i(Context context) {
        JSONObject a;
        try {
            C1255b a2 = m19008a(context, false);
            if (a2 != null && (a = m19007a(a2)) != null) {
                m19010a(context, new JSONArray().put(a));
            }
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "reportCurrent e:" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static C1254a m18997j(Context context) {
        try {
            String j = C1229b.m19166j(context);
            if (TextUtils.isEmpty(j)) {
                return null;
            }
            C1199a a = C1199a.m19304a();
            JSONObject jSONObject = new JSONObject(j);
            C1254a aVar = new C1254a();
            aVar.f6345a = a.m19297b("CopyManager");
            aVar.f6346b = a.m19296c("CopyManager");
            if (aVar.f6346b <= 0) {
                aVar.f6346b = 3600L;
            }
            if (aVar.f6346b < aVar.f6345a) {
                aVar.f6346b = aVar.f6345a;
            }
            aVar.f6347c = jSONObject.optInt(TUIKitConstants.Selection.LIMIT);
            return aVar;
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "readConfig e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public void m19009a(Context context, JSONObject jSONObject) {
        try {
            if (Build.VERSION.SDK_INT < 11) {
                C0972a.m20678b("CopyManager", "sdk below 11, won't deal");
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            switch (jSONObject2.getInt(AuthActivity.ACTION_KEY)) {
                case 1:
                    C0972a.m20678b("CopyManager", "disable");
                    C1229b.m19158n(context);
                    return;
                case 2:
                    C0972a.m20678b("CopyManager", "reportCurrent");
                    C1127b.m19834a().m19828b(2003, 0L, new C1256c(context));
                    return;
                case 3:
                    C0972a.m20678b("CopyManager", "setConfig=" + jSONObject2);
                    m19005b(context, jSONObject2);
                    return;
                default:
                    return;
            }
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "deal report e:" + th);
        }
    }

    /* renamed from: b */
    public void m19006b(Context context) {
        if (Build.VERSION.SDK_INT >= 11) {
            String j = C1229b.m19166j(context);
            C0972a.m20678b("CopyManager", "int copy:" + j);
            if (!TextUtils.isEmpty(j)) {
                try {
                    C1127b.m19834a().m19831a(context);
                    m19005b(context, new JSONObject(j));
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* renamed from: b */
    public void m19005b(Context context, JSONObject jSONObject) {
        try {
            if (Build.VERSION.SDK_INT >= 11 && jSONObject.getInt("interval") >= 0) {
                C1229b.m19139w(context, jSONObject.toString());
            }
        } catch (Throwable th) {
            C0972a.m20675e("CopyManager", "setConfig e:" + th);
        }
    }

    /* renamed from: c */
    public void m19004c(Context context) {
        C1127b.m19834a().m19828b(2004, 0L, new C1256c(context));
    }
}
