package com.niming.framework.basedb;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: Config.java */
@Entity(tableName = "config_table")
/* loaded from: classes2.dex */
public class e {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "m_key")

    /* renamed from: a  reason: collision with root package name */
    private String f8284a;

    /* renamed from: b  reason: collision with root package name */
    private String f8285b;

    @NonNull
    public String a() {
        return this.f8284a;
    }

    public String b() {
        return this.f8285b;
    }

    public void a(@NonNull String str) {
        this.f8284a = str;
    }

    public void b(String str) {
        this.f8285b = str;
    }
}
