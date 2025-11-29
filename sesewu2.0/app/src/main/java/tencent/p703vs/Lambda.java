package tencent.p703vs;

import java.io.Serializable;
import java.util.Objects;

/* renamed from: tencent.vs.k */
/* loaded from: classes.dex */
public abstract class Lambda<R> implements FunctionBase<R>, Serializable {
    private final int arity;

    public Lambda(int i) {
        this.arity = i;
    }

    @Override // tencent.p703vs.FunctionBase
    /* renamed from: c */
    public int mo2146c() {
        return this.arity;
    }

    public String toString() {
        Objects.requireNonNull(Reflection.f22777a);
        String obj = getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            obj = obj.substring(21);
        }
        C5964j.m2154d(obj, "renderLambdaToString(this)");
        return obj;
    }
}
