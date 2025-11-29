package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: AbstractIterator.kt */
/* loaded from: classes.dex */
public abstract class AbstractIterator<T> implements Iterator<T>, KMarkers {

    /* renamed from: a */
    public State f40249a = State.NotReady;

    /* renamed from: b */
    public T f40250b;

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40251a = new int[State.values().length];

        static {
            f40251a[State.Done.ordinal()] = 1;
            f40251a[State.Ready.ordinal()] = 2;
        }
    }

    /* renamed from: a */
    public abstract void mo3806a();

    /* renamed from: a */
    public final void m4317a(T t) {
        this.f40250b = t;
        this.f40249a = State.Ready;
    }

    /* renamed from: c */
    public final void m4316c() {
        this.f40249a = State.Done;
    }

    /* renamed from: d */
    public final boolean m4315d() {
        this.f40249a = State.Failed;
        mo3806a();
        return this.f40249a == State.Ready;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f40249a != State.Failed) {
            int i = WhenMappings.f40251a[this.f40249a.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i != 2) {
                return m4315d();
            }
            return true;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            this.f40249a = State.NotReady;
            return this.f40250b;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
