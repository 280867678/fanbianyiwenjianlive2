package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore;

/* loaded from: classes.dex */
public final /* synthetic */ class SQLiteEventStore$$Lambda$7 implements SQLiteEventStore.Function {

    /* renamed from: a */
    public final String f13667a;

    public SQLiteEventStore$$Lambda$7(String str) {
        this.f13667a = str;
    }

    /* renamed from: a */
    public static SQLiteEventStore.Function m30848a(String str) {
        return new SQLiteEventStore$$Lambda$7(str);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public Object apply(Object obj) {
        return SQLiteEventStore.m30885a(this.f13667a, (SQLiteDatabase) obj);
    }
}
