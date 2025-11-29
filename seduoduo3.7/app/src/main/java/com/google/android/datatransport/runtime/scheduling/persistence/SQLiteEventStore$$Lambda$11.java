package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$11 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final SQLiteEventStore f13648a;

    /* renamed from: b */
    public final TransportContext f13649b;

    public SQLiteEventStore$$Lambda$11(SQLiteEventStore sQLiteEventStore, TransportContext transportContext) {
        this.f13648a = sQLiteEventStore;
        this.f13649b = transportContext;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30861a(SQLiteEventStore sQLiteEventStore, TransportContext transportContext) {
        return new SQLiteEventStore$$Lambda$11(sQLiteEventStore, transportContext);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30876b(this.f13648a, this.f13649b, (SQLiteDatabase) obj);
    }
}
