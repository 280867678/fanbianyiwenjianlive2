package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004\u001a,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004¨\u0006\r"}, m10020e = {"minus", "", C0460a.f1912er, "element", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "elements", "", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "", "Lkotlin/sequences/Sequence;", "minusElement", "plus", "plusElement", "kotlin-stdlib"}, m10019f = "kotlin/collections/SetsKt", m10017h = 1)
/* renamed from: kotlin.collections.bi */
/* loaded from: classes.dex */
class C19241bi extends C19240bh {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13638a(@AbstractC21186d Set<? extends T> minus, T t) {
        C19563ae.m10736f(minus, "$this$minus");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C19225au.m13765a(minus.size()));
        boolean z = false;
        for (T t2 : minus) {
            boolean z2 = true;
            if (!z && C19563ae.m10758a(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(t2);
            }
        }
        return linkedHashSet;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13636a(@AbstractC21186d Set<? extends T> minus, @AbstractC21186d T[] elements) {
        C19563ae.m10736f(minus, "$this$minus");
        C19563ae.m10736f(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(minus);
        C19309u.m14033b((Collection) linkedHashSet, (Object[]) elements);
        return linkedHashSet;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13639a(@AbstractC21186d Set<? extends T> minus, @AbstractC21186d Iterable<? extends T> elements) {
        C19563ae.m10736f(minus, "$this$minus");
        C19563ae.m10736f(elements, "elements");
        Set<? extends T> set = minus;
        Collection<?> a = C19309u.m11515a((Iterable) elements, (Iterable) set);
        if (a.isEmpty()) {
            return C19309u.m13823u(set);
        }
        if (a instanceof Set) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (T t : set) {
                if (!a.contains(t)) {
                    linkedHashSet.add(t);
                }
            }
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(minus);
        linkedHashSet2.removeAll(a);
        return linkedHashSet2;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13637a(@AbstractC21186d Set<? extends T> minus, @AbstractC21186d AbstractC19710m<? extends T> elements) {
        C19563ae.m10736f(minus, "$this$minus");
        C19563ae.m10736f(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(minus);
        C19309u.m14034b((Collection) linkedHashSet, (AbstractC19710m) elements);
        return linkedHashSet;
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <T> Set<T> m13631c(@AbstractC21186d Set<? extends T> set, T t) {
        return C19238bf.m13638a(set, t);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Set<T> m13634b(@AbstractC21186d Set<? extends T> plus, T t) {
        C19563ae.m10736f(plus, "$this$plus");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C19225au.m13765a(plus.size() + 1));
        linkedHashSet.addAll(plus);
        linkedHashSet.add(t);
        return linkedHashSet;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Set<T> m13632b(@AbstractC21186d Set<? extends T> plus, @AbstractC21186d T[] elements) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C19225au.m13765a(plus.size() + elements.length));
        linkedHashSet.addAll(plus);
        C19309u.m14044a((Collection) linkedHashSet, (Object[]) elements);
        return linkedHashSet;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Set<T> m13635b(@AbstractC21186d Set<? extends T> plus, @AbstractC21186d Iterable<? extends T> elements) {
        int i;
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(elements, "elements");
        Integer a = C19309u.m11517a((Iterable) elements);
        if (a != null) {
            i = plus.size() + a.intValue();
        } else {
            i = plus.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C19225au.m13765a(i));
        linkedHashSet.addAll(plus);
        C19309u.m14048a((Collection) linkedHashSet, (Iterable) elements);
        return linkedHashSet;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Set<T> m13633b(@AbstractC21186d Set<? extends T> plus, @AbstractC21186d AbstractC19710m<? extends T> elements) {
        C19563ae.m10736f(plus, "$this$plus");
        C19563ae.m10736f(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C19225au.m13765a(plus.size() * 2));
        linkedHashSet.addAll(plus);
        C19309u.m14045a((Collection) linkedHashSet, (AbstractC19710m) elements);
        return linkedHashSet;
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <T> Set<T> m13630d(@AbstractC21186d Set<? extends T> set, T t) {
        return C19238bf.m13634b(set, t);
    }
}
