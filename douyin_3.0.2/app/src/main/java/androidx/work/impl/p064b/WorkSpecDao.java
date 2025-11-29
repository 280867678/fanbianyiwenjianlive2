package androidx.work.impl.p064b;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.work.Data;
import androidx.work.WorkInfo;
import androidx.work.impl.p064b.WorkSpec;
import java.util.List;

@Dao
/* renamed from: androidx.work.impl.b.k */
/* loaded from: classes.dex */
public interface WorkSpecDao {
    @Query("UPDATE workspec SET state=:state WHERE id IN (:ids)")
    /* renamed from: a */
    int mo30790a(WorkInfo.State state, String... strArr);

    @Query("SELECT id FROM workspec")
    /* renamed from: a */
    List<String> mo30793a();

    @Query("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 LIMIT (SELECT MAX(:schedulerLimit-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))")
    /* renamed from: a */
    List<WorkSpec> mo30792a(int i);

    @Insert(onConflict = 5)
    /* renamed from: a */
    void mo30789a(WorkSpec jVar);

    @Query("DELETE FROM workspec WHERE id=:id")
    /* renamed from: a */
    void mo30786a(String str);

    @Query("UPDATE workspec SET period_start_time=:periodStartTime WHERE id=:id")
    /* renamed from: a */
    void mo30785a(String str, long j);

    @Query("UPDATE workspec SET output=:output WHERE id=:id")
    /* renamed from: a */
    void mo30784a(String str, Data dVar);

    @Query("SELECT * FROM workspec WHERE id IN (:ids)")
    /* renamed from: a */
    WorkSpec[] mo30783a(List<String> list);

    @Query("UPDATE workspec SET schedule_requested_at=:startTime WHERE id=:id")
    /* renamed from: b */
    int mo30780b(@NonNull String str, long j);

    @Query("SELECT * FROM workspec WHERE id=:id")
    /* renamed from: b */
    WorkSpec mo30781b(String str);

    @Query("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)")
    /* renamed from: b */
    List<String> mo30782b();

    @Query("SELECT id, state, output FROM workspec WHERE id IN (:ids)")
    @Transaction
    /* renamed from: b */
    List<WorkSpec.C1140b> mo30779b(List<String> list);

    @Query("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)")
    /* renamed from: c */
    int mo30778c();

    @Query("SELECT id, state, output FROM workspec WHERE id IN (:ids)")
    @Transaction
    /* renamed from: c */
    LiveData<List<WorkSpec.C1140b>> mo30776c(List<String> list);

    @Query("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    /* renamed from: c */
    List<WorkSpec.C1139a> mo30777c(String str);

    @Query("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=:id")
    /* renamed from: d */
    int mo30774d(String str);

    @Query("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1")
    /* renamed from: d */
    List<WorkSpec> mo30775d();

    @Query("UPDATE workspec SET run_attempt_count=0 WHERE id=:id")
    /* renamed from: e */
    int mo30772e(String str);

    @Query("SELECT * FROM workspec WHERE state=0")
    /* renamed from: e */
    List<WorkSpec> mo30773e();

    @Query("SELECT state FROM workspec WHERE id=:id")
    /* renamed from: f */
    WorkInfo.State mo30770f(String str);

    @Query("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))")
    /* renamed from: f */
    void mo30771f();

    @Query("SELECT id, state, output FROM workspec WHERE id=:id")
    @Transaction
    /* renamed from: g */
    WorkSpec.C1140b mo30769g(String str);

    @Query("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    @Transaction
    /* renamed from: h */
    List<WorkSpec.C1140b> mo30768h(String str);

    @Query("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    @Transaction
    /* renamed from: i */
    LiveData<List<WorkSpec.C1140b>> mo30767i(String str);

    @Query("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    @Transaction
    /* renamed from: j */
    List<WorkSpec.C1140b> mo30766j(String str);

    @Query("SELECT id, state, output FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    @Transaction
    /* renamed from: k */
    LiveData<List<WorkSpec.C1140b>> mo30765k(String str);

    @Query("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=:id)")
    /* renamed from: l */
    List<Data> mo30764l(String str);

    @Query("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    /* renamed from: m */
    List<String> mo30763m(@NonNull String str);

    @Query("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    /* renamed from: n */
    List<String> mo30762n(@NonNull String str);
}
