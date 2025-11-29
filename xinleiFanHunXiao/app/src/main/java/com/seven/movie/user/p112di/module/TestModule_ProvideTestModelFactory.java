package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.TestContract;
import com.seven.movie.user.mvp.model.TestModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.TestModule_ProvideTestModelFactory */
/* loaded from: classes6.dex */
public final class TestModule_ProvideTestModelFactory implements Factory<TestContract.Model> {
    private final Provider<TestModel> modelProvider;
    private final TestModule module;

    public TestModule_ProvideTestModelFactory(TestModule testModule, Provider<TestModel> provider) {
        this.module = testModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public TestContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static TestContract.Model provideInstance(TestModule testModule, Provider<TestModel> provider) {
        return proxyProvideTestModel(testModule, provider.get());
    }

    public static TestModule_ProvideTestModelFactory create(TestModule testModule, Provider<TestModel> provider) {
        return new TestModule_ProvideTestModelFactory(testModule, provider);
    }

    public static TestContract.Model proxyProvideTestModel(TestModule testModule, TestModel testModel) {
        return (TestContract.Model) Preconditions.checkNotNull(testModule.provideTestModel(testModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
