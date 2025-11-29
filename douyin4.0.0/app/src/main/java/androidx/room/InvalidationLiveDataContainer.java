package androidx.room;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.room.f */
/* loaded from: classes.dex */
public class InvalidationLiveDataContainer {
    @VisibleForTesting

    /* renamed from: a */
    final Set<LiveData> f8198a = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: b */
    private final RoomDatabase f8199b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InvalidationLiveDataContainer(RoomDatabase roomDatabase) {
        this.f8199b = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public <T> LiveData<T> m35927a(String[] strArr, boolean z, Callable<T> callable) {
        return new RoomTrackingLiveData(this.f8199b, this, z, callable, strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35928a(LiveData liveData) {
        this.f8198a.add(liveData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m35926b(LiveData liveData) {
        this.f8198a.remove(liveData);
    }
}
