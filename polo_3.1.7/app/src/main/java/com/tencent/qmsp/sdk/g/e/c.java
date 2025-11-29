package com.tencent.qmsp.sdk.g.e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: g  reason: collision with root package name */
    public static volatile c f6671g;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f6676e;

    /* renamed from: f  reason: collision with root package name */
    public BroadcastReceiver f6677f;

    /* renamed from: a  reason: collision with root package name */
    public b f6672a = new b("udid");

    /* renamed from: b  reason: collision with root package name */
    public b f6673b = new b("oaid");

    /* renamed from: d  reason: collision with root package name */
    public b f6675d = new b("vaid");

    /* renamed from: c  reason: collision with root package name */
    public b f6674c = new b("aaid");

    public static final c a() {
        if (f6671g == null) {
            synchronized (c.class) {
                f6671g = new c();
            }
        }
        return f6671g;
    }

    public static e a(Cursor cursor) {
        String str;
        e eVar = new e(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex(LitePalParser.ATTR_VALUE);
            if (columnIndex >= 0) {
                eVar.f6680c = cursor.getString(columnIndex);
            } else {
                b("parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 >= 0) {
                eVar.f6678a = cursor.getInt(columnIndex2);
            } else {
                b("parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                eVar.f6679b = cursor.getLong(columnIndex3);
                return eVar;
            }
            str = "parseExpired fail, index < 0.";
        } else {
            str = "parseValue fail, cursor is closed.";
        }
        b(str);
        return eVar;
    }

    public static void b(String str) {
        com.tencent.qmsp.sdk.base.c.a("MzOpenIdManager " + str);
    }

    public b a(String str) {
        if ("oaid".equals(str)) {
            return this.f6673b;
        }
        if ("vaid".equals(str)) {
            return this.f6675d;
        }
        if ("aaid".equals(str)) {
            return this.f6674c;
        }
        if (!"udid".equals(str)) {
            return null;
        }
        return this.f6672a;
    }

    public final String a(Context context, b bVar) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2 = null;
        if (bVar == null) {
            return null;
        }
        if (bVar.a()) {
            return bVar.f6670d;
        }
        b("queryId : " + bVar.f6669c);
        try {
            cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{bVar.f6669c}, null);
            try {
                if (cursor == null) {
                    try {
                        a(context, false);
                        boolean a2 = a(context, true);
                        StringBuilder sb = new StringBuilder();
                        sb.append("forceQuery isSupported : ");
                        sb.append(a2);
                        b(sb.toString());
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
                        e a3 = a(cursor);
                        String str = a3.f6680c;
                        try {
                            bVar.a(str);
                            bVar.a(a3.f6679b);
                            bVar.a(a3.f6678a);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(bVar.f6669c);
                            sb2.append(" errorCode : ");
                            sb2.append(bVar.f6667a);
                            b(sb2.toString());
                            if (a3.f6678a == 1000) {
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return str;
                            }
                            a(context);
                            if (a(context, false)) {
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return str;
                            }
                            boolean a4 = a(context, true);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("not support, forceQuery isSupported: ");
                            sb3.append(a4);
                            b(sb3.toString());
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

    public final void a(Context context) {
        synchronized (this) {
            if (this.f6677f == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
                this.f6677f = new a();
                context.registerReceiver(this.f6677f, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        if (r11.resolveContentProvider("com.meizu.flyme.openidsdk", 0) == null) goto L_0x0013;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.content.Context r10, boolean r11) {
        /*
            r9 = this;
            java.lang.Boolean r0 = r9.f6676e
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
            b(r10)
            r9.f6676e = r2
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
            r9.f6676e = r2     // Catch: Exception -> 0x004e, all -> 0x0082
            goto L_0x0050
        L_0x004e:
            goto L_0x008e
        L_0x0050:
            com.tencent.qmsp.sdk.g.e.e r10 = a(r11)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r10 = r10.f6680c     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0082, Exception -> 0x0084
            r0.<init>()     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r2 = "querySupport, result : "
            r0.append(r2)     // Catch: all -> 0x0082, Exception -> 0x0084
            r0.append(r10)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0082, Exception -> 0x0084
            b(r0)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.String r0 = "0"
            boolean r10 = r0.equals(r10)     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: all -> 0x0082, Exception -> 0x0084
            r9.f6676e = r10     // Catch: all -> 0x0082, Exception -> 0x0084
            java.lang.Boolean r10 = r9.f6676e     // Catch: all -> 0x0082, Exception -> 0x0084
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.g.e.c.a(android.content.Context, boolean):boolean");
    }
}
