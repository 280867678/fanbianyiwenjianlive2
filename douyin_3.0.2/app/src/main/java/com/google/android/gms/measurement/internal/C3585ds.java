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
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.VisibleForTesting;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ds */
/* loaded from: classes.dex */
public final class C3585ds extends AbstractC3569dc {

    /* renamed from: a */
    private final C3588dv f20764a = new C3588dv(this, mo15686H_(), "google_app_measurement_local.db");

    /* renamed from: b */
    private boolean f20765b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3585ds(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3569dc
    /* renamed from: z */
    protected final boolean mo16048z() {
        return false;
    }

    @WorkerThread
    /* renamed from: B */
    public final void m16480B() {
        mo15667h();
        mo15665j();
        try {
            int delete = m16477E().delete("messages", null, null) + 0;
            if (delete > 0) {
                mo15690D_().m16431x().m16428a("Reset local analytics data. records", Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16428a("Error resetting local analytics data. error", e);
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
    private final boolean m16474a(int r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3585ds.m16474a(int, byte[]):boolean");
    }

    /* renamed from: a */
    public final boolean m16472a(zzan zzanVar) {
        Parcel obtain = Parcel.obtain();
        zzanVar.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return m16474a(0, marshall);
        }
        mo15690D_().m16436e().m16429a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    /* renamed from: a */
    public final boolean m16471a(zzkj zzkjVar) {
        Parcel obtain = Parcel.obtain();
        zzkjVar.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        if (marshall.length <= 131072) {
            return m16474a(1, marshall);
        }
        mo15690D_().m16436e().m16429a("User property too long for local database. Sending directly to service");
        return false;
    }

    /* renamed from: a */
    public final boolean m16470a(zzv zzvVar) {
        mo15688F_();
        byte[] a = C3748js.m15910a((Parcelable) zzvVar);
        if (a.length <= 131072) {
            return m16474a(2, a);
        }
        mo15690D_().m16436e().m16429a("Conditional user property too long for local database. Sending directly to service");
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
    public final java.util.List<com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable> m16475a(int r21) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3585ds.m16475a(int):java.util.List");
    }

    @WorkerThread
    /* renamed from: C */
    public final boolean m16479C() {
        return m16474a(3, new byte[0]);
    }

    @WorkerThread
    /* renamed from: D */
    public final boolean m16478D() {
        mo15665j();
        mo15667h();
        if (this.f20765b || !m16476F()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase E = m16477E();
                    if (E == null) {
                        this.f20765b = true;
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
                    mo15690D_().m16450J_().m16428a("Error deleting app launch break from local database", e);
                    this.f20765b = true;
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
                mo15690D_().m16450J_().m16428a("Error deleting app launch break from local database", e2);
                this.f20765b = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        mo15690D_().m16436e().m16429a("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    /* renamed from: a */
    private static long m16473a(SQLiteDatabase sQLiteDatabase) {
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
    private final SQLiteDatabase m16477E() throws SQLiteException {
        if (this.f20765b) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f20764a.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f20765b = true;
        return null;
    }

    @VisibleForTesting
    /* renamed from: F */
    private final boolean m16476F() {
        return mo15686H_().getDatabasePath("google_app_measurement_local.db").exists();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed, com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ C3780z mo15685a() {
        return super.mo15685a();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ C3656gi mo15678b() {
        return super.mo15678b();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ C3586dt mo15674c() {
        return super.mo15674c();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3692hr mo15672d() {
        return super.mo15672d();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ C3687hm mo15670e() {
        return super.mo15670e();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ C3585ds mo15669f() {
        return super.mo15669f();
    }

    @Override // com.google.android.gms.measurement.internal.C3597ed
    /* renamed from: u */
    public final /* bridge */ /* synthetic */ C3721it mo15662u() {
        return super.mo15662u();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
