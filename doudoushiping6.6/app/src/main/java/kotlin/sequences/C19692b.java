package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19231b;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\rH\u0014R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00028\u00010\nj\b\u0012\u0004\u0012\u00028\u0001`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m10020e = {"Lkotlin/sequences/DistinctIterator;", C0460a.f1912er, "K", "Lkotlin/collections/AbstractIterator;", "source", "", "keySelector", "Lkotlin/Function1;", "(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V", "observed", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "computeNext", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.b */
/* loaded from: classes.dex */
final class C19692b<T, K> extends AbstractC19231b<T> {

    /* renamed from: a */
    private final HashSet<K> f60229a = new HashSet<>();

    /* renamed from: b */
    private final Iterator<T> f60230b;

    /* renamed from: c */
    private final AbstractC19518b<T, K> f60231c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19692b(@AbstractC21186d Iterator<? extends T> source, @AbstractC21186d AbstractC19518b<? super T, ? extends K> keySelector) {
        C19563ae.m10736f(source, "source");
        C19563ae.m10736f(keySelector, "keySelector");
        this.f60230b = source;
        this.f60231c = keySelector;
    }

    @Override // kotlin.collections.AbstractC19231b
    /* renamed from: a */
    protected void mo10277a() {
        while (this.f60230b.hasNext()) {
            T next = this.f60230b.next();
            if (this.f60229a.add(this.f60231c.invoke(next))) {
                m13673a(next);
                return;
            }
        }
        m13672b();
    }
}
