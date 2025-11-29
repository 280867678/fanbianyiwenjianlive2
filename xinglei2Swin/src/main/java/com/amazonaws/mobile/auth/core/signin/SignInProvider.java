package com.amazonaws.mobile.auth.core.signin;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.View.OnClickListener;
import com.amazonaws.mobile.auth.core.IdentityProvider;

public interface SignInProvider extends IdentityProvider {
    void handleActivityResult(int i, int i2, Intent intent);

    OnClickListener initializeSignInButton(Activity activity, View view, SignInProviderResultHandler signInProviderResultHandler);

    boolean isRequestCodeOurs(int i);
}
