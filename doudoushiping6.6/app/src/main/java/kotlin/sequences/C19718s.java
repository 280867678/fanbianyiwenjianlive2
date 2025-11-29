package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19159ao;
import kotlin.Pair;
import kotlin.collections.C19273l;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.AbstractC19478g;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\u001a+\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0014\b\u0004\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\u0087\b\u001a\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0004\u001a<\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\b2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u000b\u001a=\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\b2\b\u0010\f\u001a\u0004\u0018\u0001H\u00022\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u000bH\u0007¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0010\"\u0002H\u0002¢\u0006\u0002\u0010\u0011\u001a\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0005\u001a\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001aC\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0015*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00150\u00050\u000bH\u0002¢\u0006\u0002\b\u0016\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00170\u0001H\u0007¢\u0006\u0002\b\u0018\u001a\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0001\u001a2\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0004H\u0007\u001a!\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001H\u0087\b\u001a@\u0010\u001c\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00150\u001e0\u001d\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0015*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00150\u001d0\u0001¨\u0006\u001f"}, m10020e = {"Sequence", "Lkotlin/sequences/Sequence;", C0460a.f1912er, "iterator", "Lkotlin/Function0;", "", "emptySequence", "generateSequence", "", "nextFunction", "seedFunction", "Lkotlin/Function1;", "seed", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "sequenceOf", "elements", "", "([Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "asSequence", "constrainOnce", "flatten", "R", "flatten$SequencesKt__SequencesKt", "", "flattenSequenceOfIterable", "ifEmpty", "defaultValue", "orEmpty", "unzip", "Lkotlin/Pair;", "", "kotlin-stdlib"}, m10019f = "kotlin/sequences/SequencesKt", m10017h = 1)
/* renamed from: kotlin.sequences.s */
/* loaded from: classes.dex */
public class C19718s extends C19717r {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.s$a */
    /* loaded from: classes.dex */
    public static final class C19719a implements AbstractC19710m<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19517a f60286a;

        public C19719a(AbstractC19517a aVar) {
            this.f60286a = aVar;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<T> mo9448a() {
            return (Iterator) this.f60286a.invoke();
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m10020e = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.s$b */
    /* loaded from: classes.dex */
    public static final class C19720b implements AbstractC19710m<T> {

        /* renamed from: a */
        final /* synthetic */ Iterator f60287a;

        public C19720b(Iterator it2) {
            this.f60287a = it2;
        }

        @Override // kotlin.sequences.AbstractC19710m
        @AbstractC21186d
        /* renamed from: a */
        public Iterator<T> mo9448a() {
            return this.f60287a;
        }
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <T> AbstractC19710m<T> m10204b(AbstractC19517a<? extends Iterator<? extends T>> aVar) {
        return new C19719a(aVar);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10212a(@AbstractC21186d Iterator<? extends T> asSequence) {
        C19563ae.m10736f(asSequence, "$this$asSequence");
        return C19713p.m10201d(new C19720b(asSequence));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10206a(@AbstractC21186d T... elements) {
        C19563ae.m10736f(elements, "elements");
        return elements.length == 0 ? C19713p.m10205b() : C19273l.m13215D(elements);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> AbstractC19710m<T> m10205b() {
        return C19699g.f60245a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: e */
    private static final <T> AbstractC19710m<T> m10200e(@AbstractC21187e AbstractC19710m<? extends T> mVar) {
        return mVar != 0 ? mVar : C19713p.m10205b();
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10208a(@AbstractC21186d AbstractC19710m<? extends T> ifEmpty, @AbstractC21186d AbstractC19517a<? extends AbstractC19710m<? extends T>> defaultValue) {
        C19563ae.m10736f(ifEmpty, "$this$ifEmpty");
        C19563ae.m10736f(defaultValue, "defaultValue");
        return C19713p.m10218a(new SequencesKt__SequencesKt$ifEmpty$1(ifEmpty, defaultValue, null));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10209a(@AbstractC21186d AbstractC19710m<? extends AbstractC19710m<? extends T>> flatten) {
        C19563ae.m10736f(flatten, "$this$flatten");
        return m10207a((AbstractC19710m) flatten, (AbstractC19518b) SequencesKt__SequencesKt$flatten$1.INSTANCE);
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "flattenSequenceOfIterable")
    /* renamed from: b */
    public static final <T> AbstractC19710m<T> m10203b(@AbstractC21186d AbstractC19710m<? extends Iterable<? extends T>> flatten) {
        C19563ae.m10736f(flatten, "$this$flatten");
        return m10207a((AbstractC19710m) flatten, (AbstractC19518b) SequencesKt__SequencesKt$flatten$2.INSTANCE);
    }

    /* renamed from: a */
    private static final <T, R> AbstractC19710m<R> m10207a(@AbstractC21186d AbstractC19710m<? extends T> mVar, AbstractC19518b<? super T, ? extends Iterator<? extends R>> bVar) {
        if (mVar instanceof C19739z) {
            return ((C19739z) mVar).m10028a(bVar);
        }
        return new C19702i(mVar, SequencesKt__SequencesKt$flatten$3.INSTANCE, bVar);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <T, R> Pair<List<T>, List<R>> m10202c(@AbstractC21186d AbstractC19710m<? extends Pair<? extends T, ? extends R>> unzip) {
        C19563ae.m10736f(unzip, "$this$unzip");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<? extends Pair<? extends T, ? extends R>> a = unzip.mo9448a();
        while (a.hasNext()) {
            Pair<? extends T, ? extends R> next = a.next();
            arrayList.add(next.getFirst());
            arrayList2.add(next.getSecond());
        }
        return C19159ao.m14466a(arrayList, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC21186d
    /* renamed from: d */
    public static final <T> AbstractC19710m<T> m10201d(@AbstractC21186d AbstractC19710m<? extends T> constrainOnce) {
        C19563ae.m10736f(constrainOnce, "$this$constrainOnce");
        return constrainOnce instanceof C19689a ? constrainOnce : new C19689a(constrainOnce);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10211a(@AbstractC21186d AbstractC19517a<? extends T> nextFunction) {
        C19563ae.m10736f(nextFunction, "nextFunction");
        return C19713p.m10201d(new C19704j(nextFunction, new SequencesKt__SequencesKt$generateSequence$1(nextFunction)));
    }

    @AbstractC21186d
    @AbstractC19478g
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10213a(@AbstractC21187e T t, @AbstractC21186d AbstractC19518b<? super T, ? extends T> nextFunction) {
        C19563ae.m10736f(nextFunction, "nextFunction");
        if (t == null) {
            return C19699g.f60245a;
        }
        return new C19704j(new SequencesKt__SequencesKt$generateSequence$2(t), nextFunction);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19710m<T> m10210a(@AbstractC21186d AbstractC19517a<? extends T> seedFunction, @AbstractC21186d AbstractC19518b<? super T, ? extends T> nextFunction) {
        C19563ae.m10736f(seedFunction, "seedFunction");
        C19563ae.m10736f(nextFunction, "nextFunction");
        return new C19704j(seedFunction, nextFunction);
    }
}
