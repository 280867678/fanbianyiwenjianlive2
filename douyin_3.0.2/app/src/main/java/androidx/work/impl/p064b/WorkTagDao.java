package androidx.work.impl.p064b;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* renamed from: androidx.work.impl.b.n */
/* loaded from: classes.dex */
public interface WorkTagDao {
    @Query("SELECT work_spec_id FROM worktag WHERE tag=:tag")
    /* renamed from: a */
    List<String> mo30756a(String str);

    @Insert(onConflict = 5)
    /* renamed from: a */
    void mo30757a(WorkTag mVar);

    @Query("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=:id")
    /* renamed from: b */
    List<String> mo30755b(String str);
}
