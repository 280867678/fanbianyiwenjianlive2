package com.jess.arms.p047di.module;

import com.jess.arms.http.log.FormatPrinter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.jess.arms.di.module.GlobalConfigModule_ProvideFormatPrinterFactory */
/* loaded from: classes7.dex */
public final class GlobalConfigModule_ProvideFormatPrinterFactory implements Factory<FormatPrinter> {
    private final GlobalConfigModule module;

    public GlobalConfigModule_ProvideFormatPrinterFactory(GlobalConfigModule globalConfigModule) {
        this.module = globalConfigModule;
    }

    @Override // javax.inject.Provider
    public FormatPrinter get() {
        return provideInstance(this.module);
    }

    public static FormatPrinter provideInstance(GlobalConfigModule globalConfigModule) {
        return proxyProvideFormatPrinter(globalConfigModule);
    }

    public static GlobalConfigModule_ProvideFormatPrinterFactory create(GlobalConfigModule globalConfigModule) {
        return new GlobalConfigModule_ProvideFormatPrinterFactory(globalConfigModule);
    }

    public static FormatPrinter proxyProvideFormatPrinter(GlobalConfigModule globalConfigModule) {
        return (FormatPrinter) Preconditions.checkNotNull(globalConfigModule.provideFormatPrinter(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
