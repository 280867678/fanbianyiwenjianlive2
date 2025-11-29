package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.openadsdk.c.l;
import com.bytedance.sdk.openadsdk.c.n;
import com.bytedance.sdk.openadsdk.i.g;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DBHelper.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f2133c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private c f2134a;

    /* renamed from: b  reason: collision with root package name */
    private Context f2135b;

    /* compiled from: DBHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.f$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًًٌٌَََُُِِِّٟٜٕٕٟٟٖٚٗٚٔٗٙٞٓٔٞ٘ٓٚٞٓٙٚٔٛ  reason: not valid java name and contains not printable characters */
        private static int m1341(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 61346144;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًَُُِّّْْْٜٟٜٖٟٜٜٜٜٖٛٞٗٗٚٔٚٔٝٝٝٞٙٛٙٓٓ  reason: not valid java name and contains not printable characters */
        private static String m1342(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42354));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49349));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 220));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: DBHelper.java */
    /* loaded from: classes.dex */
    private class b extends AbstractCursor {
        private b() {
        }

        /* renamed from: ًًًٍََُُِِّّٖٖٟٕٖٓٚٗٓٞٞٚٗٛ٘ٚٚ٘ٓٙٙٛٔٓ٘ٛ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m1351(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58122));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17114));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4135));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍُُِّّّْٟٕٖٕٜٕٗٛٛٗٚٝٙ٘ٓٔٙ٘ٗٔ٘ٔٚٝ٘ٔٛ٘  reason: not valid java name and contains not printable characters */
        private static int m1352(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-728787056);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i2) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i2) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i2) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i2) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i2) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i2) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i2) {
            return true;
        }

        /* synthetic */ b(f fVar, AnonymousClass1 r2) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context) {
        try {
            this.f2135b = context == null ? n.a() : StubApp.getOrigApplicationContext(context.getApplicationContext());
            if (this.f2134a == null) {
                this.f2134a = new c();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context c() {
        Context context = this.f2135b;
        return context == null ? n.a() : context;
    }

    public c a() {
        return this.f2134a;
    }

    /* compiled from: DBHelper.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: b  reason: collision with root package name */
        private SQLiteDatabase f2150b = null;

        public c() {
        }

        private synchronized void d() {
            boolean e2;
            try {
                synchronized (f.f2133c) {
                    if (this.f2150b == null || !this.f2150b.isOpen()) {
                        this.f2150b = new a(f.this.c()).getWritableDatabase();
                        this.f2150b.setLockingEnabled(false);
                    }
                }
            } finally {
                if (e2) {
                    throw th;
                }
            }
        }

        private synchronized boolean e() {
            boolean z;
            SQLiteDatabase sQLiteDatabase = this.f2150b;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    z = true;
                }
            }
            z = false;
            return z;
        }

        /* renamed from: ًًًٌٍٍُِِّْْْٕٖٖٟٖٜٙٝٗٗٝٙٙ٘ٗٚ٘ٞٞٞٞٝٝٔٝٔٔ  reason: not valid java name and contains not printable characters */
        private static String m1353(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24876));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 63135));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6892));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًََََََُُُِِّّّٜٟٕٕٖٜٜٟٞٔٙٗٝٛٙٛٙٝٝٝٚٝ٘ٗٞ  reason: not valid java name and contains not printable characters */
        private static int m1354(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 66056403;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public synchronized void a(String str) throws SQLException {
            try {
                d();
                this.f2150b.execSQL(str);
            } catch (Throwable th) {
                if (e()) {
                    throw th;
                }
            }
        }

        public synchronized void b() {
            d();
            if (this.f2150b != null) {
                this.f2150b.setTransactionSuccessful();
            }
        }

        public synchronized void c() {
            d();
            if (this.f2150b != null) {
                this.f2150b.endTransaction();
            }
        }

        public synchronized Cursor a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursor;
            try {
                d();
                cursor = this.f2150b.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                th.printStackTrace();
                b bVar = new b(f.this, null);
                if (!e()) {
                    cursor = bVar;
                } else {
                    throw th;
                }
            }
            return cursor;
        }

        public synchronized int a(String str, ContentValues contentValues, String str2, String[] strArr) {
            int i2;
            try {
                d();
                i2 = this.f2150b.update(str, contentValues, str2, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (!e()) {
                    i2 = 0;
                } else {
                    throw e2;
                }
            }
            return i2;
        }

        public synchronized long a(String str, String str2, ContentValues contentValues) {
            long j2;
            try {
                d();
                j2 = this.f2150b.insert(str, str2, contentValues);
            } catch (Exception e2) {
                e2.printStackTrace();
                j2 = -1;
                if (e()) {
                    throw e2;
                }
            }
            return j2;
        }

        public synchronized int a(String str, String str2, String[] strArr) {
            int i2;
            try {
                d();
                i2 = this.f2150b.delete(str, str2, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
                if (!e()) {
                    i2 = 0;
                } else {
                    throw e2;
                }
            }
            return i2;
        }

        public synchronized void a() {
            d();
            if (this.f2150b != null) {
                this.f2150b.beginTransaction();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DBHelper.java */
    /* loaded from: classes.dex */
    public class a extends SQLiteOpenHelper {

        /* renamed from: a  reason: collision with root package name */
        final Context f2136a;

        public a(Context context) {
            super(context, m1343("链ॿ㔦ﾏ铯॥㔺ﾛ铡थ㔭ﾝ").intern(), (SQLiteDatabase.CursorFactory) null, 6);
            this.f2136a = context;
        }

        private void a(SQLiteDatabase sQLiteDatabase, Context context) {
            s.b(m1343("铎ॉ㔁ﾚ铦ॻ㔬ﾍ").intern(), m1343("铣॥㔠ﾋ铎ॉ㕧\uffd1钤थ㕧\uffd1钤थ").intern());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.c.f.e());
            sQLiteDatabase.execSQL(n.g());
            sQLiteDatabase.execSQL(l.e());
            sQLiteDatabase.execSQL(g.b());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.widget.webview.a.a.d());
        }

        private ArrayList<String> b(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            try {
                Cursor rawQuery = sQLiteDatabase.rawQuery(m1343("铹८㔥ﾚ铩ॿ㕩ﾑ铫०㔬\uffdf铬ॹ㔦ﾒ钪\u0978㔸ﾓ铣ॿ㔬ﾠ铧४㔺ﾋ铯ॹ㕩ﾈ铢८㔻ﾚ钪ॿ㔰ﾏ铯श㕮ﾋ铫३㔥ﾚ钭फ㔦ﾍ铮८㔻\uffdf铨ॲ㕩ﾑ铫०㔬").intern(), null);
                if (rawQuery != null) {
                    while (rawQuery.moveToNext()) {
                        String string = rawQuery.getString(0);
                        if (!string.equals(m1343("铫॥㔭ﾍ铥ॢ㔭ﾠ铧८㔽ﾞ铮४㔽ﾞ").intern()) && !string.equals(m1343("铹ॺ㔥ﾖ链८㔖ﾌ铯ॺ㔼ﾚ铤२㔬").intern())) {
                            arrayList.add(string);
                        }
                    }
                    rawQuery.close();
                }
            } catch (Exception unused) {
            }
            return arrayList;
        }

        /* renamed from: ًًًًٌٌٍٍٍَُُِِّّّّْْٜٖٜٕٖٖٜٕٕٖٚٔٛٓٛٝٗٚٝٚ  reason: not valid java name and contains not printable characters */
        private static String m1343(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38026));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2315));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13641));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٌٍٍٍَُُِّّْٜٜٖٜٖٜٖٜٟٙٝٙٞٛٛٚٝٔٗٙٙٗ  reason: not valid java name and contains not printable characters */
        private static int m1344(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1813241817);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                a(sQLiteDatabase, this.f2136a);
            } catch (Throwable unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            String intern = m1343("铎ॉ㔁ﾚ铦ॻ㔬ﾍ").intern();
            try {
                s.b(intern, m1343("铥॥㔜ﾏ铭ॹ㔨ﾛ铯थ㕧\uffd1钤汻嘧ꅬ\ue6c2渧明腘钤थ㕧\uffd1钤।㔥ﾛ钰").intern() + i2 + m1343("钦॥㔬ﾈ钰").intern() + i3);
                if (i2 > i3) {
                    a(sQLiteDatabase);
                    a(sQLiteDatabase, f.this.f2135b);
                    s.b(intern, m1343("铥॥㔜ﾏ铭ॹ㔨ﾛ铯थ㕧\uffd1Ҍ崚滀眺钤汻嘧ꅬՇ癥㕤귤쩰腣㕧\uffd1钤थ㕧").intern());
                } else {
                    a(sQLiteDatabase, f.this.f2135b);
                }
                if (i2 == 1) {
                    s.b(intern, m1343("铥॥㔜ﾏ铭ॹ㔨ﾛ铯थ㕧\uffd1钤थ圮瞳᳢嬐殳\uffd1钤थ㕧\uffd1").intern());
                } else if (i2 == 2) {
                    sQLiteDatabase.execSQL(m1343("铎ख़㔆ﾯ钪य़㔈ﾽ铆ॎ㕩ﾶ铌फ㔌ﾧ铃क़㔝ﾬ钪ब㔨ﾛ铕ॽ㔠ﾛ铯।㔖ﾖ铤७㔦\uffd8钱").intern());
                } else if (i2 == 3) {
                    sQLiteDatabase.execSQL(n.g());
                } else if (i2 == 4) {
                    sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.widget.webview.a.a.d());
                } else if (i2 == 5) {
                    sQLiteDatabase.execSQL(l.e());
                }
            } catch (Throwable unused) {
            }
        }

        private void a(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> b2 = b(sQLiteDatabase);
            if (b2 != null && b2.size() > 0) {
                Iterator<String> it = b2.iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL(String.format(m1343("铎ख़㔆ﾯ钪य़㔈ﾽ铆ॎ㕩ﾶ铌फ㔌ﾧ铃क़㔝ﾬ钪म㔺\uffdf钱").intern(), it.next()));
                }
            }
        }
    }
}
