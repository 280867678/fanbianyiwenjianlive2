package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.List;
import java.util.Map;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public class ImmutableRangeMap<K extends Comparable<?>, V> implements RangeMap<K, V>, Serializable {

    /* renamed from: a */
    public static final ImmutableRangeMap<Comparable<?>, Object> f25051a = new ImmutableRangeMap<>(ImmutableList.m18412o(), ImmutableList.m18412o());

    /* renamed from: b */
    public final transient ImmutableList<Range<K>> f25052b;

    /* renamed from: c */
    public final transient ImmutableList<V> f25053c;

    /* renamed from: com.google.common.collect.ImmutableRangeMap$1 */
    /* loaded from: classes2.dex */
    public class C35761 extends ImmutableList<Range<K>> {

        /* renamed from: c */
        public final /* synthetic */ int f25054c;

        /* renamed from: d */
        public final /* synthetic */ int f25055d;

        /* renamed from: e */
        public final /* synthetic */ Range f25056e;
        public final /* synthetic */ ImmutableRangeMap this$0;

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25054c;
        }

        @Override // java.util.List
        public Range<K> get(int i) {
            Preconditions.m19038a(i, this.f25054c);
            return (i == 0 || i == this.f25054c + (-1)) ? ((Range) this.this$0.f25052b.get(i + this.f25055d)).m17819b(this.f25056e) : (Range) this.this$0.f25052b.get(i + this.f25055d);
        }
    }

    /* renamed from: com.google.common.collect.ImmutableRangeMap$2 */
    /* loaded from: classes2.dex */
    public class C35772 extends ImmutableRangeMap<K, V> {
        @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.RangeMap
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Map mo17552b() {
            return ImmutableRangeMap.super.mo17552b();
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder<K extends Comparable<?>, V> {

        /* renamed from: a */
        public final List<Map.Entry<Range<K>, V>> f25057a = Lists.m18202a();
    }

    /* loaded from: classes2.dex */
    private static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
    }

    public ImmutableRangeMap(ImmutableList<Range<K>> immutableList, ImmutableList<V> immutableList2) {
        this.f25052b = immutableList;
        this.f25053c = immutableList2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangeMap) {
            return mo17552b().equals(((RangeMap) obj).mo17552b());
        }
        return false;
    }

    public int hashCode() {
        return mo17552b().hashCode();
    }

    public String toString() {
        return mo17552b().toString();
    }

    @Override // com.google.common.collect.RangeMap
    /* renamed from: b */
    public ImmutableMap<Range<K>, V> mo17552b() {
        if (this.f25052b.isEmpty()) {
            return ImmutableMap.m18396j();
        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(this.f25052b, Range.m17805i()), this.f25053c);
    }
}
