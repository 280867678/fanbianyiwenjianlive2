package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$10 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final long f13646a;

    /* renamed from: b */
    public final TransportContext f13647b;

    public SQLiteEventStore$$Lambda$10(long j, TransportContext transportContext) {
        this.f13646a = j;
        this.f13647b = transportContext;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30862a(long j, TransportContext transportContext) {
        return new SQLiteEventStore$$Lambda$10(j, transportContext);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30901a(this.f13646a, this.f13647b, (SQLiteDatabase) obj);
    }
}
