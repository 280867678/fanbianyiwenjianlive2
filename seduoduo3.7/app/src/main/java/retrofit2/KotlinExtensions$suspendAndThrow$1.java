package retrofit2;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: KotlinExtensions.kt */
@DebugMetadata(m4008c = "retrofit2.KotlinExtensions", m4007f = "KotlinExtensions.kt", m4006l = {113}, m4005m = "suspendAndThrow")
/* loaded from: classes3.dex */
public final class KotlinExtensions$suspendAndThrow$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f44477d;

    /* renamed from: e */
    public int f44478e;

    /* renamed from: f */
    public Object f44479f;

    public KotlinExtensions$suspendAndThrow$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /* renamed from: b */
    public final Object mo236b(@NotNull Object obj) {
        this.f44477d = obj;
        this.f44478e |= Integer.MIN_VALUE;
        return KotlinExtensions.m244a((Exception) null, this);
    }
}
