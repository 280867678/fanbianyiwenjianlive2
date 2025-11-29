package com.p232b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Hashtable;
import org.json.JSONObject;

/* compiled from: Cache.java */
/* renamed from: com.b.cb */
/* loaded from: classes.dex */
public final class C2592cb {

    /* renamed from: a */
    Hashtable<String, ArrayList<C2593a>> f12746a = new Hashtable<>();

    /* renamed from: i */
    private long f12754i = 0;

    /* renamed from: j */
    private boolean f12755j = false;

    /* renamed from: k */
    private String f12756k = "2.0.201501131131".replace(".", "");

    /* renamed from: l */
    private String f12757l = null;

    /* renamed from: b */
    boolean f12747b = true;

    /* renamed from: c */
    long f12748c = 0;

    /* renamed from: d */
    String f12749d = null;

    /* renamed from: e */
    C2585bw f12750e = null;

    /* renamed from: m */
    private String f12758m = null;

    /* renamed from: n */
    private long f12759n = 0;

    /* renamed from: f */
    boolean f12751f = true;

    /* renamed from: g */
    boolean f12752g = true;

    /* renamed from: h */
    String f12753h = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Cache.java */
    /* renamed from: com.b.cb$a */
    /* loaded from: classes.dex */
    public static class C2593a {

        /* renamed from: a */
        private AMapLocationServer f12760a = null;

        /* renamed from: b */
        private String f12761b = null;

        protected C2593a() {
        }

        /* renamed from: a */
        public final AMapLocationServer m12242a() {
            return this.f12760a;
        }

        /* renamed from: a */
        public final void m12241a(AMapLocationServer aMapLocationServer) {
            this.f12760a = aMapLocationServer;
        }

        /* renamed from: a */
        public final void m12240a(String str) {
            this.f12761b = TextUtils.isEmpty(str) ? null : str.replace("##", "#");
        }

