package com.niming.framework.basedb;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: Config.java */
@Entity(tableName = "config_table")
/* renamed from: com.niming.framework.basedb.e */
/* loaded from: classes2.dex */
public class C4754e {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "m_key")

    /* renamed from: a */
    private String f26551a;

    /* renamed from: b */
    private String f26552b;

    @NonNull
    /* renamed from: a */
    public String m9675a() {
        return this.f26551a;
    }

    /* renamed from: a */
    public void m9674a(@NonNull String str) {
        this.f26551a = str;
    }

    /* renamed from: b */
    public String m9673b() {
        return this.f26552b;
    }

    /* renamed from: b */
    public void m9672b(String str) {
        this.f26552b = str;
    }
}
