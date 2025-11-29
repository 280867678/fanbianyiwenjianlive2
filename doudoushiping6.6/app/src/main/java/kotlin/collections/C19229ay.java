package kotlin.collections;

import android.support.p014f.C0460a;
import io.reactivex.annotations.AbstractC17760g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.Pair;
import kotlin.internal.AbstractC19476e;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000h\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001aG\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\b\u001a$\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004\u001aG\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\b\u001a9\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00070\n\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004H\u0087\b\u001a6\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00070\f\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004\u001a'\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004H\u0087\b\u001aG\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\b\u001aY\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0011*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042$\u0010\u0012\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\n0\u0006H\u0086\b\u001ar\u0010\u0013\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0011\"\u0010\b\u0003\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u0002H\u00110\u0015*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0016\u001a\u0002H\u00142$\u0010\u0012\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\n0\u0006H\u0086\b¢\u0006\u0002\u0010\u0017\u001aG\u0010\u0018\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\u001a\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u00020\u00190\u0006H\u0087\b\u001aS\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0011*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\u0012\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u0002H\u00110\u0006H\u0086\b\u001aY\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0011*\u00020\u001d*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042 \u0010\u0012\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00110\u0006H\u0086\b\u001ar\u0010\u001e\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0011*\u00020\u001d\"\u0010\b\u0003\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u0002H\u00110\u0015*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0016\u001a\u0002H\u00142 \u0010\u0012\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00110\u0006H\u0086\b¢\u0006\u0002\u0010\u0017\u001al\u0010\u001f\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0011\"\u0010\b\u0003\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u0002H\u00110\u0015*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0016\u001a\u0002H\u00142\u001e\u0010\u0012\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u0002H\u00110\u0006H\u0086\b¢\u0006\u0002\u0010\u0017\u001ae\u0010 \u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u000e\b\u0002\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110!*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\"\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u0002H\u00110\u0006H\u0087\b\u001ai\u0010#\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u000422\u0010$\u001a.\u0012\u0012\b\u0000\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00070%j\u0016\u0012\u0012\b\u0000\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007`&H\u0087\b\u001ae\u0010'\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u000e\b\u0002\u0010\u0011*\b\u0012\u0004\u0012\u0002H\u00110!*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\"\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u0002H\u00110\u0006H\u0086\b\u001af\u0010(\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u000422\u0010$\u001a.\u0012\u0012\b\u0000\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00070%j\u0016\u0012\u0012\b\u0000\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007`&\u001a$\u0010)\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004\u001aG\u0010)\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00042\u001e\u0010\u0005\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0086\b\u001aV\u0010*\u001a\u0002H+\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0016\b\u0002\u0010+*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004*\u0002H+2\u001e\u0010\u001a\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0007\u0012\u0004\u0012\u00020\u00190\u0006H\u0087\b¢\u0006\u0002\u0010,\u001a6\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030.0\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004¨\u0006/"}, m10020e = {"all", "", "K", C0460a.f1906el, "", "predicate", "Lkotlin/Function1;", "", "any", "asIterable", "", "asSequence", "Lkotlin/sequences/Sequence;", "count", "", "flatMap", "", "R", "transform", "flatMapTo", "C", "", "destination", "(Ljava/util/Map;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;", "forEach", "", "action", "map", "mapNotNull", "", "mapNotNullTo", "mapTo", "maxBy", "", "selector", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "minBy", "minWith", AbstractC17760g.f56392a, "onEach", "M", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "toList", "Lkotlin/Pair;", "kotlin-stdlib"}, m10019f = "kotlin/collections/MapsKt", m10017h = 1)
/* renamed from: kotlin.collections.ay */
/* loaded from: classes.dex */
class C19229ay extends C19228ax {
    @AbstractC21186d
    /* renamed from: f */
    public static final <K, V> List<Pair<K, V>> m13691f(@AbstractC21186d Map<? extends K, ? extends V> toList) {
        C19563ae.m10736f(toList, "$this$toList");
        if (toList.size() == 0) {
            return C19309u.m11549a();
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it2 = toList.entrySet().iterator();
        if (!it2.hasNext()) {
            return C19309u.m11549a();
        }
        Map.Entry<? extends K, ? extends V> next = it2.next();
        if (!it2.hasNext()) {
            return C19309u.m11555a(new Pair(next.getKey(), next.getValue()));
        }
        ArrayList arrayList = new ArrayList(toList.size());
        arrayList.add(new Pair(next.getKey(), next.getValue()));
        do {
            Map.Entry<? extends K, ? extends V> next2 = it2.next();
            arrayList.add(new Pair(next2.getKey(), next2.getValue()));
        } while (it2.hasNext());
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: i */
    public static final <K, V, R> List<R> m13687i(@AbstractC21186d Map<? extends K, ? extends V> flatMap, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> transform) {
        C19563ae.m10736f(flatMap, "$this$flatMap");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<? extends K, ? extends V> entry : flatMap.entrySet()) {
            C19309u.m14048a((Collection) arrayList, (Iterable) transform.invoke(entry));
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <K, V, R, C extends Collection<? super R>> C m13696a(@AbstractC21186d Map<? extends K, ? extends V> flatMapTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> transform) {
        C19563ae.m10736f(flatMapTo, "$this$flatMapTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (Map.Entry<? extends K, ? extends V> entry : flatMapTo.entrySet()) {
            C19309u.m14048a((Collection) destination, (Iterable) transform.invoke(entry));
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: j */
    public static final <K, V, R> List<R> m13685j(@AbstractC21186d Map<? extends K, ? extends V> map, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(map, "$this$map");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            arrayList.add(transform.invoke(entry));
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: k */
    public static final <K, V, R> List<R> m13683k(@AbstractC21186d Map<? extends K, ? extends V> mapNotNull, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapNotNull, "$this$mapNotNull");
        C19563ae.m10736f(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<? extends K, ? extends V> entry : mapNotNull.entrySet()) {
            R invoke = transform.invoke(entry);
            if (invoke != null) {
                arrayList.add(invoke);
            }
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <K, V, R, C extends Collection<? super R>> C m13693c(@AbstractC21186d Map<? extends K, ? extends V> mapTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapTo, "$this$mapTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (Map.Entry<? extends K, ? extends V> entry : mapTo.entrySet()) {
            destination.add(transform.invoke(entry));
        }
        return destination;
    }

    /* renamed from: l */
    public static final <K, V> boolean m13682l(@AbstractC21186d Map<? extends K, ? extends V> all, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(all, "$this$all");
        C19563ae.m10736f(predicate, "predicate");
        if (all.isEmpty()) {
            return true;
        }
        for (Map.Entry<? extends K, ? extends V> entry : all.entrySet()) {
            if (!predicate.invoke(entry).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static final <K, V> boolean m13690g(@AbstractC21186d Map<? extends K, ? extends V> any) {
        C19563ae.m10736f(any, "$this$any");
        return !any.isEmpty();
    }

    /* renamed from: m */
    public static final <K, V> boolean m13681m(@AbstractC21186d Map<? extends K, ? extends V> any, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(any, "$this$any");
        C19563ae.m10736f(predicate, "predicate");
        if (any.isEmpty()) {
            return false;
        }
        for (Map.Entry<? extends K, ? extends V> entry : any.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @AbstractC19477f
    /* renamed from: j */
    private static final <K, V> int m13686j(@AbstractC21186d Map<? extends K, ? extends V> map) {
        return map.size();
    }

    /* renamed from: n */
    public static final <K, V> int m13680n(@AbstractC21186d Map<? extends K, ? extends V> count, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(count, "$this$count");
        C19563ae.m10736f(predicate, "predicate");
        int i = 0;
        if (count.isEmpty()) {
            return 0;
        }
        for (Map.Entry<? extends K, ? extends V> entry : count.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @AbstractC19476e
    /* renamed from: o */
    public static final <K, V> void m13679o(@AbstractC21186d Map<? extends K, ? extends V> forEach, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, C19193bi> action) {
        C19563ae.m10736f(forEach, "$this$forEach");
        C19563ae.m10736f(action, "action");
        for (Map.Entry<? extends K, ? extends V> entry : forEach.entrySet()) {
            action.invoke(entry);
        }
    }

    @AbstractC19477f
    /* renamed from: s */
    private static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m13675s(@AbstractC21186d Map<? extends K, ? extends V> map, AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> bVar) {
        Object obj;
        Iterator<T> it2 = map.entrySet().iterator();
        if (!it2.hasNext()) {
            obj = (Object) null;
        } else {
            obj = (Object) it2.next();
            if (it2.hasNext()) {
                R invoke = bVar.invoke(obj);
                do {
                    Object obj2 = (Object) it2.next();
                    R invoke2 = bVar.invoke(obj2);
                    if (invoke.compareTo(invoke2) < 0) {
                        obj = (Object) obj2;
                        invoke = invoke2;
                    }
                } while (it2.hasNext());
            }
        }
        return (Map.Entry) obj;
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <K, V> Map.Entry<K, V> m13692c(@AbstractC21186d Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        return (Map.Entry) C19309u.m13917c((Iterable<? extends Object>) map.entrySet(), (Comparator<? super Object>) comparator);
    }

    @AbstractC21187e
    /* renamed from: p */
    public static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> m13678p(@AbstractC21186d Map<? extends K, ? extends V> minBy, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> selector) {
        Object obj;
        C19563ae.m10736f(minBy, "$this$minBy");
        C19563ae.m10736f(selector, "selector");
        Iterator<T> it2 = minBy.entrySet().iterator();
        if (!it2.hasNext()) {
            obj = (Object) null;
        } else {
            obj = (Object) it2.next();
            if (it2.hasNext()) {
                R invoke = selector.invoke(obj);
                do {
                    Object obj2 = (Object) it2.next();
                    R invoke2 = selector.invoke(obj2);
                    if (invoke.compareTo(invoke2) > 0) {
                        obj = (Object) obj2;
                        invoke = invoke2;
                    }
                } while (it2.hasNext());
            }
        }
        return (Map.Entry) obj;
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final <K, V> Map.Entry<K, V> m13694b(@AbstractC21186d Map<? extends K, ? extends V> minWith, @AbstractC21186d Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        C19563ae.m10736f(minWith, "$this$minWith");
        C19563ae.m10736f(comparator, "comparator");
        return (Map.Entry) C19309u.m13905d((Iterable<? extends Object>) minWith.entrySet(), (Comparator<? super Object>) comparator);
    }

    /* renamed from: h */
    public static final <K, V> boolean m13689h(@AbstractC21186d Map<? extends K, ? extends V> none) {
        C19563ae.m10736f(none, "$this$none");
        return none.isEmpty();
    }

    /* renamed from: q */
    public static final <K, V> boolean m13677q(@AbstractC21186d Map<? extends K, ? extends V> none, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, Boolean> predicate) {
        C19563ae.m10736f(none, "$this$none");
        C19563ae.m10736f(predicate, "predicate");
        if (none.isEmpty()) {
            return true;
        }
        for (Map.Entry<? extends K, ? extends V> entry : none.entrySet()) {
            if (predicate.invoke(entry).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: r */
    public static final <K, V, M extends Map<? extends K, ? extends V>> M m13676r(@AbstractC21186d M onEach, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, C19193bi> action) {
        C19563ae.m10736f(onEach, "$this$onEach");
        C19563ae.m10736f(action, "action");
        for (Map.Entry<K, V> entry : onEach.entrySet()) {
            action.invoke(entry);
        }
        return onEach;
    }

    @AbstractC19477f
    /* renamed from: k */
    private static final <K, V> Iterable<Map.Entry<K, V>> m13684k(@AbstractC21186d Map<? extends K, ? extends V> map) {
        return map.entrySet();
    }

    @AbstractC21186d
    /* renamed from: i */
    public static final <K, V> AbstractC19710m<Map.Entry<K, V>> m13688i(@AbstractC21186d Map<? extends K, ? extends V> asSequence) {
        C19563ae.m10736f(asSequence, "$this$asSequence");
        return C19309u.m13992J(asSequence.entrySet());
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <K, V, R, C extends Collection<? super R>> C m13695b(@AbstractC21186d Map<? extends K, ? extends V> mapNotNullTo, @AbstractC21186d C destination, @AbstractC21186d AbstractC19518b<? super Map.Entry<? extends K, ? extends V>, ? extends R> transform) {
        C19563ae.m10736f(mapNotNullTo, "$this$mapNotNullTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(transform, "transform");
        for (Map.Entry<? extends K, ? extends V> entry : mapNotNullTo.entrySet()) {
            R invoke = transform.invoke(entry);
            if (invoke != null) {
                destination.add(invoke);
            }
        }
        return destination;
    }
}
