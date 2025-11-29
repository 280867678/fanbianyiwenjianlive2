package kotlin.coroutines.intrinsics;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IntrinsicsJvm.kt */
/* renamed from: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1 */
/* loaded from: classes.dex */
public final class C5183xa50de660 extends RestrictedContinuationImpl {
    public final /* synthetic */ Function1 $this_createCoroutineUnintercepted$inlined;

    /* renamed from: b */
    public int f40438b;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public Object mo236b(@NotNull Object obj) {
        int i = this.f40438b;
        if (i == 0) {
            this.f40438b = 1;
            ResultKt.m4412a(obj);
            Function1 function1 = this.$this_createCoroutineUnintercepted$inlined;
            if (function1 != null) {
                TypeIntrinsics.m3884a(function1, 1);
                return function1.mo238a(this);
            }
            throw new NullPointerException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        } else if (i == 1) {
            this.f40438b = 2;
            ResultKt.m4412a(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
