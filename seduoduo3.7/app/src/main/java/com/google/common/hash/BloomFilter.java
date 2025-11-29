package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.hash.BloomFilterStrategies;
import java.io.Serializable;

@Beta
/* loaded from: classes2.dex */
public final class BloomFilter<T> implements Predicate<T>, Serializable {

    /* renamed from: a */
    public final BloomFilterStrategies.LockFreeBitArray f25832a;

    /* renamed from: b */
    public final int f25833b;

    /* renamed from: c */
    public final Funnel<? super T> f25834c;

    /* renamed from: d */
    public final Strategy f25835d;

    /* loaded from: classes2.dex */
    private static class SerialForm<T> implements Serializable {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface Strategy extends Serializable {
        /* renamed from: a */
        <T> boolean mo17391a(T t, Funnel<? super T> funnel, int i, BloomFilterStrategies.LockFreeBitArray lockFreeBitArray);
    }

    /* renamed from: a */
    public boolean m17392a(T t) {
        return this.f25835d.mo17391a(t, this.f25834c, this.f25833b, this.f25832a);
    }

    @Override // com.google.common.base.Predicate
    @Deprecated
    public boolean apply(T t) {
        return m17392a(t);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BloomFilter)) {
            return false;
        }
        BloomFilter bloomFilter = (BloomFilter) obj;
        return this.f25833b == bloomFilter.f25833b && this.f25834c.equals(bloomFilter.f25834c) && this.f25832a.equals(bloomFilter.f25832a) && this.f25835d.equals(bloomFilter.f25835d);
    }

    public int hashCode() {
        return Objects.m19051a(Integer.valueOf(this.f25833b), this.f25834c, this.f25835d, this.f25832a);
    }
}
