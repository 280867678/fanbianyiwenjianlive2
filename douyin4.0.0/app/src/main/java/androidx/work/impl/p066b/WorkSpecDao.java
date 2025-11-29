package androidx.work.impl.p066b;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.work.Data;
import androidx.work.WorkInfo;
import androidx.work.impl.p066b.WorkSpec;
import java.util.List;

@Dao
@SuppressLint({"UnknownNullness"})
/* renamed from: androidx.work.impl.b.s */
/* loaded from: classes.dex */
public interface WorkSpecDao {
    @Query("UPDATE workspec SET state=:state WHERE id IN (:ids)")
    /* renamed from: a */
    int mo34738a(WorkInfo.State state, String... strArr);

    @Query("SELECT id FROM workspec")
    /* renamed from: a */
    List<String> mo34742a();

    @Query("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(:schedulerLimit-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))")
    /* renamed from: a */
    List<WorkSpec> mo34741a(int i);

    @Query("SELECT * FROM workspec WHERE period_start_time >= :startingAt AND state IN (2, 3, 5) ORDER BY period_start_time DESC")
    /* renamed from: a */
    List<WorkSpec> mo34740a(long j);

    @Insert(onConflict = 5)
    /* renamed from: a */
    void mo34737a(WorkSpec rVar);

    @Query("DELETE FROM workspec WHERE id=:id")
    /* renamed from: a */
    void mo34734a(String str);

    @Query("UPDATE workspec SET period_start_time=:periodStartTime WHERE id=:id")
    /* renamed from: a */
    void mo34733a(String str, long j);

    @Query("UPDATE workspec SET output=:output WHERE id=:id")
    /* renamed from: a */
    void mo34732a(String str, Data dVar);

    @Query("SELECT * FROM workspec WHERE id IN (:ids)")
    /* renamed from: a */
    WorkSpec[] mo34731a(List<String> list);

    @Query("UPDATE workspec SET schedule_requested_at=:startTime WHERE id=:id")
    /* renamed from: b */
    int mo34726b(@NonNull String str, long j);

    @Query("SELECT * FROM workspec WHERE id=:id")
    /* renamed from: b */
    WorkSpec mo34727b(String str);

    @Query("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)")
    /* renamed from: b */
    List<String> mo34730b();

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (:ids)")
    @Transaction
    /* renamed from: b */
    List<WorkSpec.C1326b> mo34725b(List<String> list);

    @Query("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)")
    /* renamed from: c */
    int mo34724c();

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (:ids)")
    @Transaction
    /* renamed from: c */
    LiveData<List<WorkSpec.C1326b>> mo34722c(List<String> list);

    @Query("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    /* renamed from: c */
    List<WorkSpec.C1325a> mo34723c(String str);

    @Query("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=:id")
    /* renamed from: d */
    int mo34720d(String str);

    @Query("SELECT * FROM workspec WHERE state=0 ORDER BY period_start_time")
    /* renamed from: d */
    List<WorkSpec> mo34721d();

    @Query("UPDATE workspec SET run_attempt_count=0 WHERE id=:id")
    /* renamed from: e */
    int mo34718e(String str);

    @Query("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1")
    /* renamed from: e */
    List<WorkSpec> mo34719e();

    @Query("SELECT state FROM workspec WHERE id=:id")
    /* renamed from: f */
    WorkInfo.State mo34716f(String str);

    @Query("SELECT * FROM workspec WHERE state=1")
    /* renamed from: f */
    List<WorkSpec> mo34717f();

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=:id")
    @Transaction
    /* renamed from: g */
    WorkSpec.C1326b mo34714g(String str);

    @Query("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))")
    /* renamed from: g */
    void mo34715g();

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    @Transaction
    /* renamed from: h */
    List<WorkSpec.C1326b> mo34713h(String str);

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    @Transaction
    /* renamed from: i */
    LiveData<List<WorkSpec.C1326b>> mo34712i(String str);

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    @Transaction
    /* renamed from: j */
    List<WorkSpec.C1326b> mo34711j(String str);

    @Query("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    @Transaction
    /* renamed from: k */
    LiveData<List<WorkSpec.C1326b>> mo34710k(String str);

    @Query("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=:id)")
    /* renamed from: l */
    List<Data> mo34709l(String str);

    @Query("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    /* renamed from: m */
    List<String> mo34708m(@NonNull String str);

    @Query("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    /* renamed from: n */
    List<String> mo34707n(@NonNull String str);
}
