package androidx.work.impl.n;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* compiled from: WorkTagDao.java */
@Dao
/* loaded from: classes.dex */
public interface v {
    @Query("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=:id")
    List<String> a(String str);

    @Insert(onConflict = 5)
    void a(u uVar);

    @Query("SELECT work_spec_id FROM worktag WHERE tag=:tag")
    List<String> b(String str);
}
