package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8899c;
import com.p117c.p118a.p119a.C3917u;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.coroutines.AbstractC19336b;
import kotlin.coroutines.jvm.internal.AbstractC19403d;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.sequences.AbstractC19712o;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "Lkotlin/sequences/SequenceScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"})
@AbstractC19403d(m11373b = "SlidingWindow.kt", m11372c = {33, 39, 46, 52, 55}, m11371d = {"$this$iterator", "gap", "buffer", C3917u.f11561a, C8899c.C8901b.f28960e, "$this$iterator", "gap", "buffer", C3917u.f11561a, "$this$iterator", "gap", "buffer", C8899c.C8901b.f28960e, "$this$iterator", "gap", "buffer", "$this$iterator", "gap", "buffer"}, m11370e = {"L$0", "I$0", "L$1", "I$1", "L$2", "L$0", "I$0", "L$1", "I$1", "L$0", "I$0", "L$1", "L$2", "L$0", "I$0", "L$1", "L$0", "I$0", "L$1"}, m11369f = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4}, m11368g = "invokeSuspend", m11367h = "kotlin.collections.SlidingWindowKt$windowedIterator$1")
/* loaded from: classes.dex */
public final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements AbstractC19529m<AbstractC19712o<? super List<? extends T>>, AbstractC19336b<? super C19193bi>, Object> {
    final /* synthetic */ Iterator $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* renamed from: p$ */
    private AbstractC19712o f59813p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingWindowKt$windowedIterator$1(int i, int i2, Iterator it2, boolean z, boolean z2, AbstractC19336b bVar) {
        super(2, bVar);
        this.$step = i;
        this.$size = i2;
        this.$iterator = it2;
        this.$reuseBuffer = z;
        this.$partialWindows = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @AbstractC21186d
    public final AbstractC19336b<C19193bi> create(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19336b<?> completion) {
        C19563ae.m10736f(completion, "completion");
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$step, this.$size, this.$iterator, this.$reuseBuffer, this.$partialWindows, completion);
        slidingWindowKt$windowedIterator$1.f59813p$ = (AbstractC19712o) obj;
        return slidingWindowKt$windowedIterator$1;
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public final Object invoke(Object obj, AbstractC19336b<? super C19193bi> bVar) {
        return ((SlidingWindowKt$windowedIterator$1) create(obj, bVar)).invokeSuspend(C19193bi.f59810a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b9 -> B:30:0x00bc). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0135 -> B:56:0x0138). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x016b -> B:69:0x016e). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.AbstractC21187e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.AbstractC21186d java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.SlidingWindowKt$windowedIterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
