package androidx.work.impl.p066b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
/* renamed from: androidx.work.impl.b.e */
/* loaded from: classes.dex */
public interface PreferenceDao {
    @Nullable
    @Query("SELECT long_value FROM Preference where `key`=:key")
    /* renamed from: a */
    Long mo34777a(@NonNull String str);

    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo34779a(@NonNull Preference dVar);

    @NonNull
    @Query("SELECT long_value FROM Preference where `key`=:key")
    /* renamed from: b */
    LiveData<Long> mo34776b(@NonNull String str);
}
