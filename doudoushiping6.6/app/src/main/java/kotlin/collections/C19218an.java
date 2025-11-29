package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0006H\u0096\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m10020e = {"Lkotlin/collections/IndexingIterable;", C0460a.f1912er, "", "Lkotlin/collections/IndexedValue;", "iteratorFactory", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "iterator", "kotlin-stdlib"})
/* renamed from: kotlin.collections.an */
/* loaded from: classes.dex */
public final class C19218an<T> implements Iterable<C19217am<? extends T>>, AbstractC19550a {

    /* renamed from: a */
    private final AbstractC19517a<Iterator<T>> f59821a;

    /* JADX WARN: Multi-variable type inference failed */
    public C19218an(@AbstractC21186d AbstractC19517a<? extends Iterator<? extends T>> iteratorFactory) {
        C19563ae.m10736f(iteratorFactory, "iteratorFactory");
        this.f59821a = iteratorFactory;
    }

    @Override // java.lang.Iterable
    @AbstractC21186d
    public Iterator<C19217am<T>> iterator() {
        return new C19219ao(this.f59821a.invoke());
    }
}
