package com.tencent.qmsp.sdk.p046g.p051e;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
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
    */
    public final boolean m12042a(Context context, boolean z) {
        boolean z2;
        Boolean bool = this.f10693e;
        if (bool != null && !z) {
            return bool.booleanValue();
        }
        if (context != null) {
            PackageManager packageManager = context.getPackageManager();
            z2 = packageManager != null;
        }
        z2 = false;
        if (!z2) {
            m12039b("is not Supported, for isLegalProvider : false");
            this.f10693e = false;
            return false;
        }
        Cursor cursor = null;
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                if (cursor == null) {
                    this.f10693e = false;
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Exception unused) {
            if (cursor == null) {
                return false;
            }
        }
        try {
            String str = m12041a(cursor).f10697c;
            StringBuilder sb = new StringBuilder();
            sb.append("querySupport, result : ");
            sb.append(str);
            m12039b(sb.toString());
            this.f10693e = Boolean.valueOf("0".equals(str));
            return this.f10693e.booleanValue();
        } catch (Exception unused2) {
            if (cursor == null) {
                return false;
            }
            cursor.close();
            return false;
        }
    }
}
