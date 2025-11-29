package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.qw */
/* loaded from: classes5.dex */
public class C1799qw extends AbstractC1584kw implements AbstractC1764pw, AbstractC1729ox {
    public final int arity;
    public final int flags;

    public C1799qw(int i) {
        this(i, AbstractC1584kw.NO_RECEIVER, null, null, null, 0);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1584kw
    public AbstractC1620lx computeReflected() {
        C2016ww.OooO00o(this);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1799qw) {
            C1799qw qwVar = (C1799qw) obj;
            return C1907tw.OooO00o(getOwner(), qwVar.getOwner()) && getName().equals(qwVar.getName()) && getSignature().equals(qwVar.getSignature()) && this.flags == qwVar.flags && this.arity == qwVar.arity && C1907tw.OooO00o(getBoundReceiver(), qwVar.getBoundReceiver());
        } else if (obj instanceof AbstractC1729ox) {
            return obj.equals(compute());
        } else {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1764pw
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1729ox
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1729ox
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1729ox
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1729ox
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1584kw, com.google.android.exoplayer2.util.AbstractC1729ox
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        AbstractC1620lx compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C1799qw(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1584kw
    public AbstractC1729ox getReflected() {
        return (AbstractC1729ox) super.getReflected();
    }

    public C1799qw(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }
}
