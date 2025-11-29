package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideExperiments {

    /* renamed from: a */
    public final Map<Class<?>, Experiment> f11218a;

    /* loaded from: classes.dex */
    static final class Builder {

        /* renamed from: a */
        public final Map<Class<?>, Experiment> f11219a = new HashMap();

        /* renamed from: a */
        public GlideExperiments m33184a() {
            return new GlideExperiments(this);
        }
    }

    /* loaded from: classes.dex */
    interface Experiment {
    }

    public GlideExperiments(Builder builder) {
        this.f11218a = Collections.unmodifiableMap(new HashMap(builder.f11219a));
    }

    /* renamed from: a */
    public boolean m33185a(Class<? extends Experiment> cls) {
        return this.f11218a.containsKey(cls);
    }
}
