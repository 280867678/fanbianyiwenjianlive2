package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\b\"\u0002H\u0002¢\u0006\u0002\u0010\t\u001aG\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u001a\u0010\n\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u000bj\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\f2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\b\"\u0002H\u0002¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m10020e = {"setOf", "", C0460a.f1912er, "element", "(Ljava/lang/Object;)Ljava/util/Set;", "sortedSetOf", "Ljava/util/TreeSet;", "elements", "", "([Ljava/lang/Object;)Ljava/util/TreeSet;", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Ljava/util/Comparator;[Ljava/lang/Object;)Ljava/util/TreeSet;", "kotlin-stdlib"}, m10019f = "kotlin/collections/SetsKt", m10017h = 1)
/* renamed from: kotlin.collections.bg */
/* loaded from: classes.dex */
public class C19239bg {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13653a(T t) {
        Set<T> singleton = Collections.singleton(t);
        C19563ae.m10749b(singleton, "java.util.Collections.singleton(element)");
        return singleton;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> TreeSet<T> m13651a(@AbstractC21186d T... elements) {
        C19563ae.m10736f(elements, "elements");
        return (TreeSet) C19273l.m12492e((Object[]) elements, new TreeSet());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> TreeSet<T> m13652a(@AbstractC21186d Comparator<? super T> comparator, @AbstractC21186d T... elements) {
        C19563ae.m10736f(comparator, "comparator");
        C19563ae.m10736f(elements, "elements");
        return (TreeSet) C19273l.m12492e((Object[]) elements, new TreeSet(comparator));
    }
}
