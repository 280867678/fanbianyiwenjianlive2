package org.greenrobot.greendao.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: org.greenrobot.greendao.database.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7813b extends SQLiteOpenHelper {

    /* renamed from: a */
    private final Context f30818a;

    /* renamed from: b */
    private final String f30819b;

    /* renamed from: c */
    private final int f30820c;

    /* renamed from: d */
    private boolean f30821d;

    public AbstractC7813b(Context context, String str, int i) {
        this(context, str, null, i);
    }

    public AbstractC7813b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f30821d = true;
        this.f30818a = context;
        this.f30819b = str;
        this.f30820c = i;
    }

    /* renamed from: B */
    protected AbstractC7812a m123B(SQLiteDatabase sQLiteDatabase) {
        return new C7817f(sQLiteDatabase);
    }

    /* renamed from: b */
    public abstract void mo122b(AbstractC7812a abstractC7812a);

    /* renamed from: d */
    public void m121d(AbstractC7812a abstractC7812a) {
    }

    /* renamed from: l */
    public abstract void mo120l(AbstractC7812a abstractC7812a, int i, int i2);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        mo122b(m123B(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m121d(m123B(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        mo120l(m123B(sQLiteDatabase), i, i2);
    }
}
