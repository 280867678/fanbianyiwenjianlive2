package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.work.Data;
import java.util.List;

@Dao
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.b.p */
/* loaded from: classes.dex */
public interface WorkProgressDao {
    @NonNull
    @Query("SELECT progress FROM WorkProgress WHERE work_spec_id IN (:workSpecIds)")
    /* renamed from: a */
    List<Data> mo34754a(@NonNull List<String> list);

    @Query("DELETE FROM WorkProgress")
    /* renamed from: a */
    void mo34757a();

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo34756a(@NonNull WorkProgress oVar);

    @Query("DELETE from WorkProgress where work_spec_id=:workSpecId")
    /* renamed from: a */
    void mo34755a(@NonNull String str);

    @Nullable
    @Query("SELECT progress FROM WorkProgress WHERE work_spec_id=:workSpecId")
    /* renamed from: b */
    Data mo34753b(@NonNull String str);
}
