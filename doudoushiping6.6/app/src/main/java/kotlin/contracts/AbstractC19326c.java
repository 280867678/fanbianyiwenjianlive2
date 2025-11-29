package kotlin.contracts;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19613k;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19473b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH'J\b\u0010\t\u001a\u00020\nH'J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'J\b\u0010\f\u001a\u00020\rH'¨\u0006\u000e"}, m10020e = {"Lkotlin/contracts/ContractBuilder;", "", "callsInPlace", "Lkotlin/contracts/CallsInPlace;", "R", "lambda", "Lkotlin/Function;", "kind", "Lkotlin/contracts/InvocationKind;", "returns", "Lkotlin/contracts/Returns;", "value", "returnsNotNull", "Lkotlin/contracts/ReturnsNotNull;", "kotlin-stdlib"})
@AbstractC19330f
@AbstractC19473b
@AbstractC19148ah(m14484a = "1.3")
/* renamed from: kotlin.contracts.c */
/* loaded from: classes.dex */
public interface AbstractC19326c {
    @AbstractC21186d
    @AbstractC19473b
    /* renamed from: a */
    <R> AbstractC19324a m11503a(@AbstractC21186d AbstractC19613k<? extends R> kVar, @AbstractC21186d InvocationKind invocationKind);

    @AbstractC21186d
    @AbstractC19473b
    /* renamed from: a */
    AbstractC19331g m11505a();

    @AbstractC21186d
    @AbstractC19473b
    /* renamed from: a */
    AbstractC19331g m11504a(@AbstractC21187e Object obj);

    @AbstractC21186d
    @AbstractC19473b
    /* renamed from: b */
    AbstractC19332h m11502b();

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3})
    /* renamed from: kotlin.contracts.c$a */
    /* loaded from: classes.dex */
    public static final class C19327a {
        /* renamed from: a */
        public static /* synthetic */ AbstractC19324a m11501a(AbstractC19326c cVar, AbstractC19613k kVar, InvocationKind invocationKind, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    invocationKind = InvocationKind.UNKNOWN;
                }
                return cVar.m11503a(kVar, invocationKind);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
        }
    }
}
