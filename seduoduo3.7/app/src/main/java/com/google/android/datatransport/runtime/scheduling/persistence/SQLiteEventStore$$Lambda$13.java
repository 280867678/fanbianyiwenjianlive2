package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$13 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final long f13651a;

    public SQLiteEventStore$$Lambda$13(long j) {
        this.f13651a = j;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30859a(long j) {
        return new SQLiteEventStore$$Lambda$13(j);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        Integer valueOf;
        valueOf = Integer.valueOf(((SQLiteDatabase) obj).delete("events", "timestamp_ms < ?", new String[]{String.valueOf(this.f13651a)}));
        return valueOf;
    }
}
