package com.niming.framework.basedb;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

/* compiled from: ConfigDao.java */
@Dao
/* loaded from: classes2.dex */
public interface f {
    @Insert(onConflict = 1)
    void a(e eVar);

    @Query("delete from config_table where m_key=:key")
    void delete(String str);

    @Query("select * from config_table where m_key =:key")
    e get(String str);
}
