package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$20 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public static final SQLiteEventStore$$Lambda$20 f13660a = new SQLiteEventStore$$Lambda$20();

    /* renamed from: a */
    public static SQLiteEventStore.Function m30853a() {
        return f13660a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30871c((Cursor) obj);
    }
}
