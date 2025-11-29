package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$8 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public static final SQLiteEventStore$$Lambda$8 f13668a = new SQLiteEventStore$$Lambda$8();

    /* renamed from: a */
    public static SQLiteEventStore.Function m30847a() {
        return f13668a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30900a((Cursor) obj);
    }
}
