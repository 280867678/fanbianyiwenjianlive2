package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

/* compiled from: PreferenceDao.java */
@Dao
/* loaded from: classes.dex */
public interface e {
    @NonNull
    @Query("SELECT long_value FROM Preference where `key`=:key")
    LiveData<Long> a(@NonNull String str);

    @Insert(onConflict = 1)
    void a(@NonNull d dVar);

    @Nullable
    @Query("SELECT long_value FROM Preference where `key`=:key")
    Long b(@NonNull String str);
}
