package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$9 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final SQLiteEventStore f13669a;

    /* renamed from: b */
    public final TransportContext f13670b;

    public SQLiteEventStore$$Lambda$9(SQLiteEventStore sQLiteEventStore, TransportContext transportContext) {
        this.f13669a = sQLiteEventStore;
        this.f13670b = transportContext;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30846a(SQLiteEventStore sQLiteEventStore, TransportContext transportContext) {
        return new SQLiteEventStore$$Lambda$9(sQLiteEventStore, transportContext);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30890a(this.f13669a, this.f13670b, (SQLiteDatabase) obj);
    }
}
