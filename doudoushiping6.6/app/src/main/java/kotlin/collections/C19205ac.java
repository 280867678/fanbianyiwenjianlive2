package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19448k;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007¢\u0006\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\b\u001a\u001d\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\n¨\u0006\u000b"}, m10020e = {"asReversed", "", C0460a.f1912er, "", "asReversedMutable", "reverseElementIndex", "", C8903d.f28972f, "reverseElementIndex$CollectionsKt__ReversedViewsKt", "reversePositionIndex", "reversePositionIndex$CollectionsKt__ReversedViewsKt", "kotlin-stdlib"}, m10019f = "kotlin/collections/CollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.ac */
/* loaded from: classes.dex */
class C19205ac extends C19204ab {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final int m14019c(@AbstractC21186d List<?> list, int i) {
        int a = C19309u.m11543a((List) list);
        if (i >= 0 && a >= i) {
            return C19309u.m11543a((List) list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new C19448k(0, C19309u.m11543a((List) list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final int m14017d(@AbstractC21186d List<?> list, int i) {
        int size = list.size();
        if (i >= 0 && size >= i) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new C19448k(0, list.size()) + "].");
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final <T> List<T> m14018d(@AbstractC21186d List<? extends T> asReversed) {
        C19563ae.m10736f(asReversed, "$this$asReversed");
        return new C19235bd(asReversed);
    }

    @AbstractC21186d
    @AbstractC19544e(m10785a = "asReversedMutable")
    /* renamed from: e */
    public static final <T> List<T> m14016e(@AbstractC21186d List<T> asReversed) {
        C19563ae.m10736f(asReversed, "$this$asReversed");
        return new C19234bc(asReversed);
    }
}
