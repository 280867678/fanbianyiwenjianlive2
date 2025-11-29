package com.niming.framework.basedb;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: Cache.java */
@Entity(tableName = "cache_table")
/* renamed from: com.niming.framework.basedb.a */
/* loaded from: classes2.dex */
public class C5148a {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "m_key")

    /* renamed from: a */
    private String f28752a;

    /* renamed from: b */
    private String f28753b;

    @NonNull
    /* renamed from: a */
    public String m12072a() {
        return this.f28752a;
    }

    /* renamed from: a */
    public void m12071a(@NonNull String str) {
        this.f28752a = str;
    }

    /* renamed from: b */
    public String m12070b() {
        return this.f28753b;
    }

    /* renamed from: b */
    public void m12069b(String str) {
        this.f28753b = str;
    }
}
