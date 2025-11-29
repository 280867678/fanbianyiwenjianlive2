package com.google.common.util.concurrent;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {

    /* loaded from: classes2.dex */
    abstract class CollectionFutureRunningState extends AggregateFuture<V, C>.RunningState {

        /* renamed from: h */
        public List<Optional<V>> f26500h;
        public final /* synthetic */ CollectionFuture this$0;

        /* renamed from: a */
        public abstract C mo16838a(List<Optional<V>> list);

        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: a */
        public final void mo16834a(boolean z, int i, V v) {
            List<Optional<V>> list = this.f26500h;
            if (list != null) {
                list.set(i, Optional.m19050a(v));
            } else {
                Preconditions.m19018b(z || this.this$0.isCancelled(), "Future was done before all dependencies completed");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: d */
        public final void mo16833d() {
            List<Optional<V>> list = this.f26500h;
            if (list != null) {
                this.this$0.mo16733b((CollectionFuture) mo16838a(list));
            } else {
                Preconditions.m19019b(this.this$0.isDone());
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFuture.RunningState
        /* renamed from: g */
        public void mo16831g() {
            super.mo16831g();
            this.f26500h = null;
        }
    }

    /* loaded from: classes2.dex */
    static final class ListFuture<V> extends CollectionFuture<V, List<V>> {

        /* loaded from: classes2.dex */
        private final class ListFutureRunningState extends CollectionFuture<V, List<V>>.CollectionFutureRunningState {
            @Override // com.google.common.util.concurrent.CollectionFuture.CollectionFutureRunningState
            /* renamed from: a */
            public List<V> mo16838a(List<Optional<V>> list) {
                ArrayList b = Lists.m18193b(list.size());
                Iterator<Optional<V>> it = list.iterator();
                while (it.hasNext()) {
                    Optional<V> next = it.next();
                    b.add(next != null ? next.mo18995e() : null);
                }
                return Collections.unmodifiableList(b);
            }
        }
    }
}
