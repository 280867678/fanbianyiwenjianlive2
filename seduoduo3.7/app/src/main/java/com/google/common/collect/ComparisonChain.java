package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.primitives.Booleans;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.util.Comparator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ComparisonChain {

    /* renamed from: a */
    public static final ComparisonChain f24886a = new ComparisonChain() { // from class: com.google.common.collect.ComparisonChain.1
        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18593a(Comparable comparable, Comparable comparable2) {
            return m18596a(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: b */
        public ComparisonChain mo18590b(boolean z, boolean z2) {
            return m18596a(Booleans.m17199a(z2, z));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: d */
        public int mo18589d() {
            return 0;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public <T> ComparisonChain mo18592a(T t, T t2, Comparator<T> comparator) {
            return m18596a(comparator.compare(t, t2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18595a(int i, int i2) {
            return m18596a(Ints.m17130a(i, i2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18594a(long j, long j2) {
            return m18596a(Longs.m17113a(j, j2));
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18591a(boolean z, boolean z2) {
            return m18596a(Booleans.m17199a(z, z2));
        }

        /* renamed from: a */
        public ComparisonChain m18596a(int i) {
            if (i < 0) {
                return ComparisonChain.f24887b;
            }
            return i > 0 ? ComparisonChain.f24888c : ComparisonChain.f24886a;
        }
    };

    /* renamed from: b */
    public static final ComparisonChain f24887b = new InactiveComparisonChain(-1);

    /* renamed from: c */
    public static final ComparisonChain f24888c = new InactiveComparisonChain(1);

    /* loaded from: classes2.dex */
    private static final class InactiveComparisonChain extends ComparisonChain {

        /* renamed from: d */
        public final int f24889d;

        public InactiveComparisonChain(int i) {
            super();
            this.f24889d = i;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18595a(int i, int i2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18594a(long j, long j2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18593a(Comparable comparable, Comparable comparable2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public <T> ComparisonChain mo18592a(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo18591a(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: b */
        public ComparisonChain mo18590b(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        /* renamed from: d */
        public int mo18589d() {
            return this.f24889d;
        }
    }

    /* renamed from: e */
    public static ComparisonChain m18597e() {
        return f24886a;
    }

    /* renamed from: a */
    public abstract ComparisonChain mo18595a(int i, int i2);

    /* renamed from: a */
    public abstract ComparisonChain mo18594a(long j, long j2);

    /* renamed from: a */
    public abstract ComparisonChain mo18593a(Comparable<?> comparable, Comparable<?> comparable2);

    /* renamed from: a */
    public abstract <T> ComparisonChain mo18592a(T t, T t2, Comparator<T> comparator);

    /* renamed from: a */
    public abstract ComparisonChain mo18591a(boolean z, boolean z2);

    /* renamed from: b */
    public abstract ComparisonChain mo18590b(boolean z, boolean z2);

    /* renamed from: d */
    public abstract int mo18589d();

    public ComparisonChain() {
    }
}
