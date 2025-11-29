package androidx.room;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: InvalidationLiveDataContainer.java */
/* loaded from: classes.dex */
class h1 {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final Set<LiveData> f1857a = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final RoomDatabase f1858b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h1(RoomDatabase roomDatabase) {
        this.f1858b = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> LiveData<T> a(String[] strArr, boolean z, Callable<T> callable) {
        return new u1(this.f1858b, this, z, callable, strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(LiveData liveData) {
        this.f1857a.remove(liveData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveData liveData) {
        this.f1857a.add(liveData);
    }
}
