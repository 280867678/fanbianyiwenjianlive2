package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0004J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0002R(\u0010\u0005\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000 \u0007*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00020\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m10020e = {"Lkotlin/sequences/ConstrainedOnceSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "sequence", "(Lkotlin/sequences/Sequence;)V", "sequenceRef", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.a */
/* loaded from: classes.dex */
public final class C19689a<T> implements AbstractC19710m<T> {

    /* renamed from: a */
    private final AtomicReference<AbstractC19710m<T>> f60228a;

    public C19689a(@AbstractC21186d AbstractC19710m<? extends T> sequence) {
        C19563ae.m10736f(sequence, "sequence");
        this.f60228a = new AtomicReference<>(sequence);
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        AbstractC19710m<T> andSet = this.f60228a.getAndSet(null);
        if (andSet != null) {
            return andSet.mo9448a();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
