package kotlin.collections;

import android.support.p014f.C0460a;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.jvm.p509a.AbstractC19533q;
import kotlin.jvm.p509a.AbstractC19534r;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000@\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u009b\u0001\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052b\u0010\u0006\u001a^\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u0001H\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002H\u00030\u0007H\u0087\b\u001a´\u0001\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0012\u001a\u0002H\u00102b\u0010\u0006\u001a^\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u0001H\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002H\u00030\u0007H\u0087\b¢\u0006\u0002\u0010\u0013\u001aI\u0010\u0014\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0016\b\u0002\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00150\u0011*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0012\u001a\u0002H\u0010H\u0007¢\u0006\u0002\u0010\u0016\u001a¼\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u000526\u0010\u0018\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\u00192K\u0010\u0006\u001aG\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\u001aH\u0087\b\u001a|\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u001b\u001a\u0002H\u000326\u0010\u0006\u001a2\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\u0019H\u0087\b¢\u0006\u0002\u0010\u001c\u001aÕ\u0001\u0010\u001d\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0012\u001a\u0002H\u001026\u0010\u0018\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\u00192K\u0010\u0006\u001aG\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\u001aH\u0087\b¢\u0006\u0002\u0010\u001e\u001a\u0090\u0001\u0010\u001d\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0011*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0012\u001a\u0002H\u00102\u0006\u0010\u001b\u001a\u0002H\u000326\u0010\u0006\u001a2\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H\u00030\u0019H\u0087\b¢\u0006\u0002\u0010\u001f\u001a\u0088\u0001\u0010 \u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0\u0001\"\u0004\b\u0000\u0010!\"\b\b\u0001\u0010\u0004*\u0002H!\"\u0004\b\u0002\u0010\u0002*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052K\u0010\u0006\u001aG\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H!¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H!0\u001aH\u0087\b\u001a¡\u0001\u0010\"\u001a\u0002H\u0010\"\u0004\b\u0000\u0010!\"\b\b\u0001\u0010\u0004*\u0002H!\"\u0004\b\u0002\u0010\u0002\"\u0016\b\u0003\u0010\u0010*\u0010\u0012\u0006\b\u0000\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H!0\u0011*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0012\u001a\u0002H\u00102K\u0010\u0006\u001aG\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H!¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u0002H!0\u001aH\u0087\b¢\u0006\u0002\u0010#¨\u0006$"}, m10020e = {"aggregate", "", "K", "R", C0460a.f1912er, "Lkotlin/collections/Grouping;", "operation", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", TransferTable.f7663g, "accumulator", "element", "", "first", "aggregateTo", "M", "", "destination", "(Lkotlin/collections/Grouping;Ljava/util/Map;Lkotlin/jvm/functions/Function4;)Ljava/util/Map;", "eachCountTo", "", "(Lkotlin/collections/Grouping;Ljava/util/Map;)Ljava/util/Map;", "fold", "initialValueSelector", "Lkotlin/Function2;", "Lkotlin/Function3;", "initialValue", "(Lkotlin/collections/Grouping;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;", "foldTo", "(Lkotlin/collections/Grouping;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)Ljava/util/Map;", "(Lkotlin/collections/Grouping;Ljava/util/Map;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/Map;", "reduce", C0460a.f1900ef, "reduceTo", "(Lkotlin/collections/Grouping;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)Ljava/util/Map;", "kotlin-stdlib"}, m10019f = "kotlin/collections/GroupingKt", m10017h = 1)
/* renamed from: kotlin.collections.al */
/* loaded from: classes.dex */
class C19216al extends C19215ak {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, R> Map<K, R> m13795a(@AbstractC21186d AbstractC19213ai<T, ? extends K> aggregate, @AbstractC21186d AbstractC19534r<? super K, ? super R, ? super T, ? super Boolean, ? extends R> operation) {
        C19563ae.m10736f(aggregate, "$this$aggregate");
        C19563ae.m10736f(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> a = aggregate.mo9447a();
        while (a.hasNext()) {
            ?? next = a.next();
            Object obj = (K) aggregate.mo9445a(next);
            Object obj2 = (Object) linkedHashMap.get(obj);
            linkedHashMap.put(obj, operation.invoke(obj, obj2, next, Boolean.valueOf(obj2 == 0 && !linkedHashMap.containsKey(obj))));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, R, M extends Map<? super K, R>> M m13798a(@AbstractC21186d AbstractC19213ai<T, ? extends K> aggregateTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19534r<? super K, ? super R, ? super T, ? super Boolean, ? extends R> operation) {
        C19563ae.m10736f(aggregateTo, "$this$aggregateTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(operation, "operation");
        Iterator<T> a = aggregateTo.mo9447a();
        while (a.hasNext()) {
            ?? next = a.next();
            Object a2 = aggregateTo.mo9445a(next);
            Object obj = (Object) destination.get(a2);
            destination.put(a2, operation.invoke(a2, obj, next, Boolean.valueOf(obj == 0 && !destination.containsKey(a2))));
        }
        return destination;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, M extends Map<? super K, Integer>> M m13802a(@AbstractC21186d AbstractC19213ai<T, ? extends K> eachCountTo, @AbstractC21186d M destination) {
        C19563ae.m10736f(eachCountTo, "$this$eachCountTo");
        C19563ae.m10736f(destination, "destination");
        Iterator<T> a = eachCountTo.mo9447a();
        while (a.hasNext()) {
            K a2 = eachCountTo.mo9445a(a.next());
            Object obj = destination.get(a2);
            if (obj == null && !destination.containsKey(a2)) {
                obj = 0;
            }
            destination.put(a2, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, R> Map<K, R> m13797a(@AbstractC21186d AbstractC19213ai<T, ? extends K> fold, @AbstractC21186d AbstractC19529m<? super K, ? super T, ? extends R> initialValueSelector, @AbstractC21186d AbstractC19533q<? super K, ? super R, ? super T, ? extends R> operation) {
        C19563ae.m10736f(fold, "$this$fold");
        C19563ae.m10736f(initialValueSelector, "initialValueSelector");
        C19563ae.m10736f(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> a = fold.mo9447a();
        while (a.hasNext()) {
            ?? next = a.next();
            Object obj = (K) fold.mo9445a(next);
            R r = (Object) linkedHashMap.get(obj);
            if (r == null && !linkedHashMap.containsKey(obj)) {
                r = initialValueSelector.invoke(obj, next);
            }
            linkedHashMap.put(obj, operation.invoke(obj, r, next));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, R, M extends Map<? super K, R>> M m13800a(@AbstractC21186d AbstractC19213ai<T, ? extends K> foldTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19529m<? super K, ? super T, ? extends R> initialValueSelector, @AbstractC21186d AbstractC19533q<? super K, ? super R, ? super T, ? extends R> operation) {
        C19563ae.m10736f(foldTo, "$this$foldTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(initialValueSelector, "initialValueSelector");
        C19563ae.m10736f(operation, "operation");
        Iterator<T> a = foldTo.mo9447a();
        while (a.hasNext()) {
            ?? next = a.next();
            Object a2 = foldTo.mo9445a(next);
            R r = (Object) destination.get(a2);
            if (r == null && !destination.containsKey(a2)) {
                r = initialValueSelector.invoke(a2, next);
            }
            destination.put(a2, operation.invoke(a2, r, next));
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, R> Map<K, R> m13803a(@AbstractC21186d AbstractC19213ai<T, ? extends K> fold, R r, @AbstractC21186d AbstractC19529m<? super R, ? super T, ? extends R> operation) {
        C19563ae.m10736f(fold, "$this$fold");
        C19563ae.m10736f(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> a = fold.mo9447a();
        while (a.hasNext()) {
            ?? next = a.next();
            K a2 = fold.mo9445a(next);
            Object obj = (Object) linkedHashMap.get(a2);
            if (obj == null && !linkedHashMap.containsKey(a2)) {
                obj = (Object) r;
            }
            linkedHashMap.put(a2, operation.invoke(obj, next));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T, K, R, M extends Map<? super K, R>> M m13801a(@AbstractC21186d AbstractC19213ai<T, ? extends K> foldTo, @AbstractC21186d M destination, R r, @AbstractC21186d AbstractC19529m<? super R, ? super T, ? extends R> operation) {
        C19563ae.m10736f(foldTo, "$this$foldTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(operation, "operation");
        Iterator<T> a = foldTo.mo9447a();
        while (a.hasNext()) {
            ?? next = a.next();
            K a2 = foldTo.mo9445a(next);
            Object obj = (Object) destination.get(a2);
            if (obj == null && !destination.containsKey(a2)) {
                obj = (Object) r;
            }
            destination.put(a2, operation.invoke(obj, next));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <S, T extends S, K> Map<K, S> m13796a(@AbstractC21186d AbstractC19213ai<T, ? extends K> reduce, @AbstractC21186d AbstractC19533q<? super K, ? super S, ? super T, ? extends S> operation) {
        C19563ae.m10736f(reduce, "$this$reduce");
        C19563ae.m10736f(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator a = reduce.mo9447a();
        while (a.hasNext()) {
            S s = (Object) a.next();
            Object obj = (Object) reduce.mo9445a(s);
            Object obj2 = (Object) linkedHashMap.get(obj);
            if (!(obj2 == 0 && !linkedHashMap.containsKey(obj))) {
                s = operation.invoke(obj, obj2, s);
            }
            linkedHashMap.put(obj, s);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <S, T extends S, K, M extends Map<? super K, S>> M m13799a(@AbstractC21186d AbstractC19213ai<T, ? extends K> reduceTo, @AbstractC21186d M destination, @AbstractC21186d AbstractC19533q<? super K, ? super S, ? super T, ? extends S> operation) {
        C19563ae.m10736f(reduceTo, "$this$reduceTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(operation, "operation");
        Iterator a = reduceTo.mo9447a();
        while (a.hasNext()) {
            S s = (Object) a.next();
            Object obj = (Object) reduceTo.mo9445a(s);
            Object obj2 = (Object) destination.get(obj);
            if (!(obj2 == 0 && !destination.containsKey(obj))) {
                s = operation.invoke(obj, obj2, s);
            }
            destination.put(obj, s);
        }
        return destination;
    }
}
