package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.SignatureContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.SignatureModule_ProvideSignatureViewFactory */
/* loaded from: classes6.dex */
public final class SignatureModule_ProvideSignatureViewFactory implements Factory<SignatureContract.View> {
    private final SignatureModule module;

    public SignatureModule_ProvideSignatureViewFactory(SignatureModule signatureModule) {
        this.module = signatureModule;
    }

    @Override // javax.inject.Provider
    public SignatureContract.View get() {
        return provideInstance(this.module);
    }

    public static SignatureContract.View provideInstance(SignatureModule signatureModule) {
        return proxyProvideSignatureView(signatureModule);
    }

    public static SignatureModule_ProvideSignatureViewFactory create(SignatureModule signatureModule) {
        return new SignatureModule_ProvideSignatureViewFactory(signatureModule);
    }

    public static SignatureContract.View proxyProvideSignatureView(SignatureModule signatureModule) {
        return (SignatureContract.View) Preconditions.checkNotNull(signatureModule.provideSignatureView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
