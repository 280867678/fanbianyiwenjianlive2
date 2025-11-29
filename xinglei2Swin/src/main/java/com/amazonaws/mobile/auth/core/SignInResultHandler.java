package com.amazonaws.mobile.auth.core;

import android.app.Activity;

public interface SignInResultHandler {
    boolean onCancel(Activity activity);

    void onIntermediateProviderCancel(Activity activity, IdentityProvider identityProvider);

    void onIntermediateProviderError(Activity activity, IdentityProvider identityProvider, Exception exception);

    void onSuccess(Activity activity, IdentityProvider identityProvider);
}
