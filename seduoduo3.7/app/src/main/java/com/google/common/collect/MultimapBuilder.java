package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class MultimapBuilder<K0, V0> {

    /* renamed from: com.google.common.collect.MultimapBuilder$2 */
    /* loaded from: classes2.dex */
    public final class C36422 extends MultimapBuilderWithKeys<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f25357a;

        @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
        /* renamed from: b */
        public <K, V> Map<K, Collection<V>> mo17950b() {
            return Platform.m17832c(this.f25357a);
        }
    }

    /* renamed from: com.google.common.collect.MultimapBuilder$4 */
    /* loaded from: classes2.dex */
    public final class C36444 extends MultimapBuilderWithKeys<K0> {

        /* renamed from: a */
        public final /* synthetic */ Class f25359a;

        @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
        /* renamed from: b */
        public <K extends K0, V> Map<K, Collection<V>> mo17950b() {
            return new EnumMap(this.f25359a);
        }
    }

    /* loaded from: classes2.dex */
    private static final class ArrayListSupplier<V> implements Supplier<List<V>>, Serializable {

        /* renamed from: a */
        public final int f25360a;

        public ArrayListSupplier(int i) {
            CollectPreconditions.m18684a(i, "expectedValuesPerKey");
            this.f25360a = i;
        }

        @Override // com.google.common.base.Supplier
        public List<V> get() {
            return new ArrayList(this.f25360a);
        }
    }

    /* loaded from: classes2.dex */
    private static final class EnumSetSupplier<V extends Enum<V>> implements Supplier<Set<V>>, Serializable {

        /* renamed from: a */
        public final Class<V> f25361a;

        public EnumSetSupplier(Class<V> cls) {
            Preconditions.m19035a(cls);
            this.f25361a = cls;
        }

        @Override // com.google.common.base.Supplier
        public Set<V> get() {
            return EnumSet.noneOf(this.f25361a);
        }
    }

    /* loaded from: classes2.dex */
    private static final class HashSetSupplier<V> implements Supplier<Set<V>>, Serializable {

        /* renamed from: a */
        public final int f25362a;

        public HashSetSupplier(int i) {
            CollectPreconditions.m18684a(i, "expectedValuesPerKey");
            this.f25362a = i;
        }

        @Override // com.google.common.base.Supplier
        public Set<V> get() {
            return Platform.m17833b(this.f25362a);
        }
    }

    /* loaded from: classes2.dex */
    private static final class LinkedHashSetSupplier<V> implements Supplier<Set<V>>, Serializable {

        /* renamed from: a */
        public final int f25363a;

        public LinkedHashSetSupplier(int i) {
            CollectPreconditions.m18684a(i, "expectedValuesPerKey");
            this.f25363a = i;
        }

        @Override // com.google.common.base.Supplier
        public Set<V> get() {
            return Platform.m17831d(this.f25363a);
        }
    }

    /* loaded from: classes2.dex */
    private enum LinkedListSupplier implements Supplier<List<Object>> {
        INSTANCE;

        /* renamed from: c */
        public static <V> Supplier<List<V>> m17953c() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Supplier
        public List<Object> get() {
            return new LinkedList();
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class ListMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
        public ListMultimapBuilder() {
            super();
        }

        /* renamed from: c */
        public abstract <K extends K0, V extends V0> ListMultimap<K, V> mo17947c();
    }

    /* loaded from: classes2.dex */
    public static abstract class MultimapBuilderWithKeys<K0> {

        /* renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$2 */
        /* loaded from: classes2.dex */
        public class C36462 extends ListMultimapBuilder<K0, Object> {
            public final /* synthetic */ MultimapBuilderWithKeys this$0;

            @Override // com.google.common.collect.MultimapBuilder.ListMultimapBuilder
            /* renamed from: c */
            public <K extends K0, V> ListMultimap<K, V> mo17947c() {
                return Multimaps.m17941a(this.this$0.mo17950b(), LinkedListSupplier.m17953c());
            }
        }

        /* renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$3 */
        /* loaded from: classes2.dex */
        public class C36473 extends SetMultimapBuilder<K0, Object> {

            /* renamed from: a */
            public final /* synthetic */ int f25367a;
            public final /* synthetic */ MultimapBuilderWithKeys this$0;

            @Override // com.google.common.collect.MultimapBuilder.SetMultimapBuilder
            /* renamed from: c */
            public <K extends K0, V> SetMultimap<K, V> mo17946c() {
                return Multimaps.m17939b(this.this$0.mo17950b(), new HashSetSupplier(this.f25367a));
            }
        }

        /* renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$5 */
        /* loaded from: classes2.dex */
        public class C36495 extends SortedSetMultimapBuilder<K0, V0> {

            /* renamed from: a */
            public final /* synthetic */ Comparator f25369a;
            public final /* synthetic */ MultimapBuilderWithKeys this$0;

            @Override // com.google.common.collect.MultimapBuilder.SortedSetMultimapBuilder, com.google.common.collect.MultimapBuilder.SetMultimapBuilder
            /* renamed from: c */
            public <K extends K0, V extends V0> SortedSetMultimap<K, V> mo17946c() {
                return Multimaps.m17937c(this.this$0.mo17950b(), new TreeSetSupplier(this.f25369a));
            }
        }

        /* renamed from: com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys$6 */
        /* loaded from: classes2.dex */
        public class C36506 extends SetMultimapBuilder<K0, V0> {

            /* renamed from: a */
            public final /* synthetic */ Class f25370a;
            public final /* synthetic */ MultimapBuilderWithKeys this$0;

            @Override // com.google.common.collect.MultimapBuilder.SetMultimapBuilder
            /* renamed from: c */
            public <K extends K0, V extends V0> SetMultimap<K, V> mo17946c() {
                return Multimaps.m17939b(this.this$0.mo17950b(), new EnumSetSupplier(this.f25370a));
            }
        }

        /* renamed from: a */
        public ListMultimapBuilder<K0, Object> m17952a() {
            return m17951a(2);
        }

        /* renamed from: b */
        public SetMultimapBuilder<K0, Object> m17949b(final int i) {
            CollectPreconditions.m18684a(i, "expectedValuesPerKey");
            return new SetMultimapBuilder<K0, Object>() { // from class: com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys.4
                @Override // com.google.common.collect.MultimapBuilder.SetMultimapBuilder
                /* renamed from: c */
                public <K extends K0, V> SetMultimap<K, V> mo17946c() {
                    return Multimaps.m17939b(MultimapBuilderWithKeys.this.mo17950b(), new LinkedHashSetSupplier(i));
                }
            };
        }

        /* renamed from: b */
        public abstract <K extends K0, V> Map<K, Collection<V>> mo17950b();

        /* renamed from: c */
        public SetMultimapBuilder<K0, Object> m17948c() {
            return m17949b(2);
        }

        /* renamed from: a */
        public ListMultimapBuilder<K0, Object> m17951a(final int i) {
            CollectPreconditions.m18684a(i, "expectedValuesPerKey");
            return new ListMultimapBuilder<K0, Object>() { // from class: com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys.1
                @Override // com.google.common.collect.MultimapBuilder.ListMultimapBuilder
                /* renamed from: c */
                public <K extends K0, V> ListMultimap<K, V> mo17947c() {
                    return Multimaps.m17941a(MultimapBuilderWithKeys.this.mo17950b(), new ArrayListSupplier(i));
                }
            };
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class SetMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
        public SetMultimapBuilder() {
            super();
        }

        /* renamed from: c */
        public abstract <K extends K0, V extends V0> SetMultimap<K, V> mo17946c();
    }

    /* loaded from: classes2.dex */
    public static abstract class SortedSetMultimapBuilder<K0, V0> extends SetMultimapBuilder<K0, V0> {
        @Override // com.google.common.collect.MultimapBuilder.SetMultimapBuilder
        /* renamed from: c */
        public abstract <K extends K0, V extends V0> SortedSetMultimap<K, V> mo17946c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class TreeSetSupplier<V> implements Supplier<SortedSet<V>>, Serializable {

        /* renamed from: a */
        public final Comparator<? super V> f25371a;

        public TreeSetSupplier(Comparator<? super V> comparator) {
            Preconditions.m19035a(comparator);
            this.f25371a = comparator;
        }

        @Override // com.google.common.base.Supplier
        public SortedSet<V> get() {
            return new TreeSet(this.f25371a);
        }
    }

    /* renamed from: a */
    public static MultimapBuilderWithKeys<Object> m17957a() {
        return m17956a(8);
    }

    /* renamed from: b */
    public static MultimapBuilderWithKeys<Comparable> m17954b() {
        return m17955a(Ordering.m17845b());
    }

    public MultimapBuilder() {
    }

    /* renamed from: a */
    public static MultimapBuilderWithKeys<Object> m17956a(final int i) {
        CollectPreconditions.m18684a(i, "expectedKeys");
        return new MultimapBuilderWithKeys<Object>() { // from class: com.google.common.collect.MultimapBuilder.1
            @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
            /* renamed from: b */
            public <K, V> Map<K, Collection<V>> mo17950b() {
                return Platform.m17838a(i);
            }
        };
    }

    /* renamed from: a */
    public static <K0> MultimapBuilderWithKeys<K0> m17955a(final Comparator<K0> comparator) {
        Preconditions.m19035a(comparator);
        return new MultimapBuilderWithKeys<K0>() { // from class: com.google.common.collect.MultimapBuilder.3
            @Override // com.google.common.collect.MultimapBuilder.MultimapBuilderWithKeys
            /* renamed from: b */
            public <K extends K0, V> Map<K, Collection<V>> mo17950b() {
                return new TreeMap(comparator);
            }
        };
    }
}
