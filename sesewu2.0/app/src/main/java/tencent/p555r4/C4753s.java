package tencent.p555r4;

import android.database.sqlite.SQLiteDatabase;
import tencent.p555r4.SchemaManager;

/* compiled from: lambda */
/* renamed from: tencent.r4.s */
/* loaded from: classes.dex */
public final /* synthetic */ class C4753s implements SchemaManager.AbstractC4744a {

    /* renamed from: a */
    public static final /* synthetic */ C4753s f18545a = new C4753s();

    @Override // tencent.p555r4.SchemaManager.AbstractC4744a
    /* renamed from: a */
    public final void mo4422a(SQLiteDatabase sQLiteDatabase) {
        String str = SchemaManager.f18518c;
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }
}
