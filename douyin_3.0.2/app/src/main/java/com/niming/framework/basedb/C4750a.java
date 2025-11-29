package com.niming.framework.basedb;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: Cache.java */
@Entity(tableName = "cache_table")
/* renamed from: com.niming.framework.basedb.a */
/* loaded from: classes2.dex */
public class C4750a {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "m_key")

    /* renamed from: a */
    private String f26542a;

    /* renamed from: b */
    private String f26543b;

    @NonNull
    /* renamed from: a */
    public String m9692a() {
        return this.f26542a;
    }

    /* renamed from: a */
    public void m9691a(@NonNull String str) {
        this.f26542a = str;
    }

    /* renamed from: b */
    public String m9690b() {
        return this.f26543b;
    }

    /* renamed from: b */
    public void m9689b(String str) {
        this.f26543b = str;
    }
}
