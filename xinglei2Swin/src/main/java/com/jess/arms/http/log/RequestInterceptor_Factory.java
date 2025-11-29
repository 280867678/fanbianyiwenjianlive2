package com.jess.arms.http.log;

import com.jess.arms.http.GlobalHttpHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class RequestInterceptor_Factory implements Factory<RequestInterceptor> {
    private final Provider<GlobalHttpHandler> mHandlerProvider;
    private final Provider<FormatPrinter> mPrinterProvider;
    private final Provider<RequestInterceptor$Level> printLevelProvider;

    public RequestInterceptor_Factory(Provider<GlobalHttpHandler> provider, Provider<FormatPrinter> provider2, Provider<RequestInterceptor$Level> provider3) {
        this.mHandlerProvider = provider;
        this.mPrinterProvider = provider2;
        this.printLevelProvider = provider3;
    }

    public RequestInterceptor get() {
        return provideInstance(this.mHandlerProvider, this.mPrinterProvider, this.printLevelProvider);
    }

    public static RequestInterceptor provideInstance(Provider<GlobalHttpHandler> provider, Provider<FormatPrinter> provider2, Provider<RequestInterceptor$Level> provider3) {
        RequestInterceptor requestInterceptor = new RequestInterceptor();
        RequestInterceptor_MembersInjector.injectMHandler(requestInterceptor, (GlobalHttpHandler) provider.get());
        RequestInterceptor_MembersInjector.injectMPrinter(requestInterceptor, (FormatPrinter) provider2.get());
        RequestInterceptor_MembersInjector.injectPrintLevel(requestInterceptor, (RequestInterceptor$Level) provider3.get());
        return requestInterceptor;
    }

    public static RequestInterceptor_Factory create(Provider<GlobalHttpHandler> provider, Provider<FormatPrinter> provider2, Provider<RequestInterceptor$Level> provider3) {
        return new RequestInterceptor_Factory(provider, provider2, provider3);
    }

    public static RequestInterceptor newRequestInterceptor() {
        return new RequestInterceptor();
    }
}
