package kotlin.jvm.internal;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* compiled from: Lambda.kt */
/* loaded from: classes.dex */
public abstract class Lambda<R> implements FunctionBase<R>, Serializable {

    /* renamed from: a */
    public final int f40570a;

    public Lambda(int i) {
        this.f40570a = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    /* renamed from: d */
    public int mo3917d() {
        return this.f40570a;
    }

    @NotNull
    public String toString() {
        String a = Reflection.m3907a((Lambda) this);
        Intrinsics.m3926b(a, "Reflection.renderLambdaToString(this)");
        return a;
    }
}
