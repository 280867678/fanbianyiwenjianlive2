package tencent.p555r4;

import android.database.sqlite.SQLiteDatabase;
import tencent.p555r4.SchemaManager;

/* compiled from: lambda */
/* renamed from: tencent.r4.t */
/* loaded from: classes.dex */
public final /* synthetic */ class C4754t implements SchemaManager.AbstractC4744a {

    /* renamed from: a */
    public static final /* synthetic */ C4754t f18546a = new C4754t();

    @Override // tencent.p555r4.SchemaManager.AbstractC4744a
    /* renamed from: a */
    public final void mo4422a(SQLiteDatabase sQLiteDatabase) {
        String str = SchemaManager.f18518c;
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }
}
