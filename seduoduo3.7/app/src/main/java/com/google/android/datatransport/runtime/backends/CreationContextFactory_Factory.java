package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes.dex */
public final class CreationContextFactory_Factory implements Factory<CreationContextFactory> {

    /* renamed from: a */
    public final Provider<Context> f13524a;

    /* renamed from: b */
    public final Provider<Clock> f13525b;

    /* renamed from: c */
    public final Provider<Clock> f13526c;

    public CreationContextFactory_Factory(Provider<Context> provider, Provider<Clock> provider2, Provider<Clock> provider3) {
        this.f13524a = provider;
        this.f13525b = provider2;
        this.f13526c = provider3;
    }

    /* renamed from: a */
    public static CreationContextFactory_Factory m31008a(Provider<Context> provider, Provider<Clock> provider2, Provider<Clock> provider3) {
        return new CreationContextFactory_Factory(provider, provider2, provider3);
    }

    @Override // javax.inject.Provider
    public CreationContextFactory get() {
        return new CreationContextFactory(this.f13524a.get(), this.f13525b.get(), this.f13526c.get());
    }
}
