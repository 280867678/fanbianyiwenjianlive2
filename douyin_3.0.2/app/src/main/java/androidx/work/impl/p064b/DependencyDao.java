package androidx.work.impl.p064b;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
/* renamed from: androidx.work.impl.b.b */
/* loaded from: classes.dex */
public interface DependencyDao {
    @Insert(onConflict = 5)
    /* renamed from: a */
    void mo30815a(Dependency aVar);

    @Query("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=:id AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)")
    /* renamed from: a */
    boolean mo30814a(String str);

    @Query("SELECT prerequisite_id FROM dependency WHERE work_spec_id=:id")
    /* renamed from: b */
    List<String> mo30813b(String str);

    @Query("SELECT work_spec_id FROM dependency WHERE prerequisite_id=:id")
    /* renamed from: c */
    List<String> mo30812c(String str);

    @Query("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=:id")
    /* renamed from: d */
    boolean mo30811d(String str);
}
