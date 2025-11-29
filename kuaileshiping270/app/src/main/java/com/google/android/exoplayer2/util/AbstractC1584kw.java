package com.google.android.exoplayer2.util;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.kw */
/* loaded from: classes5.dex */
public abstract class AbstractC1584kw implements AbstractC1620lx, Serializable {
    public static final Object NO_RECEIVER = OooO00o.OooO0Oo;
    public final boolean isTopLevel;
    public final String name;
    public final Class owner;
    public final Object receiver;
    public transient AbstractC1620lx reflected;
    public final String signature;

    /* renamed from: com.google.android.exoplayer2.util.kw$OooO00o */
    /* loaded from: classes5.dex */
    public static class OooO00o implements Serializable {
        public static final OooO00o OooO0Oo = new OooO00o();
    }

    public AbstractC1584kw() {
        this(NO_RECEIVER);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public AbstractC1620lx compute() {
        AbstractC1620lx lxVar = this.reflected;
        if (lxVar != null) {
            return lxVar;
        }
        AbstractC1620lx computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract AbstractC1620lx computeReflected();

    @Override // com.google.android.exoplayer2.util.AbstractC1585kx
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public AbstractC1692nx getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C2016ww.OooO0OO(cls) : C2016ww.OooO0O0(cls);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public AbstractC1620lx getReflected() {
        AbstractC1620lx compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new C1583kv();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public AbstractC1765px getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public EnumC1800qx getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1620lx
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    public abstract boolean isSuspend();

    public AbstractC1584kw(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC1584kw(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }
}
