package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class SetFactory<T> implements Factory<Set<T>> {

    /* renamed from: a */
    public static final Factory<Set<Object>> f35113a = InstanceFactory.m6128a(Collections.emptySet());

    /* renamed from: b */
    public final List<Provider<T>> f35114b;

    /* renamed from: c */
    public final List<Provider<Collection<T>>> f35115c;

    /* loaded from: classes2.dex */
    public static final class Builder<T> {
    }

    @Override // javax.inject.Provider
    public Set<T> get() {
        int size = this.f35114b.size();
        ArrayList arrayList = new ArrayList(this.f35115c.size());
        int size2 = this.f35115c.size();
        for (int i = 0; i < size2; i++) {
            Collection<T> collection = this.f35115c.get(i).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet b = DaggerCollections.m6133b(size);
        int size3 = this.f35114b.size();
        for (int i2 = 0; i2 < size3; i2++) {
            T t = this.f35114b.get(i2).get();
            Preconditions.m6127a(t);
            b.add(t);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj : (Collection) arrayList.get(i3)) {
                Preconditions.m6127a(obj);
                b.add(obj);
            }
        }
        return Collections.unmodifiableSet(b);
    }
}
