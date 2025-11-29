package com.amazonaws.mobile.client;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.support.annotation.AnyThread;
import android.support.annotation.WorkerThread;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import com.amazonaws.AmazonClientException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.auth.AnonymousAWSCredentials;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobile.auth.core.IdentityManager;
import com.amazonaws.mobile.auth.core.IdentityProvider;
import com.amazonaws.mobile.auth.core.SignInStateChangeListener;
import com.amazonaws.mobile.auth.core.StartupAuthResultHandler;
import com.amazonaws.mobile.auth.core.signin.SignInManager;
import com.amazonaws.mobile.auth.core.signin.SignInProvider;
import com.amazonaws.mobile.auth.facebook.FacebookButton;
import com.amazonaws.mobile.auth.facebook.FacebookSignInProvider;
import com.amazonaws.mobile.auth.google.GoogleButton;
import com.amazonaws.mobile.auth.google.GoogleSignInProvider;
import com.amazonaws.mobile.auth.ui.AuthUIConfiguration;
import com.amazonaws.mobile.auth.ui.SignInUI;
import com.amazonaws.mobile.auth.userpools.CognitoUserPoolsSignInProvider;
import com.amazonaws.mobile.client.internal.InternalCallback;
import com.amazonaws.mobile.client.internal.ReturningRunnable;
import com.amazonaws.mobile.client.internal.oauth2.AuthorizeResponse;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Client;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Constants;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Tokens;
import com.amazonaws.mobile.client.results.ForgotPasswordResult;
import com.amazonaws.mobile.client.results.ForgotPasswordState;
import com.amazonaws.mobile.client.results.SignInResult;
import com.amazonaws.mobile.client.results.SignInState;
import com.amazonaws.mobile.client.results.SignUpResult;
import com.amazonaws.mobile.client.results.Tokens;
import com.amazonaws.mobile.client.results.UserCodeDeliveryDetails;
import com.amazonaws.mobile.config.AWSConfigurable;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.mobileconnectors.cognitoauth.Auth;
import com.amazonaws.mobileconnectors.cognitoauth.AuthUserSession;
import com.amazonaws.mobileconnectors.cognitoauth.handlers.AuthHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoDevice;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserAttributes;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserCodeDeliveryDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserPool;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserSession;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.AuthenticationDetails;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.CognitoIdentityProviderContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ForgotPasswordContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.MultiFactorAuthenticationContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.NewPasswordContinuation;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GetDetailsHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.UpdateAttributesHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoPinpointSharedContext;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.cognitoidentity.model.NotAuthorizedException;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProvider;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProviderClient;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutRequest;
import com.amazonaws.util.StringUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.picker.ImageSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class AWSMobileClient implements AWSCredentialsProvider {
    public static final String CHALLENGE_RESPONSE_NEW_PASSWORD_KEY = "NEW_PASSWORD";
    public static final String CHALLENGE_RESPONSE_USER_ATTRIBUTES_PREFIX_KEY = "userAttributes.";
    private static final String CUSTOM_ROLE_ARN_KEY = "customRoleArn";
    private static final String FACEBOOK = "FacebookSignIn";
    static final String FEDERATION_ENABLED_KEY = "isFederationEnabled";
    private static final String GOOGLE = "GoogleSignIn";
    private static final String GOOGLE_WEBAPP_CONFIG_KEY = "ClientId-WebApp";
    public static final String HOSTED_UI_KEY = "hostedUI";
    static final String IDENTITY_ID_KEY = "cognitoIdentityId";
    static final String PROVIDER_KEY = "provider";
    static final String SHARED_PREFERENCES_KEY = "com.amazonaws.mobile.client";
    static final String SIGN_IN_MODE = "signInMode";
    private static final String TAG = "AWSMobileClient";
    static final String TOKEN_KEY = "token";
    public static final String USER_AGENT = "AWSMobileClient";
    private static final String USER_POOLS = "CognitoUserPool";
    private static volatile AWSMobileClient singleton;
    AWSConfiguration awsConfiguration;
    private AWSCredentialsProvider awsCredentialsProvider;
    private AWSStartupHandler awsStartupHandler;
    private final LinkedHashMap<Class<? extends AWSConfigurable>, AWSConfigurable> clientMap;
    CognitoCachingCredentialsProvider cognitoIdentity;
    private Object federateWithCognitoIdentityLockObject;
    private Callback<ForgotPasswordResult> forgotPasswordCallback;
    private ForgotPasswordContinuation forgotPasswordContinuation;
    Auth hostedUI;
    private Object initLockObject;
    List<UserStateListener> listeners;
    CognitoUserSession mCognitoUserSession;
    Context mContext;
    DeviceOperations mDeviceOperations;
    Map<String, String> mFederatedLoginsMap;
    private boolean mIsLegacyMode;
    boolean mIsPersistenceEnabled = true;
    OAuth2Client mOAuth2Client;
    private volatile CountDownLatch mSignedOutWaitLatch;
    AWSMobileClientStore mStore;
    String mUserPoolPoolId;
    private Lock mWaitForSignInLock;
    AWSMobileClientCognitoIdentityProvider provider;
    private Object showSignInLockObject;
    private volatile CountDownLatch showSignInWaitLatch;
    private Callback<SignInResult> signInCallback;
    private ChallengeContinuation signInChallengeContinuation;
    private MultiFactorAuthenticationContinuation signInMfaContinuation;
    private SignInProviderConfig[] signInProviderConfig;
    private SignInState signInState;
    private CognitoUser signUpUser;
    private StartupAuthResultHandler startupAuthResultHandler;
    private UserStateDetails userStateDetails;
    CognitoUserPool userpool;
    AmazonCognitoIdentityProvider userpoolLL;
    String userpoolsLoginKey;

    /* access modifiers changed from: package-private */
    public enum SignInMode {
        SIGN_IN("0"),
        FEDERATED_SIGN_IN("1"),
        HOSTED_UI("2"),
        OAUTH2("3"),
        UNKNOWN(ImageSet.ID_ALL_MEDIA);
        
        String encode;

        private SignInMode(String str) {
            this.encode = str;
        }

        public String toString() {
            return this.encode;
        }

        static SignInMode fromString(String str) {
            if ("0".equals(str)) {
                return SIGN_IN;
            }
            if ("1".equals(str)) {
                return FEDERATED_SIGN_IN;
            }
            if ("2".equals(str)) {
                return HOSTED_UI;
            }
            if ("3".equals(str)) {
                return OAUTH2;
            }
            return UNKNOWN;
        }
    }

    private AWSMobileClient() {
        if (singleton == null) {
            this.clientMap = new LinkedHashMap<>();
            this.userpoolsLoginKey = "";
            this.mWaitForSignInLock = new ReentrantLock();
            this.mFederatedLoginsMap = new HashMap();
            this.listeners = new ArrayList();
            this.showSignInLockObject = new Object();
            this.federateWithCognitoIdentityLockObject = new Object();
            this.showSignInWaitLatch = new CountDownLatch(1);
            this.initLockObject = new Object();
            return;
        }
        throw new AssertionError();
    }

    public static synchronized AWSMobileClient getInstance() {
        AWSMobileClient aWSMobileClient;
        synchronized (AWSMobileClient.class) {
            if (singleton == null) {
                singleton = new AWSMobileClient();
            }
            aWSMobileClient = singleton;
        }
        return aWSMobileClient;
    }

    public AWSConfiguration getConfiguration() {
        return this.awsConfiguration;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        if (isLegacyMode()) {
            return IdentityManager.getDefaultIdentityManager().getCredentialsProvider().getCredentials();
        }
        if (this.cognitoIdentity != null) {
            try {
                if (waitForSignIn()) {
                    Log.d(TAG, "getCredentials: Validated user is signed-in");
                }
                AWSSessionCredentials credentials = this.cognitoIdentity.getCredentials();
                this.mStore.set(IDENTITY_ID_KEY, this.cognitoIdentity.getIdentityId());
                return credentials;
            } catch (NotAuthorizedException e) {
                Log.w(TAG, "getCredentials: Failed to getCredentials from Cognito Identity", e);
                throw new AmazonClientException("Failed to get credentials from Cognito Identity", e);
            } catch (Exception e2) {
                throw new AmazonClientException("Failed to get credentials from Cognito Identity", e2);
            }
        } else {
            throw new AmazonClientException("Cognito Identity not configured");
        }
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    public void refresh() {
        if (isLegacyMode()) {
            IdentityManager.getDefaultIdentityManager().getCredentialsProvider().refresh();
            return;
        }
        CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = this.cognitoIdentity;
        if (cognitoCachingCredentialsProvider != null) {
            cognitoCachingCredentialsProvider.refresh();
            this.mStore.set(IDENTITY_ID_KEY, this.cognitoIdentity.getIdentityId());
            return;
        }
        throw new AmazonClientException("Cognito Identity not configured");
    }

    @WorkerThread
    public AWSCredentials getAWSCredentials() throws Exception {
        return _getAWSCredentials().await();
    }

    @AnyThread
    public void getAWSCredentials(Callback<AWSCredentials> callback) {
        _getAWSCredentials().async(callback);
    }

    private ReturningRunnable<AWSCredentials> _getAWSCredentials() {
        return new ReturningRunnable<AWSCredentials>() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass1 */

            @Override // com.amazonaws.mobile.client.internal.ReturningRunnable
            public AWSCredentials run() {
                return AWSMobileClient.this.getCredentials();
            }
        };
    }

    @AnyThread
    public String getIdentityId() {
        if (isLegacyMode()) {
            return IdentityManager.getDefaultIdentityManager().getCachedUserID();
        }
        CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = this.cognitoIdentity;
        if (cognitoCachingCredentialsProvider != null) {
            String cachedIdentityId = cognitoCachingCredentialsProvider.getCachedIdentityId();
            return cachedIdentityId == null ? this.mStore.get(IDENTITY_ID_KEY) : cachedIdentityId;
        }
        throw new RuntimeException("Cognito Identity not configured");
    }

    /* access modifiers changed from: package-private */
    public boolean isLegacyMode() {
        return this.mIsLegacyMode;
    }

    @AnyThread
    public void initialize(Context context, Callback<UserStateDetails> callback) {
        Context applicationContext = context.getApplicationContext();
        initialize(applicationContext, new AWSConfiguration(applicationContext), callback);
    }

    @AnyThread
    public void initialize(Context context, AWSConfiguration aWSConfiguration, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_initialize(context, aWSConfiguration, internalCallback));
    }

    /* access modifiers changed from: package-private */
    public CountDownLatch getSignInUILatch() {
        return this.showSignInWaitLatch;
    }

    /* access modifiers changed from: protected */
    public Runnable _initialize(final Context context, final AWSConfiguration aWSConfiguration, final Callback<UserStateDetails> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass2 */

            public void run() {
                synchronized (AWSMobileClient.this.initLockObject) {
                    if (AWSMobileClient.this.awsConfiguration != null) {
                        callback.onResult(AWSMobileClient.this.getUserStateDetails(true));
                        return;
                    }
                    AWSMobileClient.this.mIsPersistenceEnabled = true;
                    try {
                        if (aWSConfiguration.optJsonObject("Auth") != null && aWSConfiguration.optJsonObject("Auth").has("Persistence")) {
                            AWSMobileClient.this.mIsPersistenceEnabled = aWSConfiguration.optJsonObject("Auth").getBoolean("Persistence");
                        }
                        AWSMobileClient.this.mContext = context.getApplicationContext();
                        AWSMobileClient.this.mStore = new AWSMobileClientStore(AWSMobileClient.this);
                        final IdentityManager identityManager = new IdentityManager(AWSMobileClient.this.mContext);
                        identityManager.enableFederation(false);
                        identityManager.setConfiguration(aWSConfiguration);
                        identityManager.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                        IdentityManager.setDefaultIdentityManager(identityManager);
                        identityManager.addSignInStateChangeListener(new SignInStateChangeListener() {
                            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass2.AnonymousClass1 */

                            @Override // com.amazonaws.mobile.auth.core.SignInStateChangeListener
                            public void onUserSignedIn() {
                                Log.d(AWSMobileClient.TAG, "onUserSignedIn: Updating user state from drop-in UI");
                                AWSMobileClient.this.signInState = SignInState.DONE;
                                IdentityProvider currentIdentityProvider = identityManager.getCurrentIdentityProvider();
                                String token = currentIdentityProvider.getToken();
                                AWSMobileClient.this.federatedSignInWithoutAssigningState(currentIdentityProvider.getCognitoLoginKey(), token, new Callback<UserStateDetails>() {
                                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass2.AnonymousClass1.AnonymousClass1 */

                                    public void onResult(UserStateDetails userStateDetails) {
                                        Log.d(AWSMobileClient.TAG, "onResult: showSignIn federated");
                                        AWSMobileClient.this.setUserState(AWSMobileClient.this.getUserStateDetails(false));
                                        AWSMobileClient.this.getSignInUILatch().countDown();
                                    }

                                    @Override // com.amazonaws.mobile.client.Callback
                                    public void onError(Exception exc) {
                                        Log.w(AWSMobileClient.TAG, "onError: User sign-in had errors from drop-in UI", exc);
                                        AWSMobileClient.this.setUserState(AWSMobileClient.this.getUserStateDetails(false));
                                        AWSMobileClient.this.getSignInUILatch().countDown();
                                    }
                                });
                            }

                            @Override // com.amazonaws.mobile.auth.core.SignInStateChangeListener
                            public void onUserSignedOut() {
                                Log.d(AWSMobileClient.TAG, "onUserSignedOut: Updating user state from drop-in UI");
                                AWSMobileClient.this.setUserState(AWSMobileClient.this.getUserStateDetails(false));
                                AWSMobileClient.this.showSignInWaitLatch.countDown();
                            }
                        });
                        if (!(aWSConfiguration.optJsonObject("CredentialsProvider") == null || aWSConfiguration.optJsonObject("CredentialsProvider").optJSONObject("CognitoIdentity") == null)) {
                            try {
                                JSONObject jSONObject = aWSConfiguration.optJsonObject("CredentialsProvider").getJSONObject("CognitoIdentity").getJSONObject(aWSConfiguration.getConfiguration());
                                String string = jSONObject.getString("PoolId");
                                String string2 = jSONObject.getString("Region");
                                ClientConfiguration clientConfiguration = new ClientConfiguration();
                                clientConfiguration.setUserAgent("AWSMobileClient " + aWSConfiguration.getUserAgent());
                                AmazonCognitoIdentityClient amazonCognitoIdentityClient = new AmazonCognitoIdentityClient(new AnonymousAWSCredentials());
                                amazonCognitoIdentityClient.setRegion(Region.getRegion(string2));
                                AWSMobileClient.this.provider = new AWSMobileClientCognitoIdentityProvider((String) null, string, amazonCognitoIdentityClient);
                                AWSMobileClient.this.cognitoIdentity = new CognitoCachingCredentialsProvider(AWSMobileClient.this.mContext, AWSMobileClient.this.provider, Regions.fromName(string2));
                                AWSMobileClient.this.cognitoIdentity.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                            } catch (Exception e) {
                                callback.onError(new RuntimeException("Failed to initialize Cognito Identity; please check your awsconfiguration.json", e));
                                return;
                            }
                        }
                        JSONObject optJsonObject = aWSConfiguration.optJsonObject(AWSMobileClient.USER_POOLS);
                        if (optJsonObject != null) {
                            try {
                                AWSMobileClient.this.mUserPoolPoolId = optJsonObject.getString("PoolId");
                                String string3 = optJsonObject.getString("AppClientId");
                                String optString = optJsonObject.optString("AppClientSecret");
                                String pinpointEndpoint = CognitoPinpointSharedContext.getPinpointEndpoint(context, optJsonObject.optString("PinpointAppId"));
                                ClientConfiguration clientConfiguration2 = new ClientConfiguration();
                                clientConfiguration2.setUserAgent("AWSMobileClient " + aWSConfiguration.getUserAgent());
                                AWSMobileClient.this.userpoolLL = new AmazonCognitoIdentityProviderClient(new AnonymousAWSCredentials(), clientConfiguration2);
                                AWSMobileClient.this.userpoolLL.setRegion(Region.getRegion(Regions.fromName(optJsonObject.getString("Region"))));
                                AWSMobileClient.this.userpoolsLoginKey = String.format("cognito-idp.%s.amazonaws.com/%s", optJsonObject.getString("Region"), optJsonObject.getString("PoolId"));
                                AWSMobileClient.this.userpool = new CognitoUserPool(AWSMobileClient.this.mContext, AWSMobileClient.this.mUserPoolPoolId, string3, optString, AWSMobileClient.this.userpoolLL, pinpointEndpoint);
                                AWSMobileClient.this.userpool.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                                AWSMobileClient.this.mDeviceOperations = new DeviceOperations(AWSMobileClient.this, AWSMobileClient.this.userpoolLL);
                            } catch (Exception e2) {
                                callback.onError(new RuntimeException("Failed to initialize Cognito Userpool; please check your awsconfiguration.json", e2));
                                return;
                            }
                        }
                        JSONObject hostedUIJSON = AWSMobileClient.this.getHostedUIJSON(aWSConfiguration);
                        if (hostedUIJSON != null) {
                            try {
                                if (hostedUIJSON.has("TokenURI")) {
                                    Log.d(AWSMobileClient.TAG, "initialize: OAuth2 client detected");
                                    AWSMobileClient.this.mOAuth2Client = new OAuth2Client(AWSMobileClient.this.mContext, AWSMobileClient.this);
                                    AWSMobileClient.this.mOAuth2Client.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                                } else {
                                    AWSMobileClient.this._initializeHostedUI(hostedUIJSON);
                                }
                            } catch (Exception e3) {
                                callback.onError(new RuntimeException("Failed to initialize OAuth, please check your awsconfiguration.json", e3));
                            }
                        }
                        if (AWSMobileClient.this.cognitoIdentity == null && AWSMobileClient.this.userpool == null) {
                            callback.onError(new RuntimeException("Neither Cognito Identity or Cognito UserPool was used. At least one must be present to use AWSMobileClient."));
                            return;
                        }
                        AWSMobileClient.this.awsConfiguration = aWSConfiguration;
                        UserStateDetails userStateDetails = AWSMobileClient.this.getUserStateDetails(true);
                        callback.onResult(userStateDetails);
                        AWSMobileClient.this.setUserState(userStateDetails);
                    } catch (Exception e4) {
                        callback.onError(new RuntimeException("Failed to initialize AWSMobileClient; please check your awsconfiguration.json", e4));
                    }
                }
            }
        };
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void _initializeHostedUI(JSONObject jSONObject) throws JSONException {
        Log.d(TAG, "initialize: Cognito HostedUI client detected");
        JSONArray jSONArray = jSONObject.getJSONArray("Scopes");
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.getString(i));
        }
        if (this.mUserPoolPoolId != null) {
            this.hostedUI = getHostedUI(jSONObject).setPersistenceEnabled(this.mIsPersistenceEnabled).setAuthHandler(new AuthHandler() {
                /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass3 */

                public void onFailure(Exception exc) {
                }

                public void onSignout() {
                }

                public void onSuccess(AuthUserSession authUserSession) {
                }
            }).build();
            return;
        }
        throw new IllegalStateException("User pool Id must be available through user pool setting");
    }

    /* access modifiers changed from: package-private */
    public JSONObject getHostedUIJSONFromJSON() {
        return getHostedUIJSONFromJSON(this.awsConfiguration);
    }

    /* access modifiers changed from: package-private */
    public JSONObject getHostedUIJSONFromJSON(AWSConfiguration aWSConfiguration) {
        JSONObject optJsonObject = aWSConfiguration.optJsonObject("Auth");
        if (optJsonObject == null || !optJsonObject.has("OAuth")) {
            return null;
        }
        try {
            return optJsonObject.getJSONObject("OAuth");
        } catch (Exception e) {
            Log.w(TAG, "getHostedUIJSONFromJSON: Failed to read config", e);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public JSONObject getHostedUIJSON() {
        return getHostedUIJSON(this.awsConfiguration);
    }

    /* access modifiers changed from: package-private */
    public JSONObject getHostedUIJSON(AWSConfiguration aWSConfiguration) {
        JSONObject jSONObject;
        try {
            JSONObject hostedUIJSONFromJSON = getHostedUIJSONFromJSON(aWSConfiguration);
            if (hostedUIJSONFromJSON == null) {
                return null;
            }
            try {
                jSONObject = new JSONObject(this.mStore.get(HOSTED_UI_KEY));
            } catch (Exception e) {
                Log.w(TAG, "Failed to parse HostedUI settings from store. Defaulting to awsconfiguration.json", e);
                jSONObject = null;
            }
            if (jSONObject != null || hostedUIJSONFromJSON == null) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(hostedUIJSONFromJSON.toString());
            this.mStore.set(HOSTED_UI_KEY, jSONObject2.toString());
            return jSONObject2;
        } catch (Exception e2) {
            Log.d(TAG, "getHostedUIJSON: Failed to read config", e2);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public Auth.Builder getHostedUI(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("Scopes");
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.getString(i));
        }
        return new Auth.Builder().setApplicationContext(this.mContext).setUserPoolId(this.mUserPoolPoolId).setAppClientId(jSONObject.getString("AppClientId")).setAppClientSecret(jSONObject.optString("AppClientSecret", null)).setAppCognitoWebDomain(jSONObject.getString("WebDomain")).setSignInRedirect(jSONObject.getString("SignInRedirectURI")).setSignOutRedirect(jSONObject.getString("SignOutRedirectURI")).setScopes(hashSet).setAdvancedSecurityDataCollection(false).setIdentityProvider(jSONObject.optString("IdentityProvider")).setIdpIdentifier(jSONObject.optString("IdpIdentifier"));
    }

    @AnyThread
    public DeviceOperations getDeviceOperations() {
        DeviceOperations deviceOperations = this.mDeviceOperations;
        if (deviceOperations != null) {
            return deviceOperations;
        }
        throw new AmazonClientException("Please check if userpools is configured.");
    }

    @AnyThread
    public void releaseSignInWait() {
        if (this.mSignedOutWaitLatch != null) {
            this.mSignedOutWaitLatch.countDown();
        }
    }

    /* access modifiers changed from: protected */
    public void setUserState(final UserStateDetails userStateDetails2) {
        boolean z = !userStateDetails2.equals(this.userStateDetails);
        this.userStateDetails = userStateDetails2;
        if (z) {
            synchronized (this.listeners) {
                for (final UserStateListener userStateListener : this.listeners) {
                    new Thread(new Runnable() {
                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass4 */

                        public void run() {
                            userStateListener.onUserStateChanged(userStateDetails2);
                        }
                    }).start();
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean isNetworkAvailable(Context context) {
        try {
            Class.forName("android.support.v4.content.ContextCompat");
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                return false;
            }
        } catch (ClassNotFoundException e) {
            Log.w(TAG, "Could not check if ACCESS_NETWORK_STATE permission is available.", e);
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            Log.w(TAG, "Could not access network state", e2);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isUserpoolsSignedIn() {
        return this.userpoolsLoginKey.equals(this.mStore.get(PROVIDER_KEY));
    }

    @AnyThread
    public String getUsername() {
        try {
            if (this.userpoolsLoginKey.equals(this.mStore.get(PROVIDER_KEY))) {
                return this.userpool.getCurrentUser().getUserId();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @WorkerThread
    public UserStateDetails currentUserState() {
        try {
            return _currentUserState().await();
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve user state.", e);
        }
    }

    @AnyThread
    public void currentUserState(Callback<UserStateDetails> callback) {
        _currentUserState().async(callback);
    }

    /* access modifiers changed from: package-private */
    public ReturningRunnable<UserStateDetails> _currentUserState() {
        return new ReturningRunnable<UserStateDetails>() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass5 */

            @Override // com.amazonaws.mobile.client.internal.ReturningRunnable
            public UserStateDetails run() throws Exception {
                return AWSMobileClient.this.getUserStateDetails(false);
            }
        };
    }

    @AnyThread
    public void addUserStateListener(UserStateListener userStateListener) {
        synchronized (this.listeners) {
            this.listeners.add(userStateListener);
        }
    }

    @AnyThread
    public boolean removeUserStateListener(UserStateListener userStateListener) {
        synchronized (this.listeners) {
            int indexOf = this.listeners.indexOf(userStateListener);
            if (indexOf == -1) {
                return false;
            }
            this.listeners.remove(indexOf);
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public String getLoginKey() {
        return this.userpoolsLoginKey;
    }

    @AnyThread
    public boolean isSignedIn() {
        int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$UserState[getUserStateDetails(true).getUserState().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4 || i == 5) {
            return false;
        }
        throw new IllegalStateException("Unknown user state, please report this exception");
    }

    /* access modifiers changed from: protected */
    public boolean waitForSignIn() {
        try {
            this.mWaitForSignInLock.lock();
            this.mSignedOutWaitLatch = new CountDownLatch(1);
            boolean z = false;
            UserStateDetails userStateDetails2 = getUserStateDetails(false);
            String str = TAG;
            Log.d(str, "waitForSignIn: userState:" + userStateDetails2.getUserState());
            int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$UserState[userStateDetails2.getUserState().ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    if (userStateDetails2.getException() == null || isSignedOutRelatedException(userStateDetails2.getException())) {
                        setUserState(userStateDetails2);
                        this.mSignedOutWaitLatch.await();
                        z = getUserStateDetails(false).getUserState().equals(UserState.SIGNED_IN);
                    } else {
                        throw userStateDetails2.getException();
                    }
                } else if (i == 4 || i == 5) {
                    setUserState(userStateDetails2);
                } else {
                    this.mWaitForSignInLock.unlock();
                    return false;
                }
                this.mWaitForSignInLock.unlock();
                return z;
            }
            setUserState(userStateDetails2);
            this.mWaitForSignInLock.unlock();
            return true;
        } catch (Exception e) {
            throw new AmazonClientException("Operation requires a signed-in state", e);
        } catch (Throwable th) {
            this.mWaitForSignInLock.unlock();
            throw th;
        }
    }

    /* access modifiers changed from: package-private */
    public Map<String, String> getSignInDetailsMap() {
        return this.mStore.get(PROVIDER_KEY, TOKEN_KEY);
    }

    /* access modifiers changed from: package-private */
    public String _getCachedIdentityId() {
        return this.mStore.get(IDENTITY_ID_KEY);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0109 A[Catch:{ all -> 0x0101 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x010c A[Catch:{ all -> 0x0101 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0119  */
    public UserStateDetails getUserStateDetails(boolean z) {
        Tokens tokens;
        Exception e;
        UserStateDetails userStateDetails2;
        Map<String, String> signInDetailsMap = getSignInDetailsMap();
        String str = signInDetailsMap.get(PROVIDER_KEY);
        String str2 = signInDetailsMap.get(TOKEN_KEY);
        String _getCachedIdentityId = _getCachedIdentityId();
        boolean isFederationEnabled = isFederationEnabled();
        Log.d(TAG, "Inspecting user state details");
        boolean z2 = (str == null || str2 == null) ? false : true;
        if (z || !isNetworkAvailable(this.mContext)) {
            if (z2) {
                return new UserStateDetails(UserState.SIGNED_IN, signInDetailsMap);
            }
            if (_getCachedIdentityId != null) {
                return new UserStateDetails(UserState.GUEST, signInDetailsMap);
            }
            return new UserStateDetails(UserState.SIGNED_OUT, null);
        } else if (z2 && !this.userpoolsLoginKey.equals(str)) {
            if (isFederationEnabled) {
                try {
                    SignInProvider previouslySignedInProvider = SignInManager.getInstance(this.mContext).getPreviouslySignedInProvider();
                    if (previouslySignedInProvider != null && str.equals(previouslySignedInProvider.getCognitoLoginKey())) {
                        str2 = previouslySignedInProvider.getToken();
                        Log.i(TAG, "Token was refreshed using drop-in UI internal mechanism");
                    }
                    if (str2 == null) {
                        Log.i(TAG, "Token used for federation has become null");
                        return new UserStateDetails(UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID, signInDetailsMap);
                    } else if (hasFederatedToken(str, str2)) {
                        Log.d(TAG, "getUserStateDetails: token already federated just fetch credentials");
                        if (this.cognitoIdentity != null) {
                            this.cognitoIdentity.getCredentials();
                        }
                    } else {
                        federateWithCognitoIdentity(str, str2);
                    }
                } catch (Exception e2) {
                    Log.w(TAG, "Failed to federate the tokens.", e2);
                    UserState userState = UserState.SIGNED_IN;
                    if (isSignedOutRelatedException(e2)) {
                        userState = UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID;
                    }
                    UserStateDetails userStateDetails3 = new UserStateDetails(userState, signInDetailsMap);
                    userStateDetails3.setException(e2);
                    return userStateDetails3;
                }
            }
            return new UserStateDetails(UserState.SIGNED_IN, signInDetailsMap);
        } else if (z2 && this.userpool != null) {
            try {
                tokens = getTokens(false);
                try {
                    String tokenString = tokens.getIdToken().getTokenString();
                    signInDetailsMap.put(TOKEN_KEY, tokenString);
                    if (isFederationEnabled) {
                        if (hasFederatedToken(str, tokenString)) {
                            try {
                                if (this.cognitoIdentity != null) {
                                    this.cognitoIdentity.getCredentials();
                                }
                            } catch (Exception e3) {
                                Log.w(TAG, "Failed to get or refresh credentials from Cognito Identity", e3);
                            }
                        } else if (this.cognitoIdentity != null) {
                            federateWithCognitoIdentity(str, tokenString);
                        }
                    }
                    UserState userState2 = UserState.SIGNED_IN;
                    if (isSignedOutRelatedException(null)) {
                        userState2 = UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
                    }
                    userStateDetails2 = new UserStateDetails(userState2, signInDetailsMap);
                    userStateDetails2.setException(null);
                    return userStateDetails2;
                } catch (Exception e4) {
                    e = e4;
                    try {
                        Log.w(TAG, tokens != null ? "Tokens are invalid, please sign-in again." : "Failed to federate the tokens", e);
                        UserState userState3 = UserState.SIGNED_IN;
                        if (isSignedOutRelatedException(e)) {
                            userState3 = UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
                        }
                        UserStateDetails userStateDetails4 = new UserStateDetails(userState3, signInDetailsMap);
                        userStateDetails4.setException(e);
                        return userStateDetails4;
                    } catch (Throwable unused) {
                        UserState userState4 = UserState.SIGNED_IN;
                        if (isSignedOutRelatedException(null)) {
                            userState4 = UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
                        }
                        userStateDetails2 = new UserStateDetails(userState4, signInDetailsMap);
                    }
                }
            } catch (Exception e5) {
                e = e5;
                tokens = null;
                Log.w(TAG, tokens != null ? "Tokens are invalid, please sign-in again." : "Failed to federate the tokens", e);
                UserState userState32 = UserState.SIGNED_IN;
                if (isSignedOutRelatedException(e)) {
                }
                UserStateDetails userStateDetails42 = new UserStateDetails(userState32, signInDetailsMap);
                userStateDetails42.setException(e);
                return userStateDetails42;
            }
        } else if (this.cognitoIdentity == null) {
            return new UserStateDetails(UserState.SIGNED_OUT, signInDetailsMap);
        } else {
            if (_getCachedIdentityId != null) {
                return new UserStateDetails(UserState.GUEST, signInDetailsMap);
            }
            return new UserStateDetails(UserState.SIGNED_OUT, null);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isSignedOutRelatedException(Exception exc) {
        if (exc == null) {
            return false;
        }
        if (exc instanceof NotAuthorizedException) {
            return true;
        }
        return "No cached session.".equals(exc.getMessage()) && exc.getCause() == null;
    }

    /* access modifiers changed from: package-private */
    public boolean isFederationEnabled() {
        String str = this.mStore.get(FEDERATION_ENABLED_KEY);
        if (str != null) {
            return str.equals("true");
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public SignInMode getSignInMode() {
        return SignInMode.fromString(this.mStore.get(SIGN_IN_MODE));
    }

    private boolean hasFederatedToken(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        boolean equals = str2.equals(this.mFederatedLoginsMap.get(str));
        String str3 = TAG;
        Log.d(str3, "hasFederatedToken: " + equals + " provider: " + str);
        return equals;
    }

    @AnyThread
    public void signIn(String str, String str2, Map<String, String> map, Callback<SignInResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_signIn(str, str2, map, internalCallback));
    }

    @WorkerThread
    public SignInResult signIn(String str, String str2, Map<String, String> map) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_signIn(str, str2, map, internalCallback));
    }

    private Runnable _signIn(final String str, final String str2, final Map<String, String> map, final Callback<SignInResult> callback) {
        this.signInCallback = callback;
        this.signInState = null;
        this.mStore.set(SIGN_IN_MODE, SignInMode.SIGN_IN.toString());
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass6 */

            public void run() {
                try {
                    AWSMobileClient.this.userpool.getUser(str).getSession(new AuthenticationHandler() {
                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass6.AnonymousClass1 */

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        public void onSuccess(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice) {
                            UserStateDetails userStateDetails;
                            AWSMobileClient aWSMobileClient;
                            try {
                                AWSMobileClient.this.mCognitoUserSession = cognitoUserSession;
                                AWSMobileClient.this.signInState = SignInState.DONE;
                            } catch (Exception e) {
                                AWSMobileClient.this.signInCallback.onError(e);
                                AWSMobileClient.this.signInCallback = null;
                            }
                            try {
                                if (AWSMobileClient.this.isFederationEnabled()) {
                                    AWSMobileClient.this.federatedSignInWithoutAssigningState(AWSMobileClient.this.userpoolsLoginKey, AWSMobileClient.this.mCognitoUserSession.getIdToken().getJWTToken());
                                }
                                AWSMobileClient.this.releaseSignInWait();
                                aWSMobileClient = AWSMobileClient.this;
                                userStateDetails = new UserStateDetails(UserState.SIGNED_IN, AWSMobileClient.this.getSignInDetailsMap());
                            } catch (Exception e2) {
                                Log.w(AWSMobileClient.TAG, "Failed to federate tokens during sign-in", e2);
                                aWSMobileClient = AWSMobileClient.this;
                                userStateDetails = new UserStateDetails(UserState.SIGNED_IN, AWSMobileClient.this.getSignInDetailsMap());
                            } catch (Throwable th) {
                                AWSMobileClient.this.setUserState(new UserStateDetails(UserState.SIGNED_IN, AWSMobileClient.this.getSignInDetailsMap()));
                                throw th;
                            }
                            aWSMobileClient.setUserState(userStateDetails);
                            AWSMobileClient.this.signInCallback.onResult(SignInResult.DONE);
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        public void getAuthenticationDetails(AuthenticationContinuation authenticationContinuation, String str) {
                            Log.d(AWSMobileClient.TAG, "Sending password.");
                            try {
                                if (AWSMobileClient.this.awsConfiguration.optJsonObject("Auth") == null || !AWSMobileClient.this.awsConfiguration.optJsonObject("Auth").has("authenticationFlowType") || !AWSMobileClient.this.awsConfiguration.optJsonObject("Auth").getString("authenticationFlowType").equals(CognitoServiceConstants.AUTH_TYPE_INIT_CUSTOM_AUTH)) {
                                    authenticationContinuation.setAuthenticationDetails(new AuthenticationDetails(str, str2, map));
                                } else {
                                    authenticationContinuation.setAuthenticationDetails(new AuthenticationDetails(str, str2, new HashMap(), map));
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            authenticationContinuation.continueTask();
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        public void getMFACode(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                            AWSMobileClient.this.signInMfaContinuation = multiFactorAuthenticationContinuation;
                            CognitoUserCodeDeliveryDetails parameters = multiFactorAuthenticationContinuation.getParameters();
                            AWSMobileClient.this.signInState = SignInState.SMS_MFA;
                            AWSMobileClient.this.signInCallback.onResult(new SignInResult(SignInState.SMS_MFA, new UserCodeDeliveryDetails(parameters.getDestination(), parameters.getDeliveryMedium(), parameters.getAttributeName())));
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        public void authenticationChallenge(ChallengeContinuation challengeContinuation) {
                            try {
                                AWSMobileClient.this.signInState = SignInState.valueOf(challengeContinuation.getChallengeName());
                                AWSMobileClient.this.signInChallengeContinuation = challengeContinuation;
                                AWSMobileClient.this.signInCallback.onResult(new SignInResult(AWSMobileClient.this.signInState, challengeContinuation.getParameters()));
                            } catch (IllegalArgumentException e) {
                                AWSMobileClient.this.signInCallback.onError(e);
                            }
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        public void onFailure(Exception exc) {
                            AWSMobileClient.this.signInCallback.onError(exc);
                        }
                    });
                } catch (Exception e) {
                    callback.onError(e);
                }
            }
        };
    }

    @AnyThread
    public void confirmSignIn(String str, Callback<SignInResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmSignIn(str, internalCallback));
    }

    @WorkerThread
    public SignInResult confirmSignIn(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_confirmSignIn(str, internalCallback));
    }

    private Runnable _confirmSignIn(final String str, final Callback<SignInResult> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass7 */

            public void run() {
                CognitoIdentityProviderContinuation cognitoIdentityProviderContinuation;
                if (AWSMobileClient.this.signInState == null) {
                    callback.onError(new IllegalStateException("Cannot call confirmSignIn(String, Callback) without initiating sign-in. This call is used for SMS_MFA and NEW_PASSWORD_REQUIRED sign-in state."));
                    return;
                }
                int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$results$SignInState[AWSMobileClient.this.signInState.ordinal()];
                if (i == 1) {
                    AWSMobileClient.this.signInMfaContinuation.setMfaCode(str);
                    cognitoIdentityProviderContinuation = AWSMobileClient.this.signInMfaContinuation;
                    AWSMobileClient.this.signInCallback = new InternalCallback(callback);
                } else if (i == 2) {
                    ((NewPasswordContinuation) AWSMobileClient.this.signInChallengeContinuation).setPassword(str);
                    cognitoIdentityProviderContinuation = AWSMobileClient.this.signInChallengeContinuation;
                    AWSMobileClient.this.signInCallback = new InternalCallback(callback);
                } else if (i != 3) {
                    callback.onError(new IllegalStateException("confirmSignIn called on unsupported operation, please file a feature request"));
                    return;
                } else {
                    callback.onError(new IllegalStateException("confirmSignIn called after signIn has succeeded"));
                    return;
                }
                if (cognitoIdentityProviderContinuation != null) {
                    cognitoIdentityProviderContinuation.continueTask();
                }
            }
        };
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$27  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass27 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$UserState = new int[UserState.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$results$SignInState = new int[SignInState.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|1|2|3|5|6|7|(2:9|10)|11|13|14|15|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0048 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0052 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0066 */
        static {
            try {
                $SwitchMap$com$amazonaws$mobile$client$results$SignInState[SignInState.SMS_MFA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazonaws$mobile$client$results$SignInState[SignInState.NEW_PASSWORD_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazonaws$mobile$client$results$SignInState[SignInState.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazonaws$mobile$client$results$SignInState[SignInState.CUSTOM_CHALLENGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $SwitchMap$com$amazonaws$mobile$client$UserState[UserState.SIGNED_IN.ordinal()] = 1;
            $SwitchMap$com$amazonaws$mobile$client$UserState[UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID.ordinal()] = 2;
            $SwitchMap$com$amazonaws$mobile$client$UserState[UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID.ordinal()] = 3;
            $SwitchMap$com$amazonaws$mobile$client$UserState[UserState.GUEST.ordinal()] = 4;
            $SwitchMap$com$amazonaws$mobile$client$UserState[UserState.SIGNED_OUT.ordinal()] = 5;
        }
    }

    @AnyThread
    public void confirmSignIn(Map<String, String> map, Map<String, String> map2, Callback<SignInResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmSignIn(map, internalCallback, map2));
    }

    @WorkerThread
    public SignInResult confirmSignIn(Map<String, String> map, Map<String, String> map2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_confirmSignIn(map, internalCallback, map2));
    }

    @AnyThread
    public void confirmSignIn(Map<String, String> map, Callback<SignInResult> callback) {
        confirmSignIn(map, null, callback);
    }

    @WorkerThread
    public SignInResult confirmSignIn(Map<String, String> map) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_confirmSignIn(map, internalCallback, null));
    }

    private Runnable _confirmSignIn(final Map<String, String> map, final Callback<SignInResult> callback, final Map<String, String> map2) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass8 */

            /* JADX WARNING: Removed duplicated region for block: B:24:0x00ab  */
            /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
            public void run() {
                ChallengeContinuation challengeContinuation;
                if (AWSMobileClient.this.signInState == null) {
                    callback.onError(new IllegalStateException("Cannot call confirmSignIn(Map<String, String>, Callback) without initiating sign-in. This call is used for CUSTOM_CHALLENGE sign-in state."));
                    return;
                }
                int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$results$SignInState[AWSMobileClient.this.signInState.ordinal()];
                if (i == 1) {
                    callback.onError(new IllegalStateException("Please use confirmSignIn(String, Callback) for SMS_MFA challenges"));
                } else if (i != 2) {
                    if (i == 3) {
                        challengeContinuation = null;
                        callback.onError(new IllegalStateException("confirmSignIn called after signIn has succeeded"));
                        if (challengeContinuation == null) {
                            challengeContinuation.continueTask();
                            return;
                        }
                        return;
                    } else if (i != 4) {
                        callback.onError(new IllegalStateException("confirmSignIn called on unsupported operation, please file a feature request"));
                        return;
                    }
                }
                for (String str : map.keySet()) {
                    AWSMobileClient.this.signInChallengeContinuation.setChallengeResponse(str, (String) map.get(str));
                }
                challengeContinuation = AWSMobileClient.this.signInChallengeContinuation;
                AWSMobileClient.this.signInCallback = new InternalCallback(callback);
                if (SignInState.CUSTOM_CHALLENGE.equals(AWSMobileClient.this.signInState)) {
                    AWSMobileClient.this.signInChallengeContinuation.setClientMetaData(map2);
                }
                if (challengeContinuation == null) {
                }
            }
        };
    }

    @AnyThread
    public void signOut() {
        String str = null;
        this.mCognitoUserSession = null;
        CognitoUserPool cognitoUserPool = this.userpool;
        if (cognitoUserPool != null) {
            cognitoUserPool.getCurrentUser().signOut();
            this.userpool.getUser().signOut();
        }
        CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = this.cognitoIdentity;
        if (cognitoCachingCredentialsProvider != null) {
            cognitoCachingCredentialsProvider.clear();
        }
        if (IdentityManager.getDefaultIdentityManager() != null) {
            IdentityManager.getDefaultIdentityManager().signOut();
        }
        this.mFederatedLoginsMap.clear();
        this.mStore.clear();
        if (this.awsConfiguration.optJsonObject("Auth") != null && this.awsConfiguration.optJsonObject("Auth").has("OAuth")) {
            try {
                str = this.awsConfiguration.optJsonObject("Auth").getJSONObject("OAuth").toString();
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Auth auth = this.hostedUI;
            if (auth != null) {
                auth.signOut(true);
            }
            OAuth2Client oAuth2Client = this.mOAuth2Client;
            if (oAuth2Client != null) {
                oAuth2Client.signOut();
            }
        }
        this.mStore.set(HOSTED_UI_KEY, str);
        setUserState(getUserStateDetails(false));
        releaseSignInWait();
    }

    @WorkerThread
    public void signOut(SignOutOptions signOutOptions) throws Exception {
        _signOut(signOutOptions).await();
    }

    @AnyThread
    public void signOut(SignOutOptions signOutOptions, Callback<Void> callback) {
        _signOut(signOutOptions).async(callback);
    }

    private ReturningRunnable<Void> _signOut(final SignOutOptions signOutOptions) {
        return new ReturningRunnable<Void>() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass9 */

            @Override // com.amazonaws.mobile.client.internal.ReturningRunnable
            public Void run() throws Exception {
                if (signOutOptions.isSignOutGlobally()) {
                    GlobalSignOutRequest globalSignOutRequest = new GlobalSignOutRequest();
                    globalSignOutRequest.setAccessToken(AWSMobileClient.this.getTokens().getAccessToken().getTokenString());
                    AWSMobileClient.this.userpoolLL.globalSignOut(globalSignOutRequest);
                }
                if (signOutOptions.isInvalidateTokens()) {
                    if (AWSMobileClient.this.hostedUI != null) {
                        AWSMobileClient.this.hostedUI.signOut();
                    } else if (AWSMobileClient.this.mOAuth2Client != null) {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        JSONObject hostedUIJSON = AWSMobileClient.this.getHostedUIJSON();
                        Uri.Builder buildUpon = Uri.parse(hostedUIJSON.getString("SignOutURI")).buildUpon();
                        if (AWSMobileClient.this.getHostedUIJSON().optString("SignOutRedirectURI", null) != null) {
                            buildUpon.appendQueryParameter("redirect_uri", AWSMobileClient.this.getHostedUIJSON().getString("SignOutRedirectURI"));
                        }
                        JSONObject jSONObject = hostedUIJSON.getJSONObject("SignOutQueryParameters");
                        if (jSONObject != null) {
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                buildUpon.appendQueryParameter(next, jSONObject.getString(next));
                            }
                        }
                        final Exception[] excArr = new Exception[1];
                        AWSMobileClient.this.mOAuth2Client.signOut(buildUpon.build(), new Callback<Void>() {
                            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass9.AnonymousClass1 */

                            public void onResult(Void r1) {
                                countDownLatch.countDown();
                            }

                            @Override // com.amazonaws.mobile.client.Callback
                            public void onError(Exception exc) {
                                excArr[0] = exc;
                                countDownLatch.countDown();
                            }
                        });
                        countDownLatch.await();
                        if (excArr[0] != null) {
                            throw excArr[0];
                        }
                    }
                }
                AWSMobileClient.this.signOut();
                return null;
            }
        };
    }

    @AnyThread
    public void federatedSignIn(String str, String str2, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_federatedSignIn(str, str2, null, internalCallback, true));
    }

    @WorkerThread
    public UserStateDetails federatedSignIn(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.await(_federatedSignIn(str, str2, null, internalCallback, true));
    }

    @AnyThread
    public void federatedSignIn(String str, String str2, FederatedSignInOptions federatedSignInOptions, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_federatedSignIn(str, str2, federatedSignInOptions, internalCallback, true));
    }

    @WorkerThread
    public UserStateDetails federatedSignIn(String str, String str2, FederatedSignInOptions federatedSignInOptions) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.await(_federatedSignIn(str, str2, federatedSignInOptions, internalCallback, true));
    }

    /* access modifiers changed from: protected */
    public void federatedSignInWithoutAssigningState(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.await(_federatedSignIn(str, str2, null, internalCallback, false));
    }

    /* access modifiers changed from: protected */
    public void federatedSignInWithoutAssigningState(String str, String str2, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_federatedSignIn(str, str2, null, internalCallback, false));
    }

    private Runnable _federatedSignIn(final String str, final String str2, FederatedSignInOptions federatedSignInOptions, final Callback<UserStateDetails> callback, final boolean z) {
        final HashMap hashMap = new HashMap();
        this.mStore.set(SIGN_IN_MODE, SignInMode.FEDERATED_SIGN_IN.toString());
        try {
            hashMap.put(str, str2);
            Log.d(TAG, String.format("_federatedSignIn: Putting provider and token in store", new Object[0]));
            HashMap hashMap2 = new HashMap();
            hashMap2.put(PROVIDER_KEY, str);
            hashMap2.put(TOKEN_KEY, str2);
            hashMap2.put(FEDERATION_ENABLED_KEY, "true");
            if (IdentityProvider.DEVELOPER.equals(str)) {
                if (federatedSignInOptions == null) {
                    callback.onError(new Exception("Developer authenticated identities require theidentity id to be specified in FederatedSignInOptions"));
                }
                hashMap2.put(IDENTITY_ID_KEY, federatedSignInOptions.getCognitoIdentityId());
            }
            if (federatedSignInOptions != null && !StringUtils.isBlank(federatedSignInOptions.getCustomRoleARN())) {
                hashMap2.put(CUSTOM_ROLE_ARN_KEY, federatedSignInOptions.getCustomRoleARN());
            }
            this.mStore.set(hashMap2);
        } catch (Exception e) {
            callback.onError(e);
        }
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass10 */

            public void run() {
                try {
                    if (AWSMobileClient.this.cognitoIdentity == null) {
                        callback.onError(new Exception("Federation is not enabled, please check if you have CognitoIdentity configured."));
                        return;
                    }
                    if (!str2.equals(AWSMobileClient.this.mFederatedLoginsMap.get(str))) {
                        AWSMobileClient.this.cognitoIdentity.clear();
                        AWSMobileClient.this.cognitoIdentity.setLogins(hashMap);
                    }
                    UserStateDetails userStateDetails = AWSMobileClient.this.getUserStateDetails(true);
                    AWSMobileClient.this.federateWithCognitoIdentity(str, str2);
                    callback.onResult(userStateDetails);
                    end(userStateDetails);
                } catch (Exception e) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(AWSMobileClient.PROVIDER_KEY, null);
                    hashMap.put(AWSMobileClient.TOKEN_KEY, null);
                    hashMap.put(AWSMobileClient.FEDERATION_ENABLED_KEY, null);
                    hashMap.put(AWSMobileClient.IDENTITY_ID_KEY, null);
                    hashMap.put(AWSMobileClient.CUSTOM_ROLE_ARN_KEY, null);
                    AWSMobileClient.this.mStore.set(hashMap);
                    callback.onError(new RuntimeException("Error in federating the token.", e));
                }
            }

            private void end(UserStateDetails userStateDetails) {
                if (z) {
                    AWSMobileClient.this.setUserState(userStateDetails);
                }
            }
        };
    }

    /* access modifiers changed from: protected */
    public void federateWithCognitoIdentity(String str, String str2) {
        synchronized (this.federateWithCognitoIdentityLockObject) {
            if (!hasFederatedToken(str, str2)) {
                if (IdentityProvider.DEVELOPER.equals(str)) {
                    this.provider.setDeveloperAuthenticated(this.mStore.get(IDENTITY_ID_KEY), str2);
                } else {
                    this.provider.setNotDeveloperAuthenticated();
                }
                String str3 = this.mStore.get(CUSTOM_ROLE_ARN_KEY);
                if (!StringUtils.isBlank(str3)) {
                    this.cognitoIdentity.setCustomRoleArn(str3);
                }
                HashMap hashMap = new HashMap();
                hashMap.put(str, str2);
                this.cognitoIdentity.setLogins(hashMap);
                this.cognitoIdentity.refresh();
                this.mStore.set(IDENTITY_ID_KEY, this.cognitoIdentity.getIdentityId());
                this.mFederatedLoginsMap = this.cognitoIdentity.getLogins();
            }
        }
    }

    @WorkerThread
    public Tokens getTokens() throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (Tokens) internalCallback.await(_getTokens(internalCallback, true));
    }

    @AnyThread
    public void getTokens(Callback<Tokens> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_getTokens(internalCallback, true));
    }

    /* access modifiers changed from: protected */
    public Tokens getTokens(boolean z) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (Tokens) internalCallback.await(_getTokens(internalCallback, z));
    }

    private Runnable _getTokens(final Callback<Tokens> callback, final boolean z) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass11 */

            public void run() {
                String str = AWSMobileClient.this.getSignInDetailsMap().get(AWSMobileClient.PROVIDER_KEY);
                if (str != null && !AWSMobileClient.this.userpoolsLoginKey.equals(str)) {
                    callback.onError(new Exception("getTokens does not support retrieving tokens for federated sign-in"));
                } else if (!z || AWSMobileClient.this.waitForSignIn()) {
                    if (!AWSMobileClient.this.isUserpoolsSignedIn()) {
                        callback.onError(new Exception("You must be signed-in with Cognito Userpools to be able to use getTokens"));
                    }
                    if (AWSMobileClient.this.getSignInMode().equals(SignInMode.HOSTED_UI)) {
                        AWSMobileClient.this._getHostedUITokens(callback);
                    } else if (AWSMobileClient.this.getSignInMode().equals(SignInMode.OAUTH2)) {
                        callback.onError(new Exception("Tokens are not supported for OAuth2"));
                    } else {
                        try {
                            AWSMobileClient.this.userpool.getCurrentUser().getSession(new AuthenticationHandler() {
                                /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass11.AnonymousClass1 */

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                public void onSuccess(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice) {
                                    try {
                                        AWSMobileClient.this.mCognitoUserSession = cognitoUserSession;
                                        callback.onResult(new Tokens(cognitoUserSession.getAccessToken().getJWTToken(), cognitoUserSession.getIdToken().getJWTToken(), cognitoUserSession.getRefreshToken().getToken()));
                                    } catch (Exception e) {
                                        callback.onError(e);
                                    }
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                public void getAuthenticationDetails(AuthenticationContinuation authenticationContinuation, String str) {
                                    signalTokensNotAvailable(null);
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                public void getMFACode(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                                    signalTokensNotAvailable(null);
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                public void authenticationChallenge(ChallengeContinuation challengeContinuation) {
                                    signalTokensNotAvailable(null);
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                public void onFailure(Exception exc) {
                                    signalTokensNotAvailable(exc);
                                }

                                private void signalTokensNotAvailable(Exception exc) {
                                    Log.w(AWSMobileClient.TAG, "signalTokensNotAvailable");
                                    callback.onError(new Exception("No cached session.", exc));
                                }
                            });
                        } catch (Exception e) {
                            callback.onError(e);
                        }
                    }
                } else {
                    callback.onError(new Exception("getTokens does not support retrieving tokens while signed-out"));
                }
            }
        };
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void _getHostedUITokens(final Callback<Tokens> callback) {
        this.hostedUI = this.hostedUI.getCurrentUser();
        this.hostedUI.setAuthHandler(new AuthHandler() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass12 */

            public void onSuccess(AuthUserSession authUserSession) {
                callback.onResult(new Tokens(authUserSession.getAccessToken().getJWTToken(), authUserSession.getIdToken().getJWTToken(), authUserSession.getRefreshToken().getToken()));
            }

            public void onSignout() {
                callback.onError(new Exception("No cached session."));
            }

            public void onFailure(Exception exc) {
                callback.onError(new Exception("No cached session.", exc));
            }
        });
        this.hostedUI.getSession(false);
    }

    @AnyThread
    public void signUp(String str, String str2, Map<String, String> map, Map<String, String> map2, Callback<SignUpResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_signUp(str, str2, map, map2, internalCallback));
    }

    @WorkerThread
    public SignUpResult signUp(String str, String str2, Map<String, String> map, Map<String, String> map2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.await(_signUp(str, str2, map, map2, internalCallback));
    }

    private Runnable _signUp(final String str, final String str2, final Map<String, String> map, final Map<String, String> map2, final Callback<SignUpResult> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass13 */

            public void run() {
                CognitoUserAttributes cognitoUserAttributes = new CognitoUserAttributes();
                for (String str : map.keySet()) {
                    cognitoUserAttributes.addAttribute(str, (String) map.get(str));
                }
                AWSMobileClient.this.userpool.signUp(str, str2, cognitoUserAttributes, map2, new SignUpHandler() {
                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass13.AnonymousClass1 */

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler
                    public void onSuccess(CognitoUser cognitoUser, com.amazonaws.services.cognitoidentityprovider.model.SignUpResult signUpResult) {
                        AWSMobileClient.this.signUpUser = cognitoUser;
                        if (signUpResult == null) {
                            callback.onError(new Exception("SignUpResult received is null"));
                        } else if (signUpResult.getCodeDeliveryDetails() == null) {
                            callback.onResult(new SignUpResult(signUpResult.getUserConfirmed().booleanValue(), null, signUpResult.getUserSub()));
                        } else {
                            callback.onResult(new SignUpResult(signUpResult.getUserConfirmed().booleanValue(), new UserCodeDeliveryDetails(signUpResult.getCodeDeliveryDetails().getDestination(), signUpResult.getCodeDeliveryDetails().getDeliveryMedium(), signUpResult.getCodeDeliveryDetails().getAttributeName()), signUpResult.getUserSub()));
                        }
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler
                    public void onFailure(Exception exc) {
                        callback.onError(exc);
                    }
                });
            }
        };
    }

    @AnyThread
    public void confirmSignUp(String str, String str2, Callback<SignUpResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmSignUp(str, str2, internalCallback));
    }

    @WorkerThread
    public SignUpResult confirmSignUp(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.await(_confirmSignUp(str, str2, internalCallback));
    }

    private Runnable _confirmSignUp(final String str, final String str2, final Callback<SignUpResult> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass14 */

            public void run() {
                AWSMobileClient.this.userpool.getUser(str).confirmSignUp(str2, false, new GenericHandler() {
                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass14.AnonymousClass1 */

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    public void onSuccess() {
                        callback.onResult(new SignUpResult(true, null, null));
                        AWSMobileClient.this.signUpUser = null;
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    public void onFailure(Exception exc) {
                        callback.onError(exc);
                    }
                });
            }
        };
    }

    @AnyThread
    public void resendSignUp(String str, Callback<SignUpResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_resendSignUp(str, internalCallback));
    }

    @WorkerThread
    public SignUpResult resendSignUp(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.await(_resendSignUp(str, internalCallback));
    }

    private Runnable _resendSignUp(final String str, final Callback<SignUpResult> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass15 */

            public void run() {
                AWSMobileClient.this.userpool.getUser(str).resendConfirmationCodeInBackground(new VerificationHandler() {
                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass15.AnonymousClass1 */

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                    public void onSuccess(CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails) {
                        callback.onResult(new SignUpResult(false, new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.getDestination(), cognitoUserCodeDeliveryDetails.getDeliveryMedium(), cognitoUserCodeDeliveryDetails.getAttributeName()), null));
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                    public void onFailure(Exception exc) {
                        callback.onError(exc);
                    }
                });
            }
        };
    }

    @AnyThread
    public void forgotPassword(String str, Callback<ForgotPasswordResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_forgotPassword(str, internalCallback));
    }

    @WorkerThread
    public ForgotPasswordResult forgotPassword(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (ForgotPasswordResult) internalCallback.await(_forgotPassword(str, internalCallback));
    }

    private Runnable _forgotPassword(final String str, final Callback<ForgotPasswordResult> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass16 */

            public void run() {
                AWSMobileClient.this.forgotPasswordCallback = new InternalCallback(callback);
                AWSMobileClient.this.userpool.getUser(str).forgotPasswordInBackground(new ForgotPasswordHandler() {
                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass16.AnonymousClass1 */

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler
                    public void onSuccess() {
                        AWSMobileClient.this.forgotPasswordCallback.onResult(new ForgotPasswordResult(ForgotPasswordState.DONE));
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler
                    public void getResetCode(ForgotPasswordContinuation forgotPasswordContinuation) {
                        AWSMobileClient.this.forgotPasswordContinuation = forgotPasswordContinuation;
                        ForgotPasswordResult forgotPasswordResult = new ForgotPasswordResult(ForgotPasswordState.CONFIRMATION_CODE);
                        CognitoUserCodeDeliveryDetails parameters = forgotPasswordContinuation.getParameters();
                        forgotPasswordResult.setParameters(new UserCodeDeliveryDetails(parameters.getDestination(), parameters.getDeliveryMedium(), parameters.getAttributeName()));
                        AWSMobileClient.this.forgotPasswordCallback.onResult(forgotPasswordResult);
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler
                    public void onFailure(Exception exc) {
                        AWSMobileClient.this.forgotPasswordCallback.onError(exc);
                    }
                });
            }
        };
    }

    @AnyThread
    public void confirmForgotPassword(String str, String str2, Callback<ForgotPasswordResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmForgotPassword(str, str2, internalCallback));
    }

    @WorkerThread
    public ForgotPasswordResult confirmForgotPassword(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (ForgotPasswordResult) internalCallback.await(_confirmForgotPassword(str, str2, internalCallback));
    }

    private Runnable _confirmForgotPassword(final String str, final String str2, final Callback<ForgotPasswordResult> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass17 */

            public void run() {
                if (AWSMobileClient.this.forgotPasswordContinuation == null) {
                    callback.onError(new IllegalStateException("confirmForgotPassword called before initiating forgotPassword"));
                    return;
                }
                AWSMobileClient.this.forgotPasswordContinuation.setPassword(str);
                AWSMobileClient.this.forgotPasswordContinuation.setVerificationCode(str2);
                AWSMobileClient.this.forgotPasswordCallback = new InternalCallback(callback);
                AWSMobileClient.this.forgotPasswordContinuation.continueTask();
            }
        };
    }

    @AnyThread
    public void changePassword(String str, String str2, Callback<Void> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_changePassword(str, str2, internalCallback));
    }

    @WorkerThread
    public void changePassword(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.await(_changePassword(str, str2, internalCallback));
    }

    private Runnable _changePassword(final String str, final String str2, final Callback<Void> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass18 */

            public void run() {
                AWSMobileClient.this.userpool.getCurrentUser().changePassword(str, str2, new GenericHandler() {
                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass18.AnonymousClass1 */

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    public void onSuccess() {
                        callback.onResult(null);
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    public void onFailure(Exception exc) {
                        callback.onError(exc);
                    }
                });
            }
        };
    }

    @AnyThread
    public void getUserAttributes(Callback<Map<String, String>> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_getUserAttributes(internalCallback));
    }

    @WorkerThread
    public Map<String, String> getUserAttributes() throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (Map) internalCallback.await(_getUserAttributes(internalCallback));
    }

    private Runnable _getUserAttributes(final Callback<Map<String, String>> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass19 */

            public void run() {
                if (!AWSMobileClient.this.waitForSignIn()) {
                    callback.onError(new Exception("Operation requires a signed-in state"));
                } else {
                    AWSMobileClient.this.userpool.getCurrentUser().getDetails(new GetDetailsHandler() {
                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass19.AnonymousClass1 */

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GetDetailsHandler
                        public void onSuccess(CognitoUserDetails cognitoUserDetails) {
                            callback.onResult(cognitoUserDetails.getAttributes().getAttributes());
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GetDetailsHandler
                        public void onFailure(Exception exc) {
                            callback.onError(exc);
                        }
                    });
                }
            }
        };
    }

    @AnyThread
    public void updateUserAttributes(Map<String, String> map, Callback<List<UserCodeDeliveryDetails>> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_updateUserAttributes(map, internalCallback));
    }

    @WorkerThread
    public List<UserCodeDeliveryDetails> updateUserAttributes(Map<String, String> map) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (List) internalCallback.await(_updateUserAttributes(map, internalCallback));
    }

    private Runnable _updateUserAttributes(final Map<String, String> map, final Callback<List<UserCodeDeliveryDetails>> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass20 */

            public void run() {
                if (!AWSMobileClient.this.waitForSignIn()) {
                    callback.onError(new Exception("Operation requires a signed-in state"));
                    return;
                }
                CognitoUserAttributes cognitoUserAttributes = new CognitoUserAttributes();
                Map map = map;
                if (map != null) {
                    for (String str : map.keySet()) {
                        cognitoUserAttributes.addAttribute(str, (String) map.get(str));
                    }
                }
                AWSMobileClient.this.userpool.getCurrentUser().updateAttributes(cognitoUserAttributes, new UpdateAttributesHandler() {
                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass20.AnonymousClass1 */

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.UpdateAttributesHandler
                    public void onSuccess(List<CognitoUserCodeDeliveryDetails> list) {
                        LinkedList linkedList = new LinkedList();
                        for (CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails : list) {
                            linkedList.add(new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.getDestination(), cognitoUserCodeDeliveryDetails.getDeliveryMedium(), cognitoUserCodeDeliveryDetails.getAttributeName()));
                        }
                        callback.onResult(linkedList);
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.UpdateAttributesHandler
                    public void onFailure(Exception exc) {
                        callback.onError(exc);
                    }
                });
            }
        };
    }

    @AnyThread
    public void verifyUserAttribute(String str, Callback<UserCodeDeliveryDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_verifyUserAttribute(str, internalCallback));
    }

    @WorkerThread
    public UserCodeDeliveryDetails verifyUserAttribute(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserCodeDeliveryDetails) internalCallback.await(_verifyUserAttribute(str, internalCallback));
    }

    private Runnable _verifyUserAttribute(final String str, final Callback<UserCodeDeliveryDetails> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass21 */

            public void run() {
                if (!AWSMobileClient.this.waitForSignIn()) {
                    callback.onError(new Exception("Operation requires a signed-in state"));
                } else {
                    AWSMobileClient.this.userpool.getCurrentUser().getAttributeVerificationCodeInBackground(str, new VerificationHandler() {
                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass21.AnonymousClass1 */

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                        public void onSuccess(CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails) {
                            callback.onResult(new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.getDestination(), cognitoUserCodeDeliveryDetails.getDeliveryMedium(), cognitoUserCodeDeliveryDetails.getAttributeName()));
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                        public void onFailure(Exception exc) {
                            callback.onError(exc);
                        }
                    });
                }
            }
        };
    }

    @AnyThread
    public void confirmUpdateUserAttribute(String str, String str2, Callback<Void> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmUserAttribute(str, str2, internalCallback));
    }

    @WorkerThread
    public void confirmUpdateUserAttribute(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.await(_confirmUserAttribute(str, str2, internalCallback));
    }

    @AnyThread
    public void confirmVerifyUserAttribute(String str, String str2, Callback<Void> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmUserAttribute(str, str2, internalCallback));
    }

    @WorkerThread
    public void confirmVerifyUserAttribute(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.await(_confirmUserAttribute(str, str2, internalCallback));
    }

    private Runnable _confirmUserAttribute(final String str, final String str2, final Callback<Void> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass22 */

            public void run() {
                if (!AWSMobileClient.this.waitForSignIn()) {
                    callback.onError(new Exception("Operation requires a signed-in state"));
                } else {
                    AWSMobileClient.this.userpool.getCurrentUser().verifyAttribute(str, str2, new GenericHandler() {
                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass22.AnonymousClass1 */

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                        public void onSuccess() {
                            callback.onResult(null);
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                        public void onFailure(Exception exc) {
                            callback.onError(exc);
                        }
                    });
                }
            }
        };
    }

    @AnyThread
    public boolean handleAuthResponse(Intent intent) {
        Auth auth = this.hostedUI;
        if (auth != null) {
            auth.getTokens(intent.getData());
            return true;
        }
        OAuth2Client oAuth2Client = this.mOAuth2Client;
        if (oAuth2Client == null || !oAuth2Client.handleRedirect(intent.getData())) {
            return false;
        }
        return true;
    }

    @AnyThread
    public void showSignIn(Activity activity, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_showSignIn(activity, SignInUIOptions.builder().build(), internalCallback));
    }

    @WorkerThread
    public UserStateDetails showSignIn(Activity activity) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.await(_showSignIn(activity, SignInUIOptions.builder().build(), internalCallback));
    }

    @AnyThread
    public void showSignIn(Activity activity, SignInUIOptions signInUIOptions, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_showSignIn(activity, signInUIOptions, internalCallback));
    }

    @WorkerThread
    public UserStateDetails showSignIn(Activity activity, SignInUIOptions signInUIOptions) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.await(_showSignIn(activity, signInUIOptions, internalCallback));
    }

    private Runnable _showSignIn(Activity activity, SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        if (signInUIOptions.getHostedUIOptions() == null) {
            return _showSignInDropInUI(activity, signInUIOptions, callback);
        }
        JSONObject hostedUIJSON = getHostedUIJSON();
        if (hostedUIJSON == null) {
            return new Runnable() {
                /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass23 */

                public void run() {
                    callback.onError(new Exception("showSignIn called with HostedUI options in awsconfiguration.json"));
                }
            };
        }
        if (hostedUIJSON.optString("TokenURI", null) != null) {
            return _showSignInOAuth2UI(activity, signInUIOptions, callback);
        }
        return _showSignInHostedUI(activity, signInUIOptions, callback);
    }

    private Runnable _showSignInOAuth2UI(Activity activity, final SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass24 */

            public void run() {
                final HostedUIOptions hostedUIOptions = signInUIOptions.getHostedUIOptions();
                JSONObject hostedUIJSONFromJSON = AWSMobileClient.this.getHostedUIJSONFromJSON();
                if (hostedUIJSONFromJSON == null) {
                    callback.onError(new Exception("Could not create OAuth configuration object"));
                }
                String str = "true";
                if (hostedUIOptions.getFederationEnabled() != null) {
                    AWSMobileClientStore aWSMobileClientStore = AWSMobileClient.this.mStore;
                    if (!hostedUIOptions.getFederationEnabled().booleanValue()) {
                        str = "false";
                    }
                    aWSMobileClientStore.set(AWSMobileClient.FEDERATION_ENABLED_KEY, str);
                } else {
                    AWSMobileClient.this.mStore.set(AWSMobileClient.FEDERATION_ENABLED_KEY, str);
                }
                AWSMobileClient.this.mStore.set(AWSMobileClient.SIGN_IN_MODE, SignInMode.OAUTH2.toString());
                if (!AWSMobileClient.this.isFederationEnabled() || hostedUIOptions.getFederationProviderName() != null) {
                    if (hostedUIOptions.getSignOutQueryParameters() != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry<String, String> entry : hostedUIOptions.getSignOutQueryParameters().entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                            hostedUIJSONFromJSON.put("SignOutQueryParameters", jSONObject);
                        } catch (JSONException e) {
                            callback.onError(new Exception("Failed to construct sign-out query parameters", e));
                            return;
                        }
                    }
                    if (hostedUIOptions.getTokenQueryParameters() != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            for (Map.Entry<String, String> entry2 : hostedUIOptions.getTokenQueryParameters().entrySet()) {
                                jSONObject2.put(entry2.getKey(), entry2.getValue());
                            }
                            hostedUIJSONFromJSON.put("TokenQueryParameters", jSONObject2);
                        } catch (JSONException e2) {
                            callback.onError(new Exception("Failed to construct token query parameters", e2));
                            return;
                        }
                    }
                    AWSMobileClient.this.mStore.set(AWSMobileClient.HOSTED_UI_KEY, hostedUIJSONFromJSON.toString());
                    try {
                        Uri.Builder buildUpon = Uri.parse(hostedUIJSONFromJSON.getString("SignInURI")).buildUpon();
                        if (hostedUIOptions.getSignInQueryParameters() != null) {
                            for (Map.Entry<String, String> entry3 : hostedUIOptions.getSignInQueryParameters().entrySet()) {
                                buildUpon.appendQueryParameter(entry3.getKey(), entry3.getValue());
                            }
                        }
                        buildUpon.appendQueryParameter("redirect_uri", hostedUIJSONFromJSON.getString("SignInRedirectURI"));
                        buildUpon.appendQueryParameter(OAuth2Constants.SCOPES, hostedUIJSONFromJSON.getJSONArray("Scopes").join(ConstantUtils.PLACEHOLDER_STR_ONE));
                        buildUpon.appendQueryParameter("client_id", hostedUIJSONFromJSON.getString("AppClientId"));
                        final HashMap hashMap = new HashMap();
                        try {
                            Uri.Builder buildUpon2 = Uri.parse(hostedUIJSONFromJSON.getString("TokenURI")).buildUpon();
                            if (hostedUIOptions.getSignInQueryParameters() != null) {
                                for (Map.Entry<String, String> entry4 : hostedUIOptions.getTokenQueryParameters().entrySet()) {
                                    buildUpon2.appendQueryParameter(entry4.getKey(), entry4.getValue());
                                }
                            }
                            hashMap.put("client_id", hostedUIJSONFromJSON.getString("AppClientId"));
                            hashMap.put("redirect_uri", hostedUIJSONFromJSON.getString("SignInRedirectURI"));
                            final Uri build = buildUpon2.build();
                            AWSMobileClient.this.mOAuth2Client.authorize(buildUpon.build(), new Callback<AuthorizeResponse>() {
                                /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass24.AnonymousClass1 */

                                public void onResult(AuthorizeResponse authorizeResponse) {
                                    Log.i(AWSMobileClient.TAG, "onResult: OAuth2 callback occurred, exchanging code for token");
                                    AWSMobileClient.this.mOAuth2Client.requestTokens(build, new HashMap(), hashMap, authorizeResponse.getCode(), new Callback<OAuth2Tokens>() {
                                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass24.AnonymousClass1.AnonymousClass1 */

                                        public void onResult(OAuth2Tokens oAuth2Tokens) {
                                            if (AWSMobileClient.this.isFederationEnabled()) {
                                                AWSMobileClient.this.federatedSignInWithoutAssigningState(hostedUIOptions.getFederationProviderName(), oAuth2Tokens.getIdToken(), new Callback<UserStateDetails>() {
                                                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass24.AnonymousClass1.AnonymousClass1.AnonymousClass1 */

                                                    public void onResult(UserStateDetails userStateDetails) {
                                                        UserStateDetails userStateDetails2 = AWSMobileClient.this.getUserStateDetails(false);
                                                        callback.onResult(userStateDetails2);
                                                        AWSMobileClient.this.setUserState(userStateDetails2);
                                                    }

                                                    @Override // com.amazonaws.mobile.client.Callback
                                                    public void onError(Exception exc) {
                                                        UserStateDetails userStateDetails = AWSMobileClient.this.getUserStateDetails(false);
                                                        callback.onResult(userStateDetails);
                                                        AWSMobileClient.this.setUserState(userStateDetails);
                                                    }
                                                });
                                                return;
                                            }
                                            UserStateDetails userStateDetails = AWSMobileClient.this.getUserStateDetails(false);
                                            callback.onResult(userStateDetails);
                                            AWSMobileClient.this.setUserState(userStateDetails);
                                        }

                                        @Override // com.amazonaws.mobile.client.Callback
                                        public void onError(Exception exc) {
                                            callback.onError(exc);
                                        }
                                    });
                                }

                                @Override // com.amazonaws.mobile.client.Callback
                                public void onError(Exception exc) {
                                    callback.onError(exc);
                                }
                            });
                        } catch (Exception e3) {
                            throw new RuntimeException("Failed to construct tokens url for OAuth", e3);
                        }
                    } catch (Exception e4) {
                        throw new RuntimeException("Failed to construct authorization url for OAuth", e4);
                    }
                } else {
                    throw new IllegalArgumentException("OAuth flow requires a federation provider name if federation is enabled.");
                }
            }
        };
    }

    private Runnable _showSignInHostedUI(Activity activity, final SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass25 */

            public void run() {
                JSONObject jSONObject;
                HostedUIOptions hostedUIOptions = signInUIOptions.getHostedUIOptions();
                HashSet hashSet = null;
                try {
                    jSONObject = new JSONObject(AWSMobileClient.this.getHostedUIJSONFromJSON().toString());
                } catch (JSONException e) {
                    callback.onError(new Exception("Could not create OAuth configuration object", e));
                    jSONObject = null;
                }
                String str = "true";
                if (hostedUIOptions.getFederationEnabled() != null) {
                    AWSMobileClientStore aWSMobileClientStore = AWSMobileClient.this.mStore;
                    if (!hostedUIOptions.getFederationEnabled().booleanValue()) {
                        str = "false";
                    }
                    aWSMobileClientStore.set(AWSMobileClient.FEDERATION_ENABLED_KEY, str);
                } else {
                    AWSMobileClient.this.mStore.set(AWSMobileClient.FEDERATION_ENABLED_KEY, str);
                }
                if (hostedUIOptions.getSignOutQueryParameters() != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry<String, String> entry : hostedUIOptions.getSignOutQueryParameters().entrySet()) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("SignOutQueryParameters", jSONObject2);
                    } catch (JSONException e2) {
                        callback.onError(new Exception("Failed to construct sign-out query parameters", e2));
                        return;
                    }
                }
                if (hostedUIOptions.getTokenQueryParameters() != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        for (Map.Entry<String, String> entry2 : hostedUIOptions.getTokenQueryParameters().entrySet()) {
                            jSONObject3.put(entry2.getKey(), entry2.getValue());
                        }
                        jSONObject.put("TokenQueryParameters", jSONObject3);
                    } catch (JSONException e3) {
                        callback.onError(new Exception("Failed to construct token query parameters", e3));
                        return;
                    }
                }
                AWSMobileClient.this.mStore.set(AWSMobileClient.HOSTED_UI_KEY, jSONObject.toString());
                if (hostedUIOptions.getScopes() != null) {
                    hashSet = new HashSet();
                    Collections.addAll(hashSet, hostedUIOptions.getScopes());
                }
                String identityProvider = hostedUIOptions.getIdentityProvider();
                String idpIdentifier = hostedUIOptions.getIdpIdentifier();
                AWSMobileClient.this.mStore.set(AWSMobileClient.SIGN_IN_MODE, SignInMode.HOSTED_UI.toString());
                try {
                    Auth.Builder hostedUI = AWSMobileClient.this.getHostedUI(jSONObject);
                    hostedUI.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled).setAuthHandler(new AuthHandler() {
                        /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass25.AnonymousClass1 */
                        boolean hasSucceededOnce = false;

                        public void onSuccess(AuthUserSession authUserSession) {
                            Log.d(AWSMobileClient.TAG, "onSuccess: HostedUI signed-in");
                            this.hasSucceededOnce = true;
                            if (AWSMobileClient.this.isFederationEnabled()) {
                                AWSMobileClient.this.federatedSignInWithoutAssigningState(AWSMobileClient.this.userpoolsLoginKey, authUserSession.getIdToken().getJWTToken(), new Callback<UserStateDetails>() {
                                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass25.AnonymousClass1.AnonymousClass1 */

                                    public void onResult(UserStateDetails userStateDetails) {
                                        Log.d(AWSMobileClient.TAG, "onResult: Federation from the Hosted UI succeeded");
                                    }

                                    @Override // com.amazonaws.mobile.client.Callback
                                    public void onError(Exception exc) {
                                        Log.e(AWSMobileClient.TAG, "onError: Federation from the Hosted UI failed", exc);
                                    }
                                });
                            }
                            new Thread(new Runnable() {
                                /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass25.AnonymousClass1.AnonymousClass2 */

                                public void run() {
                                    UserStateDetails userStateDetails = AWSMobileClient.this.getUserStateDetails(false);
                                    callback.onResult(userStateDetails);
                                    AWSMobileClient.this.setUserState(userStateDetails);
                                }
                            }).start();
                        }

                        public void onSignout() {
                            Log.d(AWSMobileClient.TAG, "onSignout: HostedUI signed-out");
                        }

                        public void onFailure(final Exception exc) {
                            if (this.hasSucceededOnce) {
                                Log.d(AWSMobileClient.TAG, "onFailure: Ignoring failure because HostedUI has signaled success at least once.");
                            } else {
                                new Thread(new Runnable() {
                                    /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass25.AnonymousClass1.AnonymousClass3 */

                                    public void run() {
                                        callback.onError(exc);
                                    }
                                }).start();
                            }
                        }
                    });
                    if (hashSet != null) {
                        hostedUI.setScopes(hashSet);
                    }
                    if (identityProvider != null) {
                        hostedUI.setIdentityProvider(identityProvider);
                    }
                    if (idpIdentifier != null) {
                        hostedUI.setIdpIdentifier(idpIdentifier);
                    }
                    AWSMobileClient.this.hostedUI = hostedUI.build();
                    AWSMobileClient.this.hostedUI.getSession();
                } catch (JSONException e4) {
                    throw new RuntimeException("Failed to construct HostedUI from awsconfiguration.json", e4);
                }
            }
        };
    }

    private Runnable _showSignInDropInUI(final Activity activity, final SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        return new Runnable() {
            /* class com.amazonaws.mobile.client.AWSMobileClient.AnonymousClass26 */

            public void run() {
                synchronized (AWSMobileClient.this.showSignInLockObject) {
                    if (UserState.SIGNED_IN.equals(AWSMobileClient.this.getUserStateDetails(false).getUserState())) {
                        callback.onError(new RuntimeException("Called showSignIn while user is already signed-in"));
                        return;
                    }
                    AWSMobileClient.this.registerConfigSignInProviders();
                    AuthUIConfiguration.Builder isBackgroundColorFullScreen = new AuthUIConfiguration.Builder().canCancel(signInUIOptions.canCancel()).isBackgroundColorFullScreen(false);
                    if (signInUIOptions.getLogo() != null) {
                        isBackgroundColorFullScreen.logoResId(signInUIOptions.getLogo().intValue());
                    }
                    if (signInUIOptions.getBackgroundColor() != null) {
                        isBackgroundColorFullScreen.backgroundColor(signInUIOptions.getBackgroundColor().intValue());
                    }
                    if (AWSMobileClient.this.isConfigurationKeyPresent(AWSMobileClient.USER_POOLS)) {
                        isBackgroundColorFullScreen.userPools(true);
                    }
                    if (AWSMobileClient.this.isConfigurationKeyPresent(AWSMobileClient.FACEBOOK)) {
                        isBackgroundColorFullScreen.signInButton(FacebookButton.class);
                    }
                    if (AWSMobileClient.this.isConfigurationKeyPresent(AWSMobileClient.GOOGLE)) {
                        isBackgroundColorFullScreen.signInButton(GoogleButton.class);
                    }
                    AWSMobileClient.this.getClient(AWSMobileClient.this.mContext, SignInUI.class).login(activity, signInUIOptions.nextActivity() == null ? activity.getClass() : signInUIOptions.nextActivity()).authUIConfiguration(isBackgroundColorFullScreen.build()).enableFederation(false).execute();
                    AWSMobileClient.this.showSignInWaitLatch = new CountDownLatch(1);
                    try {
                        AWSMobileClient.this.showSignInWaitLatch.await();
                        callback.onResult(AWSMobileClient.this.getUserStateDetails(false));
                        Log.d(AWSMobileClient.TAG, "run: showSignIn completed");
                    } catch (InterruptedException e) {
                        callback.onError(e);
                    }
                }
            }
        };
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initializeWithBuilder(InitializeBuilder initializeBuilder) {
        if (initializeBuilder.getAwsConfiguration() != null) {
            this.awsConfiguration = initializeBuilder.getAwsConfiguration();
        }
        if (initializeBuilder.getSignInProviderConfig() != null) {
            this.signInProviderConfig = initializeBuilder.getSignInProviderConfig();
        }
        try {
            fetchCognitoIdentity(initializeBuilder.getContext(), this.startupAuthResultHandler);
        } catch (Exception unused) {
            Log.e(TAG, "Error in initializing the AWSMobileClient. Check if AWS Cloud Config `awsconfiguration.json` is present in the application.");
        }
    }

    public AWSConfigurable getClient(Context context, Class<? extends AWSConfigurable> cls) {
        String str = TAG;
        Log.d(str, "Retrieving the client instance for class: " + cls);
        AWSConfigurable aWSConfigurable = this.clientMap.get(cls);
        if (aWSConfigurable != null) {
            return aWSConfigurable;
        }
        try {
            aWSConfigurable = ((AWSConfigurable) cls.newInstance()).initialize(context.getApplicationContext(), this.awsConfiguration);
            this.clientMap.put(cls, aWSConfigurable);
            String str2 = TAG;
            Log.d(str2, "Created the new client: " + aWSConfigurable.toString());
            return aWSConfigurable;
        } catch (Exception e) {
            String str3 = TAG;
            Log.e(str3, "Error occurred in creating and initializing client. Check the context and the clientClass passed in: " + cls, e);
            return aWSConfigurable;
        }
    }

    private void fetchCognitoIdentity(Context context, StartupAuthResultHandler startupAuthResultHandler2) {
        try {
            Log.d(TAG, "Fetching the Cognito Identity.");
            IdentityManager.setDefaultIdentityManager(new IdentityManager(context, this.awsConfiguration));
            if (this.signInProviderConfig == null) {
                registerConfigSignInProviders();
            } else {
                registerUserSignInProvidersWithPermissions();
            }
            resumeSession((Activity) context, startupAuthResultHandler2);
        } catch (Exception e) {
            Log.e(TAG, "Error occurred in fetching the Cognito Identity and resuming the auth session", e);
        }
    }

    private void registerUserSignInProvidersWithPermissions() {
        Log.d(TAG, "Using the SignInProviderConfig supplied by the user.");
        IdentityManager defaultIdentityManager = IdentityManager.getDefaultIdentityManager();
        SignInProviderConfig[] signInProviderConfigArr = this.signInProviderConfig;
        for (SignInProviderConfig signInProviderConfig2 : signInProviderConfigArr) {
            defaultIdentityManager.addSignInProvider(signInProviderConfig2.getSignInProviderClass());
            if (signInProviderConfig2.getProviderPermissions() != null) {
                if (FacebookSignInProvider.class.isInstance(signInProviderConfig2.getSignInProviderClass())) {
                    FacebookSignInProvider.setPermissions(signInProviderConfig2.getProviderPermissions());
                }
                if (GoogleSignInProvider.class.isInstance(signInProviderConfig2.getSignInProviderClass())) {
                    GoogleSignInProvider.setPermissions(signInProviderConfig2.getProviderPermissions());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void registerConfigSignInProviders() {
        Log.d(TAG, "Using the SignInProviderConfig from `awsconfiguration.json`.");
        IdentityManager defaultIdentityManager = IdentityManager.getDefaultIdentityManager();
        if (isConfigurationKeyPresent(USER_POOLS, this.awsConfiguration) && !defaultIdentityManager.getSignInProviderClasses().contains(CognitoUserPoolsSignInProvider.class)) {
            defaultIdentityManager.addSignInProvider(CognitoUserPoolsSignInProvider.class);
        }
        if (isConfigurationKeyPresent(FACEBOOK, this.awsConfiguration) && !defaultIdentityManager.getSignInProviderClasses().contains(FacebookSignInProvider.class)) {
            defaultIdentityManager.addSignInProvider(FacebookSignInProvider.class);
        }
        if (isConfigurationKeyPresent(GOOGLE, this.awsConfiguration) && !defaultIdentityManager.getSignInProviderClasses().contains(GoogleSignInProvider.class)) {
            defaultIdentityManager.addSignInProvider(GoogleSignInProvider.class);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isConfigurationKeyPresent(String str) {
        return isConfigurationKeyPresent(str, this.awsConfiguration);
    }

    private boolean isConfigurationKeyPresent(String str, AWSConfiguration aWSConfiguration) {
        try {
            JSONObject optJsonObject = aWSConfiguration.optJsonObject(str);
            if (str.equals(GOOGLE)) {
                if (optJsonObject == null || optJsonObject.getString(GOOGLE_WEBAPP_CONFIG_KEY) == null) {
                    return false;
                }
                return true;
            } else if (optJsonObject != null) {
                return true;
            } else {
                return false;
            }
        } catch (Exception unused) {
            String str2 = TAG;
            Log.d(str2, str + " not found in `awsconfiguration.json`");
            return false;
        }
    }

    private void resumeSession(Activity activity, StartupAuthResultHandler startupAuthResultHandler2) {
        IdentityManager.getDefaultIdentityManager().resumeSession(activity, startupAuthResultHandler2);
    }

    @Deprecated
    public class InitializeBuilder {
        private AWSConfiguration awsConfiguration;
        private Context context;
        private SignInProviderConfig[] signInProviderConfig;

        @Deprecated
        public InitializeBuilder() {
            this.context = null;
            this.awsConfiguration = null;
            this.signInProviderConfig = null;
        }

        @Deprecated
        public InitializeBuilder(Context context2) {
            this.context = context2;
            this.awsConfiguration = null;
            this.signInProviderConfig = null;
        }

        @Deprecated
        public InitializeBuilder awsConfiguration(AWSConfiguration aWSConfiguration) {
            this.awsConfiguration = aWSConfiguration;
            return this;
        }

        @Deprecated
        public InitializeBuilder signInProviders(SignInProviderConfig... signInProviderConfigArr) {
            this.signInProviderConfig = signInProviderConfigArr;
            return this;
        }

        @Deprecated
        public AWSConfiguration getAwsConfiguration() {
            return this.awsConfiguration;
        }

        @Deprecated
        public SignInProviderConfig[] getSignInProviderConfig() {
            return this.signInProviderConfig;
        }

        @Deprecated
        public Context getContext() {
            return this.context;
        }

        @Deprecated
        public void execute() {
            AWSMobileClient.this.initializeWithBuilder(this);
        }
    }

    @Deprecated
    public class SignInProviderConfig {
        @Deprecated
        private String[] providerPermissions;
        @Deprecated
        private Class<? extends SignInProvider> signInProvider;

        @Deprecated
        public SignInProviderConfig(Class<? extends SignInProvider> cls, String... strArr) {
            this.signInProvider = cls;
            this.providerPermissions = strArr;
        }

        @Deprecated
        public Class<? extends SignInProvider> getSignInProviderClass() {
            return this.signInProvider;
        }

        @Deprecated
        public String[] getProviderPermissions() {
            return this.providerPermissions;
        }
    }
}
