package androidx.work.impl.p064b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
/* renamed from: androidx.work.impl.b.e */
/* loaded from: classes.dex */
public interface SystemIdInfoDao {
    @Nullable
    @Query("SELECT * FROM SystemIdInfo WHERE work_spec_id=:workSpecId")
    /* renamed from: a */
    SystemIdInfo mo30808a(@NonNull String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo30809a(@NonNull SystemIdInfo dVar);

    @Query("DELETE FROM SystemIdInfo where work_spec_id=:workSpecId")
    /* renamed from: b */
    void mo30807b(@NonNull String str);
}
