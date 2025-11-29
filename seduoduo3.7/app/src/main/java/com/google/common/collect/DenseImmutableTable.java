package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Table;
import java.util.Map;

@GwtCompatible
/* loaded from: classes2.dex */
public final class DenseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {

    /* renamed from: c */
    public final ImmutableMap<R, Integer> f24904c;

    /* renamed from: d */
    public final ImmutableMap<C, Integer> f24905d;

    /* renamed from: e */
    public final ImmutableMap<R, ImmutableMap<C, V>> f24906e;

    /* renamed from: f */
    public final ImmutableMap<C, ImmutableMap<R, V>> f24907f;

    /* renamed from: g */
    public final int[] f24908g;

    /* renamed from: h */
    public final int[] f24909h;

    /* renamed from: i */
    public final V[][] f24910i;

    /* renamed from: j */
    public final int[] f24911j;

    /* renamed from: k */
    public final int[] f24912k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class Column extends ImmutableArrayMap<R, V> {

        /* renamed from: f */
        public final int f24913f;

        public Column(int i) {
            super(DenseImmutableTable.this.f24909h[i]);
            this.f24913f = i;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: b */
        public V mo18553b(int i) {
            return (V) DenseImmutableTable.this.f24910i[i][this.f24913f];
        }

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: g */
        public boolean mo17780g() {
            return true;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: n */
        public ImmutableMap<R, Integer> mo18552n() {
            return DenseImmutableTable.this.f24904c;
        }
    }

    /* loaded from: classes2.dex */
    private final class ColumnMap extends ImmutableArrayMap<C, ImmutableMap<R, V>> {
        public final /* synthetic */ DenseImmutableTable this$0;

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: g */
        public boolean mo17780g() {
            return false;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: n */
        public ImmutableMap<C, Integer> mo18552n() {
            return this.this$0.f24905d;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: b */
        public ImmutableMap<R, V> mo18553b(int i) {
            return new Column(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class ImmutableArrayMap<K, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {

        /* renamed from: e */
        public final int f24914e;

        public ImmutableArrayMap(int i) {
            this.f24914e = i;
        }

        /* renamed from: a */
        public K m18555a(int i) {
            return mo18552n().keySet().mo17766e().get(i);
        }

        /* renamed from: b */
        public abstract V mo18553b(int i);

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        /* renamed from: d */
        public ImmutableSet<K> mo17782d() {
            return m18554m() ? mo18552n().keySet() : super.mo17782d();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public V get(Object obj) {
            Integer num = mo18552n().get(obj);
            if (num == null) {
                return null;
            }
            return mo18553b(num.intValue());
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        /* renamed from: l */
        public UnmodifiableIterator<Map.Entry<K, V>> mo18392l() {
            return new AbstractIterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.DenseImmutableTable.ImmutableArrayMap.1

                /* renamed from: c */
                public int f24915c = -1;

                /* renamed from: d */
                public final int f24916d;

                {
                    this.f24916d = ImmutableArrayMap.this.mo18552n().size();
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: a */
                public Map.Entry<K, V> mo17275a() {
                    int i = this.f24915c;
                    while (true) {
                        this.f24915c = i + 1;
                        int i2 = this.f24915c;
                        if (i2 >= this.f24916d) {
                            return m18746c();
                        }
                        Object b = ImmutableArrayMap.this.mo18553b(i2);
                        if (b != null) {
                            return Maps.m18065a(ImmutableArrayMap.this.m18555a(this.f24915c), b);
                        }
                        i = this.f24915c;
                    }
                }
            };
        }

        /* renamed from: m */
        public final boolean m18554m() {
            return this.f24914e == mo18552n().size();
        }

        /* renamed from: n */
        public abstract ImmutableMap<K, Integer> mo18552n();

        @Override // java.util.Map
        public int size() {
            return this.f24914e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class Row extends ImmutableArrayMap<C, V> {

        /* renamed from: f */
        public final int f24917f;

        public Row(int i) {
            super(DenseImmutableTable.this.f24908g[i]);
            this.f24917f = i;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: b */
        public V mo18553b(int i) {
            return (V) DenseImmutableTable.this.f24910i[this.f24917f][i];
        }

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: g */
        public boolean mo17780g() {
            return true;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: n */
        public ImmutableMap<C, Integer> mo18552n() {
            return DenseImmutableTable.this.f24905d;
        }
    }

    /* loaded from: classes2.dex */
    private final class RowMap extends ImmutableArrayMap<R, ImmutableMap<C, V>> {
        public final /* synthetic */ DenseImmutableTable this$0;

        @Override // com.google.common.collect.ImmutableMap
        /* renamed from: g */
        public boolean mo17780g() {
            return false;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: n */
        public ImmutableMap<R, Integer> mo18552n() {
            return this.this$0.f24904c;
        }

        @Override // com.google.common.collect.DenseImmutableTable.ImmutableArrayMap
        /* renamed from: b */
        public ImmutableMap<C, V> mo18553b(int i) {
            return new Row(i);
        }
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.f24911j.length;
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* renamed from: a */
    public Table.Cell<R, C, V> mo17712a(int i) {
        int i2 = this.f24911j[i];
        int i3 = this.f24912k[i];
        return ImmutableTable.m18317a(m18314h().mo17766e().get(i2), m18315g().mo17766e().get(i3), this.f24910i[i2][i3]);
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: b */
    public V mo17701b(Object obj, Object obj2) {
        Integer num = this.f24904c.get(obj);
        Integer num2 = this.f24905d.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return this.f24910i[num.intValue()][num2.intValue()];
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: n */
    public ImmutableMap<C, Map<R, V>> mo17648n() {
        return ImmutableMap.m18400a(this.f24907f);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* renamed from: p */
    public ImmutableMap<R, Map<C, V>> mo17641p() {
        return ImmutableMap.m18400a(this.f24906e);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    /* renamed from: b */
    public V mo17711b(int i) {
        return this.f24910i[this.f24911j[i]][this.f24912k[i]];
    }
}
