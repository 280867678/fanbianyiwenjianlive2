package p067e.slzhibo.library.p306d.p307v;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.lzy.okgo.cache.CacheEntity;
import com.slzhibo.library.analytics.SensorsDataAPI;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: e.t.a.d.v.a */
/* loaded from: classes2.dex */
public class DbAdapter {

    /* renamed from: g */
    public static DbAdapter f17573g;

    /* renamed from: a */
    public final File f17574a;

    /* renamed from: b */
    public final DbParams f17575b;

    /* renamed from: c */
    public final Context f17576c;

    /* renamed from: d */
    public int f17577d = 30000;

    /* renamed from: e */
    public long f17578e = 0;

    /* renamed from: f */
    public ContentResolver f17579f;

    public DbAdapter(Context context, String str) {
        this.f17576c = context.getApplicationContext();
        this.f17579f = this.f17576c.getContentResolver();
        this.f17574a = context.getDatabasePath("sensorsdata");
        this.f17575b = DbParams.m4473a(str);
    }

    /* renamed from: a */
    public static DbAdapter m4489a(Context context, String str) {
        if (f17573g == null) {
            f17573g = new DbAdapter(context, str);
        }
        return f17573g;
    }

    /* renamed from: i */
    public static DbAdapter m4475i() {
        DbAdapter aVar = f17573g;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
    }

