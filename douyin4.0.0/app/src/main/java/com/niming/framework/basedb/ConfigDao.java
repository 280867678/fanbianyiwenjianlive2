package com.niming.framework.basedb;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
/* renamed from: com.niming.framework.basedb.f */
/* loaded from: classes2.dex */
public interface ConfigDao {
    @Query("select * from config_table where m_key =:key")
    /* renamed from: a */
    C5152e mo12050a(String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo12051a(C5152e eVar);

    @Query("delete from config_table where m_key=:key")
    /* renamed from: b */
    void mo12049b(String str);
}
