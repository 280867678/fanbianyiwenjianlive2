package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19741t;
import kotlin.C19159ao;
import kotlin.Pair;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\u0087\b\u001a \u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0001\u001a\u001f\u0010\t\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0001¢\u0006\u0002\u0010\n\u001a\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0000\u001a,\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0000\u001a\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0001\u001a\u001d\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\fH\u0002¢\u0006\u0002\b\u0013\u001a@\u0010\u0014\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u00100\u0015\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0016*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00160\u00150\u0001¨\u0006\u0017"}, m10020e = {"Iterable", "", C0460a.f1912er, "iterator", "Lkotlin/Function0;", "", "collectionSizeOrDefault", "", "default", "collectionSizeOrNull", "(Ljava/lang/Iterable;)Ljava/lang/Integer;", "convertToSetForSetOperation", "", "convertToSetForSetOperationWith", "source", "flatten", "", "safeToConvertToSet", "", "safeToConvertToSet$CollectionsKt__IterablesKt", "unzip", "Lkotlin/Pair;", "R", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.x */
/* loaded from: classes3.dex */
public class C19319x extends C19318w {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004"}, m10020e = {"kotlin/collections/CollectionsKt__IterablesKt$Iterable$1", "", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.x$a */
    /* loaded from: classes.dex */
    public static final class C19320a implements Iterable<T>, AbstractC19550a {

        /* renamed from: a */
        final /* synthetic */ AbstractC19517a f59899a;

        public C19320a(AbstractC19517a aVar) {
            this.f59899a = aVar;
        }

        @Override // java.lang.Iterable
        @AbstractC21186d
        public Iterator<T> iterator() {
            return (Iterator) this.f59899a.invoke();
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> Iterable<T> m11514a(AbstractC19517a<? extends Iterator<? extends T>> aVar) {
        return new C19320a(aVar);
    }

    @AbstractC21187e
    @AbstractC19145ae
    /* renamed from: a */
    public static final <T> Integer m11517a(@AbstractC21186d Iterable<? extends T> collectionSizeOrNull) {
        C19563ae.m10736f(collectionSizeOrNull, "$this$collectionSizeOrNull");
        if (collectionSizeOrNull instanceof Collection) {
            return Integer.valueOf(((Collection) collectionSizeOrNull).size());
        }
        return null;
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final <T> int m11516a(@AbstractC21186d Iterable<? extends T> collectionSizeOrDefault, int i) {
        C19563ae.m10736f(collectionSizeOrDefault, "$this$collectionSizeOrDefault");
        return collectionSizeOrDefault instanceof Collection ? ((Collection) collectionSizeOrDefault).size() : i;
    }

    /* renamed from: b */
    private static final <T> boolean m11512b(@AbstractC21186d Collection<? extends T> collection) {
        return collection.size() > 2 && (collection instanceof ArrayList);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Collection<T> m11515a(@AbstractC21186d Iterable<? extends T> convertToSetForSetOperationWith, @AbstractC21186d Iterable<? extends T> source) {
        C19563ae.m10736f(convertToSetForSetOperationWith, "$this$convertToSetForSetOperationWith");
        C19563ae.m10736f(source, "source");
        if (convertToSetForSetOperationWith instanceof Set) {
            return (Collection) convertToSetForSetOperationWith;
        }
        if (!(convertToSetForSetOperationWith instanceof Collection)) {
            return C19309u.m13831r(convertToSetForSetOperationWith);
        }
        if ((source instanceof Collection) && ((Collection) source).size() < 2) {
            return (Collection) convertToSetForSetOperationWith;
        }
        Collection<T> collection = (Collection) convertToSetForSetOperationWith;
        return m11512b((Collection) collection) ? C19309u.m13831r(convertToSetForSetOperationWith) : collection;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Collection<T> m11513b(@AbstractC21186d Iterable<? extends T> convertToSetForSetOperation) {
        C19563ae.m10736f(convertToSetForSetOperation, "$this$convertToSetForSetOperation");
        if (convertToSetForSetOperation instanceof Set) {
            return (Collection) convertToSetForSetOperation;
        }
        if (!(convertToSetForSetOperation instanceof Collection)) {
            return C19309u.m13831r(convertToSetForSetOperation);
        }
        Collection<T> collection = (Collection) convertToSetForSetOperation;
        return m11512b((Collection) collection) ? C19309u.m13831r(convertToSetForSetOperation) : collection;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <T> List<T> m11511c(@AbstractC21186d Iterable<? extends Iterable<? extends T>> flatten) {
        C19563ae.m10736f(flatten, "$this$flatten");
        ArrayList arrayList = new ArrayList();
        for (Iterable<? extends T> iterable : flatten) {
            C19309u.m14048a((Collection) arrayList, (Iterable) iterable);
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <T, R> Pair<List<T>, List<R>> m11510d(@AbstractC21186d Iterable<? extends Pair<? extends T, ? extends R>> unzip) {
        C19563ae.m10736f(unzip, "$this$unzip");
        int a = C19309u.m11516a(unzip, 10);
        ArrayList arrayList = new ArrayList(a);
        ArrayList arrayList2 = new ArrayList(a);
        for (Pair<? extends T, ? extends R> pair : unzip) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return C19159ao.m14466a(arrayList, arrayList2);
    }
}
