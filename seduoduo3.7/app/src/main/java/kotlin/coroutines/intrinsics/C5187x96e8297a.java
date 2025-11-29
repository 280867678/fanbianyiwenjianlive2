package kotlin.coroutines.intrinsics;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IntrinsicsJvm.kt */
/* renamed from: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1 */
/* loaded from: classes.dex */
public final class C5187x96e8297a extends RestrictedContinuationImpl {

    /* renamed from: b */
    public int f40447b;

    /* renamed from: c */
    public final /* synthetic */ Function1 f40448c;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public Object mo236b(@NotNull Object obj) {
        int i = this.f40447b;
        if (i == 0) {
            this.f40447b = 1;
            ResultKt.m4412a(obj);
            return this.f40448c.mo238a(this);
        } else if (i == 1) {
            this.f40447b = 2;
            ResultKt.m4412a(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed");
        }
    }
}
