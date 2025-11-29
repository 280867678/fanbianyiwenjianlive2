package androidx.work.impl.n;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.RawQuery;
import androidx.work.impl.n.r;
import b.k.a.f;
import java.util.List;

/* compiled from: RawWorkInfoDao.java */
@Dao
/* loaded from: classes.dex */
public interface g {
    @NonNull
    @RawQuery
    List<r.c> a(@NonNull f fVar);

    @NonNull
    @RawQuery
    LiveData<List<r.c>> b(@NonNull f fVar);
}
