package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.UMDBConfig;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.g */
/* loaded from: classes.dex */
public class UMStoreManager {

    /* renamed from: a */
    public static final int f3626a = 2049;

    /* renamed from: b */
    public static final int f3627b = 2050;

    /* renamed from: c */
    private static final int f3628c = 1000;

    /* renamed from: d */
    private static Context f3629d = null;

    /* renamed from: e */
    private static String f3630e = null;

    /* renamed from: f */
    private static final String f3631f = "umeng+";

    /* renamed from: g */
    private static final String f3632g = "ek__id";

    /* renamed from: h */
    private static final String f3633h = "ek_key";

    /* renamed from: i */
    private List<String> f3634i;

    /* renamed from: j */
    private List<Integer> f3635j;

    /* renamed from: k */
    private String f3636k;

    /* renamed from: l */
    private List<String> f3637l;

    /* compiled from: UMStoreManager.java */
    /* renamed from: com.umeng.analytics.pro.g$a */
    /* loaded from: classes.dex */
    public enum EnumC0631a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION,
        INSTANTSESSIONBEGIN
    }

    /* compiled from: UMStoreManager.java */
    /* renamed from: com.umeng.analytics.pro.g$b */
    /* loaded from: classes.dex */
    public static class C0632b {

        /* renamed from: a */
        private static final UMStoreManager f3645a = new UMStoreManager();

        private C0632b() {
        }
    }

    /* renamed from: a */
    public static UMStoreManager m11220a(Context context) {
        UMStoreManager gVar = C0632b.f3645a;
        if (f3629d == null && context != null) {
            f3629d = context.getApplicationContext();
            gVar.m11190k();
        }
        return gVar;
    }

    /* renamed from: k */
    private void m11190k() {
        synchronized (this) {
            m11189l();
            this.f3634i.clear();
            this.f3637l.clear();
            this.f3635j.clear();
        }
    }

    /* renamed from: l */
    private void m11189l() {
        try {
            if (TextUtils.isEmpty(f3630e)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(f3629d, f3632g);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(f3629d).getString(f3632g, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = DeviceConfig.getDBencryptID(f3629d);
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(f3629d, f3632g, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String substring = multiProcessSP.substring(1, 9);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < substring.length(); i++) {
                        char charAt = substring.charAt(i);
                        if (!Character.isDigit(charAt)) {
                            sb.append(charAt);
                        } else if (Integer.parseInt(Character.toString(charAt)) == 0) {
                            sb.append(0);
                        } else {
                            sb.append(10 - Integer.parseInt(Character.toString(charAt)));
                        }
                    }
                    f3630e = sb.toString();
                }
                if (!TextUtils.isEmpty(f3630e)) {
                    f3630e += new StringBuilder(f3630e).reverse().toString();
                    String multiProcessSP2 = UMUtils.getMultiProcessSP(f3629d, f3633h);
                    if (TextUtils.isEmpty(multiProcessSP2)) {
                        UMUtils.setMultiProcessSP(f3629d, f3633h, m11200c(f3631f));
                    } else if (!f3631f.equals(m11197d(multiProcessSP2))) {
                        m11202b(true, false);
                        m11209a(true, false);
                        m11193h();
                        m11192i();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m11208b() {
        this.f3637l.clear();
    }

    /* renamed from: c */
    public boolean m11201c() {
        return this.f3637l.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
        if (r0 == null) goto L15;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11198d() {
        /*
            r7 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            android.database.sqlite.SQLiteDatabase r0 = r1.m11234a()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            com.umeng.analytics.pro.q r1 = com.umeng.analytics.pro.SessionTracker.m11094a()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r1 = r1.m11083c()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            if (r2 == 0) goto L29
            r0.endTransaction()     // Catch: java.lang.Throwable -> L1f
        L1f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            return
        L29:
            r2 = 2
            java.lang.String r3 = ""
            java.lang.String r4 = "-1"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r4 = 0
        L33:
            if (r4 >= r2) goto L65
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r5.<init>()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r6 = "update __et set __i=\""
            r5.append(r6)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r5.append(r1)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r6 = "\" where "
            r5.append(r6)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r6 = "__i"
            r5.append(r6)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r6 = "=\""
            r5.append(r6)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r6 = r3[r4]     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r5.append(r6)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r6 = "\""
            r5.append(r6)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            r0.execSQL(r5)     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            int r4 = r4 + 1
            goto L33
        L65:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L69 android.database.sqlite.SQLiteDatabaseCorruptException -> L78
            goto L6b
        L69:
            if (r0 == 0) goto L6e
        L6b:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L6e
        L6e:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            goto L80
        L78:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L81
            com.umeng.analytics.pro.UMDBUtils.m11230a(r1)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L6e
            goto L6b
        L80:
            return
        L81:
            r1 = move-exception
            if (r0 == 0) goto L87
            r0.endTransaction()     // Catch: java.lang.Throwable -> L87
        L87:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11198d():void");
    }

    /* renamed from: e */
    public boolean m11196e() {
        return this.f3634i.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
        if (r2 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
        if (r2 != null) goto L52;
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject m11195f() {
        /*
            r7 = this;
            java.lang.String r0 = "__vc"
            java.lang.String r1 = "__av"
            java.util.List<java.lang.String> r2 = r7.f3637l
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            android.content.Context r2 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L98
            com.umeng.analytics.pro.e r2 = com.umeng.analytics.pro.UMDBManager.m11233a(r2)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L98
            android.database.sqlite.SQLiteDatabase r2 = r2.m11234a()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L98
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            r4.<init>()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r5 = "select *  from __is where __ii=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.util.List<java.lang.String> r5 = r7.f3637l     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            r6 = 0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r5 = "\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            android.database.Cursor r4 = r2.rawQuery(r4, r3)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            if (r4 == 0) goto L62
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            if (r5 == 0) goto L62
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            r5.<init>()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            int r3 = r4.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            java.lang.String r3 = r4.getString(r3)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            int r6 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            java.lang.String r6 = r4.getString(r6)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            r5.put(r1, r3)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            r5.put(r0, r6)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            r3 = r5
        L62:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            if (r4 == 0) goto L6a
            r4.close()
        L6a:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L6d
        L6d:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            goto La7
        L77:
            r5 = r3
        L78:
            r3 = r4
            goto L83
        L7a:
            r5 = r3
        L7b:
            r3 = r4
            goto L9a
        L7d:
            r5 = r3
            goto L83
        L7f:
            r5 = r3
            goto L9a
        L81:
            r2 = r3
            r5 = r2
        L83:
            if (r3 == 0) goto L88
            r3.close()
        L88:
            if (r2 == 0) goto L8d
        L8a:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L8d
        L8d:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            r3 = r5
            goto La7
        L98:
            r2 = r3
            r5 = r2
        L9a:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> La8
            com.umeng.analytics.pro.UMDBUtils.m11230a(r0)     // Catch: java.lang.Throwable -> La8
            if (r3 == 0) goto La4
            r3.close()
        La4:
            if (r2 == 0) goto L8d
            goto L8a
        La7:
            return r3
        La8:
            r0 = move-exception
            if (r3 == 0) goto Lae
            r3.close()
        Lae:
            if (r2 == 0) goto Lb3
            r2.endTransaction()     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)
            r1.m11232b()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11195f():org.json.JSONObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
        if (r2 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
        if (r2 != null) goto L52;
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject m11194g() {
        /*
            r7 = this;
            java.lang.String r0 = "__vc"
            java.lang.String r1 = "__av"
            java.util.List<java.lang.String> r2 = r7.f3634i
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            android.content.Context r2 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L98
            com.umeng.analytics.pro.e r2 = com.umeng.analytics.pro.UMDBManager.m11233a(r2)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L98
            android.database.sqlite.SQLiteDatabase r2 = r2.m11234a()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L98
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            r4.<init>()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r5 = "select *  from __sd where __ii=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.util.List<java.lang.String> r5 = r7.f3634i     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            r6 = 0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r5 = "\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            android.database.Cursor r4 = r2.rawQuery(r4, r3)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L7f
            if (r4 == 0) goto L62
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            if (r5 == 0) goto L62
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            r5.<init>()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            int r3 = r4.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            java.lang.String r3 = r4.getString(r3)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            int r6 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            java.lang.String r6 = r4.getString(r6)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            r5.put(r1, r3)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            r5.put(r0, r6)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteDatabaseCorruptException -> L7b
            r3 = r5
        L62:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteDatabaseCorruptException -> L7a
            if (r4 == 0) goto L6a
            r4.close()
        L6a:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L6d
        L6d:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            goto La7
        L77:
            r5 = r3
        L78:
            r3 = r4
            goto L83
        L7a:
            r5 = r3
        L7b:
            r3 = r4
            goto L9a
        L7d:
            r5 = r3
            goto L83
        L7f:
            r5 = r3
            goto L9a
        L81:
            r2 = r3
            r5 = r2
        L83:
            if (r3 == 0) goto L88
            r3.close()
        L88:
            if (r2 == 0) goto L8d
        L8a:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L8d
        L8d:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            r3 = r5
            goto La7
        L98:
            r2 = r3
            r5 = r2
        L9a:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> La8
            com.umeng.analytics.pro.UMDBUtils.m11230a(r0)     // Catch: java.lang.Throwable -> La8
            if (r3 == 0) goto La4
            r3.close()
        La4:
            if (r2 == 0) goto L8d
            goto L8a
        La7:
            return r3
        La8:
            r0 = move-exception
            if (r3 == 0) goto Lae
            r3.close()
        Lae:
            if (r2 == 0) goto Lb3
            r2.endTransaction()     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)
            r1.m11232b()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11194g():org.json.JSONObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        if (r0 == null) goto L12;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11193h() {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            android.database.sqlite.SQLiteDatabase r0 = r1.m11234a()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.util.List<java.lang.Integer> r1 = r4.f3635j     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            if (r1 <= 0) goto L3c
            r1 = 0
        L17:
            java.util.List<java.lang.Integer> r2 = r4.f3635j     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            if (r1 >= r2) goto L3c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r2.<init>()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r3 = "delete from __et where rowid="
            r2.append(r3)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.util.List<java.lang.Integer> r3 = r4.f3635j     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r2.append(r3)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r0.execSQL(r2)     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            int r1 = r1 + 1
            goto L17
        L3c:
            java.util.List<java.lang.Integer> r1 = r4.f3635j     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r1.clear()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L45 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            goto L47
        L45:
            if (r0 == 0) goto L4a
        L47:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L4a
        L4a:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            goto L5c
        L54:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L5d
            com.umeng.analytics.pro.UMDBUtils.m11230a(r1)     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L4a
            goto L47
        L5c:
            return
        L5d:
            r1 = move-exception
            if (r0 == 0) goto L63
            r0.endTransaction()     // Catch: java.lang.Throwable -> L63
        L63:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11193h():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
        if (r0 == null) goto L6;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11192i() {
        /*
            r2 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L17 android.database.sqlite.SQLiteDatabaseCorruptException -> L26
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L17 android.database.sqlite.SQLiteDatabaseCorruptException -> L26
            android.database.sqlite.SQLiteDatabase r0 = r1.m11234a()     // Catch: java.lang.Throwable -> L17 android.database.sqlite.SQLiteDatabaseCorruptException -> L26
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L17 android.database.sqlite.SQLiteDatabaseCorruptException -> L26
            java.lang.String r1 = "delete from __er"
            r0.execSQL(r1)     // Catch: java.lang.Throwable -> L17 android.database.sqlite.SQLiteDatabaseCorruptException -> L26
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L17 android.database.sqlite.SQLiteDatabaseCorruptException -> L26
            goto L19
        L17:
            if (r0 == 0) goto L1c
        L19:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L1c
        L1c:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            goto L2e
        L26:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L2f
            com.umeng.analytics.pro.UMDBUtils.m11230a(r1)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L1c
            goto L19
        L2e:
            return
        L2f:
            r1 = move-exception
            if (r0 == 0) goto L35
            r0.endTransaction()     // Catch: java.lang.Throwable -> L35
        L35:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11192i():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
        if (r1 == null) goto L9;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11191j() {
        /*
            r5 = this;
            java.lang.String r0 = "\""
            java.lang.String r1 = r5.f3636k
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            r2 = 0
            if (r1 != 0) goto L77
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L4e android.database.sqlite.SQLiteDatabaseCorruptException -> L5e
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L4e android.database.sqlite.SQLiteDatabaseCorruptException -> L5e
            android.database.sqlite.SQLiteDatabase r1 = r1.m11234a()     // Catch: java.lang.Throwable -> L4e android.database.sqlite.SQLiteDatabaseCorruptException -> L5e
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r3.<init>()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.String r4 = "delete from __er where __i=\""
            r3.append(r4)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.String r4 = r5.f3636k     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r3.append(r4)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r3.append(r0)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r1.execSQL(r3)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r3.<init>()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.String r4 = "delete from __et where __i=\""
            r3.append(r4)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.String r4 = r5.f3636k     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r3.append(r4)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r3.append(r0)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r1.execSQL(r0)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L5f
            goto L51
        L4e:
            r1 = r2
        L4f:
            if (r1 == 0) goto L54
        L51:
            r1.endTransaction()     // Catch: java.lang.Throwable -> L54
        L54:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            goto L77
        L5e:
            r1 = r2
        L5f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L67
            com.umeng.analytics.pro.UMDBUtils.m11230a(r0)     // Catch: java.lang.Throwable -> L67
            if (r1 == 0) goto L54
            goto L51
        L67:
            r0 = move-exception
            if (r1 == 0) goto L6d
            r1.endTransaction()     // Catch: java.lang.Throwable -> L6d
        L6d:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)
            r1.m11232b()
            throw r0
        L77:
            r5.f3636k = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11191j():void");
    }

    private UMStoreManager() {
        this.f3634i = new ArrayList();
        this.f3635j = new ArrayList();
        this.f3636k = null;
        this.f3637l = new ArrayList();
    }

    /* renamed from: b */
    private void m11206b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long longValue = ((Long) jSONObject.get("__e")).longValue();
            JSONObject optJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("__pp");
            String str2 = "";
            String c = (optJSONObject == null || optJSONObject.length() <= 0) ? str2 : m11200c(optJSONObject.toString());
            if (optJSONObject2 != null && optJSONObject2.length() > 0) {
                str2 = m11200c(optJSONObject2.toString());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("__ii", str);
            contentValues.put("__e", String.valueOf(longValue));
            contentValues.put("__sp", c);
            contentValues.put("__pp", str2);
            contentValues.put("__av", UMGlobalContext.getInstance().getAppVersion());
            contentValues.put("__vc", UMUtils.getAppVersionCode(f3629d));
            sQLiteDatabase.insert(UMDBConfig.C0619c.f3580a, null, contentValues);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m11199c(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        Cursor cursor;
        Cursor cursor2 = null;
        r1 = null;
        r1 = null;
        String str2 = null;
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(UMDBConfig.C0622d.C0623a.f3598e);
            if (optJSONObject != null) {
                cursor = sQLiteDatabase.rawQuery("select __d from __sd where __ii=\"" + str + "\"", null);
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        try {
                            str2 = m11197d(cursor.getString(cursor.getColumnIndex(UMDBConfig.C0622d.C0623a.f3598e)));
                        } catch (Throwable unused) {
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                cursor2.close();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else {
                cursor = null;
            }
            if (optJSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(str2)) {
                    jSONArray = new JSONArray(str2);
                }
                jSONArray.put(optJSONObject);
                String c = m11200c(jSONArray.toString());
                if (!TextUtils.isEmpty(c)) {
                    sQLiteDatabase.execSQL("update  __sd set __d=\"" + c + "\" where __ii=\"" + str + "\"");
                }
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(UMDBConfig.C0622d.C0623a.f3597d);
            if (optJSONObject2 != null) {
                String c2 = m11200c(optJSONObject2.toString());
                if (!TextUtils.isEmpty(c2)) {
                    sQLiteDatabase.execSQL("update  __sd set __c=\"" + c2 + "\" where __ii=\"" + str + "\"");
                }
            }
            long optLong = jSONObject.optLong(UMDBConfig.C0622d.C0623a.f3600g);
            sQLiteDatabase.execSQL("update  __sd set __f=\"" + String.valueOf(optLong) + "\" where __ii=\"" + str + "\"");
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m11221a() {
        this.f3634i.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
        if (r2 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ac, code lost:
        if (r2 == null) goto L23;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11214a(org.json.JSONArray r11) {
        /*
            r10 = this;
            java.lang.String r0 = "__t"
            java.lang.String r1 = "__i"
            r2 = 0
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteDatabaseCorruptException -> La7
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m11233a(r3)     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteDatabaseCorruptException -> La7
            android.database.sqlite.SQLiteDatabase r3 = r3.m11234a()     // Catch: java.lang.Throwable -> L98 android.database.sqlite.SQLiteDatabaseCorruptException -> La7
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L94 android.database.sqlite.SQLiteDatabaseCorruptException -> L96
            r4 = 0
        L13:
            int r5 = r11.length()     // Catch: java.lang.Throwable -> L94 android.database.sqlite.SQLiteDatabaseCorruptException -> L96
            if (r4 >= r5) goto L8d
            org.json.JSONObject r5 = r11.getJSONObject(r4)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r6.<init>()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r7 = r5.optString(r1)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r9 = "-1"
            if (r8 != 0) goto L34
            boolean r8 = r9.equals(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            if (r8 == 0) goto L43
        L34:
            com.umeng.analytics.pro.q r7 = com.umeng.analytics.pro.SessionTracker.m11094a()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r7 = r7.m11087b()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            if (r8 == 0) goto L43
            r7 = r9
        L43:
            r6.put(r1, r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r7 = "__e"
            java.lang.String r8 = "id"
            java.lang.String r8 = r5.optString(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            int r7 = r5.optInt(r0)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r6.put(r0, r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r7 = "__av"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.getAppVersionName(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r7 = "__vc"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.getAppVersionCode(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r5.remove(r1)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r5.remove(r0)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r7 = "__s"
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r5 = r10.m11200c(r5)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            r6.put(r7, r5)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
            java.lang.String r5 = "__et"
            r3.insert(r5, r2, r6)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L94
        L8a:
            int r4 = r4 + 1
            goto L13
        L8d:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L94 android.database.sqlite.SQLiteDatabaseCorruptException -> L96
            r3.endTransaction()     // Catch: java.lang.Throwable -> L9d
            goto L9d
        L94:
            r2 = r3
            goto L98
        L96:
            r2 = r3
            goto La7
        L98:
            if (r2 == 0) goto L9d
        L9a:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L9d
        L9d:
            android.content.Context r11 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r11 = com.umeng.analytics.pro.UMDBManager.m11233a(r11)
            r11.m11232b()
            goto Laf
        La7:
            android.content.Context r11 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> Lb0
            com.umeng.analytics.pro.UMDBUtils.m11230a(r11)     // Catch: java.lang.Throwable -> Lb0
            if (r2 == 0) goto L9d
            goto L9a
        Laf:
            return
        Lb0:
            r11 = move-exception
            if (r2 == 0) goto Lb6
            r2.endTransaction()     // Catch: java.lang.Throwable -> Lb6
        Lb6:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11214a(org.json.JSONArray):void");
    }

    /* renamed from: d */
    public String m11197d(String str) {
        try {
            return TextUtils.isEmpty(f3630e) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f3630e.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public JSONObject m11203b(boolean z) {
        JSONObject jSONObject = new JSONObject();
        m11204b(jSONObject, z);
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
        if (r1 != null) goto L48;
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x009c: IF  (r1 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:39:0x00a1, block:B:37:0x009c */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m11205b(org.json.JSONObject r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteDatabaseCorruptException -> L7c
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteDatabaseCorruptException -> L7c
            android.database.sqlite.SQLiteDatabase r1 = r1.m11234a()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteDatabaseCorruptException -> L7c
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            java.lang.String r2 = "select *  from __er"
            boolean r3 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            if (r3 != 0) goto L2c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            r2.<init>()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            java.lang.String r3 = "select *  from __er where __i=\""
            r2.append(r3)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            r2.append(r6)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            java.lang.String r6 = "\""
            r2.append(r6)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
        L2c:
            android.database.Cursor r0 = r1.rawQuery(r2, r0)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            if (r0 == 0) goto L65
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            r6.<init>()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
        L37:
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            if (r2 == 0) goto L5a
            java.lang.String r2 = "__a"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            if (r3 != 0) goto L37
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            java.lang.String r2 = r4.m11197d(r2)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            r6.put(r3)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            goto L37
        L5a:
            int r2 = r6.length()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            if (r2 <= 0) goto L65
            java.lang.String r2 = "error"
            r5.put(r2, r6)     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
        L65:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7d
            if (r0 == 0) goto L89
            r0.close()
            goto L89
        L6e:
            r1 = r0
        L6f:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L96
            com.umeng.analytics.pro.UMDBUtils.m11230a(r5)     // Catch: java.lang.Throwable -> L96
            if (r0 == 0) goto L79
            r0.close()
        L79:
            if (r1 == 0) goto L8c
            goto L89
        L7c:
            r1 = r0
        L7d:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L96
            com.umeng.analytics.pro.UMDBUtils.m11230a(r5)     // Catch: java.lang.Throwable -> L96
            if (r0 == 0) goto L87
            r0.close()
        L87:
            if (r1 == 0) goto L8c
        L89:
            r1.endTransaction()     // Catch: java.lang.Throwable -> L8c
        L8c:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m11233a(r5)
            r5.m11232b()
            return
        L96:
            r5 = move-exception
            if (r0 == 0) goto L9c
            r0.close()
        L9c:
            if (r1 == 0) goto La1
            r1.endTransaction()     // Catch: java.lang.Throwable -> La1
        La1:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.UMDBManager.m11233a(r6)
            r6.m11232b()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11205b(org.json.JSONObject, java.lang.String):void");
    }

    /* renamed from: c */
    public String m11200c(String str) {
        try {
            return TextUtils.isEmpty(f3630e) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f3630e.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0056, code lost:
        if (r0 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
        if (r0 == null) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m11218a(java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteDatabaseCorruptException -> L65
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteDatabaseCorruptException -> L65
            android.database.sqlite.SQLiteDatabase r1 = r1.m11234a()     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteDatabaseCorruptException -> L65
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r2.<init>()     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r3 = "__i"
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r5 = r4.m11200c(r6)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            if (r6 != 0) goto L4b
            java.lang.String r6 = "__a"
            r2.put(r6, r5)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r5 = "__t"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r5 = "__av"
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r6 = com.umeng.commonsdk.utils.UMUtils.getAppVersionName(r6)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r5 = "__vc"
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r6 = com.umeng.commonsdk.utils.UMUtils.getAppVersionCode(r6)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            java.lang.String r5 = "__er"
            r1.insert(r5, r0, r2)     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
        L4b:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L52 android.database.sqlite.SQLiteDatabaseCorruptException -> L54
            r1.endTransaction()     // Catch: java.lang.Throwable -> L5b
            goto L5b
        L52:
            r0 = r1
            goto L56
        L54:
            r0 = r1
            goto L65
        L56:
            if (r0 == 0) goto L5b
        L58:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L5b
        L5b:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m11233a(r5)
            r5.m11232b()
            goto L6d
        L65:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L6f
            com.umeng.analytics.pro.UMDBUtils.m11230a(r5)     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L5b
            goto L58
        L6d:
            r5 = 0
            return r5
        L6f:
            r5 = move-exception
            if (r0 == 0) goto L75
            r0.endTransaction()     // Catch: java.lang.Throwable -> L75
        L75:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.UMDBManager.m11233a(r6)
            r6.m11232b()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11218a(java.lang.String, java.lang.String, int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cc, code lost:
        if (r1 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00db, code lost:
        if (r1 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
        r1.endTransaction();
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [org.json.JSONObject] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m11204b(org.json.JSONObject r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11204b(org.json.JSONObject, boolean):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
        if (r2 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        if (r2 == null) goto L31;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m11215a(java.lang.String r7, org.json.JSONObject r8, com.umeng.analytics.pro.UMStoreManager.EnumC0631a r9) {
        /*
            r6 = this;
            java.lang.String r0 = "__e"
            r1 = 0
            if (r8 != 0) goto L6
            return r1
        L6:
            r2 = 0
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L85 android.database.sqlite.SQLiteDatabaseCorruptException -> L94
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m11233a(r3)     // Catch: java.lang.Throwable -> L85 android.database.sqlite.SQLiteDatabaseCorruptException -> L94
            android.database.sqlite.SQLiteDatabase r3 = r3.m11234a()     // Catch: java.lang.Throwable -> L85 android.database.sqlite.SQLiteDatabaseCorruptException -> L94
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            com.umeng.analytics.pro.g$a r4 = com.umeng.analytics.pro.UMStoreManager.EnumC0631a.BEGIN     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            if (r9 != r4) goto L4f
            java.lang.Object r8 = r8.opt(r0)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            long r8 = r8.longValue()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            r4.<init>()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r5 = "__ii"
            r4.put(r5, r7)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r7 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            r4.put(r0, r7)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r7 = "__av"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.getAppVersionName(r8)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r7 = "__vc"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.getAppVersionCode(r8)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            java.lang.String r7 = "__sd"
            r3.insert(r7, r2, r4)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            goto L7a
        L4f:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC0631a.INSTANTSESSIONBEGIN     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            if (r9 != r0) goto L57
            r6.m11206b(r7, r8, r3)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            goto L7a
        L57:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC0631a.END     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            if (r9 != r0) goto L5f
            r6.m11217a(r7, r8, r3)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            goto L7a
        L5f:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC0631a.PAGE     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            if (r9 != r0) goto L69
            java.lang.String r9 = "__a"
            r6.m11216a(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            goto L7a
        L69:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC0631a.AUTOPAGE     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            if (r9 != r0) goto L73
            java.lang.String r9 = "__b"
            r6.m11216a(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            goto L7a
        L73:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC0631a.NEWSESSION     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            if (r9 != r0) goto L7a
            r6.m11199c(r7, r8, r3)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
        L7a:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteDatabaseCorruptException -> L83
            r3.endTransaction()     // Catch: java.lang.Throwable -> L8a
            goto L8a
        L81:
            r2 = r3
            goto L85
        L83:
            r2 = r3
            goto L94
        L85:
            if (r2 == 0) goto L8a
        L87:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L8a
        L8a:
            android.content.Context r7 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r7 = com.umeng.analytics.pro.UMDBManager.m11233a(r7)
            r7.m11232b()
            goto L9c
        L94:
            android.content.Context r7 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L9d
            com.umeng.analytics.pro.UMDBUtils.m11230a(r7)     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L8a
            goto L87
        L9c:
            return r1
        L9d:
            r7 = move-exception
            if (r2 == 0) goto La3
            r2.endTransaction()     // Catch: java.lang.Throwable -> La3
        La3:
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r8 = com.umeng.analytics.pro.UMDBManager.m11233a(r8)
            r8.m11232b()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11215a(java.lang.String, org.json.JSONObject, com.umeng.analytics.pro.g$a):boolean");
    }

    /* renamed from: a */
    private void m11217a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long longValue = ((Long) jSONObject.opt(UMDBConfig.C0622d.C0623a.f3600g)).longValue();
            JSONObject optJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("__pp");
            String str2 = "";
            String c = (optJSONObject == null || optJSONObject.length() <= 0) ? str2 : m11200c(optJSONObject.toString());
            if (optJSONObject2 != null && optJSONObject2.length() > 0) {
                str2 = m11200c(optJSONObject2.toString());
            }
            sQLiteDatabase.execSQL("update __sd set __f=\"" + longValue + "\", __sp=\"" + c + "\", __pp=\"" + str2 + "\" where __ii=\"" + str + "\"");
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
        if (r0 == null) goto L16;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11202b(boolean r3, boolean r4) {
        /*
            r2 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            android.database.sqlite.SQLiteDatabase r0 = r1.m11234a()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            if (r4 == 0) goto L18
            if (r3 == 0) goto L4d
            java.lang.String r3 = "delete from __sd"
            r0.execSQL(r3)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            goto L4d
        L18:
            java.util.List<java.lang.String> r3 = r2.f3634i     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            if (r3 <= 0) goto L4d
            r3 = 0
        L21:
            java.util.List<java.lang.String> r4 = r2.f3634i     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            if (r3 >= r4) goto L4d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            r4.<init>()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            java.lang.String r1 = "delete from __sd where __ii=\""
            r4.append(r1)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            java.util.List<java.lang.String> r1 = r2.f3634i     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            r4.append(r1)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            java.lang.String r1 = "\""
            r4.append(r1)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            r0.execSQL(r4)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            int r3 = r3 + 1
            goto L21
        L4d:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L60
            goto L53
        L51:
            if (r0 == 0) goto L56
        L53:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L56
        L56:
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m11233a(r3)
            r3.m11232b()
            goto L68
        L60:
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L69
            com.umeng.analytics.pro.UMDBUtils.m11230a(r3)     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L56
            goto L53
        L68:
            return
        L69:
            r3 = move-exception
            if (r0 == 0) goto L6f
            r0.endTransaction()     // Catch: java.lang.Throwable -> L6f
        L6f:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r4 = com.umeng.analytics.pro.UMDBManager.m11233a(r4)
            r4.m11232b()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11202b(boolean, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
        if (r3 != null) goto L22;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m11219a(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "select __f from __sd where __ii=\""
            java.lang.String r1 = "\""
            java.lang.String r5 = tencent.p583s1.outline.m3661E(r0, r5, r1)
            r0 = 0
            r1 = 0
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L49
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m11233a(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L49
            android.database.sqlite.SQLiteDatabase r3 = r3.m11234a()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L49
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L4a
            android.database.Cursor r0 = r3.rawQuery(r5, r0)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L4a
            if (r0 == 0) goto L2b
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L4a
            java.lang.String r5 = "__f"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L4a
            long r1 = r0.getLong(r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L4a
        L2b:
            if (r0 == 0) goto L51
            r0.close()     // Catch: java.lang.Exception -> L54
            goto L51
        L31:
            r5 = move-exception
            goto L35
        L33:
            r5 = move-exception
            r3 = r0
        L35:
            if (r0 == 0) goto L3a
            r0.close()     // Catch: java.lang.Exception -> L3f
        L3a:
            if (r3 == 0) goto L3f
            r3.endTransaction()     // Catch: java.lang.Exception -> L3f
        L3f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            throw r5
        L49:
            r3 = r0
        L4a:
            if (r0 == 0) goto L4f
            r0.close()     // Catch: java.lang.Exception -> L54
        L4f:
            if (r3 == 0) goto L54
        L51:
            r3.endTransaction()     // Catch: java.lang.Exception -> L54
        L54:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m11233a(r5)
            r5.m11232b()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11219a(java.lang.String):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (r0 == null) goto L9;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11207b(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            android.database.sqlite.SQLiteDatabase r0 = r1.m11234a()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            if (r1 != 0) goto L2d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            r1.<init>()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            java.lang.String r2 = "delete from __is where __ii=\""
            r1.append(r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            r1.append(r4)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            java.lang.String r4 = "\""
            r1.append(r4)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            r0.execSQL(r4)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
        L2d:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteDatabaseCorruptException -> L40
            goto L33
        L31:
            if (r0 == 0) goto L36
        L33:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L36
        L36:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r4 = com.umeng.analytics.pro.UMDBManager.m11233a(r4)
            r4.m11232b()
            goto L48
        L40:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L49
            com.umeng.analytics.pro.UMDBUtils.m11230a(r4)     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L36
            goto L33
        L48:
            return
        L49:
            r4 = move-exception
            if (r0 == 0) goto L4f
            r0.endTransaction()     // Catch: java.lang.Throwable -> L4f
        L4f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m11233a(r0)
            r0.m11232b()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11207b(java.lang.String):void");
    }

    /* renamed from: a */
    private void m11216a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) {
        JSONArray jSONArray;
        Cursor cursor = null;
        r5 = null;
        String str3 = null;
        try {
            if ("__a".equals(str2)) {
                jSONArray = jSONObject.optJSONArray("__a");
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
            } else if (UMDBConfig.C0622d.C0623a.f3596c.equals(str2)) {
                jSONArray = jSONObject.optJSONArray(UMDBConfig.C0622d.C0623a.f3596c);
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
            } else {
                jSONArray = null;
            }
            Cursor rawQuery = sQLiteDatabase.rawQuery("select " + str2 + " from " + UMDBConfig.C0622d.f3593a + " where __ii=\"" + str + "\"", null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    try {
                        str3 = m11197d(rawQuery.getString(rawQuery.getColumnIndex(str2)));
                    } catch (Throwable unused) {
                        cursor = rawQuery;
                        if (cursor != null) {
                            cursor.close();
                            return;
                        }
                        return;
                    }
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            if (!TextUtils.isEmpty(str3)) {
                jSONArray2 = new JSONArray(str3);
            }
            if (jSONArray2.length() <= 1000) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        if (jSONObject2 != null) {
                            jSONArray2.put(jSONObject2);
                        }
                    } catch (JSONException unused2) {
                    }
                }
                String c = m11200c(jSONArray2.toString());
                if (!TextUtils.isEmpty(c)) {
                    sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + c + "\" where __ii=\"" + str + "\"");
                }
                if (rawQuery != null) {
                    rawQuery.close();
                }
            } else if (rawQuery != null) {
                rawQuery.close();
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: a */
    public JSONObject m11211a(boolean z) {
        m11221a();
        this.f3635j.clear();
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            m11212a(jSONObject, z);
            m11205b(jSONObject, (String) null);
            m11213a(jSONObject, (String) null);
        } else {
            String a = m11212a(jSONObject, z);
            if (!TextUtils.isEmpty(a)) {
                m11205b(jSONObject, a);
                m11213a(jSONObject, a);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0185, code lost:
        if (r1 != null) goto L88;
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x019a: IF  (r1 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:81:0x019f, block:B:79:0x019a */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m11213a(org.json.JSONObject r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11213a(org.json.JSONObject, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0197, code lost:
        if (r2 != null) goto L84;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x01ac: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:72:0x01b1, block:B:70:0x01ac */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x01a7: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:70:0x01ac, block:B:68:0x01a7 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m11212a(org.json.JSONObject r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11212a(org.json.JSONObject, boolean):java.lang.String");
    }

    /* renamed from: a */
    public void m11209a(boolean z, boolean z2) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = UMDBManager.m11233a(f3629d).m11234a();
                sQLiteDatabase.beginTransaction();
                if (!z2) {
                    int size = this.f3637l.size();
                    int i = 0;
                    if (size > 0) {
                        int i2 = 0;
                        while (i < size) {
                            String str = this.f3637l.get(i);
                            if (str == null) {
                                i2 = 1;
                            }
                            sQLiteDatabase.execSQL("delete from __is where __ii=\"" + str + "\"");
                            i++;
                        }
                        i = i2;
                    }
                    if (i != 0) {
                        sQLiteDatabase.execSQL("delete from __is where __ii is null");
                    }
                } else if (z) {
                    sQLiteDatabase.execSQL("delete from __is");
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (SQLiteDatabaseCorruptException unused) {
                UMDBUtils.m11230a(f3629d);
            }
        } finally {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused2) {
                }
            }
            UMDBManager.m11233a(f3629d).m11232b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0078, code lost:
        if (r0 == null) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11210a(boolean r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r4 = "\""
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m11233a(r1)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            android.database.sqlite.SQLiteDatabase r0 = r1.m11234a()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            if (r1 != 0) goto L60
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.<init>()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.String r2 = "delete from __er where __i=\""
            r1.append(r2)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.append(r5)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.append(r4)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r0.execSQL(r1)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.<init>()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.String r2 = "delete from __et where __i=\""
            r1.append(r2)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.append(r5)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.append(r4)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r0.execSQL(r1)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.util.List<java.lang.Integer> r1 = r3.f3635j     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.clear()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.<init>()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.String r2 = "delete from __sd where __ii=\""
            r1.append(r2)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.append(r5)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r1.append(r4)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            r0.execSQL(r4)     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
        L60:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L64 android.database.sqlite.SQLiteDatabaseCorruptException -> L73
            goto L66
        L64:
            if (r0 == 0) goto L69
        L66:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L69
        L69:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r4 = com.umeng.analytics.pro.UMDBManager.m11233a(r4)
            r4.m11232b()
            goto L7b
        L73:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f3629d     // Catch: java.lang.Throwable -> L7c
            com.umeng.analytics.pro.UMDBUtils.m11230a(r4)     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L69
            goto L66
        L7b:
            return
        L7c:
            r4 = move-exception
            if (r0 == 0) goto L82
            r0.endTransaction()     // Catch: java.lang.Throwable -> L82
        L82:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f3629d
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m11233a(r5)
            r5.m11232b()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m11210a(boolean, java.lang.String):void");
    }
}
