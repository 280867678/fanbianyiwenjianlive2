package kotlin.p505i;

import android.support.p014f.C0460a;
import java.lang.Comparable;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H\u0016J\u001d\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\f¨\u0006\r"}, m10020e = {"Lkotlin/ranges/ClosedFloatingPointRange;", C0460a.f1912er, "", "Lkotlin/ranges/ClosedRange;", "contains", "", "value", "(Ljava/lang/Comparable;)Z", "isEmpty", "lessThanOrEquals", "a", "b", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Z", "kotlin-stdlib"})
/* renamed from: kotlin.i.f */
/* loaded from: classes.dex */
public interface AbstractC19440f<T extends Comparable<? super T>> extends AbstractC19442g<T> {
    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: a */
    boolean mo11036a(@AbstractC21186d T t);

    /* renamed from: a */
    boolean mo11204a(@AbstractC21186d T t, @AbstractC21186d T t2);

    @Override // kotlin.p505i.AbstractC19442g
    /* renamed from: e */
    boolean mo11035e();

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.i.f$a */
    /* loaded from: classes.dex */
    public static final class C19441a {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m11202a(AbstractC19440f<T> fVar, @AbstractC21186d T value) {
            C19563ae.m10736f(value, "value");
            return fVar.mo11204a(fVar.mo11033g(), value) && fVar.mo11204a(value, fVar.mo11031i());
        }

        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m11203a(AbstractC19440f<T> fVar) {
            return !fVar.mo11204a(fVar.mo11033g(), fVar.mo11031i());
        }
    }
}
