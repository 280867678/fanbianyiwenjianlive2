package kotlin.jvm.internal;

import g.i.b.c;
import g.i.b.d;
import g.i.b.e;
import java.io.Serializable;

/* compiled from: Lambda.kt */
/* loaded from: classes2.dex */
public abstract class Lambda<R> implements c<R>, Serializable {
    public final int arity;

    public Lambda(int i2) {
        this.arity = i2;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String a2 = e.a(this);
        d.a((Object) a2, "Reflection.renderLambdaToString(this)");
        return a2;
    }
}
