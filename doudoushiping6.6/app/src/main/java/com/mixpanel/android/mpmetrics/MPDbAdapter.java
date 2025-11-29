package com.mixpanel.android.mpmetrics;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.mixpanel.android.util.C8435f;
import java.io.File;
import java.io.FilenameFilter;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class MPDbAdapter {

    /* renamed from: a */
    public static final String f26767a = "data";

    /* renamed from: d */
    public static final String f26770d = "token";

    /* renamed from: e */
    public static final int f26771e = -1;

    /* renamed from: f */
    public static final int f26772f = -2;

    /* renamed from: g */
    public static final int f26773g = -3;

    /* renamed from: h */
    private static final String f26774h = "MixpanelAPI.Database";

    /* renamed from: j */
    private static final String f26776j = "mixpanel";

    /* renamed from: k */
    private static final int f26777k = 4;

    /* renamed from: l */
    private static final int f26778l = 7;

    /* renamed from: m */
    private static final int f26779m = 7;

    /* renamed from: r */
    private static final String f26784r;

    /* renamed from: v */
    private final C8329a f26788v;

    /* renamed from: i */
    private static final Map<Context, MPDbAdapter> f26775i = new HashMap();

    /* renamed from: b */
    public static final String f26768b = "created_at";

    /* renamed from: c */
    public static final String f26769c = "automatic_data";

    /* renamed from: n */
    private static final String f26780n = "CREATE TABLE " + Table.EVENTS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, " + f26768b + " INTEGER NOT NULL, " + f26769c + " INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";

    /* renamed from: o */
    private static final String f26781o = "CREATE TABLE " + Table.PEOPLE.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, " + f26768b + " INTEGER NOT NULL, " + f26769c + " INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";

    /* renamed from: p */
    private static final String f26782p = "CREATE TABLE " + Table.GROUPS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, " + f26768b + " INTEGER NOT NULL, " + f26769c + " INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";

    /* renamed from: q */
    private static final String f26783q = "CREATE TABLE " + Table.ANONYMOUS_PEOPLE.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, " + f26768b + " INTEGER NOT NULL, " + f26769c + " INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";

    /* renamed from: s */
    private static final String f26785s = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.PEOPLE.getName() + " (" + f26768b + ");";

    /* renamed from: t */
    private static final String f26786t = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.GROUPS.getName() + " (" + f26768b + ");";

    /* renamed from: u */
    private static final String f26787u = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.ANONYMOUS_PEOPLE.getName() + " (" + f26768b + ");";

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE INDEX IF NOT EXISTS time_idx ON ");
        sb.append(Table.EVENTS.getName());
        sb.append(" (");
        sb.append(f26768b);
        sb.append(");");
        f26784r = sb.toString();
    }

    /* loaded from: classes3.dex */
    public enum Table {
        EVENTS("events"),
        PEOPLE("people"),
        ANONYMOUS_PEOPLE("anonymous_people"),
        GROUPS("groups");
        
        private final String mTableName;

        Table(String str) {
            this.mTableName = str;
        }

        public String getName() {
            return this.mTableName;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.mpmetrics.MPDbAdapter$a */
    /* loaded from: classes3.dex */
    public static class C8329a extends SQLiteOpenHelper {

        /* renamed from: a */
        private final File f26790a;

        /* renamed from: b */
        private final C8368i f26791b;

        /* renamed from: c */
        private final Context f26792c;

        C8329a(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 7);
            this.f26790a = context.getDatabasePath(str);
            this.f26791b = C8368i.m42788a(context);
            this.f26792c = context;
        }

        /* renamed from: a */
        public void m43006a() {
            close();
            this.f26790a.delete();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            C8435f.m42394a(MPDbAdapter.f26774h, "Creating a new Mixpanel events DB");
            sQLiteDatabase.execSQL(MPDbAdapter.f26780n);
            sQLiteDatabase.execSQL(MPDbAdapter.f26781o);
            sQLiteDatabase.execSQL(MPDbAdapter.f26782p);
            sQLiteDatabase.execSQL(MPDbAdapter.f26783q);
            sQLiteDatabase.execSQL(MPDbAdapter.f26784r);
            sQLiteDatabase.execSQL(MPDbAdapter.f26785s);
            sQLiteDatabase.execSQL(MPDbAdapter.f26786t);
            sQLiteDatabase.execSQL(MPDbAdapter.f26787u);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            C8435f.m42394a(MPDbAdapter.f26774h, "Upgrading app, replacing Mixpanel events DB");
            if (i < 4 || i2 > 7) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.EVENTS.getName());
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.PEOPLE.getName());
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.GROUPS.getName());
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.ANONYMOUS_PEOPLE.getName());
                sQLiteDatabase.execSQL(MPDbAdapter.f26780n);
                sQLiteDatabase.execSQL(MPDbAdapter.f26781o);
                sQLiteDatabase.execSQL(MPDbAdapter.f26782p);
                sQLiteDatabase.execSQL(MPDbAdapter.f26783q);
                sQLiteDatabase.execSQL(MPDbAdapter.f26784r);
                sQLiteDatabase.execSQL(MPDbAdapter.f26785s);
                sQLiteDatabase.execSQL(MPDbAdapter.f26786t);
                sQLiteDatabase.execSQL(MPDbAdapter.f26787u);
                return;
            }
            if (i == 4) {
                m43005a(sQLiteDatabase);
                m43002b(sQLiteDatabase);
                m43001c(sQLiteDatabase);
            }
            if (i == 5) {
                m43002b(sQLiteDatabase);
                m43001c(sQLiteDatabase);
            }
            if (i == 6) {
                m43001c(sQLiteDatabase);
            }
        }

        /* renamed from: b */
        public boolean m43003b() {
            return !this.f26790a.exists() || Math.max(this.f26790a.getUsableSpace(), (long) this.f26791b.m42777e()) >= this.f26790a.length();
        }

        /* renamed from: a */
        private void m43005a(SQLiteDatabase sQLiteDatabase) {
            int i;
            String string;
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.EVENTS.getName() + " ADD COLUMN " + MPDbAdapter.f26769c + " INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.PEOPLE.getName() + " ADD COLUMN " + MPDbAdapter.f26769c + " INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.EVENTS.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.PEOPLE.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM ");
            sb.append(Table.EVENTS.getName());
            Cursor rawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
            while (true) {
                int i2 = 0;
                if (!rawQuery.moveToNext()) {
                    break;
                }
                try {
                    String string2 = new JSONObject(rawQuery.getString(rawQuery.getColumnIndex("data"))).getJSONObject("properties").getString("token");
                    i2 = rawQuery.getInt(rawQuery.getColumnIndex(TransferTable.f7658b));
                    sQLiteDatabase.execSQL("UPDATE " + Table.EVENTS.getName() + " SET token = '" + string2 + "' WHERE _id = " + i2);
                } catch (JSONException unused) {
                    String name = Table.EVENTS.getName();
                    sQLiteDatabase.delete(name, "_id = " + i2, null);
                }
            }
            Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT * FROM " + Table.PEOPLE.getName(), null);
            while (rawQuery2.moveToNext()) {
                try {
                    string = new JSONObject(rawQuery2.getString(rawQuery2.getColumnIndex("data"))).getString("$token");
                    i = rawQuery2.getInt(rawQuery2.getColumnIndex(TransferTable.f7658b));
                } catch (JSONException unused2) {
                    i = 0;
                }
                try {
                    sQLiteDatabase.execSQL("UPDATE " + Table.PEOPLE.getName() + " SET token = '" + string + "' WHERE _id = " + i);
                } catch (JSONException unused3) {
                    String name2 = Table.PEOPLE.getName();
                    sQLiteDatabase.delete(name2, "_id = " + i, null);
                }
            }
        }

        /* renamed from: b */
        private void m43002b(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(MPDbAdapter.f26782p);
            sQLiteDatabase.execSQL(MPDbAdapter.f26786t);
        }

        /* renamed from: c */
        private void m43001c(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(MPDbAdapter.f26783q);
            sQLiteDatabase.execSQL(MPDbAdapter.f26787u);
            File file = new File(this.f26792c.getApplicationInfo().dataDir, "shared_prefs");
            if (file.exists() && file.isDirectory()) {
                for (String str : file.list(new FilenameFilter() { // from class: com.mixpanel.android.mpmetrics.MPDbAdapter.a.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File file2, String str2) {
                        return str2.startsWith("com.mixpanel.android.mpmetrics.MixpanelAPI_");
                    }
                })) {
                    SharedPreferences sharedPreferences = this.f26792c.getSharedPreferences(str.split("\\.xml")[0], 0);
                    String string = sharedPreferences.getString("waiting_array", null);
                    if (string != null) {
                        try {
                            JSONArray jSONArray = new JSONArray(string);
                            sQLiteDatabase.beginTransaction();
                            for (int i = 0; i < jSONArray.length(); i++) {
                                try {
                                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                                    String string2 = jSONObject.getString("$token");
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("data", jSONObject.toString());
                                    contentValues.put(MPDbAdapter.f26768b, Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put(MPDbAdapter.f26769c, (Boolean) false);
                                    contentValues.put("token", string2);
                                    sQLiteDatabase.insert(Table.ANONYMOUS_PEOPLE.getName(), null, contentValues);
                                } catch (JSONException unused) {
                                }
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteDatabase.endTransaction();
                        } catch (JSONException unused2) {
                        }
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.remove("waiting_array");
                        edit.apply();
                    }
                }
            }
        }
    }

    public MPDbAdapter(Context context) {
        this(context, f26776j);
    }

    public MPDbAdapter(Context context, String str) {
        this.f26788v = new C8329a(context, str);
    }

    /* renamed from: a */
    public static MPDbAdapter m43025a(Context context) {
        MPDbAdapter mPDbAdapter;
        synchronized (f26775i) {
            Context applicationContext = context.getApplicationContext();
            if (!f26775i.containsKey(applicationContext)) {
                mPDbAdapter = new MPDbAdapter(applicationContext);
                f26775i.put(applicationContext, mPDbAdapter);
            } else {
                mPDbAdapter = f26775i.get(applicationContext);
            }
        }
        return mPDbAdapter;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m43018a(org.json.JSONObject r8, java.lang.String r9, com.mixpanel.android.mpmetrics.MPDbAdapter.Table r10, boolean r11) {
        /*
            r7 = this;
            boolean r0 = r7.m43015c()
            java.lang.String r1 = "MixpanelAPI.Database"
            if (r0 != 0) goto Lf
            java.lang.String r8 = "There is not enough space left on the device to store Mixpanel data, so data was discarded"
            com.mixpanel.android.util.C8435f.m42385e(r1, r8)
            r8 = -2
            return r8
        Lf:
            java.lang.String r10 = r10.getName()
            r0 = -1
            r2 = 0
            com.mixpanel.android.mpmetrics.MPDbAdapter$a r3 = r7.f26788v     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r4.<init>()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r5 = "data"
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r4.put(r5, r8)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r8 = "created_at"
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r4.put(r8, r5)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r8 = "automatic_data"
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r4.put(r8, r11)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r8 = "token"
            r4.put(r8, r9)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r3.insert(r10, r2, r4)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r8.<init>()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r11 = "SELECT COUNT(*) FROM "
            r8.append(r11)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r8.append(r10)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r11 = " WHERE token='"
            r8.append(r11)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r8.append(r9)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r9 = "'"
            r8.append(r9)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            android.database.Cursor r8 = r3.rawQuery(r8, r2)     // Catch: java.lang.Throwable -> L79 android.database.sqlite.SQLiteException -> L7b
            r8.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> Lad
            r9 = 0
            int r0 = r8.getInt(r9)     // Catch: android.database.sqlite.SQLiteException -> L77 java.lang.Throwable -> Lad
            if (r8 == 0) goto La7
            r8.close()
            goto La7
        L77:
            r9 = move-exception
            goto L7d
        L79:
            r9 = move-exception
            goto Laf
        L7b:
            r9 = move-exception
            r8 = r2
        L7d:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            r11.<init>()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r3 = "Could not add Mixpanel data to table "
            r11.append(r3)     // Catch: java.lang.Throwable -> Lad
            r11.append(r10)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r10 = ". Re-initializing database."
            r11.append(r10)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> Lad
            com.mixpanel.android.util.C8435f.m42384e(r1, r10, r9)     // Catch: java.lang.Throwable -> Lad
            if (r8 == 0) goto L9c
            r8.close()     // Catch: java.lang.Throwable -> Lad
            goto L9d
        L9c:
            r2 = r8
        L9d:
            com.mixpanel.android.mpmetrics.MPDbAdapter$a r8 = r7.f26788v     // Catch: java.lang.Throwable -> L79
            r8.m43006a()     // Catch: java.lang.Throwable -> L79
            if (r2 == 0) goto La7
            r2.close()
        La7:
            com.mixpanel.android.mpmetrics.MPDbAdapter$a r8 = r7.f26788v
            r8.close()
            return r0
        Lad:
            r9 = move-exception
            r2 = r8
        Laf:
            if (r2 == 0) goto Lb4
            r2.close()
        Lb4:
            com.mixpanel.android.mpmetrics.MPDbAdapter$a r8 = r7.f26788v
            r8.close()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.MPDbAdapter.m43018a(org.json.JSONObject, java.lang.String, com.mixpanel.android.mpmetrics.MPDbAdapter$Table, boolean):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0129  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m43020a(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.MPDbAdapter.m43020a(java.lang.String, java.lang.String):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.json.JSONObject] */
    /* renamed from: a */
    public int m43019a(Map<String, String> map, String str) {
        Cursor cursor;
        SQLiteException e;
        SQLiteDatabase writableDatabase;
        if (!m43015c()) {
            C8435f.m42385e(f26774h, "There is not enough space left on the device to store Mixpanel data, so data was discarded");
            return -2;
        }
        int i = 0;
        Cursor cursor2 = 0;
        cursor2 = 0;
        try {
        } catch (Throwable th) {
            th = th;
            cursor2 = str;
        }
        try {
            try {
                writableDatabase = this.f26788v.getWritableDatabase();
                cursor = writableDatabase.rawQuery(new StringBuffer("SELECT * FROM " + Table.EVENTS.getName() + " WHERE token = '" + str + "'").toString(), null);
            } catch (SQLiteException e2) {
                e = e2;
                cursor = null;
            }
            try {
                writableDatabase.beginTransaction();
                while (cursor.moveToNext()) {
                    try {
                        try {
                            ContentValues contentValues = new ContentValues();
                            ?? jSONObject = new JSONObject(cursor.getString(cursor.getColumnIndex("data")));
                            JSONObject jSONObject2 = jSONObject.getJSONObject("properties");
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                jSONObject2.put(entry.getKey(), entry.getValue());
                            }
                            jSONObject.put("properties", jSONObject2);
                            contentValues.put("data", jSONObject.toString());
                            int i2 = cursor.getInt(cursor.getColumnIndex(TransferTable.f7658b));
                            writableDatabase.update(Table.EVENTS.getName(), contentValues, "_id = " + i2, null);
                            i++;
                        } catch (JSONException unused) {
                        }
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                writableDatabase.setTransactionSuccessful();
                if (cursor != null) {
                    cursor.close();
                }
            } catch (SQLiteException e3) {
                e = e3;
                C8435f.m42384e(f26774h, "Could not re-write events history. Re-initializing database.", e);
                if (cursor != null) {
                    cursor.close();
                } else {
                    cursor2 = cursor;
                }
                this.f26788v.m43006a();
                if (cursor2 != 0) {
                    cursor2.close();
                }
                this.f26788v.close();
                return i;
            }
            this.f26788v.close();
            return i;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != 0) {
                cursor2.close();
            }
            this.f26788v.close();
            throw th;
        }
    }

    /* renamed from: a */
    public void m43021a(String str, Table table, String str2, boolean z) {
        String name = table.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f26788v.getWritableDatabase();
                StringBuffer stringBuffer = new StringBuffer("_id <= " + str + " AND token = '" + str2 + "'");
                if (!z) {
                    stringBuffer.append(" AND automatic_data=0");
                }
                writableDatabase.delete(name, stringBuffer.toString(), null);
            } catch (SQLiteException e) {
                C8435f.m42384e(f26774h, "Could not clean sent Mixpanel records from " + name + ". Re-initializing database.", e);
                this.f26788v.m43006a();
            } catch (Exception e2) {
                C8435f.m42384e(f26774h, "Unknown exception. Could not clean sent Mixpanel records from " + name + ".Re-initializing database.", e2);
                this.f26788v.m43006a();
            }
        } finally {
            this.f26788v.close();
        }
    }

    /* renamed from: a */
    public void m43026a(long j, Table table) {
        String name = table.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f26788v.getWritableDatabase();
                writableDatabase.delete(name, "created_at <= " + j, null);
            } catch (SQLiteException e) {
                C8435f.m42384e(f26774h, "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e);
                this.f26788v.m43006a();
            }
        } finally {
            this.f26788v.close();
        }
    }

    /* renamed from: a */
    public void m43024a(Table table, String str) {
        String name = table.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f26788v.getWritableDatabase();
                writableDatabase.delete(name, "token = '" + str + "'", null);
            } catch (SQLiteException e) {
                C8435f.m42384e(f26774h, "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e);
                this.f26788v.m43006a();
            }
        } finally {
            this.f26788v.close();
        }
    }

    /* renamed from: a */
    public synchronized void m43022a(String str) {
        m43016b(Table.EVENTS, str);
        m43016b(Table.PEOPLE, str);
        m43016b(Table.GROUPS, str);
    }

    /* renamed from: b */
    private void m43016b(Table table, String str) {
        String name = table.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f26788v.getWritableDatabase();
                writableDatabase.delete(name, "automatic_data = 1 AND token = '" + str + "'", null);
            } catch (SQLiteException e) {
                C8435f.m42384e(f26774h, "Could not clean automatic Mixpanel records from " + name + ". Re-initializing database.", e);
                this.f26788v.m43006a();
            }
        } finally {
            this.f26788v.close();
        }
    }

    /* renamed from: a */
    public void m43027a() {
        this.f26788v.m43006a();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0144  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String[] m43023a(com.mixpanel.android.mpmetrics.MPDbAdapter.Table r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.MPDbAdapter.m43023a(com.mixpanel.android.mpmetrics.MPDbAdapter$Table, java.lang.String, boolean):java.lang.String[]");
    }

    /* renamed from: b */
    public File m43017b() {
        return this.f26788v.f26790a;
    }

    /* renamed from: c */
    protected boolean m43015c() {
        return this.f26788v.m43003b();
    }
}
