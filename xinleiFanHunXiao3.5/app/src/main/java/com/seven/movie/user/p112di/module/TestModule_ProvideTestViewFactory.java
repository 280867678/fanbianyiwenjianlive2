package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.TestContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.TestModule_ProvideTestViewFactory */
/* loaded from: classes6.dex */
public final class TestModule_ProvideTestViewFactory implements Factory<TestContract.View> {
    private final TestModule module;

    public TestModule_ProvideTestViewFactory(TestModule testModule) {
        this.module = testModule;
    }

    @Override // javax.inject.Provider
    public TestContract.View get() {
        return provideInstance(this.module);
    }

    public static TestContract.View provideInstance(TestModule testModule) {
        return proxyProvideTestView(testModule);
    }

    public static TestModule_ProvideTestViewFactory create(TestModule testModule) {
        return new TestModule_ProvideTestViewFactory(testModule);
    }

    public static TestContract.View proxyProvideTestView(TestModule testModule) {
        return (TestContract.View) Preconditions.checkNotNull(testModule.provideTestView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
