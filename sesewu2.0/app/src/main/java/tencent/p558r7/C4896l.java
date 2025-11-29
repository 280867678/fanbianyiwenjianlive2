package tencent.p558r7;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.analytics.pro.UContent;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.l */
/* loaded from: classes.dex */
public final class C4896l extends SQLiteOpenHelper {

    /* renamed from: a */
    public final /* synthetic */ C4908m f19046a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4896l(C4908m mVar, Context context) {
        super(context, "google_app_measurement.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f19046a = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.database.sqlite.SQLiteDatabase getWritableDatabase() {
        /*
            r6 = this;
            tencent.r7.m r0 = r6.f19046a
            tencent.r7.r9 r1 = r0.f19085e
            tencent.r7.i5 r0 = r0.f18755a
            tencent.r7.g r0 = r0.f18955g
            long r2 = r1.f19373b
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L11
            goto L26
        L11:
            tencent.i7.b r0 = r1.f19372a
            tencent.i7.c r0 = (tencent.p279i7.C2384c) r0
            java.util.Objects.requireNonNull(r0)
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r0 = r1.f19373b
            long r2 = r2 - r0
            r0 = 3600000(0x36ee80, double:1.7786363E-317)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L28
        L26:
            r0 = 1
            goto L29
        L28:
            r0 = 0
        L29:
            if (r0 == 0) goto L93
            android.database.sqlite.SQLiteDatabase r0 = super.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L30
            return r0
        L30:
            tencent.r7.m r0 = r6.f19046a
            tencent.r7.r9 r0 = r0.f19085e
            tencent.i7.b r1 = r0.f19372a
            tencent.i7.c r1 = (tencent.p279i7.C2384c) r1
            java.util.Objects.requireNonNull(r1)
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.f19373b = r1
            tencent.r7.m r0 = r6.f19046a
            tencent.r7.i5 r0 = r0.f18755a
            tencent.r7.z3 r0 = r0.mo4174d()
            tencent.r7.x3 r0 = r0.f19578f
            java.lang.String r1 = "Opening the database failed, dropping and recreating it"
            r0.m3909a(r1)
            tencent.r7.m r0 = r6.f19046a
            tencent.r7.i5 r0 = r0.f18755a
            tencent.r7.g r0 = r0.f18955g
            java.lang.String r0 = "google_app_measurement.db"
            tencent.r7.m r1 = r6.f19046a
            tencent.r7.i5 r1 = r1.f18755a
            android.content.Context r1 = r1.f18949a
            java.io.File r1 = r1.getDatabasePath(r0)
            boolean r1 = r1.delete()
            if (r1 != 0) goto L77
            tencent.r7.m r1 = r6.f19046a
            tencent.r7.i5 r1 = r1.f18755a
            tencent.r7.z3 r1 = r1.mo4174d()
            tencent.r7.x3 r1 = r1.f19578f
            java.lang.String r2 = "Failed to delete corrupted db file"
            r1.m3908b(r2, r0)
        L77:
            android.database.sqlite.SQLiteDatabase r0 = super.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L82
            tencent.r7.m r1 = r6.f19046a     // Catch: android.database.sqlite.SQLiteException -> L82
            tencent.r7.r9 r1 = r1.f19085e     // Catch: android.database.sqlite.SQLiteException -> L82
            r1.f19373b = r4     // Catch: android.database.sqlite.SQLiteException -> L82
            return r0
        L82:
            r0 = move-exception
            tencent.r7.m r1 = r6.f19046a
            tencent.r7.i5 r1 = r1.f18755a
            tencent.r7.z3 r1 = r1.mo4174d()
            tencent.r7.x3 r1 = r1.f19578f
            java.lang.String r2 = "Failed to open freshly created database"
            r1.m3908b(r2, r0)
            throw r0
        L93:
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException
            java.lang.String r1 = "Database open failed"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4896l.getWritableDatabase():android.database.sqlite.SQLiteDatabase");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C5817h0.m2504L0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, UContent.f3514ao, "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", C4908m.f19076f);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", null);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", C4908m.f19077g);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", C4908m.f19078h);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", C4908m.f19080j);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", null);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", C4908m.f19079i);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", C4908m.f19081k);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", C4908m.f19082l);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", null);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", C4908m.f19083m);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", null);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", null);
        C5817h0.m2522C0(this.f19046a.f18755a.mo4174d(), sQLiteDatabase, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", null);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
