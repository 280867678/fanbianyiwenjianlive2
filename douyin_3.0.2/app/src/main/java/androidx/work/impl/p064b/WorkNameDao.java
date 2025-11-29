package androidx.work.impl.p064b;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* renamed from: androidx.work.impl.b.h */
/* loaded from: classes.dex */
public interface WorkNameDao {
    @Query("SELECT work_spec_id FROM workname WHERE name=:name")
    /* renamed from: a */
    List<String> mo30804a(String str);

    @Insert(onConflict = 5)
    /* renamed from: a */
    void mo30805a(WorkName gVar);
}
