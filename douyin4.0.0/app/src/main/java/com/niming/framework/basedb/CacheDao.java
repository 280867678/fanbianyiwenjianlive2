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
    C5148a mo12067a(String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo12068a(C5148a aVar);

    @Query("delete from cache_table where m_key=:key")
    /* renamed from: b */
    void mo12066b(String str);
}
