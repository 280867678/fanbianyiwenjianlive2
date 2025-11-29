package kotlin.coroutines.experimental.p498b;

import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19533q;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\"\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004B-\u0012&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0002\u0010\tJ.\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0010R1\u0010\u0007\u001a\"\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalSuspendFunction2Migration;", "T1", "T2", "R", "Lkotlin/Function3;", "Lkotlin/coroutines/experimental/Continuation;", "", "function", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function3;)V", "getFunction", "()Lkotlin/jvm/functions/Function3;", "invoke", "t1", "t2", "continuation", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.j */
/* loaded from: classes.dex */
final class C19366j<T1, T2, R> implements AbstractC19533q<T1, T2, AbstractC19367c<? super R>, Object> {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19533q<T1, T2, AbstractC19336b<? super R>, Object> f59931a;

    /* JADX WARN: Multi-variable type inference failed */
    public C19366j(@AbstractC21186d AbstractC19533q<? super T1, ? super T2, ? super AbstractC19336b<? super R>, ? extends Object> function) {
        C19563ae.m10736f(function, "function");
        this.f59931a = function;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final AbstractC19533q<T1, T2, AbstractC19336b<? super R>, Object> m11435a() {
        return this.f59931a;
    }

    @AbstractC21187e
    /* renamed from: a */
    public Object invoke(T1 t1, T2 t2, @AbstractC21186d AbstractC19367c<? super R> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        return this.f59931a.invoke(t1, t2, C19359d.m11448a(continuation));
    }
}
