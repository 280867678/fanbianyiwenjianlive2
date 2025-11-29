package com.kuaishou.weapon.p0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.kuaishou.weapon.p0.ˈ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0171 {

    /* renamed from: ʻʻ  reason: contains not printable characters */
    public static final String f400 = "pc";

    /* renamed from: ʼʼ  reason: contains not printable characters */
    public static C0171 f401 = null;

    /* renamed from: ʽʽ  reason: contains not printable characters */
    public static final String f402 = "cbl";

    /* renamed from: ˆ  reason: contains not printable characters */
    public static final String f403 = "k";

    /* renamed from: ˈ  reason: contains not printable characters */
    public static final String f404 = "p";

    /* renamed from: ˉ  reason: contains not printable characters */
    public static final String f405 = "v";

    /* renamed from: ˊ  reason: contains not printable characters */
    public static final String f406 = "l";

    /* renamed from: ˋ  reason: contains not printable characters */
    public static final String f407 = "i";

    /* renamed from: ˎ  reason: contains not printable characters */
    public static final String f408 = "a";

    /* renamed from: ˏ  reason: contains not printable characters */
    public static final String f409 = "s";

    /* renamed from: ˑ  reason: contains not printable characters */
    public static final String f410 = "n";

    /* renamed from: י  reason: contains not printable characters */
    public static final String f411 = "u";

    /* renamed from: ـ  reason: contains not printable characters */
    public static final String f412 = "c";

    /* renamed from: ٴ  reason: contains not printable characters */
    public static final String f413 = "r";

    /* renamed from: ᐧ  reason: contains not printable characters */
    public static final String f414 = "b";

    /* renamed from: ᐧᐧ  reason: contains not printable characters */
    public static final String f415 = "dm";

    /* renamed from: ᴵ  reason: contains not printable characters */
    public static final String f416 = "m";

    /* renamed from: ᴵᴵ  reason: contains not printable characters */
    public static final String f417 = "rm";

    /* renamed from: ᵎ  reason: contains not printable characters */
    public static final String f418 = "el";

    /* renamed from: ᵔ  reason: contains not printable characters */
    public static final String f419 = "ail";

    /* renamed from: ᵢ  reason: contains not printable characters */
    public static final String f420 = "aps";

    /* renamed from: ⁱ  reason: contains not printable characters */
    public static final String f421 = "dp";

    /* renamed from: ﹳ  reason: contains not printable characters */
    public static final String f422 = "pcn";

    /* renamed from: ﹶ  reason: contains not printable characters */
    public static final String f423 = "pst";

    /* renamed from: ﾞ  reason: contains not printable characters */
    public static final String f424 = "d";

    /* renamed from: ﾞﾞ  reason: contains not printable characters */
    public static final String f425 = "at";

    /* renamed from: ʻ  reason: contains not printable characters */
    public int f426 = 1;

    /* renamed from: ʼ  reason: contains not printable characters */
    public String f427 = "create table wp(k INTEGER PRIMARY KEY ON CONFLICT ABORT,p TEXT UNIQUE ON CONFLICT ABORT,v TEXT,n INTEGER,s INTEGER,i INTEGER,u INTEGER,el INTEGER,c INTEGER,r INTEGER,aps INTEGER,dp TEXT,pcn TEXT,b TEXT,m TEXT,ail BLOB,pst INTEGER,d INTEGER,at INTEGER,dm TEXT,rm INTEGER,l TEXT,pc INTEGER DEFAULT -1,a TEXT,cbl INTEGER)";

    /* renamed from: ʽ  reason: contains not printable characters */
    public C0172 f428;

    /* renamed from: ʾ  reason: contains not printable characters */
    public SQLiteDatabase f429;

    /* renamed from: ʿ  reason: contains not printable characters */
    public Context f430;

    /* renamed from: com.kuaishou.weapon.p0.ˈ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class C0172 extends SQLiteOpenHelper {
        public C0172(Context context) {
            super(context, C0224.f711, (SQLiteDatabase.CursorFactory) null, C0171.this.f426);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(C0171.this.f427);
            } catch (Throwable unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i >= 3 || i2 < 3) {
                return;
            }
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE wp ADD COLUMN pc INTEGER  DEFAULT -1");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }

    public C0171(Context context) {
        this.f430 = context.getApplicationContext();
        this.f428 = new C0172(context.getApplicationContext());
        try {
            if (!context.getFilesDir().getParentFile().exists()) {
                return;
            }
            this.f429 = this.f428.getWritableDatabase();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static synchronized C0171 m1843(Context context) {
        C0171 c0171;
        synchronized (C0171.class) {
            if (f401 == null) {
                f401 = new C0171(context);
            }
            c0171 = f401;
        }
        return c0171;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public int m1845(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("u", Integer.valueOf(i2));
            SQLiteDatabase sQLiteDatabase = this.f429;
            return sQLiteDatabase.update(C0224.f712, contentValues, "k=" + i, null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public long m1846(C0169 c0169) {
        long j = 0;
        if (c0169 == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(f410, Integer.valueOf(c0169.f375));
        contentValues.put(f420, Integer.valueOf(c0169.f389));
        contentValues.put("p", c0169.f376);
        contentValues.put("a", c0169.f378);
        contentValues.put(f406, c0169.f381);
        contentValues.put("v", c0169.f377);
        contentValues.put(f421, c0169.f387);
        contentValues.put("a", c0169.f378);
        contentValues.put(f422, c0169.f388);
        contentValues.put(f423, Long.valueOf(c0169.f392));
        contentValues.put(f417, Integer.valueOf(c0169.f396));
        contentValues.put(f425, Integer.valueOf(c0169.f390));
        contentValues.put(f400, Integer.valueOf(c0169.f397));
        contentValues.put(f402, Integer.valueOf(c0169.f398 ? 1 : 0));
        if (!TextUtils.isEmpty(c0169.f383)) {
            contentValues.put(f415, c0169.f383);
        }
        try {
            if (m1858(c0169.f374)) {
                j = this.f429.update(C0224.f712, contentValues, "k=" + c0169.f374, null);
            } else {
                contentValues.put(f403, Integer.valueOf(c0169.f374));
                j = this.f429.insert(C0224.f712, null, contentValues);
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00fd, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00fa, code lost:
        if (r1.isClosed() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00f0, code lost:
        if (r1.isClosed() == false) goto L10;
     */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0169 m1847(int i) {
        Cursor cursor;
        C0169 c0169 = null;
        try {
            cursor = this.f429.query(C0224.f712, null, "k=" + i, null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        C0169 c01692 = new C0169();
                        try {
                            c01692.f374 = i;
                            c01692.f375 = cursor.getInt(cursor.getColumnIndex(f410));
                            c01692.f376 = cursor.getString(cursor.getColumnIndex("p"));
                            c01692.f378 = cursor.getString(cursor.getColumnIndex("a"));
                            c01692.f381 = cursor.getString(cursor.getColumnIndex(f406));
                            c01692.f377 = cursor.getString(cursor.getColumnIndex("v"));
                            c01692.f387 = cursor.getString(cursor.getColumnIndex(f421));
                            c01692.f389 = cursor.getInt(cursor.getColumnIndex(f420));
                            c01692.f388 = cursor.getString(cursor.getColumnIndex(f422));
                            c01692.f390 = cursor.getInt(cursor.getColumnIndex(f425));
                            c01692.f392 = cursor.getLong(cursor.getColumnIndex(f423));
                            c01692.f393 = cursor.getInt(cursor.getColumnIndex(f424));
                            c01692.f396 = cursor.getInt(cursor.getColumnIndex(f417));
                            c01692.f383 = cursor.getString(cursor.getColumnIndex(f415));
                            c01692.f397 = cursor.getInt(cursor.getColumnIndex(f400));
                            boolean z = true;
                            if (cursor.getInt(cursor.getColumnIndex(f402)) != 1) {
                                z = false;
                            }
                            c01692.f398 = z;
                            c0169 = c01692;
                        } catch (Throwable unused) {
                            c0169 = c01692;
                            if (cursor != null) {
                            }
                            return c0169;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (cursor != null) {
            }
        } catch (Throwable unused3) {
            cursor = null;
        }
        return c0169;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1848() {
        ArrayList<C0169> arrayList = new ArrayList();
        for (C0169 c0169 : m1852()) {
            if (!C0154.m1776(c0169.f378)) {
                arrayList.add(c0169);
            }
        }
        try {
            C0167 m1826 = C0167.m1826();
            for (C0169 c01692 : arrayList) {
                if (m1826 != null) {
                    m1826.m1833(c01692.f378);
                }
                SQLiteDatabase sQLiteDatabase = this.f429;
                sQLiteDatabase.delete(C0224.f712, "k=" + c01692.f374, null);
                if (C0167.f370 != null && !C0167.f370.contains(Integer.valueOf(c01692.f374))) {
                    C0154.m1778(this.f430.getFilesDir().getCanonicalPath() + C0224.f704 + c01692.f374);
                }
                if (m1826.m1829() != null && m1826.m1829().get(c01692.f376) != null) {
                    C0154.m1778(this.f430.getFileStreamPath(c01692.f376).getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1849(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f429.delete(C0224.f712, "p=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
        if (r11.isClosed() == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
        if (r11.isClosed() == false) goto L10;
     */
    /* renamed from: ʼ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m1850(int i) {
        Cursor cursor;
        int i2 = 0;
        try {
            SQLiteDatabase sQLiteDatabase = this.f429;
            String[] strArr = {f410};
            cursor = sQLiteDatabase.query(C0224.f712, strArr, "k=" + i, null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        i2 = cursor.getInt(cursor.getColumnIndex(f410));
                    }
                } catch (Throwable unused) {
                    if (cursor != null) {
                    }
                    return i2;
                }
            }
            if (cursor != null) {
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00f9, code lost:
        if (r12.isClosed() == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0106, code lost:
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0103, code lost:
        if (r12.isClosed() == false) goto L13;
     */
    /* renamed from: ʼ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0169 m1851(String str) {
        Cursor cursor;
        C0169 c0169 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            boolean z = true;
            cursor = this.f429.query(C0224.f712, null, "p=?", new String[]{str}, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        C0169 c01692 = new C0169();
                        try {
                            c01692.f374 = cursor.getInt(cursor.getColumnIndex(f403));
                            c01692.f375 = cursor.getInt(cursor.getColumnIndex(f410));
                            c01692.f376 = cursor.getString(cursor.getColumnIndex("p"));
                            c01692.f378 = cursor.getString(cursor.getColumnIndex("a"));
                            c01692.f381 = cursor.getString(cursor.getColumnIndex(f406));
                            c01692.f377 = cursor.getString(cursor.getColumnIndex("v"));
                            c01692.f387 = cursor.getString(cursor.getColumnIndex(f421));
                            c01692.f389 = cursor.getInt(cursor.getColumnIndex(f420));
                            c01692.f388 = cursor.getString(cursor.getColumnIndex(f422));
                            c01692.f390 = cursor.getInt(cursor.getColumnIndex(f425));
                            c01692.f392 = cursor.getLong(cursor.getColumnIndex(f423));
                            c01692.f393 = cursor.getInt(cursor.getColumnIndex(f424));
                            c01692.f396 = cursor.getInt(cursor.getColumnIndex(f417));
                            c01692.f383 = cursor.getString(cursor.getColumnIndex(f415));
                            c01692.f397 = cursor.getInt(cursor.getColumnIndex(f400));
                            if (cursor.getInt(cursor.getColumnIndex(f402)) != 1) {
                                z = false;
                            }
                            c01692.f398 = z;
                            c0169 = c01692;
                        } catch (Throwable unused) {
                            c0169 = c01692;
                            if (cursor != null) {
                            }
                            return c0169;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (cursor != null) {
            }
        } catch (Throwable unused3) {
            cursor = null;
        }
        return c0169;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b4, code lost:
        if (r1.isClosed() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x00aa, code lost:
        if (r1.isClosed() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00b6, code lost:
        r1.close();
     */
    /* renamed from: ʼ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C0169> m1852() {
        Cursor cursor;
        ArrayList arrayList = new ArrayList();
        try {
            cursor = this.f429.query(C0224.f712, null, null, null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        C0169 c0169 = new C0169();
                        c0169.f374 = cursor.getInt(cursor.getColumnIndex(f403));
                        c0169.f376 = cursor.getString(cursor.getColumnIndex("p"));
                        c0169.f378 = cursor.getString(cursor.getColumnIndex("a"));
                        c0169.f381 = cursor.getString(cursor.getColumnIndex(f406));
                        c0169.f377 = cursor.getString(cursor.getColumnIndex("v"));
                        c0169.f392 = cursor.getLong(cursor.getColumnIndex(f423));
                        c0169.f393 = cursor.getInt(cursor.getColumnIndex(f424));
                        c0169.f396 = cursor.getInt(cursor.getColumnIndex(f417));
                        c0169.f397 = cursor.getInt(cursor.getColumnIndex(f400));
                        boolean z = true;
                        if (cursor.getInt(cursor.getColumnIndex(f402)) != 1) {
                            z = false;
                        }
                        c0169.f398 = z;
                        arrayList.add(c0169);
                    } catch (Throwable unused) {
                        if (cursor != null) {
                        }
                        return arrayList;
                    }
                }
            }
            if (cursor != null) {
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        return arrayList;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1853(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f410, Integer.valueOf(i2));
            SQLiteDatabase sQLiteDatabase = this.f429;
            sQLiteDatabase.update(C0224.f712, contentValues, "k=" + i, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1854() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(f410, (Integer) 0);
        try {
            this.f429.update(C0224.f712, contentValues, "n=-1", null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1855(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(f400, Integer.valueOf(i2));
            SQLiteDatabase sQLiteDatabase = this.f429;
            sQLiteDatabase.update(C0224.f712, contentValues, "k=" + i, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
        if (r11.isClosed() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r11.isClosed() == false) goto L11;
     */
    /* renamed from: ʽ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m1856(int i) {
        Cursor cursor;
        boolean z = false;
        try {
            SQLiteDatabase sQLiteDatabase = this.f429;
            cursor = sQLiteDatabase.query(C0224.f712, new String[]{"s"}, "k=" + i, null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        if (cursor.getInt(cursor.getColumnIndex("s")) == 1) {
                            z = true;
                        }
                    }
                } catch (Throwable unused) {
                    if (cursor != null) {
                    }
                    return z;
                }
            }
            if (cursor != null) {
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        return z;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public void m1857() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("u", (Integer) 0);
        try {
            this.f429.update(C0224.f712, contentValues, "u=1", null);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        if (r10.isClosed() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0034, code lost:
        if (r10.isClosed() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0041, code lost:
        r10.close();
     */
    /* renamed from: ʾ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m1858(int i) {
        Cursor cursor;
        boolean z = false;
        try {
            cursor = this.f429.query(C0224.f712, new String[]{"p"}, "k=" + i, null, null, null, null);
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        z = true;
                    }
                } catch (Throwable unused) {
                    if (cursor != null) {
                    }
                    return z;
                }
            }
            if (cursor != null) {
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        return z;
    }
}
