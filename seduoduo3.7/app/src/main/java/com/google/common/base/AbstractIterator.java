package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.NoSuchElementException;

@GwtCompatible
/* loaded from: classes.dex */
public abstract class AbstractIterator<T> implements Iterator<T> {

    /* renamed from: a */
    public State f24336a = State.NOT_READY;

    /* renamed from: b */
    public T f24337b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.common.base.AbstractIterator$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C34521 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24338a = new int[State.values().length];

        static {
            try {
                f24338a[State.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24338a[State.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: a */
    public abstract T mo18975a();

    /* renamed from: c */
    public final T m19145c() {
        this.f24336a = State.DONE;
        return null;
    }

    /* renamed from: d */
    public final boolean m19144d() {
        this.f24336a = State.FAILED;
        this.f24337b = mo18975a();
        if (this.f24336a == State.DONE) {
            return false;
        }
        this.f24336a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.m19019b(this.f24336a != State.FAILED);
        int i = C34521.f24338a[this.f24336a.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return m19144d();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f24336a = State.NOT_READY;
            T t = this.f24337b;
            this.f24337b = null;
            return t;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
