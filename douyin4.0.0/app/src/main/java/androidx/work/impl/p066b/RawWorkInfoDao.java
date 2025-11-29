package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.room.Dao;
import androidx.room.RawQuery;
import androidx.work.impl.p066b.WorkSpec;
import java.util.List;

@Dao
/* renamed from: androidx.work.impl.b.g */
/* loaded from: classes.dex */
public interface RawWorkInfoDao {
    @NonNull
    @RawQuery
    /* renamed from: a */
    List<WorkSpec.C1326b> mo34772a(@NonNull SupportSQLiteQuery fVar);

    @NonNull
    @RawQuery
    /* renamed from: b */
    LiveData<List<WorkSpec.C1326b>> mo34768b(@NonNull SupportSQLiteQuery fVar);
}
