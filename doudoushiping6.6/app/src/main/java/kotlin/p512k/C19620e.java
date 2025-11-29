package kotlin.p512k;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\n\u001a\u001d\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m10020e = {"compareTo", "", "Lkotlin/time/ClockMark;", "other", "minus", "Lkotlin/time/Duration;", "(Lkotlin/time/ClockMark;Lkotlin/time/ClockMark;)D", "kotlin-stdlib"})
/* renamed from: kotlin.k.e */
/* loaded from: classes3.dex */
public final class C19620e {
    @AbstractC19199c(m14071a = "Subtracting one ClockMark from another is not a well defined operation because these clock marks could have been obtained from the different clocks.", m14069c = DeprecationLevel.ERROR)
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC19477f
    /* renamed from: a */
    private static final double m10547a(@AbstractC21186d AbstractC19621f minus, AbstractC19621f fVar) {
        C19563ae.m10736f(minus, "$this$minus");
        throw new Error("Operation is disallowed.");
    }

    @AbstractC19199c(m14071a = "Comparing one ClockMark to another is not a well defined operation because these clock marks could have been obtained from the different clocks.", m14069c = DeprecationLevel.ERROR)
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC19477f
    /* renamed from: b */
    private static final int m10546b(@AbstractC21186d AbstractC19621f compareTo, AbstractC19621f fVar) {
        C19563ae.m10736f(compareTo, "$this$compareTo");
        throw new Error("Operation is disallowed.");
    }
}
