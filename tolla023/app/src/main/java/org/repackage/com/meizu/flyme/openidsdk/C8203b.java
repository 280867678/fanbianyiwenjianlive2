package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.repackage.com.meizu.flyme.openidsdk.b */
/* loaded from: classes2.dex */
public class C8203b {

    /* renamed from: e */
    private static volatile C8203b f31745e = null;

    /* renamed from: f */
    private static boolean f31746f = false;

    /* renamed from: h */
    private BroadcastReceiver f31752h;

    /* renamed from: a */
    OpenId f31747a = new OpenId("udid");

    /* renamed from: b */
    OpenId f31748b = new OpenId("oaid");

    /* renamed from: d */
    OpenId f31750d = new OpenId("vaid");

    /* renamed from: c */
    OpenId f31749c = new OpenId("aaid");

    /* renamed from: g */
    private SupportInfo f31751g = new SupportInfo();

    private C8203b() {
    }

    /* renamed from: a */
    private static String m74a(PackageManager packageManager, String str) {
        ProviderInfo resolveContentProvider;
        if (packageManager == null || (resolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (resolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return resolveContentProvider.packageName;
    }

    /* renamed from: a */
    private static ValueData m73a(Cursor cursor) {
        String str;
        ValueData valueData = new ValueData(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex >= 0) {
                valueData.f31742a = cursor.getString(columnIndex);
            } else {
                m72a("parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 >= 0) {
                valueData.f31743b = cursor.getInt(columnIndex2);
            } else {
                m72a("parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                valueData.f31744c = cursor.getLong(columnIndex3);
            } else {
                m72a("parseExpired fail, index < 0.");
            }
            return valueData;
        } else {
            str = "parseValue fail, cursor is closed.";
        }
        m72a(str);
        return valueData;
    }

    /* renamed from: a */
    public static final C8203b m78a() {
        if (f31745e == null) {
            synchronized (C8203b.class) {
                if (f31745e == null) {
                    f31745e = new C8203b();
                }
            }
        }
        return f31745e;
    }

    /* renamed from: a */
    public static void m72a(String str) {
        if (f31746f) {
            Log.d("OpenIdManager", str);
        }
    }

    /* renamed from: a */
    public static void m71a(boolean z) {
        f31746f = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r7 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0032, code lost:
        if ("0".equals(r8.f31742a) != false) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m77a(Context context) {
        m72a("querySupport version : 1.0.8");
        boolean z = false;
        Cursor cursor = null;
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                if (cursor != null) {
                    ValueData m73a = m73a(cursor);
                    if (1000 == m73a.f31743b) {
                    }
                    z = true;
                    cursor.close();
                    return z;
                }
            } catch (Exception e) {
                m72a("querySupport, Exception : " + e.getMessage());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m69b(Context context, OpenId openId) {
        String str;
        Cursor query;
        String concat;
        m72a("queryId : " + openId.f31736c);
        Cursor cursor = 0;
        r0 = null;
        r0 = null;
        String str2 = null;
        Cursor cursor2 = null;
        try {
            try {
                query = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{openId.f31736c}, null);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            if (query != null) {
                ValueData m73a = m73a(query);
                str2 = m73a.f31742a;
                openId.m91a(str2);
                openId.m92a(m73a.f31744c);
                openId.m93a(m73a.f31743b);
                m72a(openId.f31736c + " errorCode : " + openId.f31737d);
                if (m73a.f31743b != 1000) {
                    m70b(context);
                    if (!m75a(context, false)) {
                        concat = "not support, forceQuery isSupported: ".concat(String.valueOf(m75a(context, true)));
                        m72a(concat);
                    }
                }
                if (query != null) {
                    return str2;
                }
                query.close();
                return str2;
            }
            if (m75a(context, false)) {
                concat = "forceQuery isSupported : ".concat(String.valueOf(m75a(context, true)));
                m72a(concat);
            }
            if (query != null) {
            }
        } catch (Exception e2) {
            e = e2;
            str = str2;
            cursor2 = query;
            m72a("queryId, Exception : " + e.getMessage());
            if (cursor2 != null) {
                cursor2.close();
            }
            cursor = str;
            return cursor;
        } catch (Throwable th2) {
            th = th2;
            cursor = query;
            if (cursor != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: b */
    private static String m68b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (Exception e) {
            e.printStackTrace();
            m72a("getAppVersion, Exception : " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private synchronized void m70b(Context context) {
        if (this.f31752h != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C8202a c8202a = new C8202a();
        this.f31752h = c8202a;
        context.registerReceiver(c8202a, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    /* renamed from: a */
    public final String m76a(Context context, OpenId openId) {
        String str;
        if (openId == null) {
            str = "getId, openId = null.";
        } else if (openId.m94a()) {
            return openId.f31735b;
        } else {
            if (m75a(context, true)) {
                return m69b(context, openId);
            }
            str = "getId, isSupported = false.";
        }
        m72a(str);
        return null;
    }

    /* renamed from: a */
    public final boolean m75a(Context context, boolean z) {
        if (!this.f31751g.m83a() || z) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String m74a = m74a(packageManager, "com.meizu.flyme.openidsdk");
            if (TextUtils.isEmpty(m74a)) {
                return false;
            }
            String m68b = m68b(packageManager, m74a);
            if (this.f31751g.m83a() && this.f31751g.m82a(m68b)) {
                m72a("use same version cache, safeVersion : ".concat(String.valueOf(m68b)));
                return this.f31751g.m80b();
            }
            this.f31751g.m79b(m68b);
            boolean m77a = m77a(context);
            m72a("query support, result : ".concat(String.valueOf(m77a)));
            this.f31751g.m81a(m77a);
            return m77a;
        }
        return this.f31751g.m80b();
    }
}
