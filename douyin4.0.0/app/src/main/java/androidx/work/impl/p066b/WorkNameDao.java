package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* renamed from: androidx.work.impl.b.m */
/* loaded from: classes.dex */
public interface WorkNameDao {
    @Query("SELECT work_spec_id FROM workname WHERE name=:name")
    /* renamed from: a */
    List<String> mo34760a(String str);

    @Insert(onConflict = 5)
    /* renamed from: a */
    void mo34761a(WorkName lVar);

    @NonNull
    @Query("SELECT name FROM workname WHERE work_spec_id=:workSpecId")
    /* renamed from: b */
    List<String> mo34759b(@NonNull String str);
}
