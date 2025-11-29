package tencent.p558r7;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.s3 */
/* loaded from: classes.dex */
public final class C4984s3 extends SQLiteOpenHelper {

    /* renamed from: a */
    public final /* synthetic */ C4996t3 f19381a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4984s3(C4996t3 t3Var, Context context) {
        super(context, "google_app_measurement_local.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f19381a = t3Var;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e) {
            throw e;
        } catch (SQLiteException unused) {
            this.f19381a.f18755a.mo4174d().f19578f.m3909a("Opening the local database failed, dropping and recreating it");
            C4836g gVar = this.f19381a.f18755a.f18955g;
            if (!this.f19381a.f18755a.f18949a.getDatabasePath("google_app_measurement_local.db").delete()) {
                this.f19381a.f18755a.mo4174d().f19578f.m3908b("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e2) {
                this.f19381a.f18755a.mo4174d().f19578f.m3908b("Failed to open local database. Events will bypass local storage", e2);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C5817h0.m2504L0(this.f19381a.f18755a.mo4174d(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        C5817h0.m2522C0(this.f19381a.f18755a.mo4174d(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", null);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
