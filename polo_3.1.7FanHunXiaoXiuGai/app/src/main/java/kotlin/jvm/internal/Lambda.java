package kotlin.jvm.internal;

import java.io.Serializable;
import p509g.p514i.p516b.FunctionBase;
import p509g.p514i.p516b.Intrinsics;
import p509g.p514i.p516b.Reflection;

/* compiled from: Lambda.kt */
/* loaded from: classes2.dex */
public abstract class Lambda<R> implements FunctionBase<R>, Serializable {
    public final int arity;

    public Lambda(int i) {
        this.arity = i;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String a = Reflection.m372a(this);
        Intrinsics.m377a((Object) a, "Reflection.renderLambdaToString(this)");
        return a;
    }
}
