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
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class b {
    private static volatile b e;
    private static boolean f;
    private BroadcastReceiver h;

    /* renamed from: a */
    OpenId f5339a = new OpenId("udid");

    /* renamed from: b */
    OpenId f5340b = new OpenId("oaid");
    OpenId d = new OpenId("vaid");
    OpenId c = new OpenId("aaid");
    private SupportInfo g = new SupportInfo();

    private b() {
    }

    private static String a(PackageManager packageManager, String str) {
        ProviderInfo resolveContentProvider;
        if (packageManager == null || (resolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (resolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return resolveContentProvider.packageName;
    }

    private static ValueData a(Cursor cursor) {
        String str;
        ValueData valueData = new ValueData(null, 0);
        if (cursor == null) {
            str = "parseValue fail, cursor is null.";
        } else if (!cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex >= 0) {
                valueData.f5337a = cursor.getString(columnIndex);
            } else {
                a("parseValue fail, index < 0.");
            }
            int columnIndex2 = cursor.getColumnIndex(PluginConstants.KEY_ERROR_CODE);
            if (columnIndex2 >= 0) {
                valueData.f5338b = cursor.getInt(columnIndex2);
            } else {
                a("parseCode fail, index < 0.");
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 >= 0) {
                valueData.c = cursor.getLong(columnIndex3);
            } else {
                a("parseExpired fail, index < 0.");
            }
            return valueData;
        } else {
            str = "parseValue fail, cursor is closed.";
        }
        a(str);
        return valueData;
    }

    public static final b a() {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b();
                }
            }
        }
        return e;
    }

    public static void a(String str) {
        if (f) {
            Log.d("OpenIdManager", str);
        }
    }

    public static void a(boolean z) {
        f = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        if (r7 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
        if (r7 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0032, code lost:
        if ("0".equals(r8.f5337a) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(Context context) {
        a("querySupport version : 1.0.8");
        boolean z = false;
        Cursor cursor = null;
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
                if (cursor != null) {
                    ValueData a2 = a(cursor);
                    if (1000 == a2.f5338b) {
                    }
                    z = true;
                    return z;
                }
            } catch (Exception e2) {
                a("querySupport, Exception : " + e2.getMessage());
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String b(Context context, OpenId openId) {
        String str;
        Cursor query;
        String concat;
        a("queryId : " + openId.c);
        Cursor cursor = 0;
        r0 = null;
        r0 = null;
        String str2 = null;
        Cursor cursor2 = null;
        try {
            try {
                query = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{openId.c}, null);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            str = null;
        }
        try {
            if (query != null) {
                ValueData a2 = a(query);
                str2 = a2.f5337a;
                openId.a(str2);
                openId.a(a2.c);
                openId.a(a2.f5338b);
                a(openId.c + " errorCode : " + openId.d);
                if (a2.f5338b != 1000) {
                    b(context);
                    if (!a(context, false)) {
                        concat = "not support, forceQuery isSupported: ".concat(String.valueOf(a(context, true)));
                        a(concat);
                    }
                }
                if (query != null) {
                    return str2;
                }
                query.close();
                return str2;
            }
            if (a(context, false)) {
                concat = "forceQuery isSupported : ".concat(String.valueOf(a(context, true)));
                a(concat);
            }
            if (query != null) {
            }
        } catch (Exception e3) {
            e = e3;
            str = str2;
            cursor2 = query;
            a("queryId, Exception : " + e.getMessage());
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

    private static String b(PackageManager packageManager, String str) {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (Exception e2) {
            e2.printStackTrace();
            a("getAppVersion, Exception : " + e2.getMessage());
            return null;
        }
    }

    private synchronized void b(Context context) {
        if (this.h != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        a aVar = new a();
        this.h = aVar;
        context.registerReceiver(aVar, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    public final String a(Context context, OpenId openId) {
        String str;
        if (openId == null) {
            str = "getId, openId = null.";
        } else if (openId.a()) {
            return openId.f5332b;
        } else {
            if (a(context, true)) {
                return b(context, openId);
            }
            str = "getId, isSupported = false.";
        }
        a(str);
        return null;
    }

    public final boolean a(Context context, boolean z) {
        if (!this.g.a() || z) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String a2 = a(packageManager, "com.meizu.flyme.openidsdk");
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            String b2 = b(packageManager, a2);
            if (this.g.a() && this.g.a(b2)) {
                a("use same version cache, safeVersion : ".concat(String.valueOf(b2)));
                return this.g.b();
            }
            this.g.b(b2);
            boolean a3 = a(context);
            a("query support, result : ".concat(String.valueOf(a3)));
            this.g.a(a3);
            return a3;
        }
        return this.g.b();
    }
}
