package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ds */
/* loaded from: classes.dex */
public final class C3948ds extends AbstractC3932dc {

    /* renamed from: a */
    private final C3951dv f22790a = new C3951dv(this, mo18272G_(), "google_app_measurement_local.db");

    /* renamed from: b */
    private boolean f22791b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3948ds(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3932dc
    /* renamed from: z */
    protected final boolean mo18633z() {
        return false;
    }

    @WorkerThread
    /* renamed from: B */
    public final void m19065B() {
        mo18253h();
        mo18251j();
        try {
            int delete = m19062E().delete("messages", null, null) + 0;
            if (delete > 0) {
                mo18276C_().m19016x().m19013a("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19013a("Error resetting local analytics data. error", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0128  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean m19059a(int r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3948ds.m19059a(int, byte[]):boolean");
    }

    /* renamed from: a */
    public final boolean m19057a(zzan zzanVar) {
        Parcel obtain = Parcel.obtain();
        zzanVar.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return m19059a(0, marshall);
        }
        mo18276C_().m19021e().m19014a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    /* renamed from: a */
    public final boolean m19056a(zzkj zzkjVar) {
        Parcel obtain = Parcel.obtain();
        zzkjVar.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return m19059a(1, marshall);
        }
        mo18276C_().m19021e().m19014a("User property too long for local database. Sending directly to service");
        return false;
    }

    /* renamed from: a */
    public final boolean m19055a(zzv zzvVar) {
        mo18274E_();
        byte[] a = C4111js.m18495a((Parcelable) zzvVar);
        if (a.length <= 131072) {
            return m19059a(2, a);
        }
        mo18276C_().m19021e().m19014a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0251 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable> m19060a(int r21) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3948ds.m19060a(int):java.util.List");
    }

    @WorkerThread
    /* renamed from: C */
    public final boolean m19064C() {
        return m19059a(3, new byte[0]);
    }

    @WorkerThread
    /* renamed from: D */
    public final boolean m19063D() {
        mo18251j();
        mo18253h();
        if (this.f22791b || !m19061F()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase E = m19062E();
                    if (E == null) {
                        this.f22791b = true;
                        if (E != null) {
                            E.close();
                        }
                        return false;
                    }
                    E.beginTransaction();
                    E.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    E.setTransactionSuccessful();
                    E.endTransaction();
                    if (E != null) {
                        E.close();
                    }
                    return true;
                } catch (SQLiteFullException e) {
                    mo18276C_().m19035I_().m19013a("Error deleting app launch break from local database", e);
                    this.f22791b = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i);
                i += 20;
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
                mo18276C_().m19035I_().m19013a("Error deleting app launch break from local database", e2);
                this.f22791b = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        mo18276C_().m19021e().m19014a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    /* renamed from: a */
    private static long m19058a(SQLiteDatabase sQLiteDatabase) {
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

    @VisibleForTesting
    @WorkerThread
    /* renamed from: E */
    private final SQLiteDatabase m19062E() throws SQLiteException {
        if (this.f22791b) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f22790a.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f22791b = true;
        return null;
    }

    @VisibleForTesting
    /* renamed from: F */
    private final boolean m19061F() {
        return mo18272G_().getDatabasePath("google_app_measurement_local.db").exists();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed, com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C4143z mo18271a() {
        return super.mo18271a();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C4019gi mo18264b() {
        return super.mo18264b();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3949dt mo18260c() {
        return super.mo18260c();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4055hr mo18258d() {
        return super.mo18258d();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C4050hm mo18256e() {
        return super.mo18256e();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3948ds mo18255f() {
        return super.mo18255f();
    }

    @Override // com.google.android.gms.measurement.internal.C3960ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C4084it mo18248u() {
        return super.mo18248u();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
