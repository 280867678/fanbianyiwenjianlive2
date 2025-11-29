package p063c.p120j.p121a.p122a.p125d2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.d2.c */
/* loaded from: classes.dex */
public final class C1777c {
    /* renamed from: a */
    private static String[] m20894a(int i, String str) {
        return new String[]{Integer.toString(i), str};
    }

    /* renamed from: b */
    public static int m20893b(SQLiteDatabase sQLiteDatabase, int i, String str) {
        try {
            if (!C2500p0.m18427R0(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor query = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", m20894a(i, str), null, null, null);
            if (query.getCount() == 0) {
                query.close();
                return -1;
            }
            query.moveToNext();
            int i2 = query.getInt(0);
            query.close();
            return i2;
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }

    /* renamed from: c */
    public static void m20892c(SQLiteDatabase sQLiteDatabase, int i, String str) {
        try {
            if (!C2500p0.m18427R0(sQLiteDatabase, "ExoPlayerVersions")) {
                return;
            }
            sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", m20894a(i, str));
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }

    /* renamed from: d */
    public static void m20891d(SQLiteDatabase sQLiteDatabase, int i, String str, int i2) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i2));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }
}
