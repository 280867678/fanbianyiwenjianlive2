package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$1 implements SQLiteEventStore.Producer {

    /* renamed from: a */
    public final SchemaManager f13645a;

    public SQLiteEventStore$$Lambda$1(SchemaManager schemaManager) {
        this.f13645a = schemaManager;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Producer m30863a(SchemaManager schemaManager) {
        return new SQLiteEventStore$$Lambda$1(schemaManager);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Producer
    /* renamed from: a */
    public Object mo30845a() {
        return this.f13645a.getWritableDatabase();
    }
}
