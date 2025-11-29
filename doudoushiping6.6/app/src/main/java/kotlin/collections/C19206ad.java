package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\u001aA\u0010\u0006\u001a\u0002H\u0007\"\u0010\b\u0000\u0010\u0007*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\b\"\u0004\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\t\u001a\u0002H\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u000e\u001a&\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010\"\u000e\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u0011*\b\u0012\u0004\u0012\u0002H\r0\u0003\u001a8\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u00032\u001a\u0010\u0012\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\r0\u0013j\n\u0012\u0006\b\u0000\u0012\u0002H\r`\u0014¨\u0006\u0015"}, m10020e = {"filterIsInstance", "", "R", "", "klass", "Ljava/lang/Class;", "filterIsInstanceTo", "C", "", "destination", "(Ljava/lang/Iterable;Ljava/util/Collection;Ljava/lang/Class;)Ljava/util/Collection;", "reverse", "", C0460a.f1912er, "", "toSortedSet", "Ljava/util/SortedSet;", "", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.ad */
/* loaded from: classes.dex */
public class C19206ad extends C19205ac {
    @AbstractC21186d
    /* renamed from: a */
    public static final <R> List<R> m14015a(@AbstractC21186d Iterable<?> filterIsInstance, @AbstractC21186d Class<R> klass) {
        C19563ae.m10736f(filterIsInstance, "$this$filterIsInstance");
        C19563ae.m10736f(klass, "klass");
        return (List) C19309u.m14014a(filterIsInstance, new ArrayList(), klass);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <C extends Collection<? super R>, R> C m14014a(@AbstractC21186d Iterable<?> filterIsInstanceTo, @AbstractC21186d C destination, @AbstractC21186d Class<R> klass) {
        C19563ae.m10736f(filterIsInstanceTo, "$this$filterIsInstanceTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(klass, "klass");
        for (Object obj : filterIsInstanceTo) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    /* renamed from: f */
    public static final <T> void m14011f(@AbstractC21186d List<T> reverse) {
        C19563ae.m10736f(reverse, "$this$reverse");
        Collections.reverse(reverse);
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final <T extends Comparable<? super T>> SortedSet<T> m14012f(@AbstractC21186d Iterable<? extends T> toSortedSet) {
        C19563ae.m10736f(toSortedSet, "$this$toSortedSet");
        return (SortedSet) C19309u.m13920c((Iterable) toSortedSet, new TreeSet());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> SortedSet<T> m14013a(@AbstractC21186d Iterable<? extends T> toSortedSet, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(toSortedSet, "$this$toSortedSet");
        C19563ae.m10736f(comparator, "comparator");
        return (SortedSet) C19309u.m13920c((Iterable) toSortedSet, new TreeSet(comparator));
    }
}
