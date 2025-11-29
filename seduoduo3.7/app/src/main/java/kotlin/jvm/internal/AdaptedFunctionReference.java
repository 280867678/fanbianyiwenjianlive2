package kotlin.jvm.internal;

import java.io.Serializable;

/* loaded from: classes.dex */
public class AdaptedFunctionReference implements FunctionBase, Serializable {

    /* renamed from: a */
    public final Object f40520a;

    /* renamed from: b */
    public final Class f40521b;

    /* renamed from: c */
    public final String f40522c;

    /* renamed from: d */
    public final String f40523d;

    /* renamed from: e */
    public final boolean f40524e;

    /* renamed from: f */
    public final int f40525f;

    /* renamed from: g */
    public final int f40526g;

    @Override // kotlin.jvm.internal.FunctionBase
    /* renamed from: d */
    public int mo3917d() {
        return this.f40525f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.f40524e == adaptedFunctionReference.f40524e && this.f40525f == adaptedFunctionReference.f40525f && this.f40526g == adaptedFunctionReference.f40526g && Intrinsics.m3933a(this.f40520a, adaptedFunctionReference.f40520a) && Intrinsics.m3933a(this.f40521b, adaptedFunctionReference.f40521b) && this.f40522c.equals(adaptedFunctionReference.f40522c) && this.f40523d.equals(adaptedFunctionReference.f40523d);
    }

    public int hashCode() {
        Object obj = this.f40520a;
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f40521b;
        if (cls != null) {
            i = cls.hashCode();
        }
        return ((((((((((hashCode + i) * 31) + this.f40522c.hashCode()) * 31) + this.f40523d.hashCode()) * 31) + (this.f40524e ? 1231 : 1237)) * 31) + this.f40525f) * 31) + this.f40526g;
    }

    public String toString() {
        return Reflection.m3909a(this);
    }
}
