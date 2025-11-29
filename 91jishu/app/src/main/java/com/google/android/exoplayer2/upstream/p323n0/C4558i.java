package com.google.android.exoplayer2.upstream.p323n0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p063c.p118i.p119a.p120a.p123d2.AbstractC1752b;
import p063c.p118i.p119a.p120a.p123d2.C1751a;
import p063c.p118i.p119a.p120a.p123d2.C1753c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.n0.i */
/* loaded from: classes.dex */
final class C4558i {

    /* renamed from: a */
    private static final String[] f17474a = {"name", "length", "last_touch_timestamp"};

    /* renamed from: b */
    private final AbstractC1752b f17475b;

    /* renamed from: c */
    private String f17476c;

    public C4558i(AbstractC1752b abstractC1752b) {
        this.f17475b = abstractC1752b;
    }

    /* renamed from: a */
    private static void m11163a(SQLiteDatabase sQLiteDatabase, String str) {
        String valueOf = String.valueOf(str);
        sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
    }

    /* renamed from: c */
    private Cursor m11161c() {
        C2445f.m17560e(this.f17476c);
        return this.f17475b.m19889a().query(this.f17476c, f17474a, null, null, null, null, null);
    }

    /* renamed from: d */
    private static String m11160d(String str) {
        String valueOf = String.valueOf(str);
        return valueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(valueOf) : new String("ExoPlayerCacheFileMetadata");
    }

    /* renamed from: b */
    public Map<String, C4557h> m11162b() {
        try {
            Cursor m11161c = m11161c();
            HashMap hashMap = new HashMap(m11161c.getCount());
            while (m11161c.moveToNext()) {
                hashMap.put(m11161c.getString(0), new C4557h(m11161c.getLong(1), m11161c.getLong(2)));
            }
            m11161c.close();
            return hashMap;
        } catch (SQLException e) {
            throw new C1751a(e);
        }
    }

    /* renamed from: e */
    public void m11159e(long j) {
        try {
            String hexString = Long.toHexString(j);
            this.f17476c = m11160d(hexString);
            if (C1753c.m19886b(this.f17475b.m19889a(), 2, hexString) == 1) {
                return;
            }
            SQLiteDatabase m19888b = this.f17475b.m19888b();
            m19888b.beginTransactionNonExclusive();
            C1753c.m19884d(m19888b, 2, hexString, 1);
            m11163a(m19888b, this.f17476c);
            String str = this.f17476c;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 108);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
            m19888b.execSQL(sb.toString());
            m19888b.setTransactionSuccessful();
            m19888b.endTransaction();
        } catch (SQLException e) {
            throw new C1751a(e);
        }
    }

    /* renamed from: f */
    public void m11158f(String str) {
        C2445f.m17560e(this.f17476c);
        try {
            this.f17475b.m19888b().delete(this.f17476c, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new C1751a(e);
        }
    }

    /* renamed from: g */
    public void m11157g(Set<String> set) {
        C2445f.m17560e(this.f17476c);
        try {
            SQLiteDatabase m19888b = this.f17475b.m19888b();
            m19888b.beginTransactionNonExclusive();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                m19888b.delete(this.f17476c, "name = ?", new String[]{it.next()});
            }
            m19888b.setTransactionSuccessful();
            m19888b.endTransaction();
        } catch (SQLException e) {
            throw new C1751a(e);
        }
    }

    /* renamed from: h */
    public void m11156h(String str, long j, long j2) {
        C2445f.m17560e(this.f17476c);
        try {
            SQLiteDatabase m19888b = this.f17475b.m19888b();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            m19888b.replaceOrThrow(this.f17476c, null, contentValues);
        } catch (SQLException e) {
            throw new C1751a(e);
        }
    }
}
