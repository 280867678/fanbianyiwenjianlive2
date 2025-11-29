package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager;

/* loaded from: classes.dex */
public final /* synthetic */ class SchemaManager$$Lambda$3 implements SchemaManager.Migration {

    /* renamed from: a */
    public static final SchemaManager$$Lambda$3 f13685a = new SchemaManager$$Lambda$3();

    /* renamed from: a */
    public static SchemaManager.Migration m30834a() {
        return f13685a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager.Migration
    /* renamed from: a */
    public void mo30832a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }
}
