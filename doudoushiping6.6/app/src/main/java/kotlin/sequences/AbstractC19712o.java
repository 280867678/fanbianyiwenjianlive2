package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Collection;
import java.util.Iterator;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.AbstractC19388f;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19388f
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\u0007\b\u0000¢\u0006\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001f\u0010\b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\b\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m10020e = {"Lkotlin/sequences/SequenceScope;", C0460a.f1912er, "", "()V", "yield", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yieldAll", "elements", "", "(Ljava/lang/Iterable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterator", "", "(Ljava/util/Iterator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sequence", "Lkotlin/sequences/Sequence;", "(Lkotlin/sequences/Sequence;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.o */
/* loaded from: classes.dex */
public abstract class AbstractC19712o<T> {
    @AbstractC21187e
    /* renamed from: a */
    public abstract Object mo10222a(T t, @AbstractC21186d AbstractC19336b<? super C19193bi> bVar);

    @AbstractC21187e
    /* renamed from: a */
    public abstract Object mo10221a(@AbstractC21186d Iterator<? extends T> it2, @AbstractC21186d AbstractC19336b<? super C19193bi> bVar);

    @AbstractC21187e
    /* renamed from: a */
    public final Object m10223a(@AbstractC21186d Iterable<? extends T> iterable, @AbstractC21186d AbstractC19336b<? super C19193bi> bVar) {
        return (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) ? mo10221a((Iterator) iterable.iterator(), bVar) : C19193bi.f59810a;
    }

    @AbstractC21187e
    /* renamed from: a */
    public final Object m10220a(@AbstractC21186d AbstractC19710m<? extends T> mVar, @AbstractC21186d AbstractC19336b<? super C19193bi> bVar) {
        return mo10221a((Iterator) mVar.mo9448a(), bVar);
    }
}
