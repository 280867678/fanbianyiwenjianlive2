package tencent.p555r4;

import android.database.sqlite.SQLiteDatabase;
import tencent.p555r4.SchemaManager;

/* compiled from: lambda */
/* renamed from: tencent.r4.r */
/* loaded from: classes.dex */
public final /* synthetic */ class C4752r implements SchemaManager.AbstractC4744a {

    /* renamed from: a */
    public static final /* synthetic */ C4752r f18544a = new C4752r();

    @Override // tencent.p555r4.SchemaManager.AbstractC4744a
    /* renamed from: a */
    public final void mo4422a(SQLiteDatabase sQLiteDatabase) {
        String str = SchemaManager.f18518c;
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }
}
