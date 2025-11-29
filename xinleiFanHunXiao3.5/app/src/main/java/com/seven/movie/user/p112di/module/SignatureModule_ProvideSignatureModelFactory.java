package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SignatureContract;
import com.seven.movie.user.mvp.model.SignatureModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.SignatureModule_ProvideSignatureModelFactory */
/* loaded from: classes6.dex */
public final class SignatureModule_ProvideSignatureModelFactory implements Factory<SignatureContract.Model> {
    private final Provider<SignatureModel> modelProvider;
    private final SignatureModule module;

    public SignatureModule_ProvideSignatureModelFactory(SignatureModule signatureModule, Provider<SignatureModel> provider) {
        this.module = signatureModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public SignatureContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static SignatureContract.Model provideInstance(SignatureModule signatureModule, Provider<SignatureModel> provider) {
        return proxyProvideSignatureModel(signatureModule, provider.get());
    }

    public static SignatureModule_ProvideSignatureModelFactory create(SignatureModule signatureModule, Provider<SignatureModel> provider) {
        return new SignatureModule_ProvideSignatureModelFactory(signatureModule, provider);
    }

    public static SignatureContract.Model proxyProvideSignatureModel(SignatureModule signatureModule, SignatureModel signatureModel) {
        return (SignatureContract.Model) Preconditions.checkNotNull(signatureModule.provideSignatureModel(signatureModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
