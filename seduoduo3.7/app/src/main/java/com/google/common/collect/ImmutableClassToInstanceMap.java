package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ImmutableMap;
import java.io.Serializable;
import java.util.Map;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class ImmutableClassToInstanceMap<B> extends ForwardingMap<Class<? extends B>, B> implements ClassToInstanceMap<B>, Serializable {

    /* renamed from: a */
    public static final ImmutableClassToInstanceMap<Object> f24995a = new ImmutableClassToInstanceMap<>(ImmutableMap.m18396j());

    /* renamed from: b */
    public final ImmutableMap<Class<? extends B>, B> f24996b;

    /* loaded from: classes2.dex */
    public static final class Builder<B> {

        /* renamed from: a */
        public final ImmutableMap.Builder<Class<? extends B>, B> f24997a = ImmutableMap.m18398b();
    }

    public ImmutableClassToInstanceMap(ImmutableMap<Class<? extends B>, B> immutableMap) {
        this.f24996b = immutableMap;
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public Map<Class<? extends B>, B> mo16793q() {
        return this.f24996b;
    }
}
