package com.amazonaws.mobile.auth.core.signin;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.amazonaws.mobile.auth.core.IdentityProvider;

/* loaded from: classes2.dex */
public interface SignInProvider extends IdentityProvider {
    /* renamed from: a */
    View.OnClickListener m65703a(Activity activity, View view, SignInProviderResultHandler signInProviderResultHandler);

    /* renamed from: a */
    void m65704a(int i, int i2, Intent intent);

    /* renamed from: a */
    boolean m65705a(int i);
}
