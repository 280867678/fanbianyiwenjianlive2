package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class MinMaxPriorityQueue<E> extends AbstractQueue<E> {

    /* renamed from: a */
    public final MinMaxPriorityQueue<E>.Heap f25339a;

    /* renamed from: b */
    public final MinMaxPriorityQueue<E>.Heap f25340b;
    @VisibleForTesting

    /* renamed from: c */
    public final int f25341c;

    /* renamed from: d */
    public Object[] f25342d;

    /* renamed from: e */
    public int f25343e;

    /* renamed from: f */
    public int f25344f;

    @Beta
    /* loaded from: classes2.dex */
    public static final class Builder<B> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Heap {

        /* renamed from: a */
        public final Ordering<E> f25345a;

        /* renamed from: b */
        public MinMaxPriorityQueue<E>.Heap f25346b;
        public final /* synthetic */ MinMaxPriorityQueue this$0;

        /* renamed from: a */
        public int m17975a(int i, int i2) {
            return ((Ordering<E>) this.f25345a).compare(this.this$0.m17983d(i), this.this$0.m17983d(i2));
        }

        /* renamed from: b */
        public int m17969b(int i, E e) {
            while (i > 2) {
                int d = m17966d(i);
                Object d2 = this.this$0.m17983d(d);
                if (((Ordering<E>) this.f25345a).compare(d2, e) <= 0) {
                    break;
                }
                this.this$0.f25342d[i] = d2;
                i = d;
            }
            this.this$0.f25342d[i] = e;
            return i;
        }

        /* renamed from: c */
        public int m17968c(int i) {
            int e = m17964e(i);
            if (e < 0) {
                return -1;
            }
            return m17970b(m17964e(e), 4);
        }

        /* renamed from: d */
        public int m17965d(int i, E e) {
            int g;
            if (i == 0) {
                this.this$0.f25342d[0] = e;
                return 0;
            }
            int f = m17963f(i);
            Object d = this.this$0.m17983d(f);
            if (!(f == 0 || (g = m17962g(m17963f(f))) == f || m17964e(g) < this.this$0.f25343e)) {
                Object d2 = this.this$0.m17983d(g);
                if (((Ordering<E>) this.f25345a).compare(d2, d) < 0) {
                    f = g;
                    d = d2;
                }
            }
            if (((Ordering<E>) this.f25345a).compare(d, e) < 0) {
                this.this$0.f25342d[i] = d;
                this.this$0.f25342d[f] = e;
                return f;
            }
            this.this$0.f25342d[i] = e;
            return i;
        }

        /* renamed from: e */
        public final int m17964e(int i) {
            return (i * 2) + 1;
        }

        /* renamed from: f */
        public final int m17963f(int i) {
            return (i - 1) / 2;
        }

        /* renamed from: g */
        public final int m17962g(int i) {
            return (i * 2) + 2;
        }

        /* renamed from: a */
        public MoveDesc<E> m17974a(int i, int i2, E e) {
            Object obj;
            int c = m17967c(i2, e);
            if (c == i2) {
                return null;
            }
            if (c < i) {
                obj = this.this$0.m17983d(i);
            } else {
                obj = this.this$0.m17983d(m17963f(i));
            }
            if (this.f25346b.m17969b(c, (int) e) < i) {
                return new MoveDesc<>(e, obj);
            }
            return null;
        }

        /* renamed from: c */
        public int m17967c(int i, E e) {
            int b = m17971b(i);
            if (b <= 0 || ((Ordering<E>) this.f25345a).compare(this.this$0.m17983d(b), e) >= 0) {
                return m17965d(i, e);
            }
            this.this$0.f25342d[i] = this.this$0.m17983d(b);
            this.this$0.f25342d[b] = e;
            return b;
        }

        /* renamed from: b */
        public int m17970b(int i, int i2) {
            if (i >= this.this$0.f25343e) {
                return -1;
            }
            Preconditions.m19019b(i > 0);
            int min = Math.min(i, this.this$0.f25343e - i2) + i2;
            for (int i3 = i + 1; i3 < min; i3++) {
                if (m17975a(i3, i) < 0) {
                    i = i3;
                }
            }
            return i;
        }

        /* renamed from: a */
        public void m17973a(int i, E e) {
            Heap heap;
            int d = m17965d(i, e);
            if (d == i) {
                d = i;
                heap = this;
            } else {
                heap = this.f25346b;
            }
            heap.m17969b(d, (int) e);
        }

        /* renamed from: a */
        public int m17972a(E e) {
            int g;
            int f = m17963f(this.this$0.f25343e);
            if (!(f == 0 || (g = m17962g(m17963f(f))) == f || m17964e(g) < this.this$0.f25343e)) {
                Object d = this.this$0.m17983d(g);
                if (((Ordering<E>) this.f25345a).compare(d, e) < 0) {
                    this.this$0.f25342d[g] = e;
                    this.this$0.f25342d[this.this$0.f25343e] = d;
                    return g;
                }
            }
            return this.this$0.f25343e;
        }

        /* renamed from: b */
        public int m17971b(int i) {
            return m17970b(m17964e(i), 2);
        }

        /* renamed from: d */
        public final int m17966d(int i) {
            return m17963f(m17963f(i));
        }

        /* renamed from: a */
        public int m17976a(int i) {
            while (true) {
                int c = m17968c(i);
                if (c <= 0) {
                    return i;
                }
                this.this$0.f25342d[i] = this.this$0.m17983d(c);
                i = c;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class MoveDesc<E> {

        /* renamed from: a */
        public final E f25347a;

        /* renamed from: b */
        public final E f25348b;

        public MoveDesc(E e, E e2) {
            this.f25347a = e;
            this.f25348b = e2;
        }
    }

    @VisibleForTesting
    /* renamed from: f */
    public static boolean m17980f(int i) {
        int i2 = ~(~(i + 1));
        Preconditions.m19018b(i2 > 0, "negative index");
        return (1431655765 & i2) > (i2 & (-1431655766));
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e) {
        offer(e);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        boolean z = false;
        for (E e : collection) {
            offer(e);
            z = true;
        }
        return z;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i = 0; i < this.f25343e; i++) {
            this.f25342d[i] = null;
        }
        this.f25343e = 0;
    }

    /* renamed from: d */
    public E m17983d(int i) {
        return (E) this.f25342d[i];
    }

    /* renamed from: e */
    public final int m17982e() {
        int i = this.f25343e;
        if (i != 1) {
            return (i == 2 || this.f25340b.m17975a(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: g */
    public final E m17979g(int i) {
        E d = m17983d(i);
        m17977h(i);
        return d;
    }

    @VisibleForTesting
    /* renamed from: h */
    public MoveDesc<E> m17977h(int i) {
        Preconditions.m19022b(i, this.f25343e);
        this.f25344f++;
        this.f25343e--;
        int i2 = this.f25343e;
        if (i2 == i) {
            this.f25342d[i2] = null;
            return null;
        }
        E d = m17983d(i2);
        int a = m17981e(this.f25343e).m17972a((MinMaxPriorityQueue<E>.Heap) d);
        if (a == i) {
            this.f25342d[this.f25343e] = null;
            return null;
        }
        E d2 = m17983d(this.f25343e);
        this.f25342d[this.f25343e] = null;
        MoveDesc<E> a2 = m17987a(i, (int) d2);
        if (a >= i) {
            return a2;
        }
        if (a2 == null) {
            return new MoveDesc<>(d, d2);
        }
        return new MoveDesc<>(d, a2.f25348b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new QueueIterator();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        Preconditions.m19035a(e);
        this.f25344f++;
        int i = this.f25343e;
        this.f25343e = i + 1;
        m17978h();
        m17981e(i).m17973a(i, (int) e);
        return this.f25343e <= this.f25341c || pollLast() != e;
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return m17983d(0);
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return m17979g(0);
    }

    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return m17979g(m17982e());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f25343e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        int i = this.f25343e;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f25342d, 0, objArr, 0, i);
        return objArr;
    }

    /* renamed from: a */
    public final MoveDesc<E> m17987a(int i, E e) {
        MinMaxPriorityQueue<E>.Heap e2 = m17981e(i);
        int a = e2.m17976a(i);
        int b = e2.m17969b(a, (int) e);
        if (b == a) {
            return e2.m17974a(i, a, e);
        }
        if (b < i) {
            return new MoveDesc<>(e, m17983d(i));
        }
        return null;
    }

    /* loaded from: classes2.dex */
    private class QueueIterator implements Iterator<E> {

        /* renamed from: a */
        public int f25349a;

        /* renamed from: b */
        public int f25350b;

        /* renamed from: c */
        public int f25351c;

        /* renamed from: d */
        public Queue<E> f25352d;

        /* renamed from: e */
        public List<E> f25353e;

        /* renamed from: f */
        public E f25354f;

        /* renamed from: g */
        public boolean f25355g;

        public QueueIterator() {
            this.f25349a = -1;
            this.f25350b = -1;
            this.f25351c = MinMaxPriorityQueue.this.f25344f;
        }

        /* renamed from: a */
        public final boolean m17959a(Iterable<E> iterable, E e) {
            Iterator<E> it = iterable.iterator();
            while (it.hasNext()) {
                if (it.next() == e) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m17961a();
            m17960a(this.f25349a + 1);
            if (this.f25350b < MinMaxPriorityQueue.this.size()) {
                return true;
            }
            Queue<E> queue = this.f25352d;
            return queue != null && !queue.isEmpty();
        }

        @Override // java.util.Iterator
        public E next() {
            m17961a();
            m17960a(this.f25349a + 1);
            if (this.f25350b < MinMaxPriorityQueue.this.size()) {
                this.f25349a = this.f25350b;
                this.f25355g = true;
                return (E) MinMaxPriorityQueue.this.m17983d(this.f25349a);
            }
            if (this.f25352d != null) {
                this.f25349a = MinMaxPriorityQueue.this.size();
                this.f25354f = this.f25352d.poll();
                E e = this.f25354f;
                if (e != null) {
                    this.f25355g = true;
                    return e;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.m18681a(this.f25355g);
            m17961a();
            this.f25355g = false;
            this.f25351c++;
            if (this.f25349a < MinMaxPriorityQueue.this.size()) {
                MoveDesc<E> h = MinMaxPriorityQueue.this.m17977h(this.f25349a);
                if (h != null) {
                    if (this.f25352d == null) {
                        this.f25352d = new ArrayDeque();
                        this.f25353e = new ArrayList(3);
                    }
                    if (!m17959a(this.f25353e, h.f25347a)) {
                        this.f25352d.add(h.f25347a);
                    }
                    if (!m17959a(this.f25352d, h.f25348b)) {
                        this.f25353e.add(h.f25348b);
                    }
                }
                this.f25349a--;
                this.f25350b--;
                return;
            }
            Preconditions.m19019b(m17958a(this.f25354f));
            this.f25354f = null;
        }

        /* renamed from: a */
        public final boolean m17958a(Object obj) {
            for (int i = 0; i < MinMaxPriorityQueue.this.f25343e; i++) {
                if (MinMaxPriorityQueue.this.f25342d[i] == obj) {
                    MinMaxPriorityQueue.this.m17977h(i);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        public final void m17961a() {
            if (MinMaxPriorityQueue.this.f25344f != this.f25351c) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m17960a(int i) {
            if (this.f25350b < i) {
                if (this.f25353e != null) {
                    while (i < MinMaxPriorityQueue.this.size() && m17959a(this.f25353e, MinMaxPriorityQueue.this.m17983d(i))) {
                        i++;
                    }
                }
                this.f25350b = i;
            }
        }
    }

    /* renamed from: e */
    public final MinMaxPriorityQueue<E>.Heap m17981e(int i) {
        return m17980f(i) ? this.f25339a : this.f25340b;
    }

    /* renamed from: a */
    public final int m17989a() {
        int length = this.f25342d.length;
        return m17988a(length < 64 ? (length + 1) * 2 : IntMath.m17237c(length / 2, 3), this.f25341c);
    }

    /* renamed from: a */
    public static int m17988a(int i, int i2) {
        return Math.min(i - 1, i2) + 1;
    }

    /* renamed from: h */
    public final void m17978h() {
        if (this.f25343e > this.f25342d.length) {
            Object[] objArr = new Object[m17989a()];
            Object[] objArr2 = this.f25342d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f25342d = objArr;
        }
    }
}
