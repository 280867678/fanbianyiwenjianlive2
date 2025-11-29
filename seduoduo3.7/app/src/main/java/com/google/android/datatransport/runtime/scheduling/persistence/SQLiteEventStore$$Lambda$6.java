package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$6 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public static final SQLiteEventStore$$Lambda$6 f13666a = new SQLiteEventStore$$Lambda$6();

    /* renamed from: a */
    public static SQLiteEventStore.Function m30849a() {
        return f13666a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30880b((Cursor) obj);
    }
}
