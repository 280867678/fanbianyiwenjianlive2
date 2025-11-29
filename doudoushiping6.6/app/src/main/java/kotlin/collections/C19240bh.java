package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001a\u001f\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0004j\b\u0012\u0004\u0012\u0002H\u0002`\u0005\"\u0004\b\u0000\u0010\u0002H\u0087\b\u001a5\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0004j\b\u0012\u0004\u0012\u0002H\u0002`\u0005\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0007\"\u0002H\u0002¢\u0006\u0002\u0010\b\u001a\u001f\u0010\t\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\nj\b\u0012\u0004\u0012\u0002H\u0002`\u000b\"\u0004\b\u0000\u0010\u0002H\u0087\b\u001a5\u0010\t\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\nj\b\u0012\u0004\u0012\u0002H\u0002`\u000b\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0007\"\u0002H\u0002¢\u0006\u0002\u0010\f\u001a\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000e\"\u0004\b\u0000\u0010\u0002H\u0087\b\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0007\"\u0002H\u0002¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u0087\b\u001a+\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0007\"\u0002H\u0002¢\u0006\u0002\u0010\u000f\u001a\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0000\u001a!\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001H\u0087\b¨\u0006\u0013"}, m10020e = {"emptySet", "", C0460a.f1912er, "hashSetOf", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "elements", "", "([Ljava/lang/Object;)Ljava/util/HashSet;", "linkedSetOf", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "([Ljava/lang/Object;)Ljava/util/LinkedHashSet;", "mutableSetOf", "", "([Ljava/lang/Object;)Ljava/util/Set;", "setOf", "optimizeReadOnlySet", "orEmpty", "kotlin-stdlib"}, m10019f = "kotlin/collections/SetsKt", m10017h = 1)
/* renamed from: kotlin.collections.bh */
/* loaded from: classes.dex */
public class C19240bh extends C19239bg {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13650a() {
        return EmptySet.INSTANCE;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Set<T> m13646b(@AbstractC21186d T... elements) {
        C19563ae.m10736f(elements, "elements");
        return elements.length > 0 ? C19273l.m12158v(elements) : C19238bf.m13650a();
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <T> Set<T> m13648b() {
        return C19238bf.m13650a();
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: c */
    private static final <T> Set<T> m13645c() {
        return new LinkedHashSet();
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <T> Set<T> m13644c(@AbstractC21186d T... elements) {
        C19563ae.m10736f(elements, "elements");
        return (Set) C19273l.m12492e((Object[]) elements, new LinkedHashSet(C19225au.m13765a(elements.length)));
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: d */
    private static final <T> HashSet<T> m13643d() {
        return new HashSet<>();
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <T> HashSet<T> m13642d(@AbstractC21186d T... elements) {
        C19563ae.m10736f(elements, "elements");
        return (HashSet) C19273l.m12492e((Object[]) elements, new HashSet(C19225au.m13765a(elements.length)));
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19477f
    /* renamed from: e */
    private static final <T> LinkedHashSet<T> m13641e() {
        return new LinkedHashSet<>();
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final <T> LinkedHashSet<T> m13640e(@AbstractC21186d T... elements) {
        C19563ae.m10736f(elements, "elements");
        return (LinkedHashSet) C19273l.m12492e((Object[]) elements, new LinkedHashSet(C19225au.m13765a(elements.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> Set<T> m13647b(@AbstractC21187e Set<? extends T> set) {
        return set != 0 ? set : C19238bf.m13650a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Set<T> m13649a(@AbstractC21186d Set<? extends T> optimizeReadOnlySet) {
        C19563ae.m10736f(optimizeReadOnlySet, "$this$optimizeReadOnlySet");
        int size = optimizeReadOnlySet.size();
        if (size != 0) {
            return size != 1 ? optimizeReadOnlySet : C19238bf.m13653a(optimizeReadOnlySet.iterator().next());
        }
        return C19238bf.m13650a();
    }
}
