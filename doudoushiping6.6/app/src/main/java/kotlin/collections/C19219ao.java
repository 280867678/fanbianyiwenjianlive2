package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\tH\u0086\u0002J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/collections/IndexingIterator;", C0460a.f1912er, "", "Lkotlin/collections/IndexedValue;", "iterator", "(Ljava/util/Iterator;)V", C8903d.f28972f, "", "hasNext", "", "next", "kotlin-stdlib"})
/* renamed from: kotlin.collections.ao */
/* loaded from: classes.dex */
public final class C19219ao<T> implements Iterator<C19217am<? extends T>>, AbstractC19550a {

    /* renamed from: a */
    private int f59822a;

    /* renamed from: b */
    private final Iterator<T> f59823b;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19219ao(@AbstractC21186d Iterator<? extends T> iterator) {
        C19563ae.m10736f(iterator, "iterator");
        this.f59823b = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f59823b.hasNext();
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19217am<T> next() {
        int i = this.f59822a;
        this.f59822a = i + 1;
        if (i < 0) {
            C19309u.m11533b();
        }
        return new C19217am<>(i, this.f59823b.next());
    }
}
