package tencent.p555r4;

import android.database.sqlite.SQLiteDatabase;
import tencent.p555r4.SchemaManager;

/* compiled from: lambda */
/* renamed from: tencent.r4.q */
/* loaded from: classes.dex */
public final /* synthetic */ class C4751q implements SchemaManager.AbstractC4744a {

    /* renamed from: a */
    public static final /* synthetic */ C4751q f18543a = new C4751q();

    @Override // tencent.p555r4.SchemaManager.AbstractC4744a
    /* renamed from: a */
    public final void mo4422a(SQLiteDatabase sQLiteDatabase) {
        String str = SchemaManager.f18518c;
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }
}
