package com.amazonaws.mobile.auth.core;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.auth.AWSBasicCognitoIdentityProvider;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.auth.CognitoCredentialsProvider;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.mobile.auth.core.internal.util.ThreadUtils;
import com.amazonaws.mobile.auth.core.signin.AuthException;
import com.amazonaws.mobile.auth.core.signin.CognitoAuthException;
import com.amazonaws.mobile.auth.core.signin.ProviderAuthException;
import com.amazonaws.mobile.auth.core.signin.SignInManager;
import com.amazonaws.mobile.auth.core.signin.SignInProvider;
import com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

public class IdentityManager {
    private static final String AWS_CONFIGURATION_FILE = "awsconfiguration.json";
    private static final String EXPIRATION_KEY = "expirationDate";
    private static final String LOG_TAG = "IdentityManager";
    private static final String SHARED_PREF_NAME = "com.amazonaws.android.auth";
    private static IdentityManager defaultIdentityManager;
    private final Context appContext;
    private AWSConfiguration awsConfiguration;
    private AWSKeyValueStore awsKeyValueStore;
    private final ClientConfiguration clientConfiguration;
    private final AWSCredentialsProviderHolder credentialsProviderHolder;
    private volatile IdentityProvider currentIdentityProvider = null;
    private final ExecutorService executorService = Executors.newFixedThreadPool(4);
    private boolean isPersistenceEnabled = true;
    private SignInProviderResultAdapter resultsAdapter;
    boolean shouldFederate = true;
    private final List<Class<? extends SignInProvider>> signInProviderClasses = new LinkedList();
    private final HashSet<SignInStateChangeListener> signInStateChangeListeners = new HashSet();
    private final CountDownLatch startupAuthTimeoutLatch = new CountDownLatch(1);

    private class AWSCredentialsProviderHolder implements AWSCredentialsProvider {
        private volatile CognitoCachingCredentialsProvider underlyingProvider;

        private AWSCredentialsProviderHolder() {
        }

        public AWSCredentials getCredentials() {
            return this.underlyingProvider.getCredentials();
        }

        public void refresh() {
            this.underlyingProvider.refresh();
        }

        private CognitoCachingCredentialsProvider getUnderlyingProvider() {
            return this.underlyingProvider;
        }

        private void setUnderlyingProvider(CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
            this.underlyingProvider = cognitoCachingCredentialsProvider;
        }
    }

    private class AWSRefreshingCognitoIdentityProvider extends AWSBasicCognitoIdentityProvider {
        private final String LOG_TAG = AWSRefreshingCognitoIdentityProvider.class.getSimpleName();

        public AWSRefreshingCognitoIdentityProvider(String str, String str2, ClientConfiguration clientConfiguration, Regions regions) {
            super(str, str2, clientConfiguration);
            this.cib.setRegion(Region.getRegion(regions));
        }

        public String refresh() {
            if (IdentityManager.this.currentIdentityProvider != null) {
                Log.d(this.LOG_TAG, "Storing the Refresh token in the loginsMap.");
                getLogins().put(IdentityManager.this.currentIdentityProvider.getCognitoLoginKey(), IdentityManager.this.currentIdentityProvider.refreshToken());
            }
            return super.refresh();
        }
    }

    private class SignInProviderResultAdapter implements SignInProviderResultHandler {
        private final SignInProviderResultHandler handler;

        private SignInProviderResultAdapter(SignInProviderResultHandler signInProviderResultHandler) {
            this.handler = signInProviderResultHandler;
        }

        public void onSuccess(IdentityProvider identityProvider) {
            Log.d(IdentityManager.LOG_TAG, String.format("SignInProviderResultAdapter.onSuccess(): %s provider sign-in succeeded.", new Object[]{identityProvider.getDisplayName()}));
            IdentityManager.this.federateWithProvider(identityProvider);
        }

        private void onCognitoSuccess() {
            Log.d(IdentityManager.LOG_TAG, "SignInProviderResultAdapter.onCognitoSuccess()");
            this.handler.onSuccess(IdentityManager.this.currentIdentityProvider);
        }

        private void onCognitoError(Exception exception) {
            Log.d(IdentityManager.LOG_TAG, "SignInProviderResultAdapter.onCognitoError()", exception);
            IdentityProvider access$000 = IdentityManager.this.currentIdentityProvider;
            IdentityManager.this.signOut();
            this.handler.onError(access$000, new CognitoAuthException(access$000, exception));
        }

