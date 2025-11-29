package androidx.room;

import androidx.annotation.RestrictTo;
import b.k.a.h;
import java.util.Iterator;

/* compiled from: EntityDeletionOrUpdateAdapter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class d1<T> extends y1 {
    public d1(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    protected abstract void bind(h hVar, T t);

    @Override // androidx.room.y1
    protected abstract String createQuery();

    public final int handle(T t) {
        h acquire = acquire();
        try {
            bind(acquire, t);
            return acquire.v();
        } finally {
            release(acquire);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int handleMultiple(Iterable<? extends T> iterable) {
        h acquire = acquire();
        int i = 0;
        try {
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                bind(acquire, it.next());
                i += acquire.v();
            }
            return i;
        } finally {
            release(acquire);
        }
    }

    public final int handleMultiple(T[] tArr) {
        h acquire = acquire();
        try {
            int i = 0;
            for (T t : tArr) {
                bind(acquire, t);
                i += acquire.v();
            }
            return i;
        } finally {
            release(acquire);
        }
    }
}
