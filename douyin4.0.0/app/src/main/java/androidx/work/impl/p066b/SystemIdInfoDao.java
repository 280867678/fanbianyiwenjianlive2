package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
/* renamed from: androidx.work.impl.b.j */
/* loaded from: classes.dex */
public interface SystemIdInfoDao {
    @Nullable
    @Query("SELECT * FROM SystemIdInfo WHERE work_spec_id=:workSpecId")
    /* renamed from: a */
    SystemIdInfo mo34764a(@NonNull String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo34765a(@NonNull SystemIdInfo iVar);

    @Query("DELETE FROM SystemIdInfo where work_spec_id=:workSpecId")
    /* renamed from: b */
    void mo34763b(@NonNull String str);
}
