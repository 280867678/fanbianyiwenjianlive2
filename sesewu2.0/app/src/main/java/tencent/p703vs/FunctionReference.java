package tencent.p703vs;

import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p796ys.KCallable;
import tencent.p796ys.KFunction;

/* renamed from: tencent.vs.h */
/* loaded from: classes.dex */
public class FunctionReference extends CallableReference implements FunctionBase, KFunction {
    private final int arity;
    private final int flags;

    public FunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    @Override // tencent.p703vs.FunctionBase
    /* renamed from: c */
    public int mo2146c() {
        return this.arity;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference hVar = (FunctionReference) obj;
            return C5964j.m2157a(m2161f(), hVar.m2161f()) && m2162e().equals(hVar.m2162e()) && m2160g().equals(hVar.m2160g()) && this.flags == hVar.flags && this.arity == hVar.arity && C5964j.m2157a(this.receiver, hVar.receiver);
        } else if (!(obj instanceof KFunction)) {
            return false;
        } else {
            KCallable aVar = this.f22768a;
            if (aVar == null) {
                Objects.requireNonNull(Reflection.f22777a);
                this.f22768a = this;
                aVar = this;
            }
            return obj.equals(aVar);
        }
    }

    public int hashCode() {
        return m2160g().hashCode() + ((m2162e().hashCode() + (m2161f() == null ? 0 : m2161f().hashCode() * 31)) * 31);
    }

    public String toString() {
        KCallable aVar = this.f22768a;
        if (aVar == null) {
            Objects.requireNonNull(Reflection.f22777a);
            this.f22768a = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        if ("<init>".equals(m2162e())) {
            return "constructor (Kotlin reflection is not available)";
        }
        StringBuilder T = outline.m3646T("function ");
        T.append(m2162e());
        T.append(" (Kotlin reflection is not available)");
        return T.toString();
    }
}
