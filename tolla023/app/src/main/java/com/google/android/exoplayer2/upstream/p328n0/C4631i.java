package com.google.android.exoplayer2.upstream.p328n0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p063c.p120j.p121a.p122a.p125d2.AbstractC1776b;
import p063c.p120j.p121a.p122a.p125d2.C1775a;
import p063c.p120j.p121a.p122a.p125d2.C1777c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.n0.i */
/* loaded from: classes.dex */
final class C4631i {

    /* renamed from: a */
    private static final String[] f17647a = {"name", "length", "last_touch_timestamp"};

    /* renamed from: b */
    private final AbstractC1776b f17648b;

    /* renamed from: c */
    private String f17649c;

    public C4631i(AbstractC1776b abstractC1776b) {
        this.f17648b = abstractC1776b;
    }

    /* renamed from: a */
    private static void m12073a(SQLiteDatabase sQLiteDatabase, String str) {
        String valueOf = String.valueOf(str);
        sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
    }

    /* renamed from: c */
    private Cursor m12071c() {
        C2469f.m18567e(this.f17649c);
        return this.f17648b.m20896a().query(this.f17649c, f17647a, null, null, null, null, null);
    }

    /* renamed from: d */
    private static String m12070d(String str) {
        String valueOf = String.valueOf(str);
        return valueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(valueOf) : new String("ExoPlayerCacheFileMetadata");
    }

    /* renamed from: b */
    public Map<String, C4630h> m12072b() {
        try {
            Cursor m12071c = m12071c();
            HashMap hashMap = new HashMap(m12071c.getCount());
            while (m12071c.moveToNext()) {
                hashMap.put(m12071c.getString(0), new C4630h(m12071c.getLong(1), m12071c.getLong(2)));
            }
            m12071c.close();
            return hashMap;
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }

    /* renamed from: e */
    public void m12069e(long j) {
        try {
            String hexString = Long.toHexString(j);
            this.f17649c = m12070d(hexString);
            if (C1777c.m20893b(this.f17648b.m20896a(), 2, hexString) == 1) {
                return;
            }
            SQLiteDatabase m20895b = this.f17648b.m20895b();
            m20895b.beginTransactionNonExclusive();
            C1777c.m20891d(m20895b, 2, hexString, 1);
            m12073a(m20895b, this.f17649c);
            String str = this.f17649c;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 108);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
            m20895b.execSQL(sb.toString());
            m20895b.setTransactionSuccessful();
            m20895b.endTransaction();
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }

    /* renamed from: f */
    public void m12068f(String str) {
        C2469f.m18567e(this.f17649c);
        try {
            this.f17648b.m20895b().delete(this.f17649c, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }

    /* renamed from: g */
    public void m12067g(Set<String> set) {
        C2469f.m18567e(this.f17649c);
        try {
            SQLiteDatabase m20895b = this.f17648b.m20895b();
            m20895b.beginTransactionNonExclusive();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                m20895b.delete(this.f17649c, "name = ?", new String[]{it.next()});
            }
            m20895b.setTransactionSuccessful();
            m20895b.endTransaction();
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }

    /* renamed from: h */
    public void m12066h(String str, long j, long j2) {
        C2469f.m18567e(this.f17649c);
        try {
            SQLiteDatabase m20895b = this.f17648b.m20895b();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            m20895b.replaceOrThrow(this.f17649c, null, contentValues);
        } catch (SQLException e) {
            throw new C1775a(e);
        }
    }
}
