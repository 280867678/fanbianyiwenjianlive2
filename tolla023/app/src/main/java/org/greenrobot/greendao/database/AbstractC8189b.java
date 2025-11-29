package org.greenrobot.greendao.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: org.greenrobot.greendao.database.b */
/* loaded from: classes2.dex */
public abstract class AbstractC8189b extends SQLiteOpenHelper {

    /* renamed from: a */
    private final Context f31716a;

    /* renamed from: b */
    private final String f31717b;

    /* renamed from: c */
    private final int f31718c;

    /* renamed from: d */
    private boolean f31719d;

    public AbstractC8189b(Context context, String str, int i) {
        this(context, str, null, i);
    }

    public AbstractC8189b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f31719d = true;
        this.f31716a = context;
        this.f31717b = str;
        this.f31718c = i;
    }

    /* renamed from: D */
    protected AbstractC8188a m123D(SQLiteDatabase sQLiteDatabase) {
        return new C8193f(sQLiteDatabase);
    }

    /* renamed from: b */
    public abstract void mo122b(AbstractC8188a abstractC8188a);

    /* renamed from: d */
    public void m121d(AbstractC8188a abstractC8188a) {
    }

    /* renamed from: n */
    public abstract void mo120n(AbstractC8188a abstractC8188a, int i, int i2);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        mo122b(m123D(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m121d(m123D(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        mo120n(m123D(sQLiteDatabase), i, i2);
    }
}
