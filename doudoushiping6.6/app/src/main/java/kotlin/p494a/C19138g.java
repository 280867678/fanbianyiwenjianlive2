package kotlin.p494a;

import android.support.p014f.C0460a;
import java.util.Comparator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0012\u0012\u0004\u0012\u0002H\u00010\u0002j\b\u0012\u0004\u0012\u0002H\u0001`\u0003B\u001d\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0002j\b\u0012\u0004\u0012\u00028\u0000`\u0003¢\u0006\u0002\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0002j\b\u0012\u0004\u0012\u00028\u0000`\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0002j\b\u0012\u0004\u0012\u00028\u0000`\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m10020e = {"Lkotlin/comparisons/ReversedComparator;", C0460a.f1912er, "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "(Ljava/util/Comparator;)V", "getComparator", "()Ljava/util/Comparator;", "compare", "", "a", "b", "(Ljava/lang/Object;Ljava/lang/Object;)I", "reversed", "kotlin-stdlib"})
/* renamed from: kotlin.a.g */
/* loaded from: classes.dex */
final class C19138g<T> implements Comparator<T> {
    @AbstractC21186d

    /* renamed from: a */
    private final Comparator<T> f59768a;

    public C19138g(@AbstractC21186d Comparator<T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        this.f59768a = comparator;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final Comparator<T> m14529a() {
        return this.f59768a;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        return this.f59768a.compare(t2, t);
    }

    @Override // java.util.Comparator
    @AbstractC21186d
    public final Comparator<T> reversed() {
        return this.f59768a;
    }
}
