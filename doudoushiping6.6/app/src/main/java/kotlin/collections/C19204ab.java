package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.TypeCastException;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19576ar;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.random.AbstractC19648e;
import kotlin.sequences.AbstractC19710m;
import kotlin.sequences.C19713p;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000^\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a-\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\u001a9\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0002\b\u000e\u001a9\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0002\b\u000e\u001a(\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\u0006\u0010\u0012\u001a\u0002H\u0002H\u0087\n¢\u0006\u0002\u0010\u0013\u001a.\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0087\n¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0087\n\u001a)\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0087\n\u001a(\u0010\u0015\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\u0006\u0010\u0012\u001a\u0002H\u0002H\u0087\n¢\u0006\u0002\u0010\u0013\u001a.\u0010\u0015\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0087\n¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0087\n\u001a)\u0010\u0015\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0087\n\u001a-\u0010\u0016\u001a\u00020\u0001\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b\u0017*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\u0006\u0010\u0012\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0018\u001a&\u0010\u0016\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0087\b¢\u0006\u0002\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a&\u0010\u001c\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\u001a&\u0010\u001c\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\u001a.\u0010\u001c\u001a\u00020\u0001\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b\u0017*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u001dH\u0087\b\u001a*\u0010\u001c\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f\u001a*\u0010\u001c\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f\u001a-\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a&\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\u001a&\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\u001a.\u0010\u001e\u001a\u00020\u0001\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b\u0017*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u001dH\u0087\b\u001a*\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f\u001a*\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f\u001a\u0015\u0010\u001f\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0002\b \u001a \u0010!\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0007\u001a&\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020%\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00072\u0006\u0010\"\u001a\u00020#H\u0007¨\u0006&"}, m10020e = {"addAll", "", C0460a.f1912er, "", "elements", "", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "", "Lkotlin/sequences/Sequence;", "filterInPlace", "", "predicate", "Lkotlin/Function1;", "predicateResultToRemove", "filterInPlace$CollectionsKt__MutableCollectionsKt", "", "minusAssign", "", "element", "(Ljava/util/Collection;Ljava/lang/Object;)V", "(Ljava/util/Collection;[Ljava/lang/Object;)V", "plusAssign", "remove", "Lkotlin/internal/OnlyInputTypes;", "(Ljava/util/Collection;Ljava/lang/Object;)Z", C8903d.f28972f, "", "(Ljava/util/List;I)Ljava/lang/Object;", "removeAll", "", "retainAll", "retainNothing", "retainNothing$CollectionsKt__MutableCollectionsKt", "shuffle", "random", "Lkotlin/random/Random;", "shuffled", "", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.ab */
/* loaded from: classes3.dex */
public class C19204ab extends C19203aa {
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> boolean m14047a(@AbstractC21186d Collection<? extends T> collection, T t) {
        if (collection != null) {
            return C19576ar.m10634k(collection).remove(t);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> boolean m14046a(@AbstractC21186d Collection<? extends T> collection, Collection<? extends T> collection2) {
        if (collection != null) {
            return C19576ar.m10634k(collection).removeAll(collection2);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <T> boolean m14035b(@AbstractC21186d Collection<? extends T> collection, Collection<? extends T> collection2) {
        if (collection != null) {
            return C19576ar.m10634k(collection).retainAll(collection2);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    @AbstractC19199c(m14071a = "Use removeAt(index) instead.", m14070b = @AbstractC19146af(m14500a = "removeAt(index)", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> T m14043a(@AbstractC21186d List<T> list, int i) {
        return list.remove(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> void m14036b(@AbstractC21186d Collection<? super T> plusAssign, T t) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        plusAssign.add(t);
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <T> void m14027d(@AbstractC21186d Collection<? super T> plusAssign, Iterable<? extends T> iterable) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        C19309u.m14048a((Collection) plusAssign, (Iterable) iterable);
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <T> void m14025d(@AbstractC21186d Collection<? super T> plusAssign, T[] tArr) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        C19309u.m14044a((Collection) plusAssign, (Object[]) tArr);
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <T> void m14026d(@AbstractC21186d Collection<? super T> plusAssign, AbstractC19710m<? extends T> mVar) {
        C19563ae.m10736f(plusAssign, "$this$plusAssign");
        C19309u.m14045a((Collection) plusAssign, (AbstractC19710m) mVar);
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <T> void m14030c(@AbstractC21186d Collection<? super T> minusAssign, T t) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        minusAssign.remove(t);
    }

    @AbstractC19477f
    /* renamed from: e */
    private static final <T> void m14024e(@AbstractC21186d Collection<? super T> minusAssign, Iterable<? extends T> iterable) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        C19309u.m14037b((Collection) minusAssign, (Iterable) iterable);
    }

    @AbstractC19477f
    /* renamed from: e */
    private static final <T> void m14022e(@AbstractC21186d Collection<? super T> minusAssign, T[] tArr) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        C19309u.m14033b((Collection) minusAssign, (Object[]) tArr);
    }

    @AbstractC19477f
    /* renamed from: e */
    private static final <T> void m14023e(@AbstractC21186d Collection<? super T> minusAssign, AbstractC19710m<? extends T> mVar) {
        C19563ae.m10736f(minusAssign, "$this$minusAssign");
        C19309u.m14034b((Collection) minusAssign, (AbstractC19710m) mVar);
    }

    /* renamed from: a */
    public static final <T> boolean m14048a(@AbstractC21186d Collection<? super T> addAll, @AbstractC21186d Iterable<? extends T> elements) {
        C19563ae.m10736f(addAll, "$this$addAll");
        C19563ae.m10736f(elements, "elements");
        if (elements instanceof Collection) {
            return addAll.addAll((Collection) elements);
        }
        boolean z = false;
        Iterator<? extends T> it2 = elements.iterator();
        while (it2.hasNext()) {
            if (addAll.add((T) it2.next())) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static final <T> boolean m14045a(@AbstractC21186d Collection<? super T> addAll, @AbstractC21186d AbstractC19710m<? extends T> elements) {
        C19563ae.m10736f(addAll, "$this$addAll");
        C19563ae.m10736f(elements, "elements");
        Iterator<? extends T> a = elements.mo9448a();
        boolean z = false;
        while (a.hasNext()) {
            if (addAll.add((T) a.next())) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static final <T> boolean m14044a(@AbstractC21186d Collection<? super T> addAll, @AbstractC21186d T[] elements) {
        C19563ae.m10736f(addAll, "$this$addAll");
        C19563ae.m10736f(elements, "elements");
        return addAll.addAll(C19273l.m13346d((Object[]) elements));
    }

    /* renamed from: a */
    public static final <T> boolean m14051a(@AbstractC21186d Iterable<? extends T> removeAll, @AbstractC21186d AbstractC19518b<? super T, Boolean> predicate) {
        C19563ae.m10736f(removeAll, "$this$removeAll");
        C19563ae.m10736f(predicate, "predicate");
        return m14050a((Iterable) removeAll, (AbstractC19518b) predicate, true);
    }

    /* renamed from: b */
    public static final <T> boolean m14039b(@AbstractC21186d Iterable<? extends T> retainAll, @AbstractC21186d AbstractC19518b<? super T, Boolean> predicate) {
        C19563ae.m10736f(retainAll, "$this$retainAll");
        C19563ae.m10736f(predicate, "predicate");
        return m14050a((Iterable) retainAll, (AbstractC19518b) predicate, false);
    }

    /* renamed from: a */
    private static final <T> boolean m14050a(@AbstractC21186d Iterable<? extends T> iterable, AbstractC19518b<? super T, Boolean> bVar, boolean z) {
        Iterator<? extends T> it2 = iterable.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            if (bVar.invoke((T) it2.next()).booleanValue() == z) {
                it2.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* renamed from: a */
    public static final <T> boolean m14042a(@AbstractC21186d List<T> removeAll, @AbstractC21186d AbstractC19518b<? super T, Boolean> predicate) {
        C19563ae.m10736f(removeAll, "$this$removeAll");
        C19563ae.m10736f(predicate, "predicate");
        return m14041a((List) removeAll, (AbstractC19518b) predicate, true);
    }

    /* renamed from: b */
    public static final <T> boolean m14032b(@AbstractC21186d List<T> retainAll, @AbstractC21186d AbstractC19518b<? super T, Boolean> predicate) {
        C19563ae.m10736f(retainAll, "$this$retainAll");
        C19563ae.m10736f(predicate, "predicate");
        return m14041a((List) retainAll, (AbstractC19518b) predicate, false);
    }

    /* renamed from: a */
    private static final <T> boolean m14041a(@AbstractC21186d List<T> list, AbstractC19518b<? super T, Boolean> bVar, boolean z) {
        int i;
        if (list instanceof RandomAccess) {
            int a = C19309u.m11543a((List) list);
            if (a >= 0) {
                int i2 = 0;
                i = 0;
                while (true) {
                    T t = list.get(i2);
                    if (bVar.invoke(t).booleanValue() != z) {
                        if (i != i2) {
                            list.set(i, t);
                        }
                        i++;
                    }
                    if (i2 == a) {
                        break;
                    }
                    i2++;
                }
            } else {
                i = 0;
            }
            if (i >= list.size()) {
                return false;
            }
            int a2 = C19309u.m11543a((List) list);
            if (a2 < i) {
                return true;
            }
            while (true) {
                list.remove(a2);
                if (a2 == i) {
                    return true;
                }
                a2--;
            }
        } else if (list != null) {
            return m14050a(C19576ar.m10639h(list), bVar, z);
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableIterable<T>");
        }
    }

    /* renamed from: b */
    public static final <T> boolean m14037b(@AbstractC21186d Collection<? super T> removeAll, @AbstractC21186d Iterable<? extends T> elements) {
        C19563ae.m10736f(removeAll, "$this$removeAll");
        C19563ae.m10736f(elements, "elements");
        return C19576ar.m10634k(removeAll).removeAll(C19309u.m11515a((Iterable) elements, (Iterable) removeAll));
    }

    /* renamed from: b */
    public static final <T> boolean m14034b(@AbstractC21186d Collection<? super T> removeAll, @AbstractC21186d AbstractC19710m<? extends T> elements) {
        C19563ae.m10736f(removeAll, "$this$removeAll");
        C19563ae.m10736f(elements, "elements");
        HashSet p = C19713p.m10078p(elements);
        return (p.isEmpty() ^ true) && removeAll.removeAll(p);
    }

    /* renamed from: b */
    public static final <T> boolean m14033b(@AbstractC21186d Collection<? super T> removeAll, @AbstractC21186d T[] elements) {
        C19563ae.m10736f(removeAll, "$this$removeAll");
        C19563ae.m10736f(elements, "elements");
        return ((elements.length == 0) ^ true) && removeAll.removeAll(C19273l.m12212s(elements));
    }

    /* renamed from: c */
    public static final <T> boolean m14031c(@AbstractC21186d Collection<? super T> retainAll, @AbstractC21186d Iterable<? extends T> elements) {
        C19563ae.m10736f(retainAll, "$this$retainAll");
        C19563ae.m10736f(elements, "elements");
        return C19576ar.m10634k(retainAll).retainAll(C19309u.m11515a((Iterable) elements, (Iterable) retainAll));
    }

    /* renamed from: c */
    public static final <T> boolean m14028c(@AbstractC21186d Collection<? super T> retainAll, @AbstractC21186d T[] elements) {
        C19563ae.m10736f(retainAll, "$this$retainAll");
        C19563ae.m10736f(elements, "elements");
        if (!(elements.length == 0)) {
            return retainAll.retainAll(C19273l.m12212s(elements));
        }
        return m14038b((Collection<?>) retainAll);
    }

    /* renamed from: c */
    public static final <T> boolean m14029c(@AbstractC21186d Collection<? super T> retainAll, @AbstractC21186d AbstractC19710m<? extends T> elements) {
        C19563ae.m10736f(retainAll, "$this$retainAll");
        C19563ae.m10736f(elements, "elements");
        HashSet p = C19713p.m10078p(elements);
        if (!p.isEmpty()) {
            return retainAll.retainAll(p);
        }
        return m14038b((Collection<?>) retainAll);
    }

    /* renamed from: b */
    private static final boolean m14038b(@AbstractC21186d Collection<?> collection) {
        boolean z = !collection.isEmpty();
        collection.clear();
        return z;
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final <T> void m14040a(@AbstractC21186d List<T> shuffle, @AbstractC21186d AbstractC19648e random) {
        C19563ae.m10736f(shuffle, "$this$shuffle");
        C19563ae.m10736f(random, "random");
        for (int a = C19309u.m11543a((List) shuffle); a >= 1; a--) {
            int b = random.mo10386b(a + 1);
            T t = shuffle.get(a);
            shuffle.set(a, shuffle.get(b));
            shuffle.set(b, t);
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> List<T> m14049a(@AbstractC21186d Iterable<? extends T> shuffled, @AbstractC21186d AbstractC19648e random) {
        C19563ae.m10736f(shuffled, "$this$shuffled");
        C19563ae.m10736f(random, "random");
        List<T> t = C19309u.m13825t(shuffled);
        C19309u.m14040a((List) t, random);
        return t;
    }
}
