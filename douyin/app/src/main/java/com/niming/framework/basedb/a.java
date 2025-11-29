package com.niming.framework.basedb;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: Cache.java */
@Entity(tableName = "cache_table")
/* loaded from: classes2.dex */
public class a {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "m_key")

    /* renamed from: a  reason: collision with root package name */
    private String f8275a;

    /* renamed from: b  reason: collision with root package name */
    private String f8276b;

    @NonNull
    public String a() {
        return this.f8275a;
    }

    public String b() {
        return this.f8276b;
    }

    public void a(@NonNull String str) {
        this.f8275a = str;
    }

    public void b(String str) {
        this.f8276b = str;
    }
}
