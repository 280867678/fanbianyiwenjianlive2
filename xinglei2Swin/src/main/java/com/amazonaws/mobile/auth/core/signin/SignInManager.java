package com.amazonaws.mobile.auth.core.signin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import com.amazonaws.mobile.auth.core.IdentityManager;
import com.amazonaws.mobile.auth.core.IdentityProvider;
import com.amazonaws.mobile.auth.core.SignInResultHandler;
import com.amazonaws.mobile.auth.core.internal.util.ThreadUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SignInManager {
    private static final String LOG_TAG = "SignInManager";
    private static volatile SignInManager singleton;
    private final SparseArray<SignInPermissionsHandler> providersHandlingPermissions = new SparseArray();
    private SignInProviderResultAdapter resultsAdapter;
    private final Map<Class<? extends SignInProvider>, SignInProvider> signInProviders = new HashMap();
    private volatile SignInResultHandler signInResultHandler;

    private class SignInProviderResultAdapter implements SignInProviderResultHandler {
        private final Activity activity;
        private final SignInProviderResultHandler handler;

        private SignInProviderResultAdapter(Activity activity, SignInProviderResultHandler signInProviderResultHandler) {
            this.handler = signInProviderResultHandler;
            this.activity = activity;
        }

        private Activity getActivity() {
            return this.activity;
        }

        public void onSuccess(final IdentityProvider identityProvider) {
            ThreadUtils.runOnUiThread(new Runnable() {
                public void run() {
                    SignInProviderResultAdapter.this.handler.onSuccess(identityProvider);
                }
            });
        }

        public void onCancel(final IdentityProvider identityProvider) {
            ThreadUtils.runOnUiThread(new Runnable() {
                public void run() {
                    SignInProviderResultAdapter.this.handler.onCancel(identityProvider);
                }
            });
        }

        public void onError(final IdentityProvider identityProvider, final Exception exception) {
            ThreadUtils.runOnUiThread(new Runnable() {
                public void run() {
                    SignInProviderResultAdapter.this.handler.onError(identityProvider, exception);
                }
            });
        }
    }

    private SignInManager(android.content.Context r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = " . Skipping this provider.";
        r1 = "Unable to instantiate ";
        r7.<init>();
        r2 = new java.util.HashMap;
        r2.<init>();
        r7.signInProviders = r2;
        r2 = new android.util.SparseArray;
        r2.<init>();
        r7.providersHandlingPermissions = r2;
        r2 = com.amazonaws.mobile.auth.core.IdentityManager.getDefaultIdentityManager();
        r2 = r2.getSignInProviderClasses();
        r2 = r2.iterator();
    L_0x0021:
        r3 = r2.hasNext();
        if (r3 == 0) goto L_0x008d;
    L_0x0027:
        r3 = r2.next();
        r3 = (java.lang.Class) r3;
        r4 = r3.newInstance();	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r4 = (com.amazonaws.mobile.auth.core.signin.SignInProvider) r4;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        if (r4 == 0) goto L_0x0021;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
    L_0x0035:
        r5 = com.amazonaws.mobile.auth.core.IdentityManager.getDefaultIdentityManager();	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r5 = r5.getConfiguration();	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r4.initialize(r8, r5);	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r5 = r7.signInProviders;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r5.put(r3, r4);	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r5 = r4 instanceof com.amazonaws.mobile.auth.core.signin.SignInPermissionsHandler;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        if (r5 == 0) goto L_0x0021;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
    L_0x0049:
        r4 = (com.amazonaws.mobile.auth.core.signin.SignInPermissionsHandler) r4;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r5 = r7.providersHandlingPermissions;	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r6 = r4.getPermissionRequestCode();	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        r5.put(r6, r4);	 Catch:{ IllegalAccessException -> 0x0071, InstantiationException -> 0x0055 }
        goto L_0x0021;
    L_0x0055:
        r4 = LOG_TAG;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r1);
        r3 = r3.getSimpleName();
        r5.append(r3);
        r5.append(r0);
        r3 = r5.toString();
        android.util.Log.e(r4, r3);
        goto L_0x0021;
    L_0x0071:
        r4 = LOG_TAG;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r1);
        r3 = r3.getSimpleName();
        r5.append(r3);
        r5.append(r0);
        r3 = r5.toString();
        android.util.Log.e(r4, r3);
        goto L_0x0021;
    L_0x008d:
        singleton = r7;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.auth.core.signin.SignInManager.<init>(android.content.Context):void");
    }

    public static synchronized SignInManager getInstance() {
        SignInManager signInManager;
        synchronized (SignInManager.class) {
            signInManager = singleton;
        }
        return signInManager;
    }

    public static synchronized SignInManager getInstance(Context context) {
        synchronized (SignInManager.class) {
            if (singleton == null) {
                singleton = new SignInManager(context);
            }
            context = singleton;
        }
        return context;
    }

    public void setResultHandler(SignInResultHandler signInResultHandler) {
        this.signInResultHandler = signInResultHandler;
    }

    public SignInResultHandler getResultHandler() {
        return this.signInResultHandler;
    }

    public static synchronized void dispose() {
        synchronized (SignInManager.class) {
            singleton = null;
        }
    }

    public SignInProvider getPreviouslySignedInProvider() {
        String str = LOG_TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Providers: ");
        stringBuilder.append(Collections.singletonList(this.signInProviders));
        Log.d(str, stringBuilder.toString());
        for (SignInProvider signInProvider : this.signInProviders.values()) {
            if (signInProvider.refreshUserSignInState()) {
                str = LOG_TAG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Refreshing provider: ");
                stringBuilder2.append(signInProvider.getDisplayName());
                Log.d(str, stringBuilder2.toString());
                return signInProvider;
            }
        }
        return null;
    }

    public void refreshCredentialsWithProvider(Activity activity, IdentityProvider identityProvider, SignInProviderResultHandler signInProviderResultHandler) {
        if (identityProvider != null) {
            if (identityProvider.getToken() == null) {
                signInProviderResultHandler.onError(identityProvider, new IllegalArgumentException("Given provider not previously logged in."));
            }
            this.resultsAdapter = new SignInProviderResultAdapter(activity, signInProviderResultHandler);
            IdentityManager.getDefaultIdentityManager().setProviderResultsHandler(this.resultsAdapter);
            IdentityManager.getDefaultIdentityManager().federateWithProvider(identityProvider);
            return;
        }
        throw new IllegalArgumentException("The sign-in provider cannot be null.");
    }

    public void setProviderResultsHandler(Activity activity, SignInProviderResultHandler signInProviderResultHandler) {
        this.resultsAdapter = new SignInProviderResultAdapter(activity, signInProviderResultHandler);
        IdentityManager.getDefaultIdentityManager().setProviderResultsHandler(this.resultsAdapter);
    }

    public OnClickListener initializeSignInButton(Class<? extends SignInProvider> cls, View view) {
        return findProvider(cls).initializeSignInButton(this.resultsAdapter.getActivity(), view, IdentityManager.getDefaultIdentityManager().getResultsAdapter());
    }

    private SignInProvider findProvider(Class<? extends SignInProvider> cls) {
        SignInProvider signInProvider = (SignInProvider) this.signInProviders.get(cls);
        if (signInProvider != null) {
            return signInProvider;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No such provider : ");
        stringBuilder.append(cls.getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public boolean handleActivityResult(int i, int i2, Intent intent) {
        for (SignInProvider signInProvider : this.signInProviders.values()) {
            if (signInProvider.isRequestCodeOurs(i)) {
                signInProvider.handleActivityResult(i, i2, intent);
                return true;
            }
        }
        return false;
    }

    public void handleRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        SignInPermissionsHandler signInPermissionsHandler = (SignInPermissionsHandler) this.providersHandlingPermissions.get(i);
        if (signInPermissionsHandler != null) {
            signInPermissionsHandler.handleRequestPermissionsResult(i, strArr, iArr);
        }
    }
}
