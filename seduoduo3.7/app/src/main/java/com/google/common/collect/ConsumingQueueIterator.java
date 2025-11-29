package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Queue;

@GwtCompatible
/* loaded from: classes2.dex */
public class ConsumingQueueIterator<T> extends AbstractIterator<T> {

    /* renamed from: c */
    public final Queue<T> f24897c;

    public ConsumingQueueIterator(Queue<T> queue) {
        Preconditions.m19035a(queue);
        this.f24897c = queue;
    }

    @Override // com.google.common.collect.AbstractIterator
    /* renamed from: a */
    public T mo17275a() {
        return this.f24897c.isEmpty() ? m18746c() : this.f24897c.remove();
    }
}
