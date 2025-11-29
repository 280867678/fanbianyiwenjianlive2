package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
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
/* loaded from: classes2.dex */
public class UMStoreManager {

    /* renamed from: a */
    public static Context f34088a;

    /* renamed from: b */
    public static String f34089b;

    /* renamed from: c */
    public List<String> f34090c;

    /* renamed from: d */
    public List<Integer> f34091d;

    /* renamed from: e */
    public String f34092e;

    /* renamed from: f */
    public List<String> f34093f;

    /* compiled from: UMStoreManager.java */
    /* renamed from: com.umeng.analytics.pro.g$a */
    /* loaded from: classes2.dex */
    public enum EnumC4966a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION,
        INSTANTSESSIONBEGIN
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UMStoreManager.java */
    /* renamed from: com.umeng.analytics.pro.g$b */
    /* loaded from: classes2.dex */
    public static class C4967b {

        /* renamed from: a */
        public static final UMStoreManager f34101a = new UMStoreManager();
    }

    /* renamed from: a */
    public static UMStoreManager m7337a(Context context) {
        UMStoreManager gVar = C4967b.f34101a;
        if (f34088a == null && context != null) {
            f34088a = context.getApplicationContext();
            gVar.m7309j();
        }
        return gVar;
    }

    /* renamed from: b */
    public void m7326b() {
        this.f34093f.clear();
    }