        /* renamed from: b */
        public final String m12239b() {
            return this.f12761b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[Catch: Throwable -> 0x0085, TryCatch #0 {Throwable -> 0x0085, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x000e, B:9:0x0017, B:11:0x001f, B:13:0x0027, B:16:0x003a, B:18:0x0044, B:20:0x005e, B:22:0x0064, B:23:0x0068, B:25:0x006d, B:27:0x0071, B:29:0x0079), top: B:33:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d A[Catch: Throwable -> 0x0085, TryCatch #0 {Throwable -> 0x0085, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x000e, B:9:0x0017, B:11:0x001f, B:13:0x0027, B:16:0x003a, B:18:0x0044, B:20:0x005e, B:22:0x0064, B:23:0x0068, B:25:0x006d, B:27:0x0071, B:29:0x0079), top: B:33:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.autonavi.aps.amapapi.model.AMapLocationServer m12251a(java.lang.String r5, java.lang.StringBuilder r6) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r1 = "cgiwifi"
            boolean r1 = r5.contains(r1)     // Catch: Throwable -> 0x0085
            if (r1 == 0) goto L_0x000e
        L_0x0009:
            com.b.cb$a r6 = r4.m12247a(r6, r5)     // Catch: Throwable -> 0x0085
            goto L_0x0038
        L_0x000e:
            java.lang.String r1 = "wifi"
            boolean r1 = r5.contains(r1)     // Catch: Throwable -> 0x0085
            if (r1 == 0) goto L_0x0017
            goto L_0x0009
        L_0x0017:
            java.lang.String r6 = "cgi"
            boolean r6 = r5.contains(r6)     // Catch: Throwable -> 0x0085
            if (r6 == 0) goto L_0x0037
            java.util.Hashtable<java.lang.String, java.util.ArrayList<com.b.cb$a>> r6 = r4.f12746a     // Catch: Throwable -> 0x0085
            boolean r6 = r6.containsKey(r5)     // Catch: Throwable -> 0x0085
            if (r6 == 0) goto L_0x0037
            java.util.Hashtable<java.lang.String, java.util.ArrayList<com.b.cb$a>> r6 = r4.f12746a     // Catch: Throwable -> 0x0085
            java.lang.Object r6 = r6.get(r5)     // Catch: Throwable -> 0x0085
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch: Throwable -> 0x0085
            r1 = 0
            java.lang.Object r6 = r6.get(r1)     // Catch: Throwable -> 0x0085
            com.b.cb$a r6 = (com.p232b.C2592cb.C2593a) r6     // Catch: Throwable -> 0x0085
            goto L_0x0038
        L_0x0037:
            r6 = r0
        L_0x0038:
            if (r6 == 0) goto L_0x008d
            com.autonavi.aps.amapapi.model.AMapLocationServer r1 = r6.m12242a()     // Catch: Throwable -> 0x0085
            boolean r1 = com.p232b.C2613cu.m11995a(r1)     // Catch: Throwable -> 0x0085
            if (r1 == 0) goto L_0x008d
            com.autonavi.aps.amapapi.model.AMapLocationServer r1 = r6.m12242a()     // Catch: Throwable -> 0x0085
            java.lang.String r2 = "mem"
            r1.m12639e(r2)     // Catch: Throwable -> 0x0085
            java.lang.String r2 = r6.m12239b()     // Catch: Throwable -> 0x0085
            r1.m12633h(r2)     // Catch: Throwable -> 0x0085
            long r2 = r1.getTime()     // Catch: Throwable -> 0x0085
            boolean r2 = com.p232b.C2605cl.m12138b(r2)     // Catch: Throwable -> 0x0085
            if (r2 == 0) goto L_0x006d
            boolean r5 = com.p232b.C2613cu.m11995a(r1)     // Catch: Throwable -> 0x0085
            if (r5 == 0) goto L_0x0068
            r5 = 0
            r4.f12748c = r5     // Catch: Throwable -> 0x0085
        L_0x0068:
            r5 = 4
            r1.setLocationType(r5)     // Catch: Throwable -> 0x0085
            return r1
        L_0x006d:
            java.util.Hashtable<java.lang.String, java.util.ArrayList<com.b.cb$a>> r1 = r4.f12746a     // Catch: Throwable -> 0x0085
            if (r1 == 0) goto L_0x008d
            java.util.Hashtable<java.lang.String, java.util.ArrayList<com.b.cb$a>> r1 = r4.f12746a     // Catch: Throwable -> 0x0085
            boolean r1 = r1.containsKey(r5)     // Catch: Throwable -> 0x0085
            if (r1 == 0) goto L_0x008d
            java.util.Hashtable<java.lang.String, java.util.ArrayList<com.b.cb$a>> r1 = r4.f12746a     // Catch: Throwable -> 0x0085
            java.lang.Object r5 = r1.get(r5)     // Catch: Throwable -> 0x0085
            java.util.ArrayList r5 = (java.util.ArrayList) r5     // Catch: Throwable -> 0x0085
            r5.remove(r6)     // Catch: Throwable -> 0x0085
            goto L_0x008d
        L_0x0085:
            r5 = move-exception
            java.lang.String r6 = "Cache"
            java.lang.String r1 = "get1"
            com.p232b.C2607cm.m12093a(r5, r6, r1)
        L_0x008d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2592cb.m12251a(java.lang.String, java.lang.StringBuilder):com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed A[LOOP:1: B:36:0x00e7->B:38:0x00ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107 A[LOOP:2: B:40:0x0101->B:42:0x0107, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0153 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.p232b.C2592cb.C2593a m12247a(java.lang.StringBuilder r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2592cb.m12247a(java.lang.StringBuilder, java.lang.String):com.b.cb$a");
    }

    /* renamed from: a */
    private String m12250a(String str, StringBuilder sb, Context context) {
        String substring;
        String str2;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f12757l == null) {
                this.f12757l = C2591ca.m12268a("MD5", C2627dd.m11855c(context));
            }
            if (str.contains(ContainerUtils.FIELD_DELIMITER)) {
                str = str.substring(0, str.indexOf(ContainerUtils.FIELD_DELIMITER));
            }
            String substring2 = str.substring(str.lastIndexOf("#") + 1);
            if (substring2.equals("cgi")) {
                str2 = "cgi";
                substring = str.substring(0, str.length() - 12);
            } else {
                if (!TextUtils.isEmpty(sb) && sb.indexOf(",access") != -1) {
                    jSONObject.put("cgi", str.substring(0, str.length() - (substring2.length() + 9)));
                    String[] split = sb.toString().split(",access");
                    substring = split[0].contains("#") ? split[0].substring(split[0].lastIndexOf("#") + 1) : split[0];
                    str2 = "mmac";
                }
                return C2643di.m11788b(C2591ca.m12262c(jSONObject.toString().getBytes("UTF-8"), this.f12757l));
            }
            jSONObject.put(str2, substring);
            return C2643di.m11788b(C2591ca.m12262c(jSONObject.toString().getBytes("UTF-8"), this.f12757l));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea A[Catch: Throwable -> 0x0265, TryCatch #2 {Throwable -> 0x0265, blocks: (B:9:0x0012, B:12:0x001c, B:14:0x0022, B:16:0x0026, B:18:0x004d, B:19:0x0066, B:21:0x007c, B:23:0x008a, B:25:0x0090, B:27:0x009e, B:29:0x00b8, B:30:0x00bc, B:31:0x00c0, B:33:0x00c8, B:34:0x00d9, B:36:0x00ea, B:37:0x00f3, B:39:0x011e, B:40:0x0137, B:42:0x013f, B:43:0x0152, B:45:0x0174, B:47:0x017c, B:49:0x018e, B:51:0x0196, B:53:0x01cc, B:54:0x01da, B:55:0x01e7, B:56:0x01ec, B:58:0x01f4, B:60:0x022a, B:61:0x0238, B:62:0x0240, B:64:0x0246), top: B:95:0x0012 }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.sqlite.SQLiteDatabase$CursorFactory, java.lang.String[], android.database.Cursor] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12258a(android.content.Context r11, java.lang.String r12) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2592cb.m12258a(android.content.Context, java.lang.String):void");
    }

    /* renamed from: a */
    private void m12252a(String str, AMapLocation aMapLocation, StringBuilder sb, Context context) throws Exception {
        if (context != null) {
            if (this.f12757l == null) {
                this.f12757l = C2591ca.m12268a("MD5", C2627dd.m11855c(context));
            }
            String a = m12250a(str, sb, context);
            StringBuilder sb2 = new StringBuilder();
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabase = context.openOrCreateDatabase("hmdb", 0, null);
                sb2.append("CREATE TABLE IF NOT EXISTS hist");
                sb2.append(this.f12756k);
                sb2.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
                sQLiteDatabase.execSQL(sb2.toString());
                sb2.delete(0, sb2.length());
                sb2.append("REPLACE INTO ");
                sb2.append("hist");
                sb2.append(this.f12756k);
                sb2.append(" VALUES (?, ?, ?, ?)");
                Object[] objArr = new Object[4];
                objArr[0] = a;
                objArr[1] = C2591ca.m12262c(sb.toString().getBytes("UTF-8"), this.f12757l);
                objArr[2] = C2591ca.m12262c(aMapLocation.toStr().getBytes("UTF-8"), this.f12757l);
                objArr[3] = Long.valueOf(aMapLocation.getTime());
                for (int i = 1; i < objArr.length - 1; i++) {
                    objArr[i] = C2643di.m11788b((byte[]) objArr[i]);
                }
                sQLiteDatabase.execSQL(sb2.toString(), objArr);
                sb2.delete(0, sb2.length());
                if (sQLiteDatabase == null) {
                    return;
                }
            } catch (Throwable th) {
                try {
                    C2607cm.m12093a(th, "DB", "updateHist");
                    sb2.delete(0, sb2.length());
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        sQLiteDatabase.close();
                    }
                } finally {
                    sb2.delete(0, sb2.length());
                    if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                        sQLiteDatabase.close();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static void m12248a(String str, Hashtable<String, String> hashtable) {
        String[] split;
        if (!TextUtils.isEmpty(str)) {
            hashtable.clear();
            for (String str2 : str.split("#")) {
                if (!TextUtils.isEmpty(str2) && !str2.contains("|")) {
                    hashtable.put(str2, "");
                }
            }
        }
    }

    /* renamed from: a */
    private static double[] m12246a(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < dArr.length; i3++) {
            d2 += dArr[i3] * dArr[i3];
            d3 += dArr2[i3] * dArr2[i3];
            d += dArr[i3] * dArr2[i3];
            if (dArr2[i3] == 1.0d) {
                i2++;
                if (dArr[i3] == 1.0d) {
                    i++;
                }
            }
        }
        dArr3[0] = d / (Math.sqrt(d2) * Math.sqrt(d3));
        double d4 = i;
        dArr3[1] = (d4 * 1.0d) / i2;
        dArr3[2] = d4;
        for (int i4 = 0; i4 < dArr3.length - 1; i4++) {
            if (dArr3[i4] > 1.0d) {
                dArr3[i4] = 1.0d;
            }
        }
        return dArr3;
    }

    /* renamed from: b */
    private boolean m12245b() {
        long b = C2613cu.m11989b();
        long j = this.f12754i;
        return j != 0 && (this.f12746a.size() > 360 || b - j > 36000000);
    }

    /* renamed from: c */
    private void m12243c() {
        this.f12754i = 0L;
        if (!this.f12746a.isEmpty()) {
            this.f12746a.clear();
        }
        this.f12755j = false;
    }

    /* renamed from: a */
    public final AMapLocationServer m12257a(Context context, String str, StringBuilder sb, boolean z) {
        if (TextUtils.isEmpty(str) || !C2605cl.m12110u()) {
            return null;
        }
        String str2 = str + ContainerUtils.FIELD_DELIMITER + this.f12751f + ContainerUtils.FIELD_DELIMITER + this.f12752g + ContainerUtils.FIELD_DELIMITER + this.f12753h;
        if (str2.contains("gps") || !C2605cl.m12110u() || sb == null) {
            return null;
        }
        if (m12245b()) {
            m12243c();
            return null;
        }
        if (z && !this.f12755j) {
            try {
                String a = m12250a(str2, sb, context);
                m12243c();
                m12258a(context, a);
            } catch (Throwable unused) {
            }
        }
        if (this.f12746a.isEmpty()) {
            return null;
        }
        return m12251a(str2, sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0048 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0 A[Catch: Throwable -> 0x0107, TryCatch #0 {Throwable -> 0x0107, blocks: (B:17:0x002c, B:19:0x0032, B:21:0x0036, B:23:0x003a, B:29:0x0048, B:37:0x0067, B:41:0x006f, B:43:0x007f, B:49:0x0091, B:51:0x0097, B:55:0x00a4, B:56:0x00ab, B:57:0x00ad, B:59:0x00b1, B:61:0x00b9, B:63:0x00c4, B:64:0x00c7, B:65:0x00cb, B:66:0x00d0, B:68:0x00d4, B:69:0x00d9, B:73:0x00e4, B:76:0x00f0, B:85:0x0100), top: B:89:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fa A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.autonavi.aps.amapapi.model.AMapLocationServer m12254a(com.p232b.C2586bx r17, boolean r18, com.autonavi.aps.amapapi.model.AMapLocationServer r19, com.p232b.C2589bz r20, java.lang.StringBuilder r21, java.lang.String r22, android.content.Context r23) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2592cb.m12254a(com.b.bx, boolean, com.autonavi.aps.amapapi.model.AMapLocationServer, com.b.bz, java.lang.StringBuilder, java.lang.String, android.content.Context):com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* renamed from: a */
    public final void m12260a() {
        this.f12748c = 0L;
        this.f12749d = null;
    }

    /* renamed from: a */
    public final void m12259a(Context context) {
        if (!this.f12755j) {
            try {
                m12243c();
                m12258a(context, (String) null);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "Cache", "loadDB");
            }
            this.f12755j = true;
        }
    }

    /* renamed from: a */
    public final void m12256a(AMapLocationClientOption aMapLocationClientOption) {
        this.f12752g = aMapLocationClientOption.isNeedAddress();
        this.f12751f = aMapLocationClientOption.isOffset();
        this.f12747b = aMapLocationClientOption.isLocationCacheEnable();
        this.f12753h = String.valueOf(aMapLocationClientOption.getGeoLanguage());
    }

    /* renamed from: a */
    public final void m12255a(C2585bw bwVar) {
        this.f12750e = bwVar;
    }

    /* renamed from: a */
    public final void m12253a(String str) {
        this.f12749d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: Throwable -> 0x01a8, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2 A[Catch: Throwable -> 0x01a8, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2 A[Catch: Throwable -> 0x01a8, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120 A[Catch: Throwable -> 0x01a8, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0171 A[Catch: Throwable -> 0x01a8, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0180 A[Catch: Throwable -> 0x01a8, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018c A[Catch: Throwable -> 0x01a8, TRY_LEAVE, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019b A[Catch: Throwable -> 0x019f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Throwable -> 0x01a8, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x003e, B:10:0x0045, B:13:0x004e, B:17:0x0059, B:20:0x0066, B:23:0x0073, B:26:0x0080, B:29:0x008d, B:31:0x0093, B:32:0x0096, B:34:0x00a2, B:35:0x00aa, B:37:0x00b2, B:40:0x00b9, B:42:0x00c3, B:44:0x00d1, B:46:0x00db, B:47:0x00dd, B:51:0x00e5, B:54:0x00f0, B:56:0x00f8, B:58:0x0102, B:60:0x0114, B:61:0x0120, B:64:0x012a, B:67:0x0134, B:70:0x0141, B:72:0x014b, B:75:0x015b, B:78:0x0171, B:79:0x0175, B:81:0x0180, B:82:0x018c, B:84:0x019b), top: B:90:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a7 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12249a(java.lang.String r9, java.lang.StringBuilder r10, com.autonavi.aps.amapapi.model.AMapLocationServer r11, android.content.Context r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2592cb.m12249a(java.lang.String, java.lang.StringBuilder, com.autonavi.aps.amapapi.model.AMapLocationServer, android.content.Context, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
        if (r10.isOpen() != false) goto L_0x0068;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12244b(android.content.Context r10) {
        /*
            r9 = this;
            r9.m12243c()     // Catch: Throwable -> 0x009b
            r0 = 0
            r1 = 0
            if (r10 == 0) goto L_0x0092
            java.lang.String r2 = "hmdb"
            android.database.sqlite.SQLiteDatabase r10 = r10.openOrCreateDatabase(r2, r1, r0)     // Catch: Throwable -> 0x0073
            java.lang.String r2 = "hist"
            boolean r2 = com.p232b.C2613cu.m12002a(r10, r2)     // Catch: Throwable -> 0x006c
            if (r2 != 0) goto L_0x0022
            if (r10 == 0) goto L_0x0092
            boolean r2 = r10.isOpen()     // Catch: Throwable -> 0x006c
            if (r2 == 0) goto L_0x0092
            r10.close()     // Catch: Throwable -> 0x006c
            goto L_0x0092
        L_0x0022:
            java.lang.String r2 = "time<?"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: Throwable -> 0x006c
            long r4 = com.p232b.C2613cu.m12012a()     // Catch: Throwable -> 0x006c
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            long r4 = r4 - r6
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: Throwable -> 0x006c
            r3[r1] = r4     // Catch: Throwable -> 0x006c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Throwable -> 0x0049
            java.lang.String r5 = "hist"
            r4.<init>(r5)     // Catch: Throwable -> 0x0049
            java.lang.String r5 = r9.f12756k     // Catch: Throwable -> 0x0049
            r4.append(r5)     // Catch: Throwable -> 0x0049
            java.lang.String r4 = r4.toString()     // Catch: Throwable -> 0x0049
            r10.delete(r4, r2, r3)     // Catch: Throwable -> 0x0049
            goto L_0x0060
        L_0x0049:
            r2 = move-exception
            java.lang.String r3 = "DB"
            java.lang.String r4 = "clearHist"
            com.p232b.C2607cm.m12093a(r2, r3, r4)     // Catch: Throwable -> 0x006c
            java.lang.String r2 = r2.getMessage()     // Catch: Throwable -> 0x006c
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: Throwable -> 0x006c
            if (r3 != 0) goto L_0x0060
            java.lang.String r3 = "no such table"
            r2.contains(r3)     // Catch: Throwable -> 0x006c
        L_0x0060:
            if (r10 == 0) goto L_0x0092
            boolean r2 = r10.isOpen()     // Catch: Throwable -> 0x009b
            if (r2 == 0) goto L_0x0092
        L_0x0068:
            r10.close()     // Catch: Throwable -> 0x009b
            goto L_0x0092
        L_0x006c:
            r2 = move-exception
            goto L_0x0075
        L_0x006e:
            r10 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
            goto L_0x0086
        L_0x0073:
            r2 = move-exception
            r10 = r0
        L_0x0075:
            java.lang.String r3 = "DB"
            java.lang.String r4 = "clearHist p2"
            com.p232b.C2607cm.m12093a(r2, r3, r4)     // Catch: all -> 0x0085
            if (r10 == 0) goto L_0x0092
            boolean r2 = r10.isOpen()     // Catch: Throwable -> 0x009b
            if (r2 == 0) goto L_0x0092
            goto L_0x0068
        L_0x0085:
            r0 = move-exception
        L_0x0086:
            if (r10 == 0) goto L_0x0091
            boolean r1 = r10.isOpen()     // Catch: Throwable -> 0x009b
            if (r1 == 0) goto L_0x0091
            r10.close()     // Catch: Throwable -> 0x009b
        L_0x0091:
            throw r0     // Catch: Throwable -> 0x009b
        L_0x0092:
            r9.f12755j = r1     // Catch: Throwable -> 0x009b
            r9.f12749d = r0     // Catch: Throwable -> 0x009b
            r0 = 0
            r9.f12759n = r0     // Catch: Throwable -> 0x009b
            return
        L_0x009b:
            r10 = move-exception
            java.lang.String r0 = "Cache"
            java.lang.String r1 = "destroy part"
            com.p232b.C2607cm.m12093a(r10, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2592cb.m12244b(android.content.Context):void");
    }
}
