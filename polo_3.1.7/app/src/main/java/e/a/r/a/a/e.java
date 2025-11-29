package e.a.r.a.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* compiled from: TransferDatabaseHelper.java */
/* loaded from: classes.dex */
public class e extends SQLiteOpenHelper {

    /* renamed from: b  reason: collision with root package name */
    public int f7674b;

    public e(Context context) {
        this(context, 6);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        i.a(sQLiteDatabase, this.f7674b);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        i.a(sQLiteDatabase, i2, i3);
    }

    public e(Context context, int i2) {
        super(context, "awss3transfertable.db", (SQLiteDatabase.CursorFactory) null, i2);
        this.f7674b = i2;
    }
}
