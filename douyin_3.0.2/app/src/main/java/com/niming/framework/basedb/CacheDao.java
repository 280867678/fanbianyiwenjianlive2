package com.niming.framework.basedb;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
/* renamed from: com.niming.framework.basedb.b */
/* loaded from: classes2.dex */
public interface CacheDao {
    @Query("select * from cache_table where m_key =:key")
    /* renamed from: a */
    C4750a mo9687a(String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo9688a(C4750a aVar);

    @Query("delete from cache_table where m_key=:key")
    /* renamed from: b */
    void mo9686b(String str);
}
