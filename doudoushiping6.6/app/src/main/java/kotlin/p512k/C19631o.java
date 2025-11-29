package kotlin.p512k;

import android.support.p014f.C0460a;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u0005\u001a0\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003H\u0087\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\n\u001a4\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003H\u0087\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m10020e = {"measureTime", "Lkotlin/time/Duration;", "block", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)D", "measureTimedValue", "Lkotlin/time/TimedValue;", C0460a.f1912er, "Lkotlin/time/Clock;", "(Lkotlin/time/Clock;Lkotlin/jvm/functions/Function0;)D", "kotlin-stdlib"})
/* renamed from: kotlin.k.o */
/* loaded from: classes.dex */
public final class C19631o {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static final double m10428a(@AbstractC21186d AbstractC19517a<C19193bi> block) {
        C19563ae.m10736f(block, "block");
        AbstractC19621f b = C19632p.f60194a.mo10548b();
        block.invoke();
        return b.mo10545a();
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static final double m10427a(@AbstractC21186d AbstractC19619d measureTime, @AbstractC21186d AbstractC19517a<C19193bi> block) {
        C19563ae.m10736f(measureTime, "$this$measureTime");
        C19563ae.m10736f(block, "block");
        AbstractC19621f b = measureTime.mo10548b();
        block.invoke();
        return b.mo10545a();
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC21186d
    /* renamed from: b */
    public static final <T> C19634r<T> m10426b(@AbstractC21186d AbstractC19517a<? extends T> block) {
        C19563ae.m10736f(block, "block");
        return new C19634r<>(block.invoke(), C19632p.f60194a.mo10548b().mo10545a(), null);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    @AbstractC21186d
    /* renamed from: b */
    public static final <T> C19634r<T> m10425b(@AbstractC21186d AbstractC19619d measureTimedValue, @AbstractC21186d AbstractC19517a<? extends T> block) {
        C19563ae.m10736f(measureTimedValue, "$this$measureTimedValue");
        C19563ae.m10736f(block, "block");
        return new C19634r<>(block.invoke(), measureTimedValue.mo10548b().mo10545a(), null);
    }
}