        public void onCancel(IdentityProvider identityProvider) {
            Log.d(IdentityManager.LOG_TAG, String.format("SignInProviderResultAdapter.onCancel(): %s provider sign-in canceled.", new Object[]{identityProvider.getDisplayName()}));
            this.handler.onCancel(identityProvider);
        }

        public void onError(IdentityProvider identityProvider, Exception exception) {
            Log.e(IdentityManager.LOG_TAG, String.format("SignInProviderResultAdapter.onError(): %s provider error. %s", new Object[]{identityProvider.getDisplayName(), exception.getMessage()}), exception);
            this.handler.onError(identityProvider, new ProviderAuthException(identityProvider, exception));
        }
    }

    public IdentityManager(Context context) {
        this.appContext = context.getApplicationContext();
        this.awsConfiguration = null;
        this.clientConfiguration = null;
        this.credentialsProviderHolder = null;
        this.awsKeyValueStore = new AWSKeyValueStore(this.appContext, SHARED_PREF_NAME, this.isPersistenceEnabled);
    }

    public IdentityManager(Context context, AWSConfiguration aWSConfiguration) {
        this.appContext = context.getApplicationContext();
        this.awsConfiguration = aWSConfiguration;
        this.clientConfiguration = new ClientConfiguration().withUserAgent(aWSConfiguration.getUserAgent());
        this.credentialsProviderHolder = new AWSCredentialsProviderHolder();
        createCredentialsProvider(this.appContext, this.clientConfiguration);
        this.awsKeyValueStore = new AWSKeyValueStore(this.appContext, SHARED_PREF_NAME, this.isPersistenceEnabled);
    }

    public IdentityManager(Context context, AWSConfiguration aWSConfiguration, ClientConfiguration clientConfiguration) {
        this.appContext = context.getApplicationContext();
        this.awsConfiguration = aWSConfiguration;
        this.clientConfiguration = clientConfiguration;
        context = this.awsConfiguration.getUserAgent();
        Context userAgent = this.clientConfiguration.getUserAgent();
        if (userAgent == null) {
            userAgent = "";
        }
        if (!(context == null || context == userAgent)) {
            clientConfiguration = this.clientConfiguration;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(userAgent.trim());
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(context);
            clientConfiguration.setUserAgent(stringBuilder.toString());
        }
        this.credentialsProviderHolder = new AWSCredentialsProviderHolder();
        createCredentialsProvider(this.appContext, this.clientConfiguration);
        this.awsKeyValueStore = new AWSKeyValueStore(this.appContext, SHARED_PREF_NAME, this.isPersistenceEnabled);
    }

    public IdentityManager(Context context, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider, ClientConfiguration clientConfiguration) {
        this.appContext = context.getApplicationContext();
        this.clientConfiguration = clientConfiguration;
        this.credentialsProviderHolder = new AWSCredentialsProviderHolder();
        this.credentialsProviderHolder.setUnderlyingProvider(cognitoCachingCredentialsProvider);
        this.awsKeyValueStore = new AWSKeyValueStore(this.appContext, SHARED_PREF_NAME, this.isPersistenceEnabled);
    }

    public void setPersistenceEnabled(boolean z) {
        this.isPersistenceEnabled = z;
        this.awsKeyValueStore.setPersistenceEnabled(this.isPersistenceEnabled);
    }

    public void enableFederation(boolean z) {
        this.shouldFederate = z;
    }

    public static IdentityManager getDefaultIdentityManager() {
        return defaultIdentityManager;
    }

    public static void setDefaultIdentityManager(IdentityManager identityManager) {
        defaultIdentityManager = null;
        defaultIdentityManager = identityManager;
    }

    public AWSConfiguration getConfiguration() {
        return this.awsConfiguration;
    }

    public void setConfiguration(AWSConfiguration aWSConfiguration) {
        this.awsConfiguration = aWSConfiguration;
    }

    public boolean areCredentialsExpired() {
        if (this.shouldFederate) {
            Date sessionCredentitalsExpiration = this.credentialsProviderHolder.getUnderlyingProvider().getSessionCredentitalsExpiration();
            boolean z = true;
            if (sessionCredentitalsExpiration == null) {
                Log.d(LOG_TAG, "Credentials are EXPIRED.");
                return true;
            }
            if (sessionCredentitalsExpiration.getTime() - (System.currentTimeMillis() - ((long) (SDKGlobalConfiguration.getGlobalTimeOffset() * 1000))) >= 0) {
                z = false;
            }
            String str = LOG_TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Credentials are ");
            stringBuilder.append(z ? "EXPIRED." : "OK");
            Log.d(str, stringBuilder.toString());
            return z;
        }
        throw new IllegalStateException("Federation is not enabled and does not support credentials");
    }

