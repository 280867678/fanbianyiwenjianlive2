package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

/* loaded from: classes.dex */
public class FunctionReference extends CallableReference implements FunctionBase, KFunction {

    /* renamed from: h */
    public final int f40567h;

    /* renamed from: i */
    public final int f40568i;

    public FunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f40567h = i;
        this.f40568i = i2 >> 1;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    /* renamed from: d */
    public int mo3917d() {
        return this.f40567h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return Intrinsics.m3933a(mo3914h(), functionReference.mo3914h()) && getName().equals(functionReference.getName()) && mo3946j().equals(functionReference.mo3946j()) && this.f40568i == functionReference.f40568i && this.f40567h == functionReference.f40567h && Intrinsics.m3933a(m3947g(), functionReference.m3947g());
        } else if (obj instanceof KFunction) {
            return obj.equals(m3948e());
        } else {
            return false;
        }
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: f */
    public KCallable mo3911f() {
        return Reflection.m3908a(this);
    }

    public int hashCode() {
        return (((mo3914h() == null ? 0 : mo3914h().hashCode() * 31) + getName().hashCode()) * 31) + mo3946j().hashCode();
    }

    public String toString() {
        KCallable e = m3948e();
        if (e != this) {
            return e.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
