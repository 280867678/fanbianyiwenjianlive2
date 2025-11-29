package tencent.p555r4;

import android.database.sqlite.SQLiteDatabase;
import tencent.p555r4.SchemaManager;

/* compiled from: lambda */
/* renamed from: tencent.r4.u */
/* loaded from: classes.dex */
public final /* synthetic */ class C4755u implements SchemaManager.AbstractC4744a {

    /* renamed from: a */
    public static final /* synthetic */ C4755u f18547a = new C4755u();

    @Override // tencent.p555r4.SchemaManager.AbstractC4744a
    /* renamed from: a */
    public final void mo4422a(SQLiteDatabase sQLiteDatabase) {
        String str = SchemaManager.f18518c;
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(SchemaManager.f18518c);
    }
}
