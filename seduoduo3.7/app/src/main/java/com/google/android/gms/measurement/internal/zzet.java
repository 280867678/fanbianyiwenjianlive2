package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzet extends zzg {

    /* renamed from: c */
    public final zzes f21343c = new zzes(this, mo22088f(), "google_app_measurement_local.db");

    /* renamed from: d */
    public boolean f21344d;

    public zzet(zzgb zzgbVar) {
        super(zzgbVar);
    }

    @WorkerThread
    /* renamed from: A */
    public final void m22613A() {
        mo22342c();
        try {
            int delete = m22610D().delete("messages", null, null) + 0;
            if (delete > 0) {
                mo22086h().m22590A().m22566a("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            mo22086h().m22576s().m22566a("Error resetting local analytics data. error", e);
        }
    }

    @WorkerThread
    /* renamed from: B */
    public final boolean m22612B() {
        return m22607a(3, new byte[0]);
    }

    @WorkerThread
    /* renamed from: C */
    public final boolean m22611C() {
        mo22342c();
        if (this.f21344d || !m22609E()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase D = m22610D();
                if (D == null) {
                    this.f21344d = true;
                    if (D != null) {
                        D.close();
                    }
                    return false;
                }
                D.beginTransaction();
                D.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                D.setTransactionSuccessful();
                D.endTransaction();
                if (D != null) {
                    D.close();
                }
                return true;
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i);
                i += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteFullException e) {
                mo22086h().m22576s().m22566a("Error deleting app launch break from local database", e);
                this.f21344d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e2) {
                if (0 != 0) {
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                        throw th;
                    }
                }
                mo22086h().m22576s().m22566a("Error deleting app launch break from local database", e2);
                this.f21344d = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        mo22086h().m22573v().m22567a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: D */
    public final SQLiteDatabase m22610D() throws SQLiteException {
        if (this.f21344d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f21343c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f21344d = true;
        return null;
    }

    @VisibleForTesting
    /* renamed from: E */
    public final boolean m22609E() {
        return mo22088f().getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m22607a(int r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzet.m22607a(int, byte[]):boolean");
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* renamed from: y */
    public final boolean mo22167y() {
        return false;
    }

    /* renamed from: a */
    public final boolean m22605a(zzar zzarVar) {
        Parcel obtain = Parcel.obtain();
        zzarVar.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return m22607a(0, marshall);
        }
        mo22086h().m22575t().m22567a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    /* renamed from: a */
    public final boolean m22604a(zzkw zzkwVar) {
        Parcel obtain = Parcel.obtain();
        zzkwVar.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return m22607a(1, marshall);
        }
        mo22086h().m22575t().m22567a("User property too long for local database. Sending directly to service");
        return false;
    }

    /* renamed from: a */
    public final boolean m22603a(zzw zzwVar) {
        m22339j();
        byte[] a = zzkx.m22017a((Parcelable) zzwVar);
        if (a.length <= 131072) {
            return m22607a(2, a);
        }
        mo22086h().m22575t().m22567a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f3 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable> m22608a(int r22) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzet.m22608a(int):java.util.List");
    }

    /* renamed from: a */
    public static long m22606a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
            if (cursor.moveToFirst()) {
                return cursor.getLong(0);
            }
            if (cursor == null) {
                return -1L;
            }
            cursor.close();
            return -1L;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }
}
