package com.amazonaws.mobile.auth.core;

import android.app.Activity;
import android.util.Log;

/* loaded from: classes2.dex */
public abstract class DefaultSignInResultHandler implements SignInResultHandler {

    /* renamed from: a */
    private static final String f6471a = "DefaultSignInResultHandler";

    @Override // com.amazonaws.mobile.auth.core.SignInResultHandler
    /* renamed from: a */
    public void mo65738a(Activity activity, IdentityProvider identityProvider) {
        Log.d(f6471a, String.format("%s Sign-In flow is canceled", identityProvider.m65746a()));
    }

    @Override // com.amazonaws.mobile.auth.core.SignInResultHandler
    /* renamed from: a */
    public void mo65737a(Activity activity, IdentityProvider identityProvider, Exception exc) {
        Log.e(f6471a, String.format(activity.getString(C2853R.string.sign_in_failure_message_format), identityProvider.m65746a(), exc.getMessage()), exc);
    }
}
