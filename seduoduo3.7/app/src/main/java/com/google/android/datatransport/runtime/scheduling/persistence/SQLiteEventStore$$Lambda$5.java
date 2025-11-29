package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$5 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final SQLiteEventStore f13663a;

    /* renamed from: b */
    public final TransportContext f13664b;

    /* renamed from: c */
    public final EventInternal f13665c;

    public SQLiteEventStore$$Lambda$5(SQLiteEventStore sQLiteEventStore, TransportContext transportContext, EventInternal eventInternal) {
        this.f13663a = sQLiteEventStore;
        this.f13664b = transportContext;
        this.f13665c = eventInternal;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30850a(SQLiteEventStore sQLiteEventStore, TransportContext transportContext, EventInternal eventInternal) {
        return new SQLiteEventStore$$Lambda$5(sQLiteEventStore, transportContext, eventInternal);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30889a(this.f13663a, this.f13664b, this.f13665c, (SQLiteDatabase) obj);
    }
}
