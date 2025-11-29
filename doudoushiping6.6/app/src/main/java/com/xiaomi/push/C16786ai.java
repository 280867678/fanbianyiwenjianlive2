package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;

/* renamed from: com.xiaomi.push.ai */
/* loaded from: classes3.dex */
class C16786ai implements AbstractC17233w {

    /* renamed from: a */
    private static String f52739a = "content://com.vivo.vms.IdProvider/IdentifierId/";

    /* renamed from: b */
    private static String f52740b = f52739a + "OAID";

    /* renamed from: c */
    private static String f52741c = f52739a + "VAID_";

    /* renamed from: d */
    private static String f52742d = f52739a + "AAID_";

    /* renamed from: e */
    private static String f52743e = f52739a + "OAIDSTATUS";

    /* renamed from: f */
    private static String f52744f = "persist.sys.identifierid.supported";

    /* renamed from: g */
    private Context f52745g;

    public C16786ai(Context context) {
        this.f52745g = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
        if (r10 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        if (r10 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m21415a(java.lang.String r10) {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.f52745g     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L3a
            android.content.ContentResolver r2 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L3a
            android.net.Uri r3 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L3a
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L3a
            if (r10 == 0) goto L2d
            boolean r1 = r10.moveToNext()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            if (r1 == 0) goto L2d
            java.lang.String r1 = "value"
            int r1 = r10.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            java.lang.String r0 = r10.getString(r1)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            goto L2d
        L26:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
            goto L34
        L2b:
            goto L3b
        L2d:
            if (r10 == 0) goto L3e
        L2f:
            r10.close()
            goto L3e
        L33:
            r10 = move-exception
        L34:
            if (r0 == 0) goto L39
            r0.close()
        L39:
            throw r10
        L3a:
            r10 = r0
        L3b:
            if (r10 == 0) goto L3e
            goto L2f
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16786ai.m21415a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m21416a(Context context) {
        try {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(Uri.parse(f52739a).getAuthority(), 128);
            if (resolveContentProvider != null) {
                if ((resolveContentProvider.applicationInfo.flags & 1) != 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: a */
    public boolean mo19061a() {
        return "1".equals(C17073jb.m19650a(f52744f, "0"));
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: b */
    public String mo19054b() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: c */
    public String mo19051c() {
        return m21415a(f52740b);
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: d */
    public String mo19050d() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: e */
    public String mo19049e() {
        return null;
    }
}
