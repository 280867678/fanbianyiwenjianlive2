package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractIterator<T> extends UnmodifiableIterator<T> {

    /* renamed from: a */
    public State f24770a = State.NOT_READY;

    /* renamed from: b */
    public T f24771b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.common.collect.AbstractIterator$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C35261 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24772a = new int[State.values().length];

        static {
            try {
                f24772a[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24772a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: a */
    public abstract T mo17275a();

    /* renamed from: c */
    public final T m18746c() {
        this.f24770a = State.DONE;
        return null;
    }

    /* renamed from: d */
    public final boolean m18745d() {
        this.f24770a = State.FAILED;
        this.f24771b = mo17275a();
        if (this.f24770a == State.DONE) {
            return false;
        }
        this.f24770a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.m19019b(this.f24770a != State.FAILED);
        int i = C35261.f24772a[this.f24770a.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return m18745d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f24770a = State.NOT_READY;
            T t = this.f24771b;
            this.f24771b = null;
            return t;
        }
        throw new NoSuchElementException();
    }
}
