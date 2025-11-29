package kotlin.collections;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0005H\u0086\b\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0087\n\u001a\"\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b0\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003¨\u0006\t"}, m10020e = {"forEach", "", C0460a.f1912er, "", "operation", "Lkotlin/Function1;", "iterator", "withIndex", "Lkotlin/collections/IndexedValue;", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.z */
/* loaded from: classes3.dex */
class C19323z extends C19321y {
    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> Iterator<T> m11506b(@AbstractC21186d Iterator<? extends T> iterator) {
        C19563ae.m10736f(iterator, "$this$iterator");
        return iterator;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Iterator<C19217am<T>> m11508a(@AbstractC21186d Iterator<? extends T> withIndex) {
        C19563ae.m10736f(withIndex, "$this$withIndex");
        return new C19219ao(withIndex);
    }

    /* renamed from: a */
    public static final <T> void m11507a(@AbstractC21186d Iterator<? extends T> forEach, @AbstractC21186d AbstractC19518b<? super T, C19193bi> operation) {
        C19563ae.m10736f(forEach, "$this$forEach");
        C19563ae.m10736f(operation, "operation");
        while (forEach.hasNext()) {
            operation.invoke((T) forEach.next());
        }
    }
}
