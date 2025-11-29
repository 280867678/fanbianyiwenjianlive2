package kotlin.coroutines.intrinsics;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IntrinsicsJvm.kt */
/* renamed from: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2 */
/* loaded from: classes.dex */
public final class C5188x96e8297b extends ContinuationImpl {

    /* renamed from: d */
    public int f40449d;

    /* renamed from: e */
    public final /* synthetic */ Function1 f40450e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public Object mo236b(@NotNull Object obj) {
        int i = this.f40449d;
        if (i == 0) {
            this.f40449d = 1;
            ResultKt.m4412a(obj);
            return this.f40450e.mo238a(this);
        } else if (i == 1) {
            this.f40449d = 2;
            ResultKt.m4412a(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