    /* renamed from: c */
    public boolean m7319c() {
        return this.f34093f.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
        if (r0 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
        if (r0 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0083, code lost:
        if (r0 == null) goto L18;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7316d() {
        /*
            r6 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            android.database.sqlite.SQLiteDatabase r0 = r1.m7347a()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            com.umeng.analytics.pro.q r1 = com.umeng.analytics.pro.SessionTracker.m7229a()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r1 = r1.m7218c()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            if (r2 == 0) goto L2b
            if (r0 == 0) goto L21
            r0.endTransaction()     // Catch: java.lang.Throwable -> L21
        L21:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            return
        L2b:
            java.lang.String r2 = ""
            java.lang.String r3 = "-1"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r3 = 0
        L34:
            int r4 = r2.length     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            if (r3 >= r4) goto L67
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r4.<init>()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r5 = "update __et set __i=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r4.append(r1)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r5 = "\" where "
            r4.append(r5)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r5 = "__i"
            r4.append(r5)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r5 = "=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r5 = r2[r3]     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r4.append(r5)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r5 = "\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            r0.execSQL(r4)     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            int r3 = r3 + 1
            goto L34
        L67:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L6d java.lang.Throwable -> L6f android.database.sqlite.SQLiteDatabaseCorruptException -> L7e
            if (r0 == 0) goto L74
            goto L71
        L6d:
            r1 = move-exception
            goto L87
        L6f:
            if (r0 == 0) goto L74
        L71:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L74
        L74:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            goto L86
        L7e:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L6d
            com.umeng.analytics.pro.UMDBUtils.m7343a(r1)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L74
            goto L71
        L86:
            return
        L87:
            if (r0 == 0) goto L8c
            r0.endTransaction()     // Catch: java.lang.Throwable -> L8c
        L8c:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7316d():void");
    }

    /* renamed from: e */
    public boolean m7314e() {
        return this.f34090c.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
        if (r2 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
        if (r2 != null) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [org.json.JSONObject] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject m7313f() {
        /*
            r7 = this;
            java.lang.String r0 = "__vc"
            java.lang.String r1 = "__av"
            java.util.List<java.lang.String> r2 = r7.f34093f
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            android.content.Context r2 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L87 java.lang.Throwable -> L8a android.database.sqlite.SQLiteDatabaseCorruptException -> La0
            com.umeng.analytics.pro.e r2 = com.umeng.analytics.pro.UMDBManager.m7346a(r2)     // Catch: java.lang.Throwable -> L87 java.lang.Throwable -> L8a android.database.sqlite.SQLiteDatabaseCorruptException -> La0
            android.database.sqlite.SQLiteDatabase r2 = r2.m7347a()     // Catch: java.lang.Throwable -> L87 java.lang.Throwable -> L8a android.database.sqlite.SQLiteDatabaseCorruptException -> La0
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            r4.<init>()     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r5 = "select *  from __is where __ii=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.util.List<java.lang.String> r5 = r7.f34093f     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            r6 = 0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            r4.append(r5)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r5 = "\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            android.database.Cursor r4 = r2.rawQuery(r4, r3)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            if (r4 == 0) goto L62
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            if (r5 == 0) goto L62
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            r5.<init>()     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            int r3 = r4.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            java.lang.String r3 = r4.getString(r3)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            int r6 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            java.lang.String r6 = r4.getString(r6)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r5.put(r1, r3)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r5.put(r0, r6)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r3 = r5
        L62:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            if (r4 == 0) goto L6a
            r4.close()
        L6a:
            if (r2 == 0) goto L6f
            r2.endTransaction()     // Catch: java.lang.Throwable -> L6f
        L6f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            r5 = r3
            goto Laf
        L7a:
            r0 = move-exception
            r3 = r4
            goto Lb1
        L7d:
            r5 = r3
        L7e:
            r3 = r4
            goto L8c
        L80:
            r5 = r3
        L81:
            r3 = r4
            goto La2
        L83:
            r5 = r3
            goto L8c
        L85:
            r5 = r3
            goto La2
        L87:
            r0 = move-exception
            r2 = r3
            goto Lb1
        L8a:
            r2 = r3
            r5 = r2
        L8c:
            if (r3 == 0) goto L91
            r3.close()
        L91:
            if (r2 == 0) goto L96
        L93:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L96
        L96:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            goto Laf
        La0:
            r2 = r3
            r5 = r2
        La2:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> Lb0
            com.umeng.analytics.pro.UMDBUtils.m7343a(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r3 == 0) goto Lac
            r3.close()
        Lac:
            if (r2 == 0) goto L96
            goto L93
        Laf:
            return r5
        Lb0:
            r0 = move-exception
        Lb1:
            if (r3 == 0) goto Lb6
            r3.close()
        Lb6:
            if (r2 == 0) goto Lbb
            r2.endTransaction()     // Catch: java.lang.Throwable -> Lbb
        Lbb:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)
            r1.m7345b()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7313f():org.json.JSONObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
        if (r2 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0093, code lost:
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
        if (r2 != null) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [org.json.JSONObject] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject m7312g() {
        /*
            r7 = this;
            java.lang.String r0 = "__vc"
            java.lang.String r1 = "__av"
            java.util.List<java.lang.String> r2 = r7.f34090c
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r2 == 0) goto Le
            return r3
        Le:
            android.content.Context r2 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L87 java.lang.Throwable -> L8a android.database.sqlite.SQLiteDatabaseCorruptException -> La0
            com.umeng.analytics.pro.e r2 = com.umeng.analytics.pro.UMDBManager.m7346a(r2)     // Catch: java.lang.Throwable -> L87 java.lang.Throwable -> L8a android.database.sqlite.SQLiteDatabaseCorruptException -> La0
            android.database.sqlite.SQLiteDatabase r2 = r2.m7347a()     // Catch: java.lang.Throwable -> L87 java.lang.Throwable -> L8a android.database.sqlite.SQLiteDatabaseCorruptException -> La0
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            r4.<init>()     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r5 = "select *  from __sd where __ii=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.util.List<java.lang.String> r5 = r7.f34090c     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            r6 = 0
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            r4.append(r5)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r5 = "\""
            r4.append(r5)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            android.database.Cursor r4 = r2.rawQuery(r4, r3)     // Catch: java.lang.Throwable -> L83 android.database.sqlite.SQLiteDatabaseCorruptException -> L85 java.lang.Throwable -> Lb0
            if (r4 == 0) goto L62
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            if (r5 == 0) goto L62
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            r5.<init>()     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            int r3 = r4.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            java.lang.String r3 = r4.getString(r3)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            int r6 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            java.lang.String r6 = r4.getString(r6)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r5.put(r1, r3)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r5.put(r0, r6)     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7e android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r3 = r5
        L62:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L7a java.lang.Throwable -> L7d android.database.sqlite.SQLiteDatabaseCorruptException -> L80
            if (r4 == 0) goto L6a
            r4.close()
        L6a:
            if (r2 == 0) goto L6f
            r2.endTransaction()     // Catch: java.lang.Throwable -> L6f
        L6f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            r5 = r3
            goto Laf
        L7a:
            r0 = move-exception
            r3 = r4
            goto Lb1
        L7d:
            r5 = r3
        L7e:
            r3 = r4
            goto L8c
        L80:
            r5 = r3
        L81:
            r3 = r4
            goto La2
        L83:
            r5 = r3
            goto L8c
        L85:
            r5 = r3
            goto La2
        L87:
            r0 = move-exception
            r2 = r3
            goto Lb1
        L8a:
            r2 = r3
            r5 = r2
        L8c:
            if (r3 == 0) goto L91
            r3.close()
        L91:
            if (r2 == 0) goto L96
        L93:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L96
        L96:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            goto Laf
        La0:
            r2 = r3
            r5 = r2
        La2:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> Lb0
            com.umeng.analytics.pro.UMDBUtils.m7343a(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r3 == 0) goto Lac
            r3.close()
        Lac:
            if (r2 == 0) goto L96
            goto L93
        Laf:
            return r5
        Lb0:
            r0 = move-exception
        Lb1:
            if (r3 == 0) goto Lb6
            r3.close()
        Lb6:
            if (r2 == 0) goto Lbb
            r2.endTransaction()     // Catch: java.lang.Throwable -> Lbb
        Lbb:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)
            r1.m7345b()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7312g():org.json.JSONObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
        if (r0 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
        if (r0 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        if (r0 == null) goto L14;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7311h() {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            android.database.sqlite.SQLiteDatabase r0 = r1.m7347a()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            java.util.List<java.lang.Integer> r1 = r4.f34091d     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            if (r1 <= 0) goto L3c
            r1 = 0
        L17:
            java.util.List<java.lang.Integer> r2 = r4.f34091d     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            if (r1 >= r2) goto L3c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            java.lang.String r3 = "delete from __et where rowid="
            r2.append(r3)     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            java.util.List<java.lang.Integer> r3 = r4.f34091d     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            r2.append(r3)     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            r0.execSQL(r2)     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            int r1 = r1 + 1
            goto L17
        L3c:
            java.util.List<java.lang.Integer> r1 = r4.f34091d     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            r1.clear()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L47 java.lang.Throwable -> L49 android.database.sqlite.SQLiteDatabaseCorruptException -> L58
            if (r0 == 0) goto L4e
            goto L4b
        L47:
            r1 = move-exception
            goto L61
        L49:
            if (r0 == 0) goto L4e
        L4b:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L4e
        L4e:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            goto L60
        L58:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L47
            com.umeng.analytics.pro.UMDBUtils.m7343a(r1)     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L4e
            goto L4b
        L60:
            return
        L61:
            if (r0 == 0) goto L66
            r0.endTransaction()     // Catch: java.lang.Throwable -> L66
        L66:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7311h():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
        if (r0 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r0 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
        r0.endTransaction();
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7310i() {
        /*
            r2 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L19 java.lang.Throwable -> L1b android.database.sqlite.SQLiteDatabaseCorruptException -> L2a
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L19 java.lang.Throwable -> L1b android.database.sqlite.SQLiteDatabaseCorruptException -> L2a
            android.database.sqlite.SQLiteDatabase r0 = r1.m7347a()     // Catch: java.lang.Throwable -> L19 java.lang.Throwable -> L1b android.database.sqlite.SQLiteDatabaseCorruptException -> L2a
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L19 java.lang.Throwable -> L1b android.database.sqlite.SQLiteDatabaseCorruptException -> L2a
            java.lang.String r1 = "delete from __er"
            r0.execSQL(r1)     // Catch: java.lang.Throwable -> L19 java.lang.Throwable -> L1b android.database.sqlite.SQLiteDatabaseCorruptException -> L2a
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L19 java.lang.Throwable -> L1b android.database.sqlite.SQLiteDatabaseCorruptException -> L2a
            if (r0 == 0) goto L20
            goto L1d
        L19:
            r1 = move-exception
            goto L33
        L1b:
            if (r0 == 0) goto L20
        L1d:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L20
        L20:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            goto L32
        L2a:
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L19
            com.umeng.analytics.pro.UMDBUtils.m7343a(r1)     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L20
            goto L1d
        L32:
            return
        L33:
            if (r0 == 0) goto L38
            r0.endTransaction()     // Catch: java.lang.Throwable -> L38
        L38:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7310i():void");
    }

    /* renamed from: j */
    public final void m7309j() {
        synchronized (this) {
            m7308k();
            this.f34090c.clear();
            this.f34093f.clear();
            this.f34091d.clear();
        }
    }

    /* renamed from: k */
    public final void m7308k() {
        try {
            if (TextUtils.isEmpty(f34089b)) {
                String b = UMUtils.m6326b(f34088a, "ek__id");
                if (TextUtils.isEmpty(b)) {
                    b = PreferenceWrapper.m6519a(f34088a).getString("ek__id", null);
                    if (TextUtils.isEmpty(b)) {
                        b = DeviceConfig.m6663h(f34088a);
                    }
                    if (!TextUtils.isEmpty(b)) {
                        UMUtils.m6329a(f34088a, "ek__id", b);
                    }
                }
                if (!TextUtils.isEmpty(b)) {
                    String substring = b.substring(1, 9);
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
                    f34089b = sb.toString();
                }
                if (!TextUtils.isEmpty(f34089b)) {
                    f34089b += new StringBuilder(f34089b).reverse().toString();
                    String b2 = UMUtils.m6326b(f34088a, "ek_key");
                    if (TextUtils.isEmpty(b2)) {
                        UMUtils.m6329a(f34088a, "ek_key", m7318c("umeng+"));
                    } else if (!"umeng+".equals(m7315d(b2))) {
                        m7320b(true, false);
                        m7327a(true, false);
                        m7311h();
                        m7310i();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public UMStoreManager() {
        this.f34090c = new ArrayList();
        this.f34091d = new ArrayList();
        this.f34092e = null;
        this.f34093f = new ArrayList();
    }

    /* renamed from: b */
    public final void m7324b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long longValue = ((Long) jSONObject.get("__e")).longValue();
            JSONObject optJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("__pp");
            String str2 = "";
            String c = (optJSONObject == null || optJSONObject.length() <= 0) ? str2 : m7318c(optJSONObject.toString());
            if (optJSONObject2 != null && optJSONObject2.length() > 0) {
                str2 = m7318c(optJSONObject2.toString());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("__ii", str);
            contentValues.put("__e", String.valueOf(longValue));
            contentValues.put("__sp", c);
            contentValues.put("__pp", str2);
            contentValues.put("__av", UMGlobalContext.m6794b().m6797a());
            contentValues.put("__vc", UMUtils.m6331a(f34088a));
            sQLiteDatabase.insert("__is", null, contentValues);
        } catch (Throwable unused) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:27:0x00ee
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: c */
    public final void m7317c(java.lang.String r10, org.json.JSONObject r11, android.database.sqlite.SQLiteDatabase r12) {
        /*
            r9 = this;
            java.lang.String r0 = "__d"
            r1 = 0
            org.json.JSONObject r2 = r11.optJSONObject(r0)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r3 = "\""
            if (r2 == 0) goto L38
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf5
            r4.<init>()     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r5 = "select __d from __sd where __ii=\""
            r4.append(r5)     // Catch: java.lang.Throwable -> Lf5
            r4.append(r10)     // Catch: java.lang.Throwable -> Lf5
            r4.append(r3)     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lf5
            android.database.Cursor r4 = r12.rawQuery(r4, r1)     // Catch: java.lang.Throwable -> Lf5
            if (r4 == 0) goto L39
        L25:
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> Lf0
            if (r5 == 0) goto L39
            int r1 = r4.getColumnIndex(r0)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r4.getString(r1)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r9.m7315d(r1)     // Catch: java.lang.Throwable -> Lf0
            goto L25
        L38:
            r4 = r1
        L39:
            java.lang.String r0 = "=\""
            java.lang.String r5 = "__ii"
            java.lang.String r6 = "\" where "
            if (r2 == 0) goto L85
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Lf0
            r7.<init>()     // Catch: java.lang.Throwable -> Lf0
            boolean r8 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lf0
            if (r8 != 0) goto L51
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Lf0
            r7.<init>(r1)     // Catch: java.lang.Throwable -> Lf0
        L51:
            r7.put(r2)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r9.m7318c(r1)     // Catch: java.lang.Throwable -> Lf0
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lf0
            if (r2 != 0) goto L85
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf0
            r2.<init>()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r7 = "update  __sd set __d=\""
            r2.append(r7)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r1)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r6)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r5)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r0)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r10)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r3)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> Lf0
            r12.execSQL(r1)     // Catch: java.lang.Throwable -> Lf0
        L85:
            java.lang.String r1 = "__c"
            org.json.JSONObject r1 = r11.optJSONObject(r1)     // Catch: java.lang.Throwable -> Lf0
            if (r1 == 0) goto Lbe
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r9.m7318c(r1)     // Catch: java.lang.Throwable -> Lf0
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lf0
            if (r2 != 0) goto Lbe
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf0
            r2.<init>()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r7 = "update  __sd set __c=\""
            r2.append(r7)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r1)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r6)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r5)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r0)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r10)     // Catch: java.lang.Throwable -> Lf0
            r2.append(r3)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> Lf0
            r12.execSQL(r1)     // Catch: java.lang.Throwable -> Lf0
        Lbe:
            java.lang.String r1 = "__f"
            long r1 = r11.optLong(r1)     // Catch: java.lang.Throwable -> Lf0
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf0
            r11.<init>()     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r7 = "update  __sd set __f=\""
            r11.append(r7)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lf0
            r11.append(r1)     // Catch: java.lang.Throwable -> Lf0
            r11.append(r6)     // Catch: java.lang.Throwable -> Lf0
            r11.append(r5)     // Catch: java.lang.Throwable -> Lf0
            r11.append(r0)     // Catch: java.lang.Throwable -> Lf0
            r11.append(r10)     // Catch: java.lang.Throwable -> Lf0
            r11.append(r3)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> Lf0
            r12.execSQL(r10)     // Catch: java.lang.Throwable -> Lf0
            if (r4 == 0) goto L102
            goto Lff
        Lee:
            r10 = move-exception
            goto Lf7
        Lf0:
            goto Lfd
        Lf2:
            r10 = move-exception
            r4 = r1
            goto Lf7
        Lf5:
            r4 = r1
            goto Lfd
        Lf7:
            if (r4 == 0) goto Lfc
            r4.close()
        Lfc:
            throw r10
        Lfd:
            if (r4 == 0) goto L102
        Lff:
            r4.close()
        L102:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7317c(java.lang.String, org.json.JSONObject, android.database.sqlite.SQLiteDatabase):void");
    }

    /* renamed from: a */
    public void m7338a() {
        this.f34090c.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0090, code lost:
        if (r3 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
        if (r3 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009d, code lost:
        r3.endTransaction();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7331a(org.json.JSONArray r11) {
        /*
            r10 = this;
            java.lang.String r0 = "__t"
            java.lang.String r1 = "__i"
            r2 = 0
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L97 java.lang.Throwable -> L9a android.database.sqlite.SQLiteDatabaseCorruptException -> Laa
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m7346a(r3)     // Catch: java.lang.Throwable -> L97 java.lang.Throwable -> L9a android.database.sqlite.SQLiteDatabaseCorruptException -> Laa
            android.database.sqlite.SQLiteDatabase r3 = r3.m7347a()     // Catch: java.lang.Throwable -> L97 java.lang.Throwable -> L9a android.database.sqlite.SQLiteDatabaseCorruptException -> Laa
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L93 android.database.sqlite.SQLiteDatabaseCorruptException -> L95 java.lang.Throwable -> L9b
            r4 = 0
        L13:
            int r5 = r11.length()     // Catch: java.lang.Throwable -> L93 android.database.sqlite.SQLiteDatabaseCorruptException -> L95 java.lang.Throwable -> L9b
            if (r4 >= r5) goto L8d
            org.json.JSONObject r5 = r11.getJSONObject(r4)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r6.<init>()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r7 = r5.optString(r1)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r9 = "-1"
            if (r8 != 0) goto L34
            boolean r8 = r9.equals(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            if (r8 == 0) goto L43
        L34:
            com.umeng.analytics.pro.q r7 = com.umeng.analytics.pro.SessionTracker.m7229a()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r7 = r7.m7222b()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            if (r8 == 0) goto L43
            r7 = r9
        L43:
            r6.put(r1, r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r7 = "__e"
            java.lang.String r8 = "id"
            java.lang.String r8 = r5.optString(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            int r7 = r5.optInt(r0)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r6.put(r0, r7)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r7 = "__av"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.m6327b(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r7 = "__vc"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.m6331a(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r6.put(r7, r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r5.remove(r1)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r5.remove(r0)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r7 = "__s"
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r5 = r10.m7318c(r5)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            r6.put(r7, r5)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
            java.lang.String r5 = "__et"
            r3.insert(r5, r2, r6)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> L93 java.lang.Throwable -> L9b
        L8a:
            int r4 = r4 + 1
            goto L13
        L8d:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L93 android.database.sqlite.SQLiteDatabaseCorruptException -> L95 java.lang.Throwable -> L9b
            if (r3 == 0) goto La0
            goto L9d
        L93:
            r11 = move-exception
            goto Lb6
        L95:
            r2 = r3
            goto Laa
        L97:
            r11 = move-exception
            r3 = r2
            goto Lb6
        L9a:
            r3 = r2
        L9b:
            if (r3 == 0) goto La0
        L9d:
            r3.endTransaction()     // Catch: java.lang.Throwable -> La0
        La0:
            android.content.Context r11 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r11 = com.umeng.analytics.pro.UMDBManager.m7346a(r11)
            r11.m7345b()
            goto Lb5
        Laa:
            android.content.Context r11 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L97
            com.umeng.analytics.pro.UMDBUtils.m7343a(r11)     // Catch: java.lang.Throwable -> L97
            if (r2 == 0) goto La0
            r2.endTransaction()     // Catch: java.lang.Throwable -> La0
            goto La0
        Lb5:
            return
        Lb6:
            if (r3 == 0) goto Lbb
            r3.endTransaction()     // Catch: java.lang.Throwable -> Lbb
        Lbb:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7331a(org.json.JSONArray):void");
    }

    /* renamed from: d */
    public String m7315d(String str) {
        try {
            return TextUtils.isEmpty(f34089b) ? str : new String(DataHelper.m6695a(Base64.decode(str.getBytes(), 0), f34089b.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public JSONObject m7321b(boolean z) {
        JSONObject jSONObject = new JSONObject();
        m7322b(jSONObject, z);
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        if (r1 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007e, code lost:
        if (r1 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        if (r1 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
        r1.endTransaction();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7323b(org.json.JSONObject r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L70 java.lang.Throwable -> L73 android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L70 java.lang.Throwable -> L73 android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            android.database.sqlite.SQLiteDatabase r1 = r1.m7347a()     // Catch: java.lang.Throwable -> L70 java.lang.Throwable -> L73 android.database.sqlite.SQLiteDatabaseCorruptException -> L81
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            java.lang.String r2 = "select *  from __er"
            boolean r3 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            if (r3 != 0) goto L2c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            r2.<init>()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            java.lang.String r3 = "select *  from __er where __i=\""
            r2.append(r3)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            r2.append(r6)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            java.lang.String r6 = "\""
            r2.append(r6)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
        L2c:
            android.database.Cursor r0 = r1.rawQuery(r2, r0)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            if (r0 == 0) goto L65
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            r6.<init>()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
        L37:
            boolean r2 = r0.moveToNext()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            if (r2 == 0) goto L5a
            java.lang.String r2 = "__a"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            if (r3 != 0) goto L37
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            java.lang.String r2 = r4.m7315d(r2)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            r6.put(r3)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            goto L37
        L5a:
            int r2 = r6.length()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            if (r2 <= 0) goto L65
            java.lang.String r2 = "error"
            r5.put(r2, r6)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
        L65:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L9b
            if (r0 == 0) goto L6d
            r0.close()
        L6d:
            if (r1 == 0) goto L91
            goto L8e
        L70:
            r5 = move-exception
            r1 = r0
            goto L9c
        L73:
            r1 = r0
        L74:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L9b
            com.umeng.analytics.pro.UMDBUtils.m7343a(r5)     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L7e
            r0.close()
        L7e:
            if (r1 == 0) goto L91
            goto L8e
        L81:
            r1 = r0
        L82:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L9b
            com.umeng.analytics.pro.UMDBUtils.m7343a(r5)     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L8c
            r0.close()
        L8c:
            if (r1 == 0) goto L91
        L8e:
            r1.endTransaction()     // Catch: java.lang.Throwable -> L91
        L91:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m7346a(r5)
            r5.m7345b()
            return
        L9b:
            r5 = move-exception
        L9c:
            if (r0 == 0) goto La1
            r0.close()
        La1:
            if (r1 == 0) goto La6
            r1.endTransaction()     // Catch: java.lang.Throwable -> La6
        La6:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.UMDBManager.m7346a(r6)
            r6.m7345b()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7323b(org.json.JSONObject, java.lang.String):void");
    }

    /* renamed from: c */
    public String m7318c(String str) {
        try {
            return TextUtils.isEmpty(f34089b) ? str : Base64.encodeToString(DataHelper.m6692b(str.getBytes(), f34089b.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        if (r1 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        r1.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004e, code lost:
        if (r1 != null) goto L15;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7335a(java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L55 java.lang.Throwable -> L58 android.database.sqlite.SQLiteDatabaseCorruptException -> L68
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L55 java.lang.Throwable -> L58 android.database.sqlite.SQLiteDatabaseCorruptException -> L68
            android.database.sqlite.SQLiteDatabase r1 = r1.m7347a()     // Catch: java.lang.Throwable -> L55 java.lang.Throwable -> L58 android.database.sqlite.SQLiteDatabaseCorruptException -> L68
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r3 = "__i"
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = r4.m7318c(r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            if (r6 != 0) goto L4b
            java.lang.String r6 = "__a"
            r2.put(r6, r5)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__t"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__av"
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r6 = com.umeng.commonsdk.utils.UMUtils.m6327b(r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__vc"
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r6 = com.umeng.commonsdk.utils.UMUtils.m6331a(r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__er"
            r1.insert(r5, r0, r2)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
        L4b:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            if (r1 == 0) goto L5e
            goto L5b
        L51:
            r5 = move-exception
            goto L75
        L53:
            r0 = r1
            goto L68
        L55:
            r5 = move-exception
            r1 = r0
            goto L75
        L58:
            r1 = r0
        L59:
            if (r1 == 0) goto L5e
        L5b:
            r1.endTransaction()     // Catch: java.lang.Throwable -> L5e
        L5e:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m7346a(r5)
            r5.m7345b()
            goto L73
        L68:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L55
            com.umeng.analytics.pro.UMDBUtils.m7343a(r5)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L5e
            r0.endTransaction()     // Catch: java.lang.Throwable -> L5e
            goto L5e
        L73:
            r5 = 0
            return r5
        L75:
            if (r1 == 0) goto L7a
            r1.endTransaction()     // Catch: java.lang.Throwable -> L7a
        L7a:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.UMDBManager.m7346a(r6)
            r6.m7345b()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7335a(java.lang.String, java.lang.String, int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e4, code lost:
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e6, code lost:
        r1.endTransaction();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m7322b(org.json.JSONObject r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7322b(org.json.JSONObject, boolean):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
        if (r3 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
        if (r3 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
        r3.endTransaction();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7332a(java.lang.String r7, org.json.JSONObject r8, com.umeng.analytics.pro.UMStoreManager.EnumC4966a r9) {
        /*
            r6 = this;
            java.lang.String r0 = "__e"
            r1 = 0
            if (r8 != 0) goto L6
            return r1
        L6:
            r2 = 0
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L84 java.lang.Throwable -> L87 android.database.sqlite.SQLiteDatabaseCorruptException -> L97
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m7346a(r3)     // Catch: java.lang.Throwable -> L84 java.lang.Throwable -> L87 android.database.sqlite.SQLiteDatabaseCorruptException -> L97
            android.database.sqlite.SQLiteDatabase r3 = r3.m7347a()     // Catch: java.lang.Throwable -> L84 java.lang.Throwable -> L87 android.database.sqlite.SQLiteDatabaseCorruptException -> L97
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            com.umeng.analytics.pro.g$a r4 = com.umeng.analytics.pro.UMStoreManager.EnumC4966a.BEGIN     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r9 != r4) goto L4f
            java.lang.Object r8 = r8.opt(r0)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            long r8 = r8.longValue()     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            r4.<init>()     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r5 = "__ii"
            r4.put(r5, r7)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r7 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            r4.put(r0, r7)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r7 = "__av"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.m6327b(r8)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r7 = "__vc"
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r8 = com.umeng.commonsdk.utils.UMUtils.m6331a(r8)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            java.lang.String r7 = "__sd"
            r3.insert(r7, r2, r4)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            goto L7a
        L4f:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC4966a.INSTANTSESSIONBEGIN     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r9 != r0) goto L57
            r6.m7324b(r7, r8, r3)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            goto L7a
        L57:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC4966a.END     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r9 != r0) goto L5f
            r6.m7334a(r7, r8, r3)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            goto L7a
        L5f:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC4966a.PAGE     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r9 != r0) goto L69
            java.lang.String r9 = "__a"
            r6.m7333a(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            goto L7a
        L69:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC4966a.AUTOPAGE     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r9 != r0) goto L73
            java.lang.String r9 = "__b"
            r6.m7333a(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            goto L7a
        L73:
            com.umeng.analytics.pro.g$a r0 = com.umeng.analytics.pro.UMStoreManager.EnumC4966a.NEWSESSION     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r9 != r0) goto L7a
            r6.m7317c(r7, r8, r3)     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
        L7a:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L80 android.database.sqlite.SQLiteDatabaseCorruptException -> L82 java.lang.Throwable -> L88
            if (r3 == 0) goto L8d
            goto L8a
        L80:
            r7 = move-exception
            goto La3
        L82:
            r2 = r3
            goto L97
        L84:
            r7 = move-exception
            r3 = r2
            goto La3
        L87:
            r3 = r2
        L88:
            if (r3 == 0) goto L8d
        L8a:
            r3.endTransaction()     // Catch: java.lang.Throwable -> L8d
        L8d:
            android.content.Context r7 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r7 = com.umeng.analytics.pro.UMDBManager.m7346a(r7)
            r7.m7345b()
            goto La2
        L97:
            android.content.Context r7 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L84
            com.umeng.analytics.pro.UMDBUtils.m7343a(r7)     // Catch: java.lang.Throwable -> L84
            if (r2 == 0) goto L8d
            r2.endTransaction()     // Catch: java.lang.Throwable -> L8d
            goto L8d
        La2:
            return r1
        La3:
            if (r3 == 0) goto La8
            r3.endTransaction()     // Catch: java.lang.Throwable -> La8
        La8:
            android.content.Context r8 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r8 = com.umeng.analytics.pro.UMDBManager.m7346a(r8)
            r8.m7345b()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7332a(java.lang.String, org.json.JSONObject, com.umeng.analytics.pro.g$a):boolean");
    }

    /* renamed from: a */
    public final void m7334a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long longValue = ((Long) jSONObject.opt("__f")).longValue();
            JSONObject optJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("__pp");
            String str2 = "";
            String c = (optJSONObject == null || optJSONObject.length() <= 0) ? str2 : m7318c(optJSONObject.toString());
            if (optJSONObject2 != null && optJSONObject2.length() > 0) {
                str2 = m7318c(optJSONObject2.toString());
            }
            sQLiteDatabase.execSQL("update __sd set __f=\"" + longValue + "\", __sp=\"" + c + "\", __pp=\"" + str2 + "\" where __ii=\"" + str + "\"");
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
        if (r0 == null) goto L18;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7320b(boolean r3, boolean r4) {
        /*
            r2 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            android.database.sqlite.SQLiteDatabase r0 = r1.m7347a()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            if (r4 == 0) goto L18
            if (r3 == 0) goto L4d
            java.lang.String r3 = "delete from __sd"
            r0.execSQL(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            goto L4d
        L18:
            java.util.List<java.lang.String> r3 = r2.f34090c     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            if (r3 <= 0) goto L4d
            r3 = 0
        L21:
            java.util.List<java.lang.String> r4 = r2.f34090c     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            if (r3 >= r4) goto L4d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            r4.<init>()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            java.lang.String r1 = "delete from __sd where __ii=\""
            r4.append(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            java.util.List<java.lang.String> r1 = r2.f34090c     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            r4.append(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            java.lang.String r1 = "\""
            r4.append(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            r0.execSQL(r4)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            int r3 = r3 + 1
            goto L21
        L4d:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L55 android.database.sqlite.SQLiteDatabaseCorruptException -> L64
            if (r0 == 0) goto L5a
            goto L57
        L53:
            r3 = move-exception
            goto L6d
        L55:
            if (r0 == 0) goto L5a
        L57:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L5a
        L5a:
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m7346a(r3)
            r3.m7345b()
            goto L6c
        L64:
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L53
            com.umeng.analytics.pro.UMDBUtils.m7343a(r3)     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L5a
            goto L57
        L6c:
            return
        L6d:
            if (r0 == 0) goto L72
            r0.endTransaction()     // Catch: java.lang.Throwable -> L72
        L72:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r4 = com.umeng.analytics.pro.UMDBManager.m7346a(r4)
            r4.m7345b()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7320b(boolean, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
        if (r3 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
        r3.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
        if (r3 != null) goto L23;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m7336a(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "select __f from __sd where __ii=\""
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = "\""
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r0 = 0
            r1 = 0
            android.content.Context r3 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L59
            com.umeng.analytics.pro.e r3 = com.umeng.analytics.pro.UMDBManager.m7346a(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L59
            android.database.sqlite.SQLiteDatabase r3 = r3.m7347a()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L59
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L5a
            android.database.Cursor r0 = r3.rawQuery(r5, r0)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L5a
            if (r0 == 0) goto L39
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L5a
            java.lang.String r5 = "__f"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L5a
            long r1 = r0.getLong(r5)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L5a
        L39:
            if (r0 == 0) goto L3e
            r0.close()     // Catch: java.lang.Exception -> L64
        L3e:
            if (r3 == 0) goto L64
            goto L61
        L41:
            r5 = move-exception
            goto L45
        L43:
            r5 = move-exception
            r3 = r0
        L45:
            if (r0 == 0) goto L4a
            r0.close()     // Catch: java.lang.Exception -> L4f
        L4a:
            if (r3 == 0) goto L4f
            r3.endTransaction()     // Catch: java.lang.Exception -> L4f
        L4f:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            throw r5
        L59:
            r3 = r0
        L5a:
            if (r0 == 0) goto L5f
            r0.close()     // Catch: java.lang.Exception -> L64
        L5f:
            if (r3 == 0) goto L64
        L61:
            r3.endTransaction()     // Catch: java.lang.Exception -> L64
        L64:
            android.content.Context r5 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.UMDBManager.m7346a(r5)
            r5.m7345b()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7336a(java.lang.String):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
        if (r0 == null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
        if (r0 != null) goto L21;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7325b(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            android.database.sqlite.SQLiteDatabase r0 = r1.m7347a()     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            if (r1 != 0) goto L2d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            r1.<init>()     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            java.lang.String r2 = "delete from __is where __ii=\""
            r1.append(r2)     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            r1.append(r4)     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            java.lang.String r4 = "\""
            r1.append(r4)     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            r0.execSQL(r4)     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
        L2d:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L33 java.lang.Throwable -> L35 android.database.sqlite.SQLiteDatabaseCorruptException -> L44
            if (r0 == 0) goto L3a
            goto L37
        L33:
            r4 = move-exception
            goto L4d
        L35:
            if (r0 == 0) goto L3a
        L37:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L3a
        L3a:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r4 = com.umeng.analytics.pro.UMDBManager.m7346a(r4)
            r4.m7345b()
            goto L4c
        L44:
            android.content.Context r4 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L33
            com.umeng.analytics.pro.UMDBUtils.m7343a(r4)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L3a
            goto L37
        L4c:
            return
        L4d:
            if (r0 == 0) goto L52
            r0.endTransaction()     // Catch: java.lang.Throwable -> L52
        L52:
            android.content.Context r0 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r0 = com.umeng.analytics.pro.UMDBManager.m7346a(r0)
            r0.m7345b()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7325b(java.lang.String):void");
    }

    /* renamed from: a */
    public final void m7333a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) throws JSONException {
        Cursor cursor;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        String str3 = null;
        try {
            if ("__a".equals(str2)) {
                jSONArray = jSONObject.optJSONArray("__a");
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
            } else if ("__b".equals(str2)) {
                jSONArray = jSONObject.optJSONArray("__b");
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
            } else {
                jSONArray = null;
            }
            cursor = sQLiteDatabase.rawQuery("select " + str2 + " from __sd where __ii=\"" + str + "\"", null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        str3 = m7315d(cursor.getString(cursor.getColumnIndex(str2)));
                    } catch (Throwable unused) {
                        if (cursor == null) {
                            return;
                        }
                        cursor.close();
                    }
                }
            }
            jSONArray2 = new JSONArray();
            if (!TextUtils.isEmpty(str3)) {
                jSONArray2 = new JSONArray(str3);
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        if (jSONArray2.length() <= 1000) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        jSONArray2.put(jSONObject2);
                    }
                } catch (JSONException unused3) {
                } catch (Throwable th) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            String c = m7318c(jSONArray2.toString());
            if (!TextUtils.isEmpty(c)) {
                sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + c + "\" where __ii=\"" + str + "\"");
            }
            if (cursor == null) {
                return;
            }
            cursor.close();
        } else if (cursor != null) {
            cursor.close();
        }
    }

    /* renamed from: a */
    public JSONObject m7328a(boolean z) {
        m7338a();
        this.f34091d.clear();
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            m7329a(jSONObject, z);
            m7323b(jSONObject, (String) null);
            m7330a(jSONObject, (String) null);
        } else {
            String a = m7329a(jSONObject, z);
            if (!TextUtils.isEmpty(a)) {
                m7323b(jSONObject, a);
                m7330a(jSONObject, a);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x016b, code lost:
        if (r1 != null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017c, code lost:
        if (r1 != null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018a, code lost:
        if (r1 != null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018c, code lost:
        r1.endTransaction();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, org.json.JSONArray] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7330a(org.json.JSONObject r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7330a(org.json.JSONObject, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a7, code lost:
        if (r3 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b6, code lost:
        if (r3 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b8, code lost:
        r3.endTransaction();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m7329a(org.json.JSONObject r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7329a(org.json.JSONObject, boolean):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        if (r0 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
        if (r0 == null) goto L27;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7327a(boolean r6, boolean r7) {
        /*
            r5 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.UMDBManager.m7346a(r1)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            android.database.sqlite.SQLiteDatabase r0 = r1.m7347a()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            if (r7 == 0) goto L18
            if (r6 == 0) goto L53
            java.lang.String r6 = "delete from __is"
            r0.execSQL(r6)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            goto L53
        L18:
            java.util.List<java.lang.String> r6 = r5.f34093f     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            r7 = 0
            if (r6 <= 0) goto L4c
            r1 = 0
        L22:
            if (r7 >= r6) goto L4b
            java.util.List<java.lang.String> r2 = r5.f34093f     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            java.lang.Object r2 = r2.get(r7)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            if (r2 != 0) goto L2f
            r1 = 1
        L2f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            r3.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            java.lang.String r4 = "delete from __is where __ii=\""
            r3.append(r4)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            r3.append(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            java.lang.String r2 = "\""
            r3.append(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            r0.execSQL(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            int r7 = r7 + 1
            goto L22
        L4b:
            r7 = r1
        L4c:
            if (r7 == 0) goto L53
            java.lang.String r6 = "delete from __is where __ii is null"
            r0.execSQL(r6)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
        L53:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L5b android.database.sqlite.SQLiteDatabaseCorruptException -> L63
            if (r0 == 0) goto L6d
            goto L6a
        L59:
            r6 = move-exception
            goto L77
        L5b:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L59
            com.umeng.analytics.pro.UMDBUtils.m7343a(r6)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L6d
            goto L6a
        L63:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a     // Catch: java.lang.Throwable -> L59
            com.umeng.analytics.pro.UMDBUtils.m7343a(r6)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L6d
        L6a:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L6d
        L6d:
            android.content.Context r6 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.UMDBManager.m7346a(r6)
            r6.m7345b()
            return
        L77:
            if (r0 == 0) goto L7c
            r0.endTransaction()     // Catch: java.lang.Throwable -> L7c
        L7c:
            android.content.Context r7 = com.umeng.analytics.pro.UMStoreManager.f34088a
            com.umeng.analytics.pro.e r7 = com.umeng.analytics.pro.UMDBManager.m7346a(r7)
            r7.m7345b()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.UMStoreManager.m7327a(boolean, boolean):void");
    }
}
