package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$15 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final SQLiteEventStore f13653a;

    /* renamed from: b */
    public final List f13654b;

    /* renamed from: c */
    public final TransportContext f13655c;

    public SQLiteEventStore$$Lambda$15(SQLiteEventStore sQLiteEventStore, List list, TransportContext transportContext) {
        this.f13653a = sQLiteEventStore;
        this.f13654b = list;
        this.f13655c = transportContext;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30858a(SQLiteEventStore sQLiteEventStore, List list, TransportContext transportContext) {
        return new SQLiteEventStore$$Lambda$15(sQLiteEventStore, list, transportContext);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30888a(this.f13653a, this.f13654b, this.f13655c, (Cursor) obj);
    }
}