    public AWSCredentialsProvider getCredentialsProvider() {
        return this.credentialsProviderHolder;
    }

    public CognitoCachingCredentialsProvider getUnderlyingProvider() {
        return this.credentialsProviderHolder.getUnderlyingProvider();
    }

    public String getCachedUserID() {
        if (this.shouldFederate) {
            return this.credentialsProviderHolder.getUnderlyingProvider().getCachedIdentityId();
        }
        throw new IllegalStateException("Federation is not enabled and does not support user id");
    }

    public void getUserID(final IdentityHandler identityHandler) {
        if (this.shouldFederate) {
            this.executorService.submit(new Runnable() {
                Exception exception = null;

                public void run() {
                    String str = "Got Amazon Cognito Federated Identity ID: ";
                    String str2 = null;
                    String access$500;
                    StringBuilder stringBuilder;
                    Runnable anonymousClass1;
                    try {
                        str2 = IdentityManager.this.credentialsProviderHolder.getUnderlyingProvider().getIdentityId();
                        access$500 = IdentityManager.LOG_TAG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(str2);
                        Log.d(access$500, stringBuilder.toString());
                        if (identityHandler != null) {
                            anonymousClass1 = new Runnable() {
                                public void run() {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    Exception exception = anonymousClass1.exception;
                                    if (exception != null) {
                                        identityHandler.handleError(exception);
                                    } else {
                                        identityHandler.onIdentityId(str2);
                                    }
                                }
                            };
                            ThreadUtils.runOnUiThread(anonymousClass1);
                        }
                    } catch (Throwable e) {
                        this.exception = e;
                        Log.e(IdentityManager.LOG_TAG, e.getMessage(), e);
                        access$500 = IdentityManager.LOG_TAG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(str2);
                        Log.d(access$500, stringBuilder.toString());
                        if (identityHandler != null) {
                            anonymousClass1 = /* anonymous class already generated */;
                        }
                    } catch (Throwable th) {
                        String access$5002 = IdentityManager.LOG_TAG;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str);
                        stringBuilder2.append(str2);
                        Log.d(access$5002, stringBuilder2.toString());
                        if (identityHandler != null) {
                            ThreadUtils.runOnUiThread(/* anonymous class already generated */);
                        }
                    }
                }
            });
            return;
        }
        throw new IllegalStateException("Federation is not enabled and does not support user id");
    }

    public void addSignInStateChangeListener(SignInStateChangeListener signInStateChangeListener) {
        synchronized (this.signInStateChangeListeners) {
            this.signInStateChangeListeners.add(signInStateChangeListener);
        }
    }

    public void removeSignInStateChangeListener(SignInStateChangeListener signInStateChangeListener) {
        synchronized (this.signInStateChangeListeners) {
            this.signInStateChangeListeners.remove(signInStateChangeListener);
        }
    }

    public SignInProviderResultAdapter getResultsAdapter() {
        return this.resultsAdapter;
    }

    public void signOut() {
        Log.d(LOG_TAG, "Signing out...");
        if (this.currentIdentityProvider != null) {
            this.executorService.submit(new Runnable() {
                public void run() {
                    IdentityManager.this.currentIdentityProvider.signOut();
                    IdentityManager identityManager = IdentityManager.this;
                    if (identityManager.shouldFederate) {
                        identityManager.credentialsProviderHolder.getUnderlyingProvider().clear();
                    }
                    IdentityManager.this.currentIdentityProvider = null;
                    synchronized (IdentityManager.this.signInStateChangeListeners) {
                        Iterator it = IdentityManager.this.signInStateChangeListeners.iterator();
                        while (it.hasNext()) {
                            ((SignInStateChangeListener) it.next()).onUserSignedOut();
                        }
                    }
                }
            });
        }
    }

    private void refreshCredentialWithLogins(Map<String, String> map) {
        CognitoCredentialsProvider access$300 = this.credentialsProviderHolder.getUnderlyingProvider();
        if (this.shouldFederate) {
            access$300.clear();
            access$300.withLogins(map);
            Log.d(LOG_TAG, "refresh credentials");
            access$300.refresh();
            map = this.awsKeyValueStore;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(access$300.getIdentityPoolId());
            stringBuilder.append(".");
            stringBuilder.append(EXPIRATION_KEY);
            map.put(stringBuilder.toString(), String.valueOf(System.currentTimeMillis() + 510000));
        }
    }

    public void setProviderResultsHandler(SignInProviderResultHandler signInProviderResultHandler) {
        if (signInProviderResultHandler != null) {
            this.resultsAdapter = new SignInProviderResultAdapter(signInProviderResultHandler);
            return;
        }
        throw new IllegalArgumentException("signInProviderResultHandler cannot be null.");
    }

    public void federateWithProvider(IdentityProvider identityProvider) {
        Log.d(LOG_TAG, "federate with provider: Populate loginsMap with token.");
        final Map hashMap = new HashMap();
        hashMap.put(identityProvider.getCognitoLoginKey(), identityProvider.getToken());
        this.currentIdentityProvider = identityProvider;
        this.executorService.submit(new Runnable() {
            public void run() {
                try {
                    if (IdentityManager.this.shouldFederate) {
                        IdentityManager.this.refreshCredentialWithLogins(hashMap);
                    }
                    IdentityManager.this.resultsAdapter.onCognitoSuccess();
                    synchronized (IdentityManager.this.signInStateChangeListeners) {
                        Iterator it = IdentityManager.this.signInStateChangeListeners.iterator();
                        while (it.hasNext()) {
                            ((SignInStateChangeListener) it.next()).onUserSignedIn();
                        }
                    }
                } catch (Exception e) {
                    IdentityManager.this.resultsAdapter.onCognitoError(e);
                }
            }
        });
    }

    public IdentityProvider getCurrentIdentityProvider() {
        return this.currentIdentityProvider;
    }

    public void addSignInProvider(Class<? extends SignInProvider> cls) {
        this.signInProviderClasses.add(cls);
    }

    public Collection<Class<? extends SignInProvider>> getSignInProviderClasses() {
        return this.signInProviderClasses;
    }

    public boolean isUserSignedIn() {
        Map logins = this.credentialsProviderHolder.getUnderlyingProvider().getLogins();
        if (logins != null) {
            if (logins.size() != 0) {
                return true;
            }
        }
        return false;
    }

    private void completeHandler(Activity activity, final StartupAuthResultHandler startupAuthResultHandler, final AuthException authException) {
        runAfterStartupAuthDelay(activity, new Runnable() {
            public void run() {
                startupAuthResultHandler.onComplete(new StartupAuthResult(IdentityManager.this, new StartupAuthErrorDetails(authException, null)));
            }
        });
    }

    private void runAfterStartupAuthDelay(final Activity activity, final Runnable runnable) {
        this.executorService.submit(new Runnable() {
            public void run() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                /*
                r2 = this;
                r0 = com.amazonaws.mobile.auth.core.IdentityManager.this;	 Catch:{ InterruptedException -> 0x000a }
                r0 = r0.startupAuthTimeoutLatch;	 Catch:{ InterruptedException -> 0x000a }
                r0.await();	 Catch:{ InterruptedException -> 0x000a }
                goto L_0x0013;
            L_0x000a:
                r0 = com.amazonaws.mobile.auth.core.IdentityManager.LOG_TAG;
                r1 = "Interrupted while waiting for startup auth minimum delay.";
                android.util.Log.d(r0, r1);
            L_0x0013:
                r0 = r3;
                r1 = r4;
                r0.runOnUiThread(r1);
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.auth.core.IdentityManager.5.run():void");
            }
        });
    }

    public void resumeSession(Activity activity, StartupAuthResultHandler startupAuthResultHandler, long j) {
        Log.d(LOG_TAG, "Resume Session called.");
        final Activity activity2 = activity;
        final StartupAuthResultHandler startupAuthResultHandler2 = startupAuthResultHandler;
        final long j2 = j;
        this.executorService.submit(new Runnable() {
            public void run() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                /*
                r5 = this;
                r0 = com.amazonaws.mobile.auth.core.IdentityManager.LOG_TAG;
                r1 = "Looking for a previously signed-in session.";
                android.util.Log.d(r0, r1);
                r0 = r3;
                r0 = r0.getApplicationContext();
                r0 = com.amazonaws.mobile.auth.core.signin.SignInManager.getInstance(r0);
                r1 = r0.getPreviouslySignedInProvider();
                if (r1 == 0) goto L_0x0040;
            L_0x0019:
                r2 = com.amazonaws.mobile.auth.core.IdentityManager.LOG_TAG;
                r3 = new java.lang.StringBuilder;
                r3.<init>();
                r4 = "Refreshing credentials with sign-in provider ";
                r3.append(r4);
                r4 = r1.getDisplayName();
                r3.append(r4);
                r3 = r3.toString();
                android.util.Log.d(r2, r3);
                r2 = r3;
                r3 = new com.amazonaws.mobile.auth.core.IdentityManager$6$1;
                r3.<init>();
                r0.refreshCredentialsWithProvider(r2, r1, r3);
                goto L_0x004a;
            L_0x0040:
                r0 = com.amazonaws.mobile.auth.core.IdentityManager.this;
                r1 = r3;
                r2 = r4;
                r3 = 0;
                r0.completeHandler(r1, r2, r3);
            L_0x004a:
                r0 = r5;
                r2 = 0;
                r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
                if (r4 <= 0) goto L_0x005f;
            L_0x0052:
                java.lang.Thread.sleep(r0);	 Catch:{ InterruptedException -> 0x0056 }
                goto L_0x005f;
            L_0x0056:
                r0 = com.amazonaws.mobile.auth.core.IdentityManager.LOG_TAG;
                r1 = "Interrupted while waiting for resume session timeout.";
                android.util.Log.i(r0, r1);
            L_0x005f:
                r0 = com.amazonaws.mobile.auth.core.IdentityManager.this;
                r0 = r0.startupAuthTimeoutLatch;
                r0.countDown();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.auth.core.IdentityManager.6.run():void");
            }
        });
    }

    public void resumeSession(Activity activity, StartupAuthResultHandler startupAuthResultHandler) {
        resumeSession(activity, startupAuthResultHandler, 0);
    }

    @Deprecated
    public void doStartupAuth(Activity activity, StartupAuthResultHandler startupAuthResultHandler) {
        resumeSession(activity, startupAuthResultHandler, 0);
    }

    @Deprecated
    public void doStartupAuth(Activity activity, StartupAuthResultHandler startupAuthResultHandler, long j) {
        resumeSession(activity, startupAuthResultHandler, j);
    }

    public void expireSignInTimeout() {
        this.startupAuthTimeoutLatch.countDown();
    }

    @Deprecated
    public void setUpToAuthenticate(Context context, SignInResultHandler signInResultHandler) {
        login(context, signInResultHandler);
    }

    public void login(Context context, SignInResultHandler signInResultHandler) {
        try {
            SignInManager.getInstance(context.getApplicationContext()).setResultHandler(signInResultHandler);
        } catch (Context context2) {
            Log.e(LOG_TAG, "Error in instantiating SignInManager. Check the context and completion handler.", context2);
        }
    }

    private void createCredentialsProvider(Context context, ClientConfiguration clientConfiguration) {
        Log.d(LOG_TAG, "Creating the Cognito Caching Credentials Provider with a refreshing Cognito Identity Provider.");
        if (this.shouldFederate) {
            JSONObject cognitoIdentityPoolConfig = getCognitoIdentityPoolConfig();
            try {
                String string = cognitoIdentityPoolConfig.getString("Region");
                String string2 = cognitoIdentityPoolConfig.getString("PoolId");
                Regions fromName = Regions.fromName(string);
                CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = new CognitoCachingCredentialsProvider(context, new AWSRefreshingCognitoIdentityProvider(null, string2, clientConfiguration, fromName), fromName, clientConfiguration);
                cognitoCachingCredentialsProvider.setPersistenceEnabled(this.isPersistenceEnabled);
                this.credentialsProviderHolder.setUnderlyingProvider(cognitoCachingCredentialsProvider);
            } catch (Context context2) {
                throw new IllegalArgumentException("Failed to read configuration for CognitoIdentity", context2);
            }
        }
    }

    private JSONObject getCognitoIdentityPoolConfig() throws IllegalArgumentException {
        try {
            return this.awsConfiguration.optJsonObject("CredentialsProvider").getJSONObject("CognitoIdentity").getJSONObject(this.awsConfiguration.getConfiguration());
        } catch (Throwable e) {
            throw new IllegalArgumentException("Cannot access Cognito IdentityPoolId from the awsconfiguration.json file.", e);
        }
    }
}
