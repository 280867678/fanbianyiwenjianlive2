package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$18 implements SQLiteEventStore.Producer {

    /* renamed from: a */
    public final SQLiteDatabase f13658a;

    public SQLiteEventStore$$Lambda$18(SQLiteDatabase sQLiteDatabase) {
        this.f13658a = sQLiteDatabase;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Producer m30855a(SQLiteDatabase sQLiteDatabase) {
        return new SQLiteEventStore$$Lambda$18(sQLiteDatabase);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
    /* renamed from: a */
    public Object mo30845a() {
        return this.f13658a.beginTransaction();
    }
}
