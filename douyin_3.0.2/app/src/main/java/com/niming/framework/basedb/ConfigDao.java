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
    C4754e mo9670a(String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo9671a(C4754e eVar);

    @Query("delete from config_table where m_key=:key")
    /* renamed from: b */
    void mo9669b(String str);
}
