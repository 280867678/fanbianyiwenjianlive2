package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.Table;
import java.util.Comparator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    /* renamed from: com.google.common.collect.RegularImmutableTable$1 */
    /* loaded from: classes2.dex */
    public final class C36781 implements Comparator<Table.Cell<R, C, V>> {

        /* renamed from: a */
        public final /* synthetic */ Comparator f25495a;

        /* renamed from: b */
        public final /* synthetic */ Comparator f25496b;

        /* renamed from: a */
        public int compare(Table.Cell<R, C, V> cell, Table.Cell<R, C, V> cell2) {
            Comparator comparator = this.f25495a;
            int compare = comparator == null ? 0 : comparator.compare(cell.mo17657b(), cell2.mo17657b());
            if (compare != 0) {
                return compare;
            }
            Comparator comparator2 = this.f25496b;
            if (comparator2 == null) {
                return 0;
            }
            return comparator2.compare(cell.mo17656c(), cell2.mo17656c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class CellSet extends IndexedImmutableSet<Table.Cell<R, C, V>> {
        public CellSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            V b = RegularImmutableTable.this.mo17701b(cell.mo17657b(), cell.mo17656c());
            return b != null && b.equals(cell.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableTable.this.size();
        }

        public /* synthetic */ CellSet(RegularImmutableTable regularImmutableTable, C36781 r2) {
            this();
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public Table.Cell<R, C, V> get(int i) {
            return RegularImmutableTable.this.mo17712a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class Values extends ImmutableList<V> {
        public Values() {
        }

        @Override // java.util.List
        public V get(int i) {
            return (V) RegularImmutableTable.this.mo17711b(i);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return RegularImmutableTable.this.size();
        }

        public /* synthetic */ Values(RegularImmutableTable regularImmutableTable, C36781 r2) {
            this();
        }
    }

    /* renamed from: a */
    public abstract Table.Cell<R, C, V> mo17712a(int i);

    /* renamed from: a */
    public final void m17760a(R r, C c, V v, V v2) {
        Preconditions.m19023a(v == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", r, c, v2, v);
    }

    /* renamed from: b */
    public abstract V mo17711b(int i);

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* renamed from: c */
    public final ImmutableSet<Table.Cell<R, C, V>> mo17725c() {
        return m18709e() ? ImmutableSet.m18356q() : new CellSet(this, null);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* renamed from: d */
    public final ImmutableCollection<V> mo17655d() {
        return m18709e() ? ImmutableList.m18412o() : new Values(this, null);
    }
}
