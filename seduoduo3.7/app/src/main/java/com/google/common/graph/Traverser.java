package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.Iterables;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public abstract class Traverser<N> {

    /* loaded from: classes2.dex */
    private enum Order {
        PREORDER,
        POSTORDER
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TreeTraverser<N> extends Traverser<N> {

        /* renamed from: a */
        public final SuccessorsFunction<N> f25813a;

        /* renamed from: com.google.common.graph.Traverser$TreeTraverser$1 */
        /* loaded from: classes2.dex */
        public class C37891 implements Iterable<N> {

            /* renamed from: a */
            public final /* synthetic */ Iterable f25814a;
            public final /* synthetic */ TreeTraverser this$0;

            @Override // java.lang.Iterable
            public Iterator<N> iterator() {
                return new BreadthFirstIterator(this.f25814a);
            }
        }

        /* renamed from: com.google.common.graph.Traverser$TreeTraverser$2 */
        /* loaded from: classes2.dex */
        public class C37902 implements Iterable<N> {

            /* renamed from: a */
            public final /* synthetic */ Iterable f25815a;
            public final /* synthetic */ TreeTraverser this$0;

            @Override // java.lang.Iterable
            public Iterator<N> iterator() {
                return new DepthFirstPreOrderIterator(this.f25815a);
            }
        }

        /* renamed from: com.google.common.graph.Traverser$TreeTraverser$3 */
        /* loaded from: classes2.dex */
        public class C37913 implements Iterable<N> {

            /* renamed from: a */
            public final /* synthetic */ Iterable f25816a;
            public final /* synthetic */ TreeTraverser this$0;

            @Override // java.lang.Iterable
            public Iterator<N> iterator() {
                return new DepthFirstPostOrderIterator(this.f25816a);
            }
        }

        /* loaded from: classes2.dex */
        private final class BreadthFirstIterator extends UnmodifiableIterator<N> {

            /* renamed from: a */
            public final Queue<N> f25817a = new ArrayDeque();

            public BreadthFirstIterator(Iterable<? extends N> iterable) {
                for (N n : iterable) {
                    this.f25817a.add(n);
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f25817a.isEmpty();
            }

            @Override // java.util.Iterator
            public N next() {
                N remove = this.f25817a.remove();
                Iterables.m18302a((Collection) this.f25817a, (Iterable) TreeTraverser.this.f25813a.mo17257b(remove));
                return remove;
            }
        }

        /* loaded from: classes2.dex */
        private final class DepthFirstPreOrderIterator extends UnmodifiableIterator<N> {

            /* renamed from: a */
            public final Deque<Iterator<? extends N>> f25821a = new ArrayDeque();

            public DepthFirstPreOrderIterator(Iterable<? extends N> iterable) {
                this.f25821a.addLast(iterable.iterator());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f25821a.isEmpty();
            }

            @Override // java.util.Iterator
            public N next() {
                Iterator<? extends N> last = this.f25821a.getLast();
                N next = last.next();
                Preconditions.m19035a(next);
                if (!last.hasNext()) {
                    this.f25821a.removeLast();
                }
                Iterator<? extends N> it = TreeTraverser.this.f25813a.mo17257b(next).iterator();
                if (it.hasNext()) {
                    this.f25821a.addLast(it);
                }
                return next;
            }
        }

        /* loaded from: classes2.dex */
        private final class DepthFirstPostOrderIterator extends AbstractIterator<N> {

            /* renamed from: c */
            public final ArrayDeque<TreeTraverser<N>.DepthFirstPostOrderIterator.NodeAndChildren> f25818c = new ArrayDeque<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public final class NodeAndChildren {

                /* renamed from: a */
                public final N f25819a;

                /* renamed from: b */
                public final Iterator<? extends N> f25820b;

                public NodeAndChildren(N n, Iterable<? extends N> iterable) {
                    this.f25819a = n;
                    this.f25820b = iterable.iterator();
                }
            }

            public DepthFirstPostOrderIterator(Iterable<? extends N> iterable) {
                this.f25818c.addLast(new NodeAndChildren(null, iterable));
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public N mo17275a() {
                while (!this.f25818c.isEmpty()) {
                    TreeTraverser<N>.DepthFirstPostOrderIterator.NodeAndChildren last = this.f25818c.getLast();
                    if (last.f25820b.hasNext()) {
                        this.f25818c.addLast(m17419a(last.f25820b.next()));
                    } else {
                        this.f25818c.removeLast();
                        N n = last.f25819a;
                        if (n != null) {
                            return n;
                        }
                    }
                }
                return (N) m18746c();
            }

            /* renamed from: a */
            public TreeTraverser<N>.DepthFirstPostOrderIterator.NodeAndChildren m17419a(N n) {
                return new NodeAndChildren(n, TreeTraverser.this.f25813a.mo17257b(n));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class GraphTraverser<N> extends Traverser<N> {

        /* renamed from: a */
        public final SuccessorsFunction<N> f25799a;

        /* renamed from: com.google.common.graph.Traverser$GraphTraverser$1 */
        /* loaded from: classes2.dex */
        public class C37861 implements Iterable<N> {

            /* renamed from: a */
            public final /* synthetic */ Iterable f25800a;
            public final /* synthetic */ GraphTraverser this$0;

            @Override // java.lang.Iterable
            public Iterator<N> iterator() {
                return new BreadthFirstIterator(this.f25800a);
            }
        }

        /* renamed from: com.google.common.graph.Traverser$GraphTraverser$2 */
        /* loaded from: classes2.dex */
        public class C37872 implements Iterable<N> {

            /* renamed from: a */
            public final /* synthetic */ Iterable f25801a;
            public final /* synthetic */ GraphTraverser this$0;

            @Override // java.lang.Iterable
            public Iterator<N> iterator() {
                return new DepthFirstIterator(this.f25801a, Order.PREORDER);
            }
        }

        /* renamed from: com.google.common.graph.Traverser$GraphTraverser$3 */
        /* loaded from: classes2.dex */
        public class C37883 implements Iterable<N> {

            /* renamed from: a */
            public final /* synthetic */ Iterable f25802a;
            public final /* synthetic */ GraphTraverser this$0;

            @Override // java.lang.Iterable
            public Iterator<N> iterator() {
                return new DepthFirstIterator(this.f25802a, Order.POSTORDER);
            }
        }

        /* loaded from: classes2.dex */
        private final class BreadthFirstIterator extends UnmodifiableIterator<N> {

            /* renamed from: a */
            public final Queue<N> f25803a = new ArrayDeque();

            /* renamed from: b */
            public final Set<N> f25804b = new HashSet();

            public BreadthFirstIterator(Iterable<? extends N> iterable) {
                for (N n : iterable) {
                    if (this.f25804b.add(n)) {
                        this.f25803a.add(n);
                    }
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.f25803a.isEmpty();
            }

            @Override // java.util.Iterator
            public N next() {
                N remove = this.f25803a.remove();
                for (N n : GraphTraverser.this.f25799a.mo17257b(remove)) {
                    if (this.f25804b.add(n)) {
                        this.f25803a.add(n);
                    }
                }
                return remove;
            }
        }

        /* loaded from: classes2.dex */
        private final class DepthFirstIterator extends AbstractIterator<N> {

            /* renamed from: c */
            public final Deque<GraphTraverser<N>.DepthFirstIterator.NodeAndSuccessors> f25805c = new ArrayDeque();

            /* renamed from: d */
            public final Set<N> f25806d = new HashSet();

            /* renamed from: e */
            public final Order f25807e;

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public final class NodeAndSuccessors {

                /* renamed from: a */
                public final N f25808a;

                /* renamed from: b */
                public final Iterator<? extends N> f25809b;

                public NodeAndSuccessors(N n, Iterable<? extends N> iterable) {
                    this.f25808a = n;
                    this.f25809b = iterable.iterator();
                }
            }

            public DepthFirstIterator(Iterable<? extends N> iterable, Order order) {
                this.f25805c.push(new NodeAndSuccessors(null, iterable));
                this.f25807e = order;
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public N mo17275a() {
                N n;
                while (!this.f25805c.isEmpty()) {
                    GraphTraverser<N>.DepthFirstIterator.NodeAndSuccessors first = this.f25805c.getFirst();
                    boolean add = this.f25806d.add(first.f25808a);
                    boolean z = true;
                    boolean z2 = !first.f25809b.hasNext();
                    if ((!add || this.f25807e != Order.PREORDER) && (!z2 || this.f25807e != Order.POSTORDER)) {
                        z = false;
                    }
                    if (z2) {
                        this.f25805c.pop();
                    } else {
                        N next = first.f25809b.next();
                        if (!this.f25806d.contains(next)) {
                            this.f25805c.push(m17421a(next));
                        }
                    }
                    if (z && (n = first.f25808a) != null) {
                        return n;
                    }
                }
                return (N) m18746c();
            }

            /* renamed from: a */
            public GraphTraverser<N>.DepthFirstIterator.NodeAndSuccessors m17421a(N n) {
                return new NodeAndSuccessors(n, GraphTraverser.this.f25799a.mo17257b(n));
            }
        }
    }
}
