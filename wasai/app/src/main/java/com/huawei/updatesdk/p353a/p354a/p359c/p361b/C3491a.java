package com.huawei.updatesdk.p353a.p354a.p359c.p361b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a.C3495b;

/* renamed from: com.huawei.updatesdk.a.a.c.b.a */
/* loaded from: classes.dex */
public class C3491a {

    /* renamed from: a */
    private static final Uri f16423a = Uri.parse("content://telephony/carriers/preferapn");

    /* renamed from: b */
    private static final Uri f16424b = Uri.parse("content://telephony/carriers/preferapn/0");

    /* renamed from: c */
    private static final Uri f16425c = Uri.parse("content://telephony/carriers/preferapn/1");

    /* renamed from: com.huawei.updatesdk.a.a.c.b.a$a */
    /* loaded from: classes.dex */
    public static class C3492a {

        /* renamed from: a */
        private String f16426a;

        /* renamed from: b */
        private String f16427b;

        /* renamed from: c */
        private String f16428c;

        /* renamed from: a */
        public String m7734a() {
            return this.f16426a;
        }

        /* renamed from: a */
        public void m7733a(String str) {
            this.f16426a = str;
        }

        /* renamed from: b */
        public String m7732b() {
            return this.f16427b;
        }

        /* renamed from: b */
        public void m7731b(String str) {
            this.f16427b = str;
        }

        /* renamed from: c */
        public void m7730c(String str) {
            this.f16428c = str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
        if (r5 != null) goto L_0x006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
        if (r5 == null) goto L_0x006e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
        if (r0.m7734a() != null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.huawei.updatesdk.p353a.p354a.p359c.p361b.C3491a.C3492a m7740a(android.content.Context r5) throws java.lang.SecurityException {
        /*
            com.huawei.updatesdk.a.a.c.b.a$a r0 = new com.huawei.updatesdk.a.a.c.b.a$a
            r0.<init>()
            r1 = 0
            boolean r2 = com.huawei.updatesdk.p353a.p354a.p359c.p361b.p362a.C3495b.m7728b()     // Catch: all -> 0x005b, Exception -> 0x005f, SecurityException -> 0x0078
            if (r2 == 0) goto L_0x0011
            android.database.Cursor r5 = m7737d(r5)     // Catch: all -> 0x005b, Exception -> 0x005f, SecurityException -> 0x0078
            goto L_0x0015
        L_0x0011:
            android.database.Cursor r5 = m7738c(r5)     // Catch: all -> 0x005b, Exception -> 0x005f, SecurityException -> 0x0078
        L_0x0015:
            if (r5 != 0) goto L_0x001d
            if (r5 == 0) goto L_0x001c
            r5.close()
        L_0x001c:
            return r1
        L_0x001d:
            boolean r2 = r5.moveToNext()     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            if (r2 == 0) goto L_0x0053
            java.lang.String r2 = "_id"
            int r2 = r5.getColumnIndex(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.lang.String r2 = r5.getString(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            r0.m7733a(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.lang.String r2 = "name"
            int r2 = r5.getColumnIndex(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.lang.String r2 = r5.getString(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            r0.m7730c(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.lang.String r2 = "apn"
            int r2 = r5.getColumnIndex(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.lang.String r2 = r5.getString(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.util.Locale r3 = java.util.Locale.getDefault()     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            java.lang.String r2 = r2.toLowerCase(r3)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            r0.m7731b(r2)     // Catch: Exception -> 0x0056, SecurityException -> 0x0058, all -> 0x0076
            goto L_0x001d
        L_0x0053:
            if (r5 == 0) goto L_0x006e
            goto L_0x006b
        L_0x0056:
            r2 = move-exception
            goto L_0x0062
        L_0x0058:
            r0 = move-exception
            r1 = r5
            goto L_0x007a
        L_0x005b:
            r5 = move-exception
            r0 = r5
            r5 = r1
            goto L_0x0082
        L_0x005f:
            r5 = move-exception
            r2 = r5
            r5 = r1
        L_0x0062:
            java.lang.String r3 = "ApnUtil"
            java.lang.String r4 = "getDefaultAPN, Exception: "
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r3, r4, r2)     // Catch: all -> 0x0076
            if (r5 == 0) goto L_0x006e
        L_0x006b:
            r5.close()
        L_0x006e:
            java.lang.String r5 = r0.m7734a()
            if (r5 != 0) goto L_0x0075
            r0 = r1
        L_0x0075:
            return r0
        L_0x0076:
            r0 = move-exception
            goto L_0x0082
        L_0x0078:
            r5 = move-exception
            r0 = r5
        L_0x007a:
            java.lang.String r5 = "ApnUtil"
            java.lang.String r2 = "getDefaultAPN, SecurityException: "
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r5, r2, r0)     // Catch: all -> 0x005b
            throw r0     // Catch: all -> 0x005b
        L_0x0082:
            if (r5 == 0) goto L_0x0087
            r5.close()
        L_0x0087:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p353a.p354a.p359c.p361b.C3491a.m7740a(android.content.Context):com.huawei.updatesdk.a.a.c.b.a$a");
    }

    /* renamed from: b */
    public static boolean m7739b(Context context) {
        try {
            C3492a a = m7740a(context);
            if (a == null) {
                return true;
            }
            if (a.m7732b() != null) {
                if (a.m7732b().contains("wap")) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e) {
            C3484a.m7780a("ApnUtil", "isWap(), SecurityException: ", e);
            return false;
        }
    }

    /* renamed from: c */
    private static Cursor m7738c(Context context) {
        return context.getContentResolver().query(f16423a, null, null, null, null);
    }

    /* renamed from: d */
    private static Cursor m7737d(Context context) {
        Cursor cursor;
        if (C3495b.m7729a().mo7723a() == 0) {
            cursor = m7735f(context);
            if (cursor == null) {
                cursor = m7736e(context);
            }
        } else {
            cursor = m7736e(context);
            if (cursor == null) {
                cursor = m7735f(context);
            }
        }
        return cursor == null ? m7738c(context) : cursor;
    }

    /* renamed from: e */
    private static Cursor m7736e(Context context) {
        return context.getContentResolver().query(f16425c, null, null, null, null);
    }

    /* renamed from: f */
    private static Cursor m7735f(Context context) {
        return context.getContentResolver().query(f16424b, null, null, null, null);
    }
}
