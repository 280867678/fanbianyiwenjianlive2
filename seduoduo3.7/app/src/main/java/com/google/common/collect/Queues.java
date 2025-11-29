package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class Queues {
    /* renamed from: a */
    public static <E> ArrayDeque<E> m17830a() {
        return new ArrayDeque<>();
    }

    @GwtIncompatible
    /* renamed from: b */
    public static <E> ConcurrentLinkedQueue<E> m17829b() {
        return new ConcurrentLinkedQueue<>();
    }
}
