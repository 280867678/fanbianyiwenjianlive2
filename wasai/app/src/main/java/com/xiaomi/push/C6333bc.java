package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;

/* renamed from: com.xiaomi.push.bc */
/* loaded from: classes2.dex */
class C6333bc implements AbstractC6317ar {

    /* renamed from: a */
    private static String f24078a = "content://com.vivo.vms.IdProvider/IdentifierId/";

    /* renamed from: b */
    private static String f24079b = f24078a + "OAID";

    /* renamed from: c */
    private static String f24080c = f24078a + "VAID_";

    /* renamed from: d */
    private static String f24081d = f24078a + "AAID_";

    /* renamed from: e */
    private static String f24082e = f24078a + "OAIDSTATUS";

    /* renamed from: f */
    private static String f24083f = "persist.sys.identifierid.supported";

    /* renamed from: a */
    private Context f24084a;

    public C6333bc(Context context) {
        this.f24084a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
        if (r10 != null) goto L_0x002f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        if (r10 == null) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m2585a(java.lang.String r10) {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.f24084a     // Catch: all -> 0x0033, Exception -> 0x003a
            android.content.ContentResolver r2 = r1.getContentResolver()     // Catch: all -> 0x0033, Exception -> 0x003a
            android.net.Uri r3 = android.net.Uri.parse(r10)     // Catch: all -> 0x0033, Exception -> 0x003a
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: all -> 0x0033, Exception -> 0x003a
            if (r10 == 0) goto L_0x002d
            boolean r1 = r10.moveToNext()     // Catch: all -> 0x0026, Exception -> 0x002b
            if (r1 == 0) goto L_0x002d
            java.lang.String r1 = "value"
            int r1 = r10.getColumnIndex(r1)     // Catch: all -> 0x0026, Exception -> 0x002b
            java.lang.String r0 = r10.getString(r1)     // Catch: all -> 0x0026, Exception -> 0x002b
            goto L_0x002d
        L_0x0026:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
            goto L_0x0034
        L_0x002b:
            goto L_0x003b
        L_0x002d:
            if (r10 == 0) goto L_0x003e
        L_0x002f:
            r10.close()
            goto L_0x003e
        L_0x0033:
            r10 = move-exception
        L_0x0034:
            if (r0 == 0) goto L_0x0039
            r0.close()
        L_0x0039:
            throw r10
        L_0x003a:
            r10 = r0
        L_0x003b:
            if (r10 == 0) goto L_0x003e
            goto L_0x002f
        L_0x003e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6333bc.m2585a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m2586a(Context context) {
        try {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(Uri.parse(f24078a).getAuthority(), 128);
            if (resolveContentProvider != null) {
                if ((resolveContentProvider.applicationInfo.flags & 1) != 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a */
    public String mo26295a() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26295a() {
        return "1".equals(C6621s.m911a(f24083f, "0"));
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: b */
    public String mo2584b() {
        return m2585a(f24079b);
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: c */
    public String mo2583c() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: d */
    public String mo2582d() {
        return null;
    }
}
