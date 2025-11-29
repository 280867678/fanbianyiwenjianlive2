package com.alipay.sdk.tid;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.alipay.sdk.encrypt.C0958b;
import com.alipay.sdk.util.C0984a;
import com.alipay.sdk.util.C0986c;
import java.lang.ref.WeakReference;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.tid.a */
public final class C0981a extends SQLiteOpenHelper {

    /* renamed from: c */
    private WeakReference<Context> f1037c;

    C0981a(Context context) {
        super(context, "msp.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f1037c = new WeakReference<>(context);
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists tb_tid (name text primary key, tid text, key_tid text, dt datetime);");
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("drop table if exists tb_tid");
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo12719a() {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = getWritableDatabase();
            sQLiteDatabase.execSQL("drop table if exists tb_tid");
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                return;
            }
        } catch (Exception e) {
            C0986c.m1317a(e);
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                return;
            }
        } catch (Throwable th) {
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            throw th;
        }
        sQLiteDatabase.close();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002b, code lost:
        if (r2.isOpen() != false) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x005a, code lost:
        if (r2.isOpen() != false) goto L_0x002d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    public String mo12718a(String str, String str2) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        String str3 = null;
        str3 = null;
        r1 = null;
        Cursor cursor2 = null;
        str3 = null;
        str3 = null;
        try {
            sQLiteDatabase = getReadableDatabase();
            try {
                cursor = sQLiteDatabase.rawQuery("select tid from tb_tid where name=?", new String[]{m1281c(str, str2)});
                try {
                    if (cursor.moveToFirst()) {
                        str3 = cursor.getString(0);
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabase != null) {
                    }
                } catch (Exception unused) {
                    if (cursor != null) {
                    }
                    if (sQLiteDatabase != null) {
                    }
                    if (TextUtils.isEmpty(str3)) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                    }
                    sQLiteDatabase.close();
                    throw th;
                }
            } catch (Exception unused2) {
                cursor = null;
                if (cursor != null) {
                }
                if (sQLiteDatabase != null) {
                }
                if (TextUtils.isEmpty(str3)) {
                }
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                }
                sQLiteDatabase.close();
                throw th;
            }
        } catch (Exception unused3) {
            cursor = null;
            sQLiteDatabase = null;
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
            if (TextUtils.isEmpty(str3)) {
            }
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabase = null;
            if (cursor2 != null) {
                cursor2.close();
            }
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            throw th;
        }
        return TextUtils.isEmpty(str3) ? C0958b.m1190b(str3, C0984a.m1307c(this.f1037c.get())) : str3;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002b, code lost:
        if (r2.isOpen() != false) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x005a, code lost:
        if (r2.isOpen() != false) goto L_0x002d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0056  */
    /* renamed from: b */
    public String mo12720b(String str, String str2) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        String str3 = null;
        str3 = null;
        r1 = null;
        Cursor cursor2 = null;
        str3 = null;
        str3 = null;
        try {
            sQLiteDatabase = getReadableDatabase();
            try {
                cursor = sQLiteDatabase.rawQuery("select key_tid from tb_tid where name=?", new String[]{m1281c(str, str2)});
                try {
                    if (cursor.moveToFirst()) {
                        str3 = cursor.getString(0);
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabase != null) {
                    }
                } catch (Exception unused) {
                    if (cursor != null) {
                    }
                    if (sQLiteDatabase != null) {
                    }
                    return str3;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                    }
                    sQLiteDatabase.close();
                    throw th;
                }
            } catch (Exception unused2) {
                cursor = null;
                if (cursor != null) {
                }
                if (sQLiteDatabase != null) {
                }
                return str3;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                }
                sQLiteDatabase.close();
                throw th;
            }
        } catch (Exception unused3) {
            cursor = null;
            sQLiteDatabase = null;
            if (cursor != null) {
                cursor.close();
            }
            if (sQLiteDatabase != null) {
            }
            return str3;
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabase = null;
            if (cursor2 != null) {
                cursor2.close();
            }
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            throw th;
        }
        return str3;
    }

    /* renamed from: c */
    private String m1281c(String str, String str2) {
        return str + str2;
    }
}
