package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.NotImplementedError;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0087\b\u001a!\u0010\u0006\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0087\b\u001a\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000bH\u0007\u001a&\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a \u0010\f\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a3\u0010\f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00100\u000fH\u0087\b\u001a5\u0010\f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u001a\u0010\u0011\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0012j\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\u0013H\u0087\b\u001a2\u0010\u0014\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u001a\u0010\u0011\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0012j\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\u0013¨\u0006\u0015"}, m10020e = {"fill", "", C0460a.f1912er, "", "value", "(Ljava/util/List;Ljava/lang/Object;)V", "shuffle", "random", "Ljava/util/Random;", "shuffled", "", "", "sort", "", "comparison", "Lkotlin/Function2;", "", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "sortWith", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.aa */
/* loaded from: classes3.dex */
public class C19203aa extends C19323z {
    @AbstractC19199c(m14071a = "Use sortWith(comparator) instead.", m14070b = @AbstractC19146af(m14500a = "this.sortWith(comparator)", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> void m14055b(@AbstractC21186d List<T> list, Comparator<? super T> comparator) {
        throw new NotImplementedError(null, 1, null);
    }

    @AbstractC19199c(m14071a = "Use sortWith(Comparator(comparison)) instead.", m14070b = @AbstractC19146af(m14500a = "this.sortWith(Comparator(comparison))", m14499b = {}), m14069c = DeprecationLevel.ERROR)
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> void m14056a(@AbstractC21186d List<T> list, AbstractC19529m<? super T, ? super T, Integer> mVar) {
        throw new NotImplementedError(null, 1, null);
    }

    /* renamed from: c */
    public static final <T extends Comparable<? super T>> void m14054c(@AbstractC21186d List<T> sort) {
        C19563ae.m10736f(sort, "$this$sort");
        if (sort.size() > 1) {
            Collections.sort(sort);
        }
    }

    /* renamed from: a */
    public static final <T> void m14058a(@AbstractC21186d List<T> sortWith, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(sortWith, "$this$sortWith");
        C19563ae.m10736f(comparator, "comparator");
        if (sortWith.size() > 1) {
            Collections.sort(sortWith, comparator);
        }
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> void m14059a(@AbstractC21186d List<T> list, T t) {
        Collections.fill(list, t);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: d */
    private static final <T> void m14053d(@AbstractC21186d List<T> list) {
        Collections.shuffle(list);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T> void m14057a(@AbstractC21186d List<T> list, Random random) {
        Collections.shuffle(list, random);
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: e */
    public static final <T> List<T> m14052e(@AbstractC21186d Iterable<? extends T> shuffled) {
        C19563ae.m10736f(shuffled, "$this$shuffled");
        List<T> t = C19309u.m13825t(shuffled);
        Collections.shuffle(t);
        return t;
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> List<T> m14060a(@AbstractC21186d Iterable<? extends T> shuffled, @AbstractC21186d Random random) {
        C19563ae.m10736f(shuffled, "$this$shuffled");
        C19563ae.m10736f(random, "random");
        List<T> t = C19309u.m13825t(shuffled);
        Collections.shuffle(t, random);
        return t;
    }
}
