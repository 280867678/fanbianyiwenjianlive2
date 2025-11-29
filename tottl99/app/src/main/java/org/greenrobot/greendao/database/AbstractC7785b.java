package org.greenrobot.greendao.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: org.greenrobot.greendao.database.b */
/* loaded from: classes2.dex */
public abstract class AbstractC7785b extends SQLiteOpenHelper {

    /* renamed from: a */
    private final Context f27969a;

    /* renamed from: b */
    private final String f27970b;

    /* renamed from: c */
    private final int f27971c;

    /* renamed from: d */
    private boolean f27972d;

    public AbstractC7785b(Context context, String str, int i) {
        this(context, str, null, i);
    }

    public AbstractC7785b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f27972d = true;
        this.f27969a = context;
        this.f27970b = str;
        this.f27971c = i;
    }

    /* renamed from: B */
    protected AbstractC7784a mo26474B(SQLiteDatabase sQLiteDatabase) {
        return new C7789f(sQLiteDatabase);
    }

    /* renamed from: b */
    public abstract void mo13759b(AbstractC7784a abstractC7784a);

    /* renamed from: d */
    public void mo26475d(AbstractC7784a abstractC7784a) {
    }

    /* renamed from: l */
    public abstract void mo13758l(AbstractC7784a abstractC7784a, int i, int i2);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        mo13759b(mo26474B(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        mo26475d(mo26474B(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        mo13758l(mo26474B(sQLiteDatabase), i, i2);
    }
}
