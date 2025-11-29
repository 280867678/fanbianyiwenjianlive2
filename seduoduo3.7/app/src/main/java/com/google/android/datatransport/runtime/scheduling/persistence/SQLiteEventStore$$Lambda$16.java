package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$16 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public static final SQLiteEventStore$$Lambda$16 f13656a = new SQLiteEventStore$$Lambda$16();

    /* renamed from: a */
    public static SQLiteEventStore.Function m30857a() {
        return f13656a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30865d((Cursor) obj);
    }
}
