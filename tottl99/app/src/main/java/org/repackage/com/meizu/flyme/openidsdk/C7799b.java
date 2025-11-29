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
public class C7799b {

    /* renamed from: e */
    private static volatile C7799b f27998e = null;

    /* renamed from: f */
    private static boolean f27999f = false;

    /* renamed from: h */
    private BroadcastReceiver f28005h;

    /* renamed from: a */
    OpenId f28000a = new OpenId("udid");

    /* renamed from: b */
    OpenId f28001b = new OpenId("oaid");

    /* renamed from: d */
    OpenId f28003d = new OpenId("vaid");

    /* renamed from: c */
    OpenId f28002c = new OpenId("aaid");

    /* renamed from: g */
    private SupportInfo f28004g = new SupportInfo();

    private C7799b() {
    }

    /* renamed from: a */
    private static String m32817a(PackageManager packageManager, String str) {
        ProviderInfo resolveContentProvider;
        if (packageManager == null || (resolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (resolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return resolveContentProvider.packageName;
    }

    /* renamed from: a */
    private static ValueData m32818a(Cursor cursor) {
        String str;
        ValueData valueData = new ValueData(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex >= 0) {
                valueData.f27995a = cursor.getString(columnIndex);
            } else {
                m32820a("parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 >= 0) {
                valueData.f27996b = cursor.getInt(columnIndex2);
            } else {
                m32820a("parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                valueData.f27997c = cursor.getLong(columnIndex3);
            } else {
                m32820a("parseExpired fail, index < 0.");
            }
            return valueData;
        } else {
            str = "parseValue fail, cursor is closed.";
        }
        m32820a(str);
        return valueData;
    }

    /* renamed from: a */
    public static final C7799b m32819a() {
        if (f27998e == null) {
            synchronized (C7799b.class) {
                if (f27998e == null) {
                    f27998e = new C7799b();
                }
            }
        }
        return f27998e;
    }

    /* renamed from: a */
    public static void m32820a(String str) {
        if (f27999f) {
            Log.d("OpenIdManager", str);
        }
    }

    /* renamed from: a */
    public static void m32821a(boolean z) {
        f27999f = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (r7 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0032, code lost:
        if ("0".equals(r8.f27995a) != false) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m32822a(Context context) {
        m32820a("querySupport version : 1.0.8");
        boolean z = false;
        Cursor cursor = null;
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                if (cursor != null) {
                    ValueData m32818a = m32818a(cursor);
                    if (1000 == m32818a.f27996b) {
                    }
                    z = true;
                    cursor.close();
                    return z;
                }
            } catch (Exception e) {
                m32820a("querySupport, Exception : " + e.getMessage());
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
    private String m32823b(Context context, OpenId openId) {
        String str;
        Cursor query;
        String concat;
        m32820a("queryId : " + openId.f27989c);
        Cursor cursor = 0;
        r0 = null;
        r0 = null;
        String str2 = null;
        Cursor cursor2 = null;
        try {
            try {
                query = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{openId.f27989c}, null);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            if (query != null) {
                ValueData m32818a = m32818a(query);
                str2 = m32818a.f27995a;
                openId.mo26494a(str2);
                openId.mo26493a(m32818a.f27997c);
                openId.mo26492a(m32818a.f27996b);
                m32820a(openId.f27989c + " errorCode : " + openId.f27990d);
                if (m32818a.f27996b != 1000) {
                    m32825b(context);
                    if (!mo26505a(context, false)) {
                        concat = "not support, forceQuery isSupported: ".concat(String.valueOf(mo26505a(context, true)));
                        m32820a(concat);
                    }
                }
                if (query != null) {
                    return str2;
                }
                query.close();
                return str2;
            }
            if (mo26505a(context, false)) {
                concat = "forceQuery isSupported : ".concat(String.valueOf(mo26505a(context, true)));
                m32820a(concat);
            }
            if (query != null) {
            }
        } catch (Exception e2) {
            e = e2;
            str = str2;
            cursor2 = query;
            m32820a("queryId, Exception : " + e.getMessage());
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
    private static String m32824b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (Exception e) {
            e.printStackTrace();
            m32820a("getAppVersion, Exception : " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private synchronized void m32825b(Context context) {
        if (this.f28005h != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C7798a c7798a = new C7798a();
        this.f28005h = c7798a;
        context.registerReceiver(c7798a, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    /* renamed from: a */
    public final String mo26504a(Context context, OpenId openId) {
        String str;
        if (openId == null) {
            str = "getId, openId = null.";
        } else if (openId.mo26495a()) {
            return openId.f27988b;
        } else {
            if (mo26505a(context, true)) {
                return m32823b(context, openId);
            }
            str = "getId, isSupported = false.";
        }
        m32820a(str);
        return null;
    }

    /* renamed from: a */
    public final boolean mo26505a(Context context, boolean z) {
        if (!this.f28004g.mo26498a() || z) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String m32817a = m32817a(packageManager, "com.meizu.flyme.openidsdk");
            if (TextUtils.isEmpty(m32817a)) {
                return false;
            }
            String m32824b = m32824b(packageManager, m32817a);
            if (this.f28004g.mo26498a() && this.f28004g.mo26499a(m32824b)) {
                m32820a("use same version cache, safeVersion : ".concat(String.valueOf(m32824b)));
                return this.f28004g.mo26501b();
            }
            this.f28004g.mo26500b(m32824b);
            boolean m32822a = m32822a(context);
            m32820a("query support, result : ".concat(String.valueOf(m32822a)));
            this.f28004g.mo26497a(m32822a);
            return m32822a;
        }
        return this.f28004g.mo26501b();
    }
}
