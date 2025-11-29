package org.seamless.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: org.seamless.util.d */
/* loaded from: classes.dex */
public class C21473d {

    /* renamed from: org.seamless.util.d$a */
    /* loaded from: classes.dex */
    public static class C21474a<E> implements Iterator<E> {
        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: org.seamless.util.d$b */
    /* loaded from: classes.dex */
    public static class C21475b<E> implements Iterator<E> {

        /* renamed from: a */
        protected final E f66342a;

        /* renamed from: b */
        protected int f66343b;

        public C21475b(E e) {
            this.f66342a = e;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f66343b == 0;
        }

        @Override // java.util.Iterator
        public E next() {
            this.f66343b++;
            return this.f66342a;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: org.seamless.util.d$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21476c<E> implements Iterator<E> {
        int nextIndex = 0;
        boolean removedCurrent = false;
        final Iterator<E> wrapped;

        protected abstract void synchronizedRemove(int i);

        public AbstractC21476c(Collection<E> collection) {
            this.wrapped = new CopyOnWriteArrayList(collection).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.wrapped.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            this.removedCurrent = false;
            this.nextIndex++;
            return this.wrapped.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.nextIndex;
            if (i == 0) {
                throw new IllegalStateException("Call next() first");
            } else if (!this.removedCurrent) {
                synchronizedRemove(i - 1);
                this.removedCurrent = true;
            } else {
                throw new IllegalStateException("Already removed current, call next()");
            }
        }
    }
}
