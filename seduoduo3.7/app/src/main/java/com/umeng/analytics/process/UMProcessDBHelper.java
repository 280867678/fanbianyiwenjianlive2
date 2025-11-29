package com.umeng.analytics.process;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.umeng.analytics.pro.EncryptHelper;
import com.umeng.analytics.process.DBFileTraversalUtil;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMProcessDBHelper {

    /* renamed from: a */
    public static UMProcessDBHelper f34273a;

    /* renamed from: b */
    public Context f34274b;

    /* renamed from: c */
    public FileLockUtil f34275c = new FileLockUtil();

    /* renamed from: d */
    public InsertEventCallback f34276d = new InsertEventCallback();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class InsertEventCallback implements FileLockCallback {
        public InsertEventCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6341a(File file, int i) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6340a(String str) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6339a(String str, Object obj) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (str.startsWith("ua_")) {
                str = str.replaceFirst("ua_", "");
            }
            UMProcessDBHelper.this.m7152b(str.replace(".db", ""), (JSONArray) obj);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    private class ProcessToMainCallback implements FileLockCallback {
        public ProcessToMainCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6341a(File file, int i) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6340a(String str) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (str.startsWith("ua_")) {
                str = str.replaceFirst("ua_", "");
            }
            UMProcessDBHelper.this.m7153b(str.replace(".db", ""));
            return true;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        /* renamed from: a */
        public boolean mo6339a(String str, Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.process.UMProcessDBHelper$a */
    /* loaded from: classes2.dex */
    public class C4986a implements Serializable {

        /* renamed from: a */
        public int f34280a;

        /* renamed from: b */
        public String f34281b;

        /* renamed from: c */
        public String f34282c;

        /* renamed from: d */
        public String f34283d;

        /* renamed from: e */
        public int f34284e;

        /* renamed from: f */
        public String f34285f;

        /* renamed from: g */
        public String f34286g;

        /* renamed from: h */
        public String f34287h;

        public C4986a() {
        }
    }

    public UMProcessDBHelper() {
    }

    /* renamed from: a */
    public final int m7165a() {
        return 0;
    }

    /* renamed from: b */
    public void m7152b(String str, JSONArray jSONArray) {
        if (AnalyticsConstants.f34723b && !TextUtils.isEmpty(str)) {
            m7157a(str, m7156a(str, jSONArray));
        }
    }

    /* renamed from: c */
    public void m7150c(String str, JSONArray jSONArray) {
        if (AnalyticsConstants.f34723b && !TextUtils.isEmpty(str)) {
            File file = new File(UMProcessDBCreater.m7145b(this.f34274b, str));
            if (file.exists()) {
                this.f34275c.m6336a(file, this.f34276d, jSONArray);
            } else {
                m7152b(str, jSONArray);
            }
        }
    }

    /* renamed from: a */
    public static UMProcessDBHelper m7163a(Context context) {
        if (f34273a == null) {
            synchronized (UMProcessDBHelper.class) {
                if (f34273a == null) {
                    f34273a = new UMProcessDBHelper(context);
                }
            }
        }
        UMProcessDBHelper uMProcessDBHelper = f34273a;
        uMProcessDBHelper.f34274b = context;
        return uMProcessDBHelper;
    }

    public UMProcessDBHelper(Context context) {
        EncryptHelper.m7187a().m7186a(context);
    }

    /* renamed from: b */
    public final void m7153b(String str) {
        if (m7159a(str)) {
            List<C4986a> c = m7151c(str);
            if (!c.isEmpty() && m7157a("_main_", c)) {
                m7158a(str, null, c);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x008c, code lost:
        if (r3 != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a7, code lost:
        if (r3 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a9, code lost:
        r3.endTransaction();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.umeng.analytics.process.UMProcessDBHelper.C4986a> m7151c(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "select *  from __et_p"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            android.content.Context r3 = r7.f34274b     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L9b
            com.umeng.analytics.process.c r3 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r3)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L9b
            android.database.sqlite.SQLiteDatabase r3 = r3.m7143a(r8)     // Catch: java.lang.Throwable -> L97 java.lang.Exception -> L9b
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            android.database.Cursor r0 = r3.rawQuery(r0, r2)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L92
            if (r0 == 0) goto L87
        L1b:
            boolean r4 = r0.moveToNext()     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            if (r4 == 0) goto L87
            com.umeng.analytics.process.UMProcessDBHelper$a r4 = new com.umeng.analytics.process.UMProcessDBHelper$a     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.<init>()     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r5 = 0
            int r5 = r0.getInt(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34280a = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__i"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34281b = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__e"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34282c = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__s"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34283d = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__t"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            int r5 = r0.getInt(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34284e = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__pn"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34285f = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__av"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34286g = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = "__vc"
            int r5 = r0.getColumnIndex(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r4.f34287h = r5     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            r1.add(r4)     // Catch: java.lang.Exception -> L85 java.lang.Throwable -> Lb6
            goto L1b
        L85:
            r2 = move-exception
            goto L9f
        L87:
            if (r0 == 0) goto L8c
            r0.close()     // Catch: java.lang.Exception -> Lac
        L8c:
            if (r3 == 0) goto Lac
            goto La9
        L8f:
            r1 = move-exception
            r0 = r2
            goto Lb7
        L92:
            r0 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L9f
        L97:
            r1 = move-exception
            r0 = r2
            r3 = r0
            goto Lb7
        L9b:
            r0 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
        L9f:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto La7
            r0.close()     // Catch: java.lang.Exception -> Lac
        La7:
            if (r3 == 0) goto Lac
        La9:
            r3.endTransaction()     // Catch: java.lang.Exception -> Lac
        Lac:
            android.content.Context r0 = r7.f34274b
            com.umeng.analytics.process.c r0 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r0)
            r0.m7142b(r8)
            return r1
        Lb6:
            r1 = move-exception
        Lb7:
            if (r0 == 0) goto Lbc
            r0.close()     // Catch: java.lang.Exception -> Lc1
        Lbc:
            if (r3 == 0) goto Lc1
            r3.endTransaction()     // Catch: java.lang.Exception -> Lc1
        Lc1:
            android.content.Context r0 = r7.f34274b
            com.umeng.analytics.process.c r0 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r0)
            r0.m7142b(r8)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.process.UMProcessDBHelper.m7151c(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0142, code lost:
        if (r5 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0154, code lost:
        if (r5 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0156, code lost:
        r5.endTransaction();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.database.sqlite.SQLiteDatabase, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r6v1, types: [org.json.JSONObject] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject m7164a(long r19, java.util.List<java.lang.Integer> r21) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.process.UMProcessDBHelper.m7164a(long, java.util.List):org.json.JSONObject");
    }

    /* renamed from: b */
    public void m7154b() {
        try {
            DBFileTraversalUtil.m7172a(UMProcessDBCreater.m7148a(this.f34274b), new ProcessToMainCallback(), new DBFileTraversalUtil.AbstractC4983a() { // from class: com.umeng.analytics.process.UMProcessDBHelper.1
                @Override // com.umeng.analytics.process.DBFileTraversalUtil.AbstractC4983a
                /* renamed from: a */
                public void mo7149a() {
                    if (AnalyticsConstants.f34723b) {
                        UMWorkDispatch.m7065a(UMProcessDBHelper.this.f34274b, 36946, UMProcessDBDatasSender.m7170a(UMProcessDBHelper.this.f34274b), null);
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        if (r1 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
        r1.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        com.umeng.analytics.process.UMProcessDBManager.m7144a(r7.f34274b).m7142b("_main_");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
        if (r1 != null) goto L16;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7155a(java.util.List<java.lang.Integer> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "_main_"
            r1 = 0
            android.content.Context r2 = r7.f34274b     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            com.umeng.analytics.process.c r2 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            android.database.sqlite.SQLiteDatabase r1 = r2.m7143a(r0)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
        L14:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            if (r2 == 0) goto L32
            java.lang.Object r2 = r8.next()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            java.lang.String r3 = "__et_p"
            java.lang.String r4 = "id=?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            r6 = 0
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            r5[r6] = r2     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            r1.delete(r3, r4, r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            goto L14
        L32:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L48
            if (r1 == 0) goto L4e
            goto L4b
        L38:
            r8 = move-exception
            if (r1 == 0) goto L3e
            r1.endTransaction()
        L3e:
            android.content.Context r1 = r7.f34274b
            com.umeng.analytics.process.c r1 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r1)
            r1.m7142b(r0)
            throw r8
        L48:
            if (r1 == 0) goto L4e
        L4b:
            r1.endTransaction()
        L4e:
            android.content.Context r8 = r7.f34274b
            com.umeng.analytics.process.c r8 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r8)
            r8.m7142b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.process.UMProcessDBHelper.m7155a(java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
        if (r0 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
        com.umeng.analytics.process.UMProcessDBManager.m7144a(r4.f34274b).m7142b(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7158a(java.lang.String r5, java.lang.String r6, java.util.List<com.umeng.analytics.process.UMProcessDBHelper.C4986a> r7) {
        /*
            r4 = this;
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 == 0) goto L7
            return
        L7:
            r6 = 0
            android.content.Context r0 = r4.f34274b     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L60
            com.umeng.analytics.process.c r0 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r0)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L60
            android.database.sqlite.SQLiteDatabase r0 = r0.m7143a(r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L60
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            int r1 = r7.size()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            if (r7 == 0) goto L3f
            if (r1 <= 0) goto L3f
            r6 = 0
        L1e:
            if (r6 >= r1) goto L44
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r2.<init>()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.String r3 = "delete from __et_p where rowid="
            r2.append(r3)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.Object r3 = r7.get(r6)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            com.umeng.analytics.process.UMProcessDBHelper$a r3 = (com.umeng.analytics.process.UMProcessDBHelper.C4986a) r3     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            int r3 = r3.f34280a     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r2.append(r3)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r0.execSQL(r2)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            int r6 = r6 + 1
            goto L1e
        L3f:
            java.lang.String r7 = "__et_p"
            r0.delete(r7, r6, r6)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
        L44:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            if (r0 == 0) goto L66
            goto L63
        L4a:
            r6 = move-exception
            goto L51
        L4c:
            goto L61
        L4e:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L51:
            if (r0 == 0) goto L56
            r0.endTransaction()
        L56:
            android.content.Context r7 = r4.f34274b
            com.umeng.analytics.process.c r7 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r7)
            r7.m7142b(r5)
            throw r6
        L60:
            r0 = r6
        L61:
            if (r0 == 0) goto L66
        L63:
            r0.endTransaction()
        L66:
            android.content.Context r6 = r4.f34274b
            com.umeng.analytics.process.c r6 = com.umeng.analytics.process.UMProcessDBManager.m7144a(r6)
            r6.m7142b(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.process.UMProcessDBHelper.m7158a(java.lang.String, java.lang.String, java.util.List):void");
    }

    /* renamed from: a */
    public final boolean m7157a(String str, List<C4986a> list) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return true;
        }
        try {
            sQLiteDatabase = UMProcessDBManager.m7144a(this.f34274b).m7143a(str);
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    for (C4986a aVar : list) {
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("__i", aVar.f34281b);
                            contentValues.put("__e", aVar.f34282c);
                            contentValues.put("__t", Integer.valueOf(aVar.f34284e));
                            contentValues.put("__pn", aVar.f34285f);
                            contentValues.put("__av", aVar.f34286g);
                            contentValues.put("__vc", aVar.f34287h);
                            contentValues.put("__s", aVar.f34283d);
                            sQLiteDatabase.insert("__et_p", null, contentValues);
                        } catch (Exception unused) {
                        }
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    UMProcessDBManager.m7144a(this.f34274b).m7142b(str);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                    UMProcessDBManager.m7144a(this.f34274b).m7142b(str);
                    throw th;
                }
            } catch (Exception unused4) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                UMProcessDBManager.m7144a(this.f34274b).m7142b(str);
                return false;
            }
        } catch (Exception unused6) {
            sQLiteDatabase = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = null;
        }
    }

    /* renamed from: a */
    public final List<C4986a> m7156a(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C4986a aVar = new C4986a();
                aVar.f34282c = jSONObject.optString(VUserManagerService.ATTR_ID);
                aVar.f34286g = UMUtils.m6327b(this.f34274b);
                aVar.f34287h = UMUtils.m6331a(this.f34274b);
                aVar.f34281b = jSONObject.optString("__i");
                aVar.f34284e = jSONObject.optInt("__t");
                aVar.f34285f = str;
                if (jSONObject.has("ds")) {
                    jSONObject.remove("ds");
                }
                jSONObject.put("ds", m7165a());
                jSONObject.remove("__i");
                jSONObject.remove("__t");
                aVar.f34283d = EncryptHelper.m7187a().m7185a(jSONObject.toString());
                jSONObject.remove("ds");
                arrayList.add(aVar);
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public JSONObject m7160a(Integer num) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        JSONObject jSONObject;
        Exception e;
        String str = "select *  from __et_p where rowid=" + num;
        Cursor cursor2 = null;
        r3 = null;
        JSONObject jSONObject2 = null;
        cursor2 = null;
        cursor2 = null;
        try {
            sQLiteDatabase = UMProcessDBManager.m7144a(this.f34274b).m7143a("_main_");
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    cursor = sQLiteDatabase.rawQuery(str, null);
                    if (cursor != null) {
                        try {
                            try {
                                if (cursor.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = cursor.getString(cursor.getColumnIndex("__av"));
                                        String string2 = cursor.getString(cursor.getColumnIndex("__vc"));
                                        if (!TextUtils.isEmpty(string)) {
                                            jSONObject.put("__av", string);
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject.put("__vc", string2);
                                        }
                                        jSONObject2 = jSONObject;
                                    } catch (Exception e2) {
                                        e = e2;
                                        cursor2 = cursor;
                                        e.printStackTrace();
                                        if (cursor2 != null) {
                                            try {
                                                cursor2.close();
                                            } catch (Exception unused) {
                                                UMProcessDBManager.m7144a(this.f34274b).m7142b("_main_");
                                                return jSONObject;
                                            }
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        UMProcessDBManager.m7144a(this.f34274b).m7142b("_main_");
                                        return jSONObject;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                jSONObject = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception unused2) {
                                    UMProcessDBManager.m7144a(this.f34274b).m7142b("_main_");
                                    throw th;
                                }
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                            UMProcessDBManager.m7144a(this.f34274b).m7142b("_main_");
                            throw th;
                        }
                    }
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.endTransaction();
                    }
                    UMProcessDBManager.m7144a(this.f34274b).m7142b("_main_");
                    return jSONObject2;
                } catch (Throwable th3) {
                    th = th3;
                    cursor = cursor2;
                }
            } catch (Exception e4) {
                e = e4;
                jSONObject = null;
            }
        } catch (Exception e5) {
            e = e5;
            sQLiteDatabase = null;
            jSONObject = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
            sQLiteDatabase = null;
        }
    }

    /* renamed from: a */
    public final boolean m7159a(String str) {
        try {
            return new File(UMProcessDBCreater.m7145b(this.f34274b, str)).exists();
        } catch (Throwable unused) {
            return false;
        }
    }
}
