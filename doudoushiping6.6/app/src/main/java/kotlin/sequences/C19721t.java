package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001aA\u0010\u0005\u001a\u0002H\u0006\"\u0010\b\u0000\u0010\u0006*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0007\"\u0004\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\b\u001a\u0002H\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004¢\u0006\u0002\u0010\t\u001a&\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u000e\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\r*\b\u0012\u0004\u0012\u0002H\f0\u0001\u001a8\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u0002H\f0\u00012\u001a\u0010\u000e\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\f0\u000fj\n\u0012\u0006\b\u0000\u0012\u0002H\f`\u0010¨\u0006\u0011"}, m10020e = {"filterIsInstance", "Lkotlin/sequences/Sequence;", "R", "klass", "Ljava/lang/Class;", "filterIsInstanceTo", "C", "", "destination", "(Lkotlin/sequences/Sequence;Ljava/util/Collection;Ljava/lang/Class;)Ljava/util/Collection;", "toSortedSet", "Ljava/util/SortedSet;", C0460a.f1912er, "", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "kotlin-stdlib"}, m10019f = "kotlin/sequences/SequencesKt", m10017h = 1)
/* renamed from: kotlin.sequences.t */
/* loaded from: classes.dex */
public class C19721t extends C19718s {
    @AbstractC21186d
    /* renamed from: a */
    public static final <R> AbstractC19710m<R> m10199a(@AbstractC21186d AbstractC19710m<?> filterIsInstance, @AbstractC21186d Class<R> klass) {
        C19563ae.m10736f(filterIsInstance, "$this$filterIsInstance");
        C19563ae.m10736f(klass, "klass");
        AbstractC19710m<R> j = C19713p.m10089j(filterIsInstance, new SequencesKt___SequencesJvmKt$filterIsInstance$1(klass));
        if (j != null) {
            return j;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.sequences.Sequence<R>");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <C extends Collection<? super R>, R> C m10198a(@AbstractC21186d AbstractC19710m<?> filterIsInstanceTo, @AbstractC21186d C destination, @AbstractC21186d Class<R> klass) {
        C19563ae.m10736f(filterIsInstanceTo, "$this$filterIsInstanceTo");
        C19563ae.m10736f(destination, "destination");
        C19563ae.m10736f(klass, "klass");
        Iterator<?> a = filterIsInstanceTo.mo9448a();
        while (a.hasNext()) {
            Object next = a.next();
            if (klass.isInstance(next)) {
                destination.add(next);
            }
        }
        return destination;
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final <T extends Comparable<? super T>> SortedSet<T> m10196e(@AbstractC21186d AbstractC19710m<? extends T> toSortedSet) {
        C19563ae.m10736f(toSortedSet, "$this$toSortedSet");
        return (SortedSet) C19713p.m10121c((AbstractC19710m) toSortedSet, new TreeSet());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> SortedSet<T> m10197a(@AbstractC21186d AbstractC19710m<? extends T> toSortedSet, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(toSortedSet, "$this$toSortedSet");
        C19563ae.m10736f(comparator, "comparator");
        return (SortedSet) C19713p.m10121c((AbstractC19710m) toSortedSet, new TreeSet(comparator));
    }
}
