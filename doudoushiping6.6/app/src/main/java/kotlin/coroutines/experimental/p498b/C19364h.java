package kotlin.coroutines.experimental.p498b;

import kotlin.AbstractC19741t;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.experimental.AbstractC19367c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002B!\u0012\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002R%\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m10020e = {"Lkotlin/coroutines/experimental/migration/ExperimentalSuspendFunction0Migration;", "R", "Lkotlin/Function1;", "Lkotlin/coroutines/experimental/Continuation;", "", "function", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;)V", "getFunction", "()Lkotlin/jvm/functions/Function1;", "invoke", "continuation", "kotlin-stdlib-coroutines"})
/* renamed from: kotlin.coroutines.experimental.b.h */
/* loaded from: classes.dex */
final class C19364h<R> implements AbstractC19518b<AbstractC19367c<? super R>, Object> {
    @AbstractC21186d

    /* renamed from: a */
    private final AbstractC19518b<AbstractC19336b<? super R>, Object> f59929a;

    /* JADX WARN: Multi-variable type inference failed */
    public C19364h(@AbstractC21186d AbstractC19518b<? super AbstractC19336b<? super R>, ? extends Object> function) {
        C19563ae.m10736f(function, "function");
        this.f59929a = function;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final AbstractC19518b<AbstractC19336b<? super R>, Object> m11439a() {
        return this.f59929a;
    }

    @AbstractC21187e
    /* renamed from: a */
    public Object invoke(@AbstractC21186d AbstractC19367c<? super R> continuation) {
        C19563ae.m10736f(continuation, "continuation");
        return this.f59929a.invoke(C19359d.m11448a(continuation));
    }
}
