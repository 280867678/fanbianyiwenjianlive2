package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$12 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public static final SQLiteEventStore$$Lambda$12 f13650a = new SQLiteEventStore$$Lambda$12();

    /* renamed from: a */
    public static SQLiteEventStore.Function m30860a() {
        return f13650a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30864d((SQLiteDatabase) obj);
    }
}
