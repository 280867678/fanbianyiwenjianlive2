package tencent.p772y4;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: tencent.y4.b */
/* loaded from: classes.dex */
public interface DatabaseProvider {
    SQLiteDatabase getReadableDatabase();

    SQLiteDatabase getWritableDatabase();
}
