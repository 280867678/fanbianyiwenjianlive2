package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.C19484l;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19598t;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0081\b\u001a\u0011\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0081\b\u001a\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0081\b¢\u0006\u0002\u0010\n\u001a4\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0006\"\u0004\b\u0000\u0010\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0006H\u0081\b¢\u0006\u0002\u0010\r\u001a\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000f\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\u0010\u001a\u0002H\u000b¢\u0006\u0002\u0010\u0011\u001a1\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\b\u0000\u0010\u000b*\n\u0012\u0006\b\u0001\u0012\u0002H\u000b0\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\u0010\u0015\u001a\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000f\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u0017H\u0087\b¨\u0006\u0018"}, m10020e = {"checkCountOverflow", "", "count", "checkIndexOverflow", C8903d.f28972f, "copyToArrayImpl", "", "", "collection", "", "(Ljava/util/Collection;)[Ljava/lang/Object;", C0460a.f1912er, "array", "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "listOf", "", "element", "(Ljava/lang/Object;)Ljava/util/List;", "copyToArrayOfAny", "isVarargs", "", "([Ljava/lang/Object;Z)[Ljava/lang/Object;", "toList", "Ljava/util/Enumeration;", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.v */
/* loaded from: classes3.dex */
public class C19317v {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> List<T> m11555a(T t) {
        List<T> singletonList = Collections.singletonList(t);
        C19563ae.m10749b(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> List<T> m11552a(@AbstractC21186d Enumeration<T> enumeration) {
        ArrayList list = Collections.list(enumeration);
        C19563ae.m10749b(list, "java.util.Collections.list(this)");
        return list;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final Object[] m11554a(Collection<?> collection) {
        return C19598t.m10575a(collection);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> T[] m11553a(Collection<?> collection, T[] tArr) {
        if (tArr != null) {
            T[] tArr2 = (T[]) C19598t.m10573a(collection, tArr);
            if (tArr2 != null) {
                return tArr2;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Object[] m11551a(@AbstractC21186d T[] copyToArrayOfAny, boolean z) {
        C19563ae.m10736f(copyToArrayOfAny, "$this$copyToArrayOfAny");
        if (z && C19563ae.m10758a(copyToArrayOfAny.getClass(), Object[].class)) {
            return copyToArrayOfAny;
        }
        Object[] copyOf = Arrays.copyOf(copyToArrayOfAny, copyToArrayOfAny.length, Object[].class);
        C19563ae.m10749b(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
        return copyOf;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19145ae
    @AbstractC19477f
    /* renamed from: a */
    private static final int m11556a(int i) {
        if (i < 0) {
            if (C19484l.m10986a(1, 3, 0)) {
                C19309u.m11533b();
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        return i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19145ae
    @AbstractC19477f
    /* renamed from: b */
    private static final int m11550b(int i) {
        if (i < 0) {
            if (C19484l.m10986a(1, 3, 0)) {
                C19309u.m11527c();
            } else {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i;
    }
}
