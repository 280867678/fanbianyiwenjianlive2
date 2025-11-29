package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class TreeMultiset<E> extends AbstractSortedMultiset<E> implements Serializable {

    /* renamed from: e */
    public final transient Reference<AvlNode<E>> f25611e;

    /* renamed from: f */
    public final transient GeneralRange<E> f25612f;

    /* renamed from: g */
    public final transient AvlNode<E> f25613g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.common.collect.TreeMultiset$4 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C37264 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25619a = new int[BoundType.values().length];

        static {
            try {
                f25619a[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25619a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* renamed from: a */
            public int mo17602a(AvlNode<?> avlNode) {
                return avlNode.f25624b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* renamed from: b */
            public long mo17601b(AvlNode<?> avlNode) {
                if (avlNode == null) {
                    return 0L;
                }
                return avlNode.f25626d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* renamed from: a */
            public int mo17602a(AvlNode<?> avlNode) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* renamed from: b */
            public long mo17601b(AvlNode<?> avlNode) {
                if (avlNode == null) {
                    return 0L;
                }
                return avlNode.f25625c;
            }
        };

        /* renamed from: a */
        public abstract int mo17602a(AvlNode<?> avlNode);

        /* renamed from: b */
        public abstract long mo17601b(AvlNode<?> avlNode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class AvlNode<E> {

        /* renamed from: a */
        public final E f25623a;

        /* renamed from: b */
        public int f25624b;

        /* renamed from: c */
        public int f25625c;

        /* renamed from: d */
        public long f25626d;

        /* renamed from: e */
        public int f25627e;

        /* renamed from: f */
        public AvlNode<E> f25628f;

        /* renamed from: g */
        public AvlNode<E> f25629g;

        /* renamed from: h */
        public AvlNode<E> f25630h;

        /* renamed from: i */
        public AvlNode<E> f25631i;

        public AvlNode(E e, int i) {
            Preconditions.m19032a(i > 0);
            this.f25623a = e;
            this.f25624b = i;
            this.f25626d = i;
            this.f25625c = 1;
            this.f25627e = 1;
            this.f25628f = null;
            this.f25629g = null;
        }

        /* renamed from: l */
        public static long m17563l(AvlNode<?> avlNode) {
            if (avlNode == null) {
                return 0L;
            }
            return avlNode.f25626d;
        }

        /* renamed from: i */
        public final AvlNode<E> m17568i() {
            Preconditions.m19019b(this.f25629g != null);
            AvlNode<E> avlNode = this.f25629g;
            this.f25629g = avlNode.f25628f;
            avlNode.f25628f = this;
            avlNode.f25626d = this.f25626d;
            avlNode.f25625c = this.f25625c;
            m17574f();
            avlNode.m17572g();
            return avlNode;
        }

        /* renamed from: j */
        public final AvlNode<E> m17565j(AvlNode<E> avlNode) {
            AvlNode<E> avlNode2 = this.f25629g;
            if (avlNode2 == null) {
                return this.f25628f;
            }
            this.f25629g = avlNode2.m17565j(avlNode);
            this.f25625c--;
            this.f25626d -= avlNode.f25624b;
            return m17576e();
        }

        /* renamed from: k */
        public final AvlNode<E> m17564k(AvlNode<E> avlNode) {
            AvlNode<E> avlNode2 = this.f25628f;
            if (avlNode2 == null) {
                return this.f25629g;
            }
            this.f25628f = avlNode2.m17564k(avlNode);
            this.f25625c--;
            this.f25626d -= avlNode.f25624b;
            return m17576e();
        }

        public String toString() {
            return Multisets.m17912a(m17579d(), m17584c()).toString();
        }

        /* renamed from: e */
        public final AvlNode<E> m17576e() {
            int a = m17600a();
            if (a == -2) {
                if (this.f25629g.m17600a() > 0) {
                    this.f25629g = this.f25629g.m17566j();
                }
                return m17568i();
            } else if (a != 2) {
                m17572g();
                return this;
            } else {
                if (this.f25628f.m17600a() < 0) {
                    this.f25628f = this.f25628f.m17568i();
                }
                return m17566j();
            }
        }

        /* renamed from: f */
        public final void m17574f() {
            m17570h();
            m17572g();
        }

        /* renamed from: g */
        public final void m17572g() {
            this.f25627e = Math.max(m17567i(this.f25628f), m17567i(this.f25629g)) + 1;
        }

        /* renamed from: h */
        public final void m17570h() {
            this.f25625c = TreeMultiset.m17626a((AvlNode<?>) this.f25628f) + 1 + TreeMultiset.m17626a((AvlNode<?>) this.f25629g);
            this.f25626d = this.f25624b + m17563l(this.f25628f) + m17563l(this.f25629g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public AvlNode<E> m17580c(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int i2;
            int compare = comparator.compare(e, (E) this.f25623a);
            if (compare < 0) {
                AvlNode<E> avlNode = this.f25628f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    if (i > 0) {
                        m17595a((AvlNode<E>) e, i);
                    }
                    return this;
                }
                this.f25628f = avlNode.m17580c(comparator, e, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.f25625c--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.f25625c++;
                }
                this.f25626d += i - iArr[0];
                return m17576e();
            } else if (compare > 0) {
                AvlNode<E> avlNode2 = this.f25629g;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    if (i > 0) {
                        m17587b((AvlNode<E>) e, i);
                    }
                    return this;
                }
                this.f25629g = avlNode2.m17580c(comparator, e, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.f25625c--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.f25625c++;
                }
                this.f25626d += i - iArr[0];
                return m17576e();
            } else {
                iArr[0] = this.f25624b;
                if (i == 0) {
                    return m17591b();
                }
                this.f25626d += i - i2;
                this.f25624b = i;
                return this;
            }
        }

        /* renamed from: d */
        public E m17579d() {
            return this.f25623a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public int m17586b(Comparator<? super E> comparator, E e) {
            int compare = comparator.compare(e, (E) this.f25623a);
            if (compare < 0) {
                AvlNode<E> avlNode = this.f25628f;
                if (avlNode == null) {
                    return 0;
                }
                return avlNode.m17586b((Comparator<? super Comparator<? super E>>) comparator, (Comparator<? super E>) e);
            } else if (compare <= 0) {
                return this.f25624b;
            } else {
                AvlNode<E> avlNode2 = this.f25629g;
                if (avlNode2 == null) {
                    return 0;
                }
                return avlNode2.m17586b((Comparator<? super Comparator<? super E>>) comparator, (Comparator<? super E>) e);
            }
        }

        /* renamed from: a */
        public final AvlNode<E> m17595a(E e, int i) {
            this.f25628f = new AvlNode<>(e, i);
            TreeMultiset.m17615b(this.f25630h, this.f25628f, this);
            this.f25627e = Math.max(2, this.f25627e);
            this.f25625c++;
            this.f25626d += i;
            return this;
        }

        /* renamed from: j */
        public final AvlNode<E> m17566j() {
            Preconditions.m19019b(this.f25628f != null);
            AvlNode<E> avlNode = this.f25628f;
            this.f25628f = avlNode.f25629g;
            avlNode.f25629g = this;
            avlNode.f25626d = this.f25626d;
            avlNode.f25625c = this.f25625c;
            m17574f();
            avlNode.m17572g();
            return avlNode;
        }

        /* renamed from: b */
        public final AvlNode<E> m17587b(E e, int i) {
            this.f25629g = new AvlNode<>(e, i);
            TreeMultiset.m17615b(this, this.f25629g, this.f25631i);
            this.f25627e = Math.max(2, this.f25627e);
            this.f25625c++;
            this.f25626d += i;
            return this;
        }

        /* renamed from: i */
        public static int m17567i(AvlNode<?> avlNode) {
            if (avlNode == null) {
                return 0;
            }
            return avlNode.f25627e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public AvlNode<E> m17592a(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int compare = comparator.compare(e, (E) this.f25623a);
            boolean z = true;
            if (compare < 0) {
                AvlNode<E> avlNode = this.f25628f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    m17595a((AvlNode<E>) e, i);
                    return this;
                }
                int i2 = avlNode.f25627e;
                this.f25628f = avlNode.m17592a(comparator, e, i, iArr);
                if (iArr[0] == 0) {
                    this.f25625c++;
                }
                this.f25626d += i;
                return this.f25628f.f25627e == i2 ? this : m17576e();
            } else if (compare > 0) {
                AvlNode<E> avlNode2 = this.f25629g;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    m17587b((AvlNode<E>) e, i);
                    return this;
                }
                int i3 = avlNode2.f25627e;
                this.f25629g = avlNode2.m17592a(comparator, e, i, iArr);
                if (iArr[0] == 0) {
                    this.f25625c++;
                }
                this.f25626d += i;
                return this.f25629g.f25627e == i3 ? this : m17576e();
            } else {
                int i4 = this.f25624b;
                iArr[0] = i4;
                long j = i;
                if (i4 + j > 2147483647L) {
                    z = false;
                }
                Preconditions.m19032a(z);
                this.f25624b += i;
                this.f25626d += j;
                return this;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public AvlNode<E> m17585b(Comparator<? super E> comparator, E e, int i, int[] iArr) {
            int compare = comparator.compare(e, (E) this.f25623a);
            if (compare < 0) {
                AvlNode<E> avlNode = this.f25628f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f25628f = avlNode.m17585b(comparator, e, i, iArr);
                if (iArr[0] > 0) {
                    if (i >= iArr[0]) {
                        this.f25625c--;
                        this.f25626d -= iArr[0];
                    } else {
                        this.f25626d -= i;
                    }
                }
                return iArr[0] == 0 ? this : m17576e();
            } else if (compare > 0) {
                AvlNode<E> avlNode2 = this.f25629g;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f25629g = avlNode2.m17585b(comparator, e, i, iArr);
                if (iArr[0] > 0) {
                    if (i >= iArr[0]) {
                        this.f25625c--;
                        this.f25626d -= iArr[0];
                    } else {
                        this.f25626d -= i;
                    }
                }
                return m17576e();
            } else {
                int i2 = this.f25624b;
                iArr[0] = i2;
                if (i >= i2) {
                    return m17591b();
                }
                this.f25624b = i2 - i;
                this.f25626d -= i;
                return this;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public final AvlNode<E> m17581c(Comparator<? super E> comparator, E e) {
            int compare = comparator.compare(e, (E) this.f25623a);
            if (compare > 0) {
                AvlNode<E> avlNode = this.f25629g;
                return avlNode == null ? this : (AvlNode) MoreObjects.m19061a(avlNode.m17581c((Comparator<? super Comparator<? super E>>) comparator, (Comparator<? super E>) e), this);
            } else if (compare == 0) {
                return this;
            } else {
                AvlNode<E> avlNode2 = this.f25628f;
                if (avlNode2 == null) {
                    return null;
                }
                return avlNode2.m17581c((Comparator<? super Comparator<? super E>>) comparator, (Comparator<? super E>) e);
            }
        }

        /* renamed from: c */
        public int m17584c() {
            return this.f25624b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public AvlNode<E> m17593a(Comparator<? super E> comparator, E e, int i, int i2, int[] iArr) {
            int compare = comparator.compare(e, (E) this.f25623a);
            if (compare < 0) {
                AvlNode<E> avlNode = this.f25628f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    if (i == 0 && i2 > 0) {
                        m17595a((AvlNode<E>) e, i2);
                    }
                    return this;
                }
                this.f25628f = avlNode.m17593a(comparator, e, i, i2, iArr);
                if (iArr[0] == i) {
                    if (i2 == 0 && iArr[0] != 0) {
                        this.f25625c--;
                    } else if (i2 > 0 && iArr[0] == 0) {
                        this.f25625c++;
                    }
                    this.f25626d += i2 - iArr[0];
                }
                return m17576e();
            } else if (compare > 0) {
                AvlNode<E> avlNode2 = this.f25629g;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    if (i == 0 && i2 > 0) {
                        m17587b((AvlNode<E>) e, i2);
                    }
                    return this;
                }
                this.f25629g = avlNode2.m17593a(comparator, e, i, i2, iArr);
                if (iArr[0] == i) {
                    if (i2 == 0 && iArr[0] != 0) {
                        this.f25625c--;
                    } else if (i2 > 0 && iArr[0] == 0) {
                        this.f25625c++;
                    }
                    this.f25626d += i2 - iArr[0];
                }
                return m17576e();
            } else {
                int i3 = this.f25624b;
                iArr[0] = i3;
                if (i == i3) {
                    if (i2 == 0) {
                        return m17591b();
                    }
                    this.f25626d += i2 - i3;
                    this.f25624b = i2;
                }
                return this;
            }
        }

        /* renamed from: b */
        public final AvlNode<E> m17591b() {
            int i = this.f25624b;
            this.f25624b = 0;
            TreeMultiset.m17616b(this.f25630h, this.f25631i);
            AvlNode<E> avlNode = this.f25628f;
            if (avlNode == null) {
                return this.f25629g;
            }
            AvlNode<E> avlNode2 = this.f25629g;
            if (avlNode2 == null) {
                return avlNode;
            }
            if (avlNode.f25627e >= avlNode2.f25627e) {
                AvlNode<E> avlNode3 = this.f25630h;
                avlNode3.f25628f = avlNode.m17565j(avlNode3);
                avlNode3.f25629g = this.f25629g;
                avlNode3.f25625c = this.f25625c - 1;
                avlNode3.f25626d = this.f25626d - i;
                return avlNode3.m17576e();
            }
            AvlNode<E> avlNode4 = this.f25631i;
            avlNode4.f25629g = avlNode2.m17564k(avlNode4);
            avlNode4.f25628f = this.f25628f;
            avlNode4.f25625c = this.f25625c - 1;
            avlNode4.f25626d = this.f25626d - i;
            return avlNode4.m17576e();
        }

        /* renamed from: a */
        public final int m17600a() {
            return m17567i(this.f25628f) - m17567i(this.f25629g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final AvlNode<E> m17594a(Comparator<? super E> comparator, E e) {
            int compare = comparator.compare(e, (E) this.f25623a);
            if (compare < 0) {
                AvlNode<E> avlNode = this.f25628f;
                return avlNode == null ? this : (AvlNode) MoreObjects.m19061a(avlNode.m17594a((Comparator<? super Comparator<? super E>>) comparator, (Comparator<? super E>) e), this);
            } else if (compare == 0) {
                return this;
            } else {
                AvlNode<E> avlNode2 = this.f25629g;
                if (avlNode2 == null) {
                    return null;
                }
                return avlNode2.m17594a((Comparator<? super Comparator<? super E>>) comparator, (Comparator<? super E>) e);
            }
        }
    }

    public TreeMultiset(Reference<AvlNode<E>> reference, GeneralRange<E> generalRange, AvlNode<E> avlNode) {
        super(generalRange.m18479b());
        this.f25611e = reference;
        this.f25612f = generalRange;
        this.f25613g = avlNode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.f25612f.m18471g() || this.f25612f.m18470h()) {
            Iterators.m18272b(mo17607m());
            return;
        }
        AvlNode<E> avlNode = this.f25613g.f25631i;
        while (true) {
            AvlNode<E> avlNode2 = this.f25613g;
            if (avlNode != avlNode2) {
                AvlNode<E> avlNode3 = avlNode.f25631i;
                avlNode.f25624b = 0;
                avlNode.f25628f = null;
                avlNode.f25629g = null;
                avlNode.f25630h = null;
                avlNode.f25631i = null;
                avlNode = avlNode3;
            } else {
                m17616b(avlNode2, avlNode2);
                this.f25611e.m17562a();
                return;
            }
        }
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: i */
    public int mo17609i() {
        return Ints.m17124b(m17628a(Aggregate.DISTINCT));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator<E> iterator() {
        return Multisets.m17921a((Multiset) this);
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: j */
    public Iterator<E> mo17608j() {
        return Multisets.m17911a(mo17607m());
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: m */
    public Iterator<Multiset.Entry<E>> mo17607m() {
        return new Iterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.2

            /* renamed from: a */
            public AvlNode<E> f25615a;

            /* renamed from: b */
            public Multiset.Entry<E> f25616b;

            {
                this.f25615a = TreeMultiset.this.m17605p();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f25615a == null) {
                    return false;
                }
                if (!TreeMultiset.this.f25612f.m18478b(this.f25615a.m17579d())) {
                    return true;
                }
                this.f25615a = null;
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                CollectPreconditions.m18681a(this.f25616b != null);
                TreeMultiset.this.mo17620a((TreeMultiset) this.f25616b.mo17603b(), 0);
                this.f25616b = null;
            }

            @Override // java.util.Iterator
            public Multiset.Entry<E> next() {
                if (hasNext()) {
                    Multiset.Entry<E> b = TreeMultiset.this.m17617b(this.f25615a);
                    this.f25616b = b;
                    if (this.f25615a.f25631i == TreeMultiset.this.f25613g) {
                        this.f25615a = null;
                    } else {
                        this.f25615a = this.f25615a.f25631i;
                    }
                    return b;
                }
                throw new NoSuchElementException();
            }
        };
    }

    @Override // com.google.common.collect.AbstractSortedMultiset
    /* renamed from: o */
    public Iterator<Multiset.Entry<E>> mo17606o() {
        return new Iterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.3

            /* renamed from: a */
            public AvlNode<E> f25617a;

            /* renamed from: b */
            public Multiset.Entry<E> f25618b = null;

            {
                this.f25617a = TreeMultiset.this.m17604q();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f25617a == null) {
                    return false;
                }
                if (!TreeMultiset.this.f25612f.m18475c(this.f25617a.m17579d())) {
                    return true;
                }
                this.f25617a = null;
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                CollectPreconditions.m18681a(this.f25618b != null);
                TreeMultiset.this.mo17620a((TreeMultiset) this.f25618b.mo17603b(), 0);
                this.f25618b = null;
            }

            @Override // java.util.Iterator
            public Multiset.Entry<E> next() {
                if (hasNext()) {
                    Multiset.Entry<E> b = TreeMultiset.this.m17617b(this.f25617a);
                    this.f25618b = b;
                    if (this.f25617a.f25630h == TreeMultiset.this.f25613g) {
                        this.f25617a = null;
                    } else {
                        this.f25617a = this.f25617a.f25630h;
                    }
                    return b;
                }
                throw new NoSuchElementException();
            }
        };
    }

    /* renamed from: p */
    public final AvlNode<E> m17605p() {
        AvlNode<E> avlNode;
        if (this.f25611e.m17560b() == null) {
            return null;
        }
        if (this.f25612f.m18471g()) {
            Object obj = (E) this.f25612f.m18474d();
            AvlNode<E> a = this.f25611e.m17560b().m17594a((Comparator<? super Comparator<? super E>>) comparator(), (Comparator<? super E>) obj);
            if (a == null) {
                return null;
            }
            if (this.f25612f.m18476c() == BoundType.OPEN && comparator().compare(obj, (E) a.m17579d()) == 0) {
                a = a.f25631i;
            }
            avlNode = a;
        } else {
            avlNode = this.f25613g.f25631i;
        }
        if (avlNode == this.f25613g || !this.f25612f.m18481a((GeneralRange<E>) avlNode.m17579d())) {
            return null;
        }
        return avlNode;
    }

    /* renamed from: q */
    public final AvlNode<E> m17604q() {
        AvlNode<E> avlNode;
        if (this.f25611e.m17560b() == null) {
            return null;
        }
        if (this.f25612f.m18470h()) {
            Object obj = (E) this.f25612f.m18472f();
            AvlNode<E> c = this.f25611e.m17560b().m17581c((Comparator<? super Comparator<? super E>>) comparator(), (Comparator<? super E>) obj);
            if (c == null) {
                return null;
            }
            if (this.f25612f.m18473e() == BoundType.OPEN && comparator().compare(obj, (E) c.m17579d()) == 0) {
                c = c.f25630h;
            }
            avlNode = c;
        } else {
            avlNode = this.f25613g.f25630h;
        }
        if (avlNode == this.f25613g || !this.f25612f.m18481a((GeneralRange<E>) avlNode.m17579d())) {
            return null;
        }
        return avlNode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return Ints.m17124b(m17628a(Aggregate.SIZE));
    }

    /* renamed from: b */
    public final long m17618b(Aggregate aggregate, AvlNode<E> avlNode) {
        long b;
        long b2;
        if (avlNode == null) {
            return 0L;
        }
        int compare = comparator().compare((E) this.f25612f.m18474d(), (Object) avlNode.f25623a);
        if (compare < 0) {
            return m17618b(aggregate, avlNode.f25628f);
        }
        if (compare == 0) {
            int i = C37264.f25619a[this.f25612f.m18476c().ordinal()];
            if (i == 1) {
                b = aggregate.mo17602a(avlNode);
                b2 = aggregate.mo17601b(avlNode.f25628f);
            } else if (i == 2) {
                return aggregate.mo17601b(avlNode.f25628f);
            } else {
                throw new AssertionError();
            }
        } else {
            b = aggregate.mo17601b(avlNode.f25628f) + aggregate.mo17602a(avlNode);
            b2 = m17618b(aggregate, avlNode.f25629g);
        }
        return b + b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: c */
    public int mo17611c(E e, int i) {
        CollectPreconditions.m18684a(i, "occurrences");
        if (i == 0) {
            return mo17621a(e);
        }
        Preconditions.m19032a(this.f25612f.m18481a((GeneralRange<E>) e));
        AvlNode<E> b = this.f25611e.m17560b();
        if (b == null) {
            comparator().compare(e, e);
            AvlNode<E> avlNode = new AvlNode<>(e, i);
            AvlNode<E> avlNode2 = this.f25613g;
            m17615b(avlNode2, avlNode, avlNode2);
            this.f25611e.m17561a(b, avlNode);
            return 0;
        }
        int[] iArr = new int[1];
        this.f25611e.m17561a(b, b.m17592a(comparator(), e, i, iArr));
        return iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Reference<T> {

        /* renamed from: a */
        public T f25632a;

        /* renamed from: a */
        public void m17561a(T t, T t2) {
            if (this.f25632a == t) {
                this.f25632a = t2;
                return;
            }
            throw new ConcurrentModificationException();
        }

        /* renamed from: b */
        public T m17560b() {
            return this.f25632a;
        }

        /* renamed from: a */
        public void m17562a() {
            this.f25632a = null;
        }
    }

    /* renamed from: a */
    public final long m17628a(Aggregate aggregate) {
        AvlNode<E> b = this.f25611e.m17560b();
        long b2 = aggregate.mo17601b(b);
        if (this.f25612f.m18471g()) {
            b2 -= m17618b(aggregate, b);
        }
        return this.f25612f.m18470h() ? b2 - m17627a(aggregate, b) : b2;
    }

    /* renamed from: a */
    public final long m17627a(Aggregate aggregate, AvlNode<E> avlNode) {
        long b;
        long a;
        if (avlNode == null) {
            return 0L;
        }
        int compare = comparator().compare((E) this.f25612f.m18472f(), (Object) avlNode.f25623a);
        if (compare > 0) {
            return m17627a(aggregate, avlNode.f25629g);
        }
        if (compare == 0) {
            int i = C37264.f25619a[this.f25612f.m18473e().ordinal()];
            if (i == 1) {
                b = aggregate.mo17602a(avlNode);
                a = aggregate.mo17601b(avlNode.f25629g);
            } else if (i == 2) {
                return aggregate.mo17601b(avlNode.f25629g);
            } else {
                throw new AssertionError();
            }
        } else {
            b = aggregate.mo17601b(avlNode.f25629g) + aggregate.mo17602a(avlNode);
            a = m17627a(aggregate, avlNode.f25628f);
        }
        return b + a;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: b */
    public int mo17613b(Object obj, int i) {
        CollectPreconditions.m18684a(i, "occurrences");
        if (i == 0) {
            return mo17621a(obj);
        }
        AvlNode<E> b = this.f25611e.m17560b();
        int[] iArr = new int[1];
        try {
            if (this.f25612f.m18481a((GeneralRange<E>) obj) && b != null) {
                this.f25611e.m17561a(b, b.m17585b(comparator(), obj, i, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    /* renamed from: b */
    public final Multiset.Entry<E> m17617b(final AvlNode<E> avlNode) {
        return new Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.TreeMultiset.1
            @Override // com.google.common.collect.Multiset.Entry
            /* renamed from: b */
            public E mo17603b() {
                return (E) avlNode.m17579d();
            }

            @Override // com.google.common.collect.Multiset.Entry
            public int getCount() {
                int c = avlNode.m17584c();
                return c == 0 ? TreeMultiset.this.mo17621a(mo17603b()) : c;
            }
        };
    }

    /* renamed from: a */
    public static int m17626a(AvlNode<?> avlNode) {
        if (avlNode == null) {
            return 0;
        }
        return avlNode.f25625c;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: b */
    public SortedMultiset<E> mo17522b(E e, BoundType boundType) {
        return new TreeMultiset(this.f25611e, this.f25612f.m18482a(GeneralRange.m18480a(comparator(), e, boundType)), this.f25613g);
    }

    @Override // com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17621a(Object obj) {
        try {
            AvlNode<E> b = this.f25611e.m17560b();
            if (this.f25612f.m18481a((GeneralRange<E>) obj) && b != null) {
                return b.m17586b((Comparator<? super Comparator<? super E>>) comparator(), (Comparator<? super E>) obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    /* renamed from: b */
    public static <T> void m17616b(AvlNode<T> avlNode, AvlNode<T> avlNode2) {
        avlNode.f25631i = avlNode2;
        avlNode2.f25630h = avlNode;
    }

    /* renamed from: b */
    public static <T> void m17615b(AvlNode<T> avlNode, AvlNode<T> avlNode2, AvlNode<T> avlNode3) {
        m17616b(avlNode, avlNode2);
        m17616b(avlNode2, avlNode3);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: a */
    public int mo17620a(E e, int i) {
        CollectPreconditions.m18684a(i, "count");
        boolean z = true;
        if (!this.f25612f.m18481a((GeneralRange<E>) e)) {
            if (i != 0) {
                z = false;
            }
            Preconditions.m19032a(z);
            return 0;
        }
        AvlNode<E> b = this.f25611e.m17560b();
        if (b == null) {
            if (i > 0) {
                mo17611c(e, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.f25611e.m17561a(b, b.m17580c(comparator(), e, i, iArr));
        return iArr[0];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: a */
    public boolean mo17619a(E e, int i, int i2) {
        CollectPreconditions.m18684a(i2, "newCount");
        CollectPreconditions.m18684a(i, "oldCount");
        Preconditions.m19032a(this.f25612f.m18481a((GeneralRange<E>) e));
        AvlNode<E> b = this.f25611e.m17560b();
        if (b != null) {
            int[] iArr = new int[1];
            this.f25611e.m17561a(b, b.m17593a(comparator(), e, i, i2, iArr));
            return iArr[0] == i;
        } else if (i != 0) {
            return false;
        } else {
            if (i2 > 0) {
                mo17611c(e, i2);
            }
            return true;
        }
    }

    @Override // com.google.common.collect.SortedMultiset
    /* renamed from: a */
    public SortedMultiset<E> mo17524a(E e, BoundType boundType) {
        return new TreeMultiset(this.f25611e, this.f25612f.m18482a(GeneralRange.m18477b(comparator(), e, boundType)), this.f25613g);
    }
}
