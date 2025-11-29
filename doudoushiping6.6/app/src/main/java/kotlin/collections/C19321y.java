package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086\u0002¨\u0006\u0004"}, m10020e = {"iterator", "", C0460a.f1912er, "Ljava/util/Enumeration;", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.y */
/* loaded from: classes3.dex */
public class C19321y extends C19319x {

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0013\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0002\u001a\u00020\u0003H\u0096\u0002J\u000e\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m10020e = {"kotlin/collections/CollectionsKt__IteratorsJVMKt$iterator$1", "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.y$a */
    /* loaded from: classes.dex */
    public static final class C19322a implements Iterator<T>, AbstractC19550a {

        /* renamed from: a */
        final /* synthetic */ Enumeration f59900a;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19322a(Enumeration<T> enumeration) {
            this.f59900a = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59900a.hasMoreElements();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // java.util.Iterator
        public T next() {
            return this.f59900a.nextElement();
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Iterator<T> m11509a(@AbstractC21186d Enumeration<T> iterator) {
        C19563ae.m10736f(iterator, "$this$iterator");
        return new C19322a(iterator);
    }
}