    /* renamed from: b */
    public void m4484b() {
        try {
            this.f17579f.delete(this.f17575b.m4469e(), null, null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public List<JSONObject> m4481c() {
        Cursor cursor;
        Throwable th;
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            cursor = this.f17579f.query(this.f17575b.m4469e(), null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        try {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex(CacheEntity.DATA));
                                String string2 = cursor.getString(cursor.getColumnIndex("_id"));
                                if (!TextUtils.isEmpty(string)) {
                                    int lastIndexOf = string.lastIndexOf("\t");
                                    if (lastIndexOf > -1) {
                                        String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                        String substring = string.substring(0, lastIndexOf);
                                        if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(replaceFirst) && replaceFirst.equals(String.valueOf(substring.hashCode()))) {
                                            jSONObject = new JSONObject(substring);
                                            jSONObject.put("DB_ID_KEY", string2);
                                        }
                                    } else {
                                        jSONObject = null;
                                    }
                                    arrayList.add(jSONObject);
                                }
                            } catch (Exception unused) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException unused2) {
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        return arrayList;
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused3) {
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        return arrayList;
    }

    /* renamed from: d */
    public int m4480d() {
        Cursor query = this.f17579f.query(this.f17575b.m4474a(), null, null, null, null);
        int i = 0;
        if (query != null && query.getCount() > 0) {
            i = 0;
            while (query.moveToNext()) {
                i = query.getInt(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return i;
    }

    /* renamed from: e */
    public String m4479e() {
        Cursor query = this.f17579f.query(this.f17575b.m4472b(), null, null, null, null);
        String str = "";
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                str = query.getString(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r0 != null) goto L_0x0042;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (r0 == null) goto L_0x0045;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        r0.close();
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long m4478f() {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.f17578e
            long r0 = r0 - r2
            int r2 = r7.f17577d
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0045
            r0 = 0
            android.content.ContentResolver r1 = r7.f17579f     // Catch: all -> 0x0038, Exception -> 0x003f
            e.t.a.d.v.b r2 = r7.f17575b     // Catch: all -> 0x0038, Exception -> 0x003f
            android.net.Uri r2 = r2.m4471c()     // Catch: all -> 0x0038, Exception -> 0x003f
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x0038, Exception -> 0x003f
            if (r0 == 0) goto L_0x0035
            int r1 = r0.getCount()     // Catch: all -> 0x0038, Exception -> 0x003f
            if (r1 <= 0) goto L_0x0035
        L_0x0027:
            boolean r1 = r0.moveToNext()     // Catch: all -> 0x0038, Exception -> 0x003f
            if (r1 == 0) goto L_0x0035
            r1 = 0
            long r1 = r0.getLong(r1)     // Catch: all -> 0x0038, Exception -> 0x003f
            r7.f17578e = r1     // Catch: all -> 0x0038, Exception -> 0x003f
            goto L_0x0027
        L_0x0035:
            if (r0 == 0) goto L_0x0045
            goto L_0x0042
        L_0x0038:
            r1 = move-exception
            if (r0 == 0) goto L_0x003e
            r0.close()
        L_0x003e:
            throw r1
        L_0x003f:
            if (r0 == 0) goto L_0x0045
        L_0x0042:
            r0.close()
        L_0x0045:
            long r0 = r7.f17578e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p307v.DbAdapter.m4478f():long");
    }

    /* renamed from: g */
    public long m4477g() {
        Cursor query = this.f17579f.query(this.f17575b.m4470d(), null, null, null, null);
        long j = 0;
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                j = query.getLong(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
        if (r0 != null) goto L_0x0034;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        if (r0 == null) goto L_0x0037;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        return r7.f17577d;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m4476h() {
        /*
            r7 = this;
            r0 = 0
            android.content.ContentResolver r1 = r7.f17579f     // Catch: all -> 0x002a, Exception -> 0x0031
            e.t.a.d.v.b r2 = r7.f17575b     // Catch: all -> 0x002a, Exception -> 0x0031
            android.net.Uri r2 = r2.m4468f()     // Catch: all -> 0x002a, Exception -> 0x0031
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x002a, Exception -> 0x0031
            if (r0 == 0) goto L_0x0027
            int r1 = r0.getCount()     // Catch: all -> 0x002a, Exception -> 0x0031
            if (r1 <= 0) goto L_0x0027
        L_0x0019:
            boolean r1 = r0.moveToNext()     // Catch: all -> 0x002a, Exception -> 0x0031
            if (r1 == 0) goto L_0x0027
            r1 = 0
            int r1 = r0.getInt(r1)     // Catch: all -> 0x002a, Exception -> 0x0031
            r7.f17577d = r1     // Catch: all -> 0x002a, Exception -> 0x0031
            goto L_0x0019
        L_0x0027:
            if (r0 == 0) goto L_0x0037
            goto L_0x0034
        L_0x002a:
            r1 = move-exception
            if (r0 == 0) goto L_0x0030
            r0.close()
        L_0x0030:
            throw r1
        L_0x0031:
            if (r0 == 0) goto L_0x0037
        L_0x0034:
            r0.close()
        L_0x0037:
            int r0 = r7.f17577d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p307v.DbAdapter.m4476h():int");
    }

    /* renamed from: b */
    public void m4483b(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_start_time", Long.valueOf(j));
        this.f17579f.insert(this.f17575b.m4470d(), contentValues);
    }

    /* renamed from: a */
    public final long m4490a(Context context) {
        try {
            return SensorsDataAPI.m18467a(context).mo4535l();
        } catch (Exception unused) {
            return 33554432L;
        }
    }

    /* renamed from: a */
    public final boolean m4493a() {
        return this.f17574a.exists() && this.f17574a.length() >= m4490a(this.f17576c);
    }

    /* renamed from: b */
    public void m4482b(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_end_data", str);
        this.f17579f.insert(this.f17575b.m4472b(), contentValues);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0076, code lost:
        if (r1 != null) goto L_0x0078;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
        if (r1 == null) goto L_0x0087;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m4485a(org.json.JSONObject r11) {
        /*
            r10 = this;
            r0 = -1
            r1 = 0
            boolean r2 = r10.m4493a()     // Catch: all -> 0x007c, Exception -> 0x0083
            if (r2 == 0) goto L_0x001e
            java.lang.String r2 = "events"
            r3 = 100
            java.lang.String[] r2 = r10.m4487a(r2, r3)     // Catch: all -> 0x007c, Exception -> 0x0083
            r3 = -2
            if (r2 != 0) goto L_0x0014
            return r3
        L_0x0014:
            r4 = 0
            r2 = r2[r4]     // Catch: all -> 0x007c, Exception -> 0x0083
            int r0 = r10.m4488a(r2)     // Catch: all -> 0x007c, Exception -> 0x0083
            if (r0 > 0) goto L_0x001e
            return r3
        L_0x001e:
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: all -> 0x007c, Exception -> 0x0083
            r2.<init>()     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r3 = "data"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x007c, Exception -> 0x0083
            r4.<init>()     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r5 = r11.toString()     // Catch: all -> 0x007c, Exception -> 0x0083
            r4.append(r5)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r5 = "\t"
            r4.append(r5)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x007c, Exception -> 0x0083
            int r11 = r11.hashCode()     // Catch: all -> 0x007c, Exception -> 0x0083
            r4.append(r11)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r11 = r4.toString()     // Catch: all -> 0x007c, Exception -> 0x0083
            r2.put(r3, r11)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r11 = "created_at"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: all -> 0x007c, Exception -> 0x0083
            r2.put(r11, r3)     // Catch: all -> 0x007c, Exception -> 0x0083
            android.content.ContentResolver r11 = r10.f17579f     // Catch: all -> 0x007c, Exception -> 0x0083
            e.t.a.d.v.b r3 = r10.f17575b     // Catch: all -> 0x007c, Exception -> 0x0083
            android.net.Uri r3 = r3.m4469e()     // Catch: all -> 0x007c, Exception -> 0x0083
            r11.insert(r3, r2)     // Catch: all -> 0x007c, Exception -> 0x0083
            android.content.ContentResolver r4 = r10.f17579f     // Catch: all -> 0x007c, Exception -> 0x0083
            e.t.a.d.v.b r11 = r10.f17575b     // Catch: all -> 0x007c, Exception -> 0x0083
            android.net.Uri r5 = r11.m4469e()     // Catch: all -> 0x007c, Exception -> 0x0083
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9)     // Catch: all -> 0x007c, Exception -> 0x0083
            if (r1 == 0) goto L_0x0076
            int r0 = r1.getCount()     // Catch: all -> 0x007c, Exception -> 0x0083
        L_0x0076:
            if (r1 == 0) goto L_0x0087
        L_0x0078:
            r1.close()
            goto L_0x0087
        L_0x007c:
            r11 = move-exception
            if (r1 == 0) goto L_0x0082
            r1.close()
        L_0x0082:
            throw r11
        L_0x0083:
            if (r1 == 0) goto L_0x0087
            goto L_0x0078
        L_0x0087:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p307v.DbAdapter.m4485a(org.json.JSONObject):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        if (r0 != null) goto L_0x002d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
        if (r0 != null) goto L_0x002d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
        r0.close();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m4488a(java.lang.String r14) {
        /*
            r13 = this;
            r0 = 0
            r1 = -1
            android.content.ContentResolver r2 = r13.f17579f     // Catch: all -> 0x0031, Exception -> 0x0038
            e.t.a.d.v.b r3 = r13.f17575b     // Catch: all -> 0x0031, Exception -> 0x0038
            android.net.Uri r3 = r3.m4469e()     // Catch: all -> 0x0031, Exception -> 0x0038
            java.lang.String r4 = "_id <= ?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: all -> 0x0031, Exception -> 0x0038
            r6 = 0
            r5[r6] = r14     // Catch: all -> 0x0031, Exception -> 0x0038
            r2.delete(r3, r4, r5)     // Catch: all -> 0x0031, Exception -> 0x0038
            android.content.ContentResolver r7 = r13.f17579f     // Catch: all -> 0x0031, Exception -> 0x0038
            e.t.a.d.v.b r14 = r13.f17575b     // Catch: all -> 0x0031, Exception -> 0x0038
            android.net.Uri r8 = r14.m4469e()     // Catch: all -> 0x0031, Exception -> 0x0038
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r0 = r7.query(r8, r9, r10, r11, r12)     // Catch: all -> 0x0031, Exception -> 0x0038
            if (r0 == 0) goto L_0x002b
            int r1 = r0.getCount()     // Catch: all -> 0x0031, Exception -> 0x0038
        L_0x002b:
            if (r0 == 0) goto L_0x003b
        L_0x002d:
            r0.close()     // Catch: Exception -> 0x003b
            goto L_0x003b
        L_0x0031:
            r14 = move-exception
            if (r0 == 0) goto L_0x0037
            r0.close()     // Catch: Exception -> 0x0037
        L_0x0037:
            throw r14
        L_0x0038:
            if (r0 == 0) goto L_0x003b
            goto L_0x002d
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p307v.DbAdapter.m4488a(java.lang.String):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        if (r11 != null) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (r11 == null) goto L_0x0068;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m4486a(java.util.List<java.lang.String> r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x0009:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0033
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            e.t.a.d.v.b r2 = r10.f17575b
            android.net.Uri r2 = r2.m4469e()
            android.content.ContentProviderOperation$Builder r2 = android.content.ContentProviderOperation.newDelete(r2)
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r1
            java.lang.String r1 = "_id = ?"
            android.content.ContentProviderOperation$Builder r1 = r2.withSelection(r1, r3)
            android.content.ContentProviderOperation r1 = r1.build()
            r0.add(r1)
            goto L_0x0009
        L_0x0033:
            r11 = 0
            r1 = -1
            android.content.ContentResolver r2 = r10.f17579f     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            java.lang.String r3 = com.slzhibo.library.analytics.data.SensorsDataContentProvider.f4588k     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            r2.applyBatch(r3, r0)     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            android.content.ContentResolver r4 = r10.f17579f     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            e.t.a.d.v.b r0 = r10.f17575b     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            android.net.Uri r5 = r0.m4469e()     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r11 = r4.query(r5, r6, r7, r8, r9)     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            if (r11 == 0) goto L_0x0052
            int r1 = r11.getCount()     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
        L_0x0052:
            if (r11 == 0) goto L_0x0068
        L_0x0054:
            r11.close()     // Catch: Exception -> 0x0068
            goto L_0x0068
        L_0x0058:
            r0 = move-exception
            goto L_0x007f
        L_0x005a:
            r0 = move-exception
            r0.printStackTrace()     // Catch: all -> 0x0058
            if (r11 == 0) goto L_0x0068
            goto L_0x0054
        L_0x0061:
            r0 = move-exception
            r0.printStackTrace()     // Catch: all -> 0x0058
            if (r11 == 0) goto L_0x0068
            goto L_0x0054
        L_0x0068:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "数据库剩余："
            r11.append(r0)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "meme"
            android.util.Log.i(r0, r11)
            return r1
        L_0x007f:
            if (r11 == 0) goto L_0x0084
            r11.close()     // Catch: Exception -> 0x0084
        L_0x0084:
            goto L_0x0086
        L_0x0085:
            throw r0
        L_0x0086:
            goto L_0x0085
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p307v.DbAdapter.m4486a(java.util.List):int");
    }

    /* renamed from: a */
    public void m4492a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("activity_started_count", Integer.valueOf(i));
        this.f17579f.insert(this.f17575b.m4474a(), contentValues);
    }

    /* renamed from: a */
    public void m4491a(long j) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_end_time", Long.valueOf(j));
            this.f17579f.insert(this.f17575b.m4471c(), contentValues);
        } catch (Exception unused) {
        }
        this.f17578e = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String[] m4487a(java.lang.String r12, int r13) {
        /*
            r11 = this;
            java.lang.String r12 = "\t"
            r0 = 1
            r1 = 0
            r2 = 0
            android.content.ContentResolver r3 = r11.f17579f     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            e.t.a.d.v.b r4 = r11.f17575b     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            android.net.Uri r4 = r4.m4469e()     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            r8.<init>()     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            java.lang.String r9 = "created_at ASC LIMIT "
            r8.append(r9)     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            r8.append(r13)     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            java.lang.String r8 = r8.toString()     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            android.database.Cursor r13 = r3.query(r4, r5, r6, r7, r8)     // Catch: all -> 0x00b2, SQLiteException -> 0x00ba
            if (r13 == 0) goto L_0x00aa
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            r3.<init>()     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            java.lang.String r4 = ","
            java.lang.String r5 = "["
            r3.append(r5)     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            r5 = r4
            r4 = r2
        L_0x0035:
            boolean r6 = r13.moveToNext()     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            if (r6 == 0) goto L_0x00a1
            boolean r6 = r13.isLast()     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            if (r6 == 0) goto L_0x0050
            java.lang.String r4 = "]"
            java.lang.String r5 = "_id"
            int r5 = r13.getColumnIndex(r5)     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            java.lang.String r5 = r13.getString(r5)     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            r10 = r5
            r5 = r4
            r4 = r10
        L_0x0050:
            java.lang.String r6 = "data"
            int r6 = r13.getColumnIndex(r6)     // Catch: Exception -> 0x0035, all -> 0x00a6
            java.lang.String r6 = r13.getString(r6)     // Catch: Exception -> 0x0035, all -> 0x00a6
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: Exception -> 0x0035, all -> 0x00a6
            if (r7 != 0) goto L_0x0035
            int r7 = r6.lastIndexOf(r12)     // Catch: Exception -> 0x0035, all -> 0x00a6
            r8 = -1
            if (r7 <= r8) goto L_0x0090
            java.lang.String r8 = r6.substring(r7)     // Catch: Exception -> 0x0035, all -> 0x00a6
            java.lang.String r9 = ""
            java.lang.String r8 = r8.replaceFirst(r12, r9)     // Catch: Exception -> 0x0035, all -> 0x00a6
            java.lang.String r6 = r6.substring(r1, r7)     // Catch: Exception -> 0x0035, all -> 0x00a6
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: Exception -> 0x0035, all -> 0x00a6
            if (r7 != 0) goto L_0x0035
            boolean r7 = android.text.TextUtils.isEmpty(r8)     // Catch: Exception -> 0x0035, all -> 0x00a6
            if (r7 != 0) goto L_0x0035
            int r7 = r6.hashCode()     // Catch: Exception -> 0x0035, all -> 0x00a6
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: Exception -> 0x0035, all -> 0x00a6
            boolean r7 = r8.equals(r7)     // Catch: Exception -> 0x0035, all -> 0x00a6
            if (r7 != 0) goto L_0x0090
            goto L_0x0035
        L_0x0090:
            int r7 = r6.length()     // Catch: Exception -> 0x0035, all -> 0x00a6
            int r7 = r7 - r0
            r3.append(r6, r1, r7)     // Catch: Exception -> 0x0035, all -> 0x00a6
            java.lang.String r6 = "}"
            r3.append(r6)     // Catch: Exception -> 0x0035, all -> 0x00a6
            r3.append(r5)     // Catch: Exception -> 0x0035, all -> 0x00a6
            goto L_0x0035
        L_0x00a1:
            java.lang.String r12 = r3.toString()     // Catch: all -> 0x00a6, SQLiteException -> 0x00a8
            goto L_0x00ac
        L_0x00a6:
            r12 = move-exception
            goto L_0x00b4
        L_0x00a8:
            goto L_0x00bb
        L_0x00aa:
            r12 = r2
            r4 = r12
        L_0x00ac:
            if (r13 == 0) goto L_0x00c2
            r13.close()
            goto L_0x00c2
        L_0x00b2:
            r12 = move-exception
            r13 = r2
        L_0x00b4:
            if (r13 == 0) goto L_0x00b9
            r13.close()
        L_0x00b9:
            throw r12
        L_0x00ba:
            r13 = r2
        L_0x00bb:
            if (r13 == 0) goto L_0x00c0
            r13.close()
        L_0x00c0:
            r12 = r2
            r4 = r12
        L_0x00c2:
            if (r4 == 0) goto L_0x00cc
            r13 = 2
            java.lang.String[] r13 = new java.lang.String[r13]
            r13[r1] = r4
            r13[r0] = r12
            return r13
        L_0x00cc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p304t.p305a.p306d.p307v.DbAdapter.m4487a(java.lang.String, int):java.lang.String[]");
    }
}
