package com.niming.framework.basedb;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: Config.java */
@Entity(tableName = "config_table")
/* renamed from: com.niming.framework.basedb.e */
/* loaded from: classes2.dex */
public class C5152e {
    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "m_key")

    /* renamed from: a */
    private String f28761a;

    /* renamed from: b */
    private String f28762b;

    @NonNull
    /* renamed from: a */
    public String m12055a() {
        return this.f28761a;
    }

    /* renamed from: a */
    public void m12054a(@NonNull String str) {
        this.f28761a = str;
    }

    /* renamed from: b */
    public String m12053b() {
        return this.f28762b;
    }

    /* renamed from: b */
    public void m12052b(String str) {
        this.f28762b = str;
    }
}
