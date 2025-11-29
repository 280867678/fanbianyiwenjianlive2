package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$17 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final Map f13657a;

    public SQLiteEventStore$$Lambda$17(Map map) {
        this.f13657a = map;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30856a(Map map) {
        return new SQLiteEventStore$$Lambda$17(map);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30882a(this.f13657a, (Cursor) obj);
    }
}
