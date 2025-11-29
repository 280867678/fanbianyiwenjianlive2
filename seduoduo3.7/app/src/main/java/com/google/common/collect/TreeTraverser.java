package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

@Beta
@GwtCompatible
@Deprecated
/* loaded from: classes2.dex */
public abstract class TreeTraverser<T> {

    /* renamed from: com.google.common.collect.TreeTraverser$1 */
    /* loaded from: classes2.dex */
    public final class C37431 extends TreeTraverser<T> {

        /* renamed from: a */
        public final /* synthetic */ Function f25665a;

        @Override // com.google.common.collect.TreeTraverser
        /* renamed from: a */
        public Iterable<T> mo17259a(T t) {
            return (Iterable) this.f25665a.apply(t);
        }
    }

    /* renamed from: com.google.common.collect.TreeTraverser$2 */
    /* loaded from: classes2.dex */
    public class C37442 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Object f25666b;
        public final /* synthetic */ TreeTraverser this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Iterable
        public UnmodifiableIterator<T> iterator() {
            return this.this$0.m17526c(this.f25666b);
        }
    }

    /* renamed from: com.google.common.collect.TreeTraverser$3 */
    /* loaded from: classes2.dex */
    public class C37453 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Object f25667b;
        public final /* synthetic */ TreeTraverser this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Iterable
        public UnmodifiableIterator<T> iterator() {
            return this.this$0.m17527b(this.f25667b);
        }
    }

    /* renamed from: com.google.common.collect.TreeTraverser$4 */
    /* loaded from: classes2.dex */
    public class C37464 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Object f25668b;
        public final /* synthetic */ TreeTraverser this$0;

        @Override // java.lang.Iterable
        public UnmodifiableIterator<T> iterator() {
            return new BreadthFirstIterator(this.f25668b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class BreadthFirstIterator extends UnmodifiableIterator<T> implements PeekingIterator<T> {

        /* renamed from: a */
        public final Queue<T> f25669a = new ArrayDeque();

        public BreadthFirstIterator(T t) {
            this.f25669a.add(t);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f25669a.isEmpty();
        }

        @Override // java.util.Iterator, com.google.common.collect.PeekingIterator
        public T next() {
            T remove = this.f25669a.remove();
            Iterables.m18302a((Collection) this.f25669a, (Iterable) TreeTraverser.this.mo17259a(remove));
            return remove;
        }

        @Override // com.google.common.collect.PeekingIterator
        public T peek() {
            return this.f25669a.element();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class PostOrderNode<T> {

        /* renamed from: a */
        public final T f25671a;

        /* renamed from: b */
        public final Iterator<T> f25672b;

        public PostOrderNode(T t, Iterator<T> it) {
            Preconditions.m19035a(t);
            this.f25671a = t;
            Preconditions.m19035a(it);
            this.f25672b = it;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class PreOrderIterator extends UnmodifiableIterator<T> {

        /* renamed from: a */
        public final Deque<Iterator<T>> f25673a = new ArrayDeque();

        public PreOrderIterator(T t) {
            Deque<Iterator<T>> deque = this.f25673a;
            Preconditions.m19035a(t);
            deque.addLast(Iterators.m18286a(t));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f25673a.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            Iterator<T> last = this.f25673a.getLast();
            T next = last.next();
            Preconditions.m19035a(next);
            if (!last.hasNext()) {
                this.f25673a.removeLast();
            }
            Iterator<T> it = TreeTraverser.this.mo17259a(next).iterator();
            if (it.hasNext()) {
                this.f25673a.addLast(it);
            }
            return next;
        }
    }

    /* renamed from: a */
    public abstract Iterable<T> mo17259a(T t);

    /* renamed from: b */
    public UnmodifiableIterator<T> m17527b(T t) {
        return new PostOrderIterator(t);
    }

    /* renamed from: c */
    public UnmodifiableIterator<T> m17526c(T t) {
        return new PreOrderIterator(t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class PostOrderIterator extends AbstractIterator<T> {

        /* renamed from: c */
        public final ArrayDeque<PostOrderNode<T>> f25670c = new ArrayDeque<>();

        public PostOrderIterator(T t) {
            this.f25670c.addLast(m17525a(t));
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public T mo17275a() {
            while (!this.f25670c.isEmpty()) {
                PostOrderNode<T> last = this.f25670c.getLast();
                if (last.f25672b.hasNext()) {
                    this.f25670c.addLast(m17525a(last.f25672b.next()));
                } else {
                    this.f25670c.removeLast();
                    return last.f25671a;
                }
            }
            return m18746c();
        }

        /* renamed from: a */
        public final PostOrderNode<T> m17525a(T t) {
            return new PostOrderNode<>(t, TreeTraverser.this.mo17259a(t).iterator());
        }
    }
}
