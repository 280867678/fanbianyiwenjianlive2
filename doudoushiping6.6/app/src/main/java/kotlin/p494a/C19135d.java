package kotlin.p494a;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8899c;
import java.util.Comparator;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u00012\u0006\u0010\u0003\u001a\u0002H\u00012\u0006\u0010\u0004\u001a\u0002H\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00010\u0006j\n\u0012\u0006\b\u0000\u0012\u0002H\u0001`\u0007H\u0007¢\u0006\u0002\u0010\b\u001a?\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u00012\u0006\u0010\u0003\u001a\u0002H\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00010\u0006j\n\u0012\u0006\b\u0000\u0012\u0002H\u0001`\u0007H\u0007¢\u0006\u0002\u0010\t\u001aG\u0010\n\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u00012\u0006\u0010\u0003\u001a\u0002H\u00012\u0006\u0010\u0004\u001a\u0002H\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00010\u0006j\n\u0012\u0006\b\u0000\u0012\u0002H\u0001`\u0007H\u0007¢\u0006\u0002\u0010\b\u001a?\u0010\n\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u00012\u0006\u0010\u0003\u001a\u0002H\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00010\u0006j\n\u0012\u0006\b\u0000\u0012\u0002H\u0001`\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\u000b"}, m10020e = {"maxOf", C0460a.f1912er, "a", "b", C8899c.C8901b.f28958c, "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Ljava/lang/Object;", "minOf", "kotlin-stdlib"}, m10019f = "kotlin/comparisons/ComparisonsKt", m10017h = 1)
/* renamed from: kotlin.a.d */
/* loaded from: classes.dex */
class C19135d extends C19134c {
    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static final <T> T m14535a(T t, T t2, T t3, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        return (T) C19118a.m14534a(t, C19118a.m14534a(t2, t3, comparator), comparator);
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static final <T> T m14534a(T t, T t2, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        return comparator.compare(t, t2) >= 0 ? t : t2;
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: b */
    public static final <T> T m14533b(T t, T t2, T t3, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        return (T) C19118a.m14532b(t, C19118a.m14532b(t2, t3, comparator), comparator);
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: b */
    public static final <T> T m14532b(T t, T t2, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        return comparator.compare(t, t2) <= 0 ? t : t2;
    }
}
