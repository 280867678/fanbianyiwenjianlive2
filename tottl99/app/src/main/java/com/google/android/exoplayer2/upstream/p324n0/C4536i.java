package com.google.android.exoplayer2.upstream.p324n0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p063c.p118i.p119a.p120a.p123d2.AbstractC1734b;
import p063c.p118i.p119a.p120a.p123d2.C1733a;
import p063c.p118i.p119a.p120a.p123d2.C1735c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.n0.i */
/* loaded from: classes.dex */
final class C4536i {

    /* renamed from: a */
    private static final String[] f17461a = {"name", "length", "last_touch_timestamp"};

    /* renamed from: b */
    private final AbstractC1734b f17462b;

    /* renamed from: c */
    private String f17463c;

    public C4536i(AbstractC1734b abstractC1734b) {
        this.f17462b = abstractC1734b;
    }

    /* renamed from: a */
    private static void m19584a(SQLiteDatabase sQLiteDatabase, String str) {
        String valueOf = String.valueOf(str);
        sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
    }

    /* renamed from: c */
    private Cursor m19585c() {
        C2427f.m11766e(this.f17463c);
        return this.f17462b.mo7352a().query(this.f17463c, f17461a, null, null, null, null, null);
    }

    /* renamed from: d */
    private static String m19586d(String str) {
        String valueOf = String.valueOf(str);
        return valueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(valueOf) : new String("ExoPlayerCacheFileMetadata");
    }

    /* renamed from: b */
    public Map<String, C4535h> mo15794b() {
        try {
            Cursor m19585c = m19585c();
            HashMap hashMap = new HashMap(m19585c.getCount());
            while (m19585c.moveToNext()) {
                hashMap.put(m19585c.getString(0), new C4535h(m19585c.getLong(1), m19585c.getLong(2)));
            }
            m19585c.close();
            return hashMap;
        } catch (SQLException e) {
            throw new C1733a(e);
        }
    }

    /* renamed from: e */
    public void mo15795e(long j) {
        try {
            String hexString = Long.toHexString(j);
            this.f17463c = m19586d(hexString);
            if (C1735c.m8405b(this.f17462b.mo7352a(), 2, hexString) == 1) {
                return;
            }
            SQLiteDatabase mo7353b = this.f17462b.mo7353b();
            mo7353b.beginTransactionNonExclusive();
            C1735c.m8407d(mo7353b, 2, hexString, 1);
            m19584a(mo7353b, this.f17463c);
            String str = this.f17463c;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 108);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
            mo7353b.execSQL(sb.toString());
            mo7353b.setTransactionSuccessful();
            mo7353b.endTransaction();
        } catch (SQLException e) {
            throw new C1733a(e);
        }
    }

    /* renamed from: f */
    public void mo15796f(String str) {
        C2427f.m11766e(this.f17463c);
        try {
            this.f17462b.mo7353b().delete(this.f17463c, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new C1733a(e);
        }
    }

    /* renamed from: g */
    public void mo15797g(Set<String> set) {
        C2427f.m11766e(this.f17463c);
        try {
            SQLiteDatabase mo7353b = this.f17462b.mo7353b();
            mo7353b.beginTransactionNonExclusive();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                mo7353b.delete(this.f17463c, "name = ?", new String[]{it.next()});
            }
            mo7353b.setTransactionSuccessful();
            mo7353b.endTransaction();
        } catch (SQLException e) {
            throw new C1733a(e);
        }
    }

    /* renamed from: h */
    public void mo15798h(String str, long j, long j2) {
        C2427f.m11766e(this.f17463c);
        try {
            SQLiteDatabase mo7353b = this.f17462b.mo7353b();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            mo7353b.replaceOrThrow(this.f17463c, null, contentValues);
        } catch (SQLException e) {
            throw new C1733a(e);
        }
    }
}
