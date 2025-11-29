package p067e.p068a.p084r.p085a.p086a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: e.a.r.a.a.e */
/* loaded from: classes.dex */
public class TransferDatabaseHelper extends SQLiteOpenHelper {

    /* renamed from: b */
    public int f11894b;

    public TransferDatabaseHelper(Context context) {
        this(context, 6);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        TransferTable.m10710a(sQLiteDatabase, this.f11894b);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        TransferTable.m10709a(sQLiteDatabase, i, i2);
    }

    public TransferDatabaseHelper(Context context, int i) {
        super(context, "awss3transfertable.db", (SQLiteDatabase.CursorFactory) null, i);
        this.f11894b = i;
    }
}
