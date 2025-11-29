package com.tencent.qmsp.sdk.p046g.p051e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.qmsp.sdk.base.C3503c;

/* renamed from: com.tencent.qmsp.sdk.g.e.c */
/* loaded from: classes2.dex */
public class C3608c {

    /* renamed from: g */
    public static volatile C3608c f10688g;

    /* renamed from: e */
    public Boolean f10693e;

    /* renamed from: f */
    public BroadcastReceiver f10694f;

    /* renamed from: a */
    public C3607b f10689a = new C3607b("udid");

    /* renamed from: b */
    public C3607b f10690b = new C3607b("oaid");

    /* renamed from: d */
    public C3607b f10692d = new C3607b("vaid");

    /* renamed from: c */
    public C3607b f10691c = new C3607b("aaid");

    /* renamed from: a */
    public static final C3608c m12045a() {
        if (f10688g == null) {
            synchronized (C3608c.class) {
                f10688g = new C3608c();
            }
        }
        return f10688g;
    }

    /* renamed from: a */
    public static C3610e m12041a(Cursor cursor) {
        String str;
        C3610e eVar = new C3610e(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex(LitePalParser.ATTR_VALUE);
            if (columnIndex >= 0) {
                eVar.f10697c = cursor.getString(columnIndex);
            } else {
                m12039b("parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 >= 0) {
                eVar.f10695a = cursor.getInt(columnIndex2);
            } else {
                m12039b("parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                eVar.f10696b = cursor.getLong(columnIndex3);
                return eVar;
            }
            str = "parseExpired fail, index < 0.";
        } else {
            str = "parseValue fail, cursor is closed.";
        }
        m12039b(str);
        return eVar;
    }

    /* renamed from: b */
    public static void m12039b(String str) {
        C3503c.m12337a("MzOpenIdManager " + str);
    }

    /* renamed from: a */
    public C3607b m12040a(String str) {
        if ("oaid".equals(str)) {
            return this.f10690b;
        }
        if ("vaid".equals(str)) {
            return this.f10692d;
        }
        if ("aaid".equals(str)) {
            return this.f10691c;
        }
        if (!"udid".equals(str)) {
            return null;
        }
        return this.f10689a;
    }

    /* renamed from: a */
    public final String m12043a(Context context, C3607b bVar) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2 = null;
        if (bVar == null) {
            return null;
        }
        if (bVar.m12050a()) {
            return bVar.f10687d;
        }
        m12039b("queryId : " + bVar.f10686c);
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{bVar.f10686c}, null);
            try {
                if (cursor == null) {
                    try {
                        m12042a(context, false);
                        boolean a = m12042a(context, true);
                        StringBuilder sb = new StringBuilder();
                        sb.append("forceQuery isSupported : ");
                        sb.append(a);
                        m12039b(sb.toString());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    } catch (Exception unused) {
                        if (cursor == null) {
                            return null;
                        }
                        cursor.close();
                        return null;
                    }
                } else {
                    try {
                        C3610e a2 = m12041a(cursor);
                        String str = a2.f10697c;
                        try {
                            bVar.m12047a(str);
                            bVar.m12048a(a2.f10696b);
                            bVar.m12049a(a2.f10695a);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(bVar.f10686c);
                            sb2.append(" errorCode : ");
                            sb2.append(bVar.f10684a);
                            m12039b(sb2.toString());
                            if (a2.f10695a == 1000) {
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return str;
                            }
                            m12044a(context);
                            if (m12042a(context, false)) {
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return str;
                            }
                            boolean a3 = m12042a(context, true);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("not support, forceQuery isSupported: ");
                            sb3.append(a3);
                            m12039b(sb3.toString());
                            if (cursor != null) {
                                cursor.close();
                            }
                            return str;
                        } catch (Exception unused2) {
                            if (cursor == null) {
                                return null;
                            }
                            cursor.close();
                            return null;
                        }
                    } catch (Exception unused3) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception unused4) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public final void m12044a(Context context) {
        synchronized (this) {
            if (this.f10694f == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
                this.f10694f = new C3606a();
                context.registerReceiver(this.f10694f, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        if (r11.resolveContentProvider("com.meizu.flyme.openidsdk", 0) == null) goto L_0x0013;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m12042a(android.content.Context r10, boolean r11) {
        /*
            r9 = this;
            java.lang.Boolean r0 = r9.f10693e
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L_0x0011
            if (r11 != 0) goto L_0x0011
            boolean r1 = r0.booleanValue()
            goto L_0x0093
        L_0x0011:
            if (r10 != 0) goto L_0x0015
        L_0x0013:
            r0 = 0
            goto L_0x0027
        L_0x0015:
            android.content.pm.PackageManager r11 = r10.getPackageManager()
            if (r11 != 0) goto L_0x001d
            r0 = 0
            goto L_0x001e
        L_0x001d:
            r0 = 1
        L_0x001e:
            java.lang.String r3 = "com.meizu.flyme.openidsdk"
            android.content.pm.ProviderInfo r11 = r11.resolveContentProvider(r3, r1)
            if (r11 != 0) goto L_0x0027
            goto L_0x0013
        L_0x0027:
            if (r0 != 0) goto L_0x0031
            java.lang.String r10 = "is not Supported, for isLegalProvider : false"
            m12039b(r10)
            r9.f10693e = r2
            goto L_0x0093
        L_0x0031:
            java.lang.String r11 = "content://com.meizu.flyme.openidsdk/"
            android.net.Uri r4 = android.net.Uri.parse(r11)
            r11 = 0
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: Exception -> 0x004e, all -> 0x0082
            r5 = 0
            r6 = 0
            java.lang.String r10 = "supported"
            java.lang.String[] r7 = new java.lang.String[]{r10}     // Catch: Exception -> 0x004e, all -> 0x0082
            r8 = 0
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8)     // Catch: Exception -> 0x004e, all -> 0x0082
            if (r11 != 0) goto L_0x0050
            r9.f10693e = r2     // Catch: Exception -> 0x004e, all -> 0x0082
            goto L_0x0050
        L_0x004e:
            goto L_0x008e
        L_0x0050:
            com.tencent.qmsp.sdk.g.e.e r10 = m12041a(r11)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r10 = r10.f10697c     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0082, Exception -> 0x0084
            r0.<init>()     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r2 = "querySupport, result : "
            r0.append(r2)     // Catch: all -> 0x0082, Exception -> 0x0084
            r0.append(r10)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0082, Exception -> 0x0084
            m12039b(r0)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r0 = "0"
            boolean r10 = r0.equals(r10)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: all -> 0x0082, Exception -> 0x0084
            r9.f10693e = r10     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.Boolean r10 = r9.f10693e     // Catch: all -> 0x0082, Exception -> 0x0084
            boolean r10 = r10.booleanValue()     // Catch: all -> 0x0082, Exception -> 0x0084
            if (r11 == 0) goto L_0x0081
            r11.close()
        L_0x0081:
            return r10
        L_0x0082:
            r10 = move-exception
            goto L_0x0088
        L_0x0084:
            if (r11 == 0) goto L_0x0093
            goto L_0x0090
        L_0x0088:
            if (r11 == 0) goto L_0x008d
            r11.close()
        L_0x008d:
            throw r10
        L_0x008e:
            if (r11 == 0) goto L_0x0093
        L_0x0090:
            r11.close()
        L_0x0093:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p046g.p051e.C3608c.m12042a(android.content.Context, boolean):boolean");
    }
}
