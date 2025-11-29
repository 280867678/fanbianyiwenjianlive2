package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* compiled from: WorkNameDao.java */
@Dao
/* loaded from: classes.dex */
public interface m {
    @Query("SELECT work_spec_id FROM workname WHERE name=:name")
    List<String> a(String str);

    @Insert(onConflict = 5)
    void a(l lVar);

    @NonNull
    @Query("SELECT name FROM workname WHERE work_spec_id=:workSpecId")
    List<String> b(@NonNull String str);
}
