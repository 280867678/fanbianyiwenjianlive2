package kotlin.coroutines.experimental.p498b;

import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u001c\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003B'\u0012 \u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00028\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0002\u0010\u000eR+\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalSuspendFunction1Migration;", "T1", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/experimental/Continuation;", "", "function", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;)V", "getFunction", "()Lkotlin/jvm/functions/Function2;", "invoke", "t1", "continuation", "(Ljava/lang/Object;Lkotlin/coroutines/experimental/Continuation;)Ljava/lang/Object;", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.i */
/* loaded from: classes.dex */
final class C19365i<T1, R> implements AbstractC19529m<T1, AbstractC19367c<? super R>, Object> {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19529m<T1, AbstractC19336b<? super R>, Object> f59930a;

    /* JADX WARN: Multi-variable type inference failed */
    public C19365i(@AbstractC21186d AbstractC19529m<? super T1, ? super AbstractC19336b<? super R>, ? extends Object> function) {
        C19563ae.m10736f(function, "function");
        this.f59930a = function;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final AbstractC19529m<T1, AbstractC19336b<? super R>, Object> m11437a() {
        return this.f59930a;
    }

    @AbstractC21187e
    /* renamed from: a */
    public Object invoke(T1 t1, @AbstractC21186d AbstractC19367c<? super R> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        return this.f59930a.invoke(t1, C19359d.m11448a(continuation));
    }
}
