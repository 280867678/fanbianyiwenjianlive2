package tencent.p558r7;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.t3 */
/* loaded from: classes.dex */
public final class C4996t3 extends AbstractC4781b4 {

    /* renamed from: c */
    public final C4984s3 f19431c = new C4984s3(this, this.f18755a.f18949a);

    /* renamed from: d */
    public boolean f19432d;

    public C4996t3(C4866i5 i5Var) {
        super(i5Var);
    }

    @Override // tencent.p558r7.AbstractC4781b4
    /* renamed from: k */
    public final boolean mo3936k() {
        return false;
    }

    /* renamed from: l */
    public final SQLiteDatabase m3935l() {
        if (this.f19432d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f19431c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f19432d = true;
        return null;
    }

    /* renamed from: m */
    public final void m3934m() {
        int delete;
        mo4266h();
        try {
            SQLiteDatabase l = m3935l();
            if (l != null && (delete = l.delete("messages", null, null)) > 0) {
                this.f18755a.mo4174d().f19586n.m3908b("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            this.f18755a.mo4174d().f19578f.m3908b("Error resetting local analytics data. error", e);
        }
    }

    /* renamed from: n */
    public final boolean m3933n() {
        mo4266h();
        if (!this.f19432d && this.f18755a.f18949a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase l = m3935l();
                    if (l == null) {
                        this.f19432d = true;
                        return false;
                    }
                    l.beginTransaction();
                    l.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    l.setTransactionSuccessful();
                    l.endTransaction();
                    l.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e) {
                    this.f18755a.mo4174d().f19578f.m3908b("Error deleting app launch break from local database", e);
                    this.f19432d = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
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
                    this.f18755a.mo4174d().f19578f.m3908b("Error deleting app launch break from local database", e2);
                    this.f19432d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.f18755a.mo4174d().f19581i.m3909a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012a  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m3932o(int r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4996t3.m3932o(int, byte[]):boolean");
    }
}
