package kotlin;

import android.support.p014f.C0460a;
import java.util.List;
import kotlin.collections.C19309u;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0002H\u00022\u0006\u0010\u0004\u001a\u0002H\u0003H\u0086\u0004¢\u0006\u0002\u0010\u0005\u001a\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\u0001\u001a(\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u0014\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\t¨\u0006\n"}, m10020e = {"to", "Lkotlin/Pair;", C0460a.f1905ek, "B", "that", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;", "toList", "", C0460a.f1912er, "Lkotlin/Triple;", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "TuplesKt")
/* renamed from: kotlin.ao */
/* loaded from: classes.dex */
public final class C19159ao {
    @AbstractC21186d
    /* renamed from: a */
    public static final <A, B> Pair<A, B> m14466a(A a, B b) {
        return new Pair<>(a, b);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> List<T> m14465a(@AbstractC21186d Pair<? extends T, ? extends T> toList) {
        C19563ae.m10736f(toList, "$this$toList");
        return C19309u.m11528b(toList.getFirst(), toList.getSecond());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> List<T> m14464a(@AbstractC21186d Triple<? extends T, ? extends T, ? extends T> toList) {
        C19563ae.m10736f(toList, "$this$toList");
        return C19309u.m11528b(toList.getFirst(), toList.getSecond(), toList.getThird());
    }
}
