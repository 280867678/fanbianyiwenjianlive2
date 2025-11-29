package androidx.room;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public class InvalidationLiveDataContainer {
    @VisibleForTesting

    /* renamed from: a */
    public final Set<LiveData> f5569a = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: b */
    public final RoomDatabase f5570b;

    public InvalidationLiveDataContainer(RoomDatabase roomDatabase) {
        this.f5570b = roomDatabase;
    }

    /* renamed from: a */
    public void m36927a(LiveData liveData) {
        this.f5569a.add(liveData);
    }

    /* renamed from: b */
    public void m36926b(LiveData liveData) {
        this.f5569a.remove(liveData);
    }
}
