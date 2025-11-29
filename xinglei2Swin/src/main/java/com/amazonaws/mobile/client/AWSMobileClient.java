package com.amazonaws.mobile.client;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.amazonaws.AmazonClientException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.AnonymousAWSCredentials;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobile.auth.core.IdentityManager;
import com.amazonaws.mobile.auth.core.IdentityProvider;
import com.amazonaws.mobile.auth.core.SignInStateChangeListener;
import com.amazonaws.mobile.auth.core.StartupAuthResultHandler;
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
import com.amazonaws.mobileconnectors.cognitoauth.Auth.Builder;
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
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.cognitoidentity.model.NotAuthorizedException;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProvider;
import com.amazonaws.services.cognitoidentityprovider.AmazonCognitoIdentityProviderClient;
import com.amazonaws.services.cognitoidentityprovider.model.GlobalSignOutRequest;
import com.amazonaws.util.StringUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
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

    /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$27 */
    static /* synthetic */ class AnonymousClass27 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$UserState = new int[UserState.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$results$SignInState = new int[SignInState.values().length];

        static {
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
            r0 = com.amazonaws.mobile.client.results.SignInState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$amazonaws$mobile$client$results$SignInState = r0;
            r0 = 1;
            r1 = $SwitchMap$com$amazonaws$mobile$client$results$SignInState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = com.amazonaws.mobile.client.results.SignInState.SMS_MFA;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$com$amazonaws$mobile$client$results$SignInState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = com.amazonaws.mobile.client.results.SignInState.NEW_PASSWORD_REQUIRED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$com$amazonaws$mobile$client$results$SignInState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = com.amazonaws.mobile.client.results.SignInState.DONE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = 4;
            r4 = $SwitchMap$com$amazonaws$mobile$client$results$SignInState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = com.amazonaws.mobile.client.results.SignInState.CUSTOM_CHALLENGE;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4[r5] = r3;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r4 = com.amazonaws.mobile.client.UserState.values();
            r4 = r4.length;
            r4 = new int[r4];
            $SwitchMap$com$amazonaws$mobile$client$UserState = r4;
            r4 = $SwitchMap$com$amazonaws$mobile$client$UserState;	 Catch:{ NoSuchFieldError -> 0x0048 }
            r5 = com.amazonaws.mobile.client.UserState.SIGNED_IN;	 Catch:{ NoSuchFieldError -> 0x0048 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0048 }
            r4[r5] = r0;	 Catch:{ NoSuchFieldError -> 0x0048 }
        L_0x0048:
            r0 = $SwitchMap$com$amazonaws$mobile$client$UserState;	 Catch:{ NoSuchFieldError -> 0x0052 }
            r4 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;	 Catch:{ NoSuchFieldError -> 0x0052 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0052 }
            r0[r4] = r1;	 Catch:{ NoSuchFieldError -> 0x0052 }
        L_0x0052:
            r0 = $SwitchMap$com$amazonaws$mobile$client$UserState;	 Catch:{ NoSuchFieldError -> 0x005c }
            r1 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID;	 Catch:{ NoSuchFieldError -> 0x005c }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x005c }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x005c }
        L_0x005c:
            r0 = $SwitchMap$com$amazonaws$mobile$client$UserState;	 Catch:{ NoSuchFieldError -> 0x0066 }
            r1 = com.amazonaws.mobile.client.UserState.GUEST;	 Catch:{ NoSuchFieldError -> 0x0066 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0066 }
            r0[r1] = r3;	 Catch:{ NoSuchFieldError -> 0x0066 }
        L_0x0066:
            r0 = $SwitchMap$com$amazonaws$mobile$client$UserState;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r1 = com.amazonaws.mobile.client.UserState.SIGNED_OUT;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0071 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0071 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0071 }
        L_0x0071:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.AWSMobileClient.27.<clinit>():void");
        }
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
        public InitializeBuilder(Context context) {
            this.context = context;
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

    enum SignInMode {
        SIGN_IN("0"),
        FEDERATED_SIGN_IN("1"),
        HOSTED_UI("2"),
        OAUTH2("3"),
        UNKNOWN("-1");
        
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
            if ("3".equals(str) != null) {
                return OAUTH2;
            }
            return UNKNOWN;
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

    protected com.amazonaws.mobile.client.UserStateDetails getUserStateDetails(boolean r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.amazonaws.mobile.client.AWSMobileClient.getUserStateDetails(boolean):com.amazonaws.mobile.client.UserStateDetails
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r9.getSignInDetailsMap();
        r1 = "provider";
        r1 = r0.get(r1);
        r1 = (java.lang.String) r1;
        r2 = "token";
        r3 = r0.get(r2);
        r3 = (java.lang.String) r3;
        r4 = r9._getCachedIdentityId();
        r5 = r9.isFederationEnabled();
        r6 = TAG;
        r7 = "Inspecting user state details";
        android.util.Log.d(r6, r7);
        r6 = 0;
        if (r1 == 0) goto L_0x002a;
        if (r3 == 0) goto L_0x002a;
        r7 = 1;
        goto L_0x002b;
        r7 = 0;
        r8 = 0;
        if (r10 != 0) goto L_0x0152;
        r10 = r9.mContext;
        r10 = r9.isNetworkAvailable(r10);
        if (r10 != 0) goto L_0x0038;
        goto L_0x0152;
        if (r7 == 0) goto L_0x00b4;
        r10 = r9.userpoolsLoginKey;
        r10 = r10.equals(r1);
        if (r10 != 0) goto L_0x00b4;
        if (r5 != 0) goto L_0x0045;
        goto L_0x0091;
        r10 = r9.mContext;
        r10 = com.amazonaws.mobile.auth.core.signin.SignInManager.getInstance(r10);
        r10 = r10.getPreviouslySignedInProvider();
        if (r10 == 0) goto L_0x0066;
        r2 = r10.getCognitoLoginKey();
        r2 = r1.equals(r2);
        if (r2 == 0) goto L_0x0066;
        r3 = r10.getToken();
        r10 = TAG;
        r2 = "Token was refreshed using drop-in UI internal mechanism";
        android.util.Log.i(r10, r2);
        if (r3 != 0) goto L_0x0077;
        r10 = TAG;
        r1 = "Token used for federation has become null";
        android.util.Log.i(r10, r1);
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r1 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID;
        r10.<init>(r1, r0);
        return r10;
        r10 = r9.hasFederatedToken(r1, r3);
        if (r10 == 0) goto L_0x008e;
        r10 = TAG;
        r1 = "getUserStateDetails: token already federated just fetch credentials";
        android.util.Log.d(r10, r1);
        r10 = r9.cognitoIdentity;
        if (r10 == 0) goto L_0x0091;
        r10 = r9.cognitoIdentity;
        r10.getCredentials();
        goto L_0x0091;
        r9.federateWithCognitoIdentity(r1, r3);
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r1 = com.amazonaws.mobile.client.UserState.SIGNED_IN;
        r10.<init>(r1, r0);
        return r10;
    L_0x0099:
        r10 = move-exception;
        r1 = TAG;
        r2 = "Failed to federate the tokens.";
        android.util.Log.w(r1, r2, r10);
        r1 = com.amazonaws.mobile.client.UserState.SIGNED_IN;
        r2 = r9.isSignedOutRelatedException(r10);
        if (r2 == 0) goto L_0x00ab;
        r1 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID;
        r2 = new com.amazonaws.mobile.client.UserStateDetails;
        r2.<init>(r1, r0);
        r2.setException(r10);
        return r2;
        if (r7 == 0) goto L_0x0134;
        r10 = r9.userpool;
        if (r10 == 0) goto L_0x0134;
        r10 = r9.getTokens(r6);
        r3 = r10.getIdToken();
        r3 = r3.getTokenString();
        r0.put(r2, r3);
        if (r5 != 0) goto L_0x00cc;
        goto L_0x00ec;
        r2 = r9.hasFederatedToken(r1, r3);
        if (r2 == 0) goto L_0x00e5;
        r1 = r9.cognitoIdentity;
        if (r1 == 0) goto L_0x00ec;
        r1 = r9.cognitoIdentity;
        r1.getCredentials();
        goto L_0x00ec;
    L_0x00dc:
        r1 = move-exception;
        r2 = TAG;
        r3 = "Failed to get or refresh credentials from Cognito Identity";
        android.util.Log.w(r2, r3, r1);
        goto L_0x00ec;
        r2 = r9.cognitoIdentity;
        if (r2 == 0) goto L_0x00ec;
        r9.federateWithCognitoIdentity(r1, r3);
        r10 = com.amazonaws.mobile.client.UserState.SIGNED_IN;
        r1 = r9.isSignedOutRelatedException(r8);
        if (r1 == 0) goto L_0x00f6;
        r10 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
        r1 = new com.amazonaws.mobile.client.UserStateDetails;
        r1.<init>(r10, r0);
        r1.setException(r8);
        return r1;
    L_0x00ff:
        r1 = move-exception;
        goto L_0x0105;
        goto L_0x0124;
    L_0x0103:
        r1 = move-exception;
        r10 = r8;
        r2 = TAG;
        if (r10 != 0) goto L_0x010c;
        r10 = "Tokens are invalid, please sign-in again.";
        goto L_0x010e;
        r10 = "Failed to federate the tokens";
        android.util.Log.w(r2, r10, r1);
        r10 = com.amazonaws.mobile.client.UserState.SIGNED_IN;
        r2 = r9.isSignedOutRelatedException(r1);
        if (r2 == 0) goto L_0x011b;
        r10 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
        r2 = new com.amazonaws.mobile.client.UserStateDetails;
        r2.<init>(r10, r0);
        r2.setException(r1);
        return r2;
        r10 = com.amazonaws.mobile.client.UserState.SIGNED_IN;
        r1 = r9.isSignedOutRelatedException(r8);
        if (r1 == 0) goto L_0x012e;
        r10 = com.amazonaws.mobile.client.UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
        r1 = new com.amazonaws.mobile.client.UserStateDetails;
        r1.<init>(r10, r0);
        goto L_0x00fb;
        r10 = r9.cognitoIdentity;
        if (r10 != 0) goto L_0x0140;
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r1 = com.amazonaws.mobile.client.UserState.SIGNED_OUT;
        r10.<init>(r1, r0);
        return r10;
        if (r4 == 0) goto L_0x014a;
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r1 = com.amazonaws.mobile.client.UserState.GUEST;
        r10.<init>(r1, r0);
        return r10;
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r0 = com.amazonaws.mobile.client.UserState.SIGNED_OUT;
        r10.<init>(r0, r8);
        return r10;
        if (r7 == 0) goto L_0x015c;
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r1 = com.amazonaws.mobile.client.UserState.SIGNED_IN;
        r10.<init>(r1, r0);
        return r10;
        if (r4 == 0) goto L_0x0166;
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r1 = com.amazonaws.mobile.client.UserState.GUEST;
        r10.<init>(r1, r0);
        return r10;
        r10 = new com.amazonaws.mobile.client.UserStateDetails;
        r0 = com.amazonaws.mobile.client.UserState.SIGNED_OUT;
        r10.<init>(r0, r8);
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.AWSMobileClient.getUserStateDetails(boolean):com.amazonaws.mobile.client.UserStateDetails");
    }

    private AWSMobileClient() {
        if (singleton == null) {
            this.clientMap = new LinkedHashMap();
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

    public AWSCredentials getCredentials() {
        String str = "Failed to get credentials from Cognito Identity";
        if (isLegacyMode()) {
            return IdentityManager.getDefaultIdentityManager().getCredentialsProvider().getCredentials();
        }
        if (this.cognitoIdentity != null) {
            try {
                if (waitForSignIn()) {
                    Log.d(TAG, "getCredentials: Validated user is signed-in");
                }
                AWSCredentials credentials = this.cognitoIdentity.getCredentials();
                this.mStore.set(IDENTITY_ID_KEY, this.cognitoIdentity.getIdentityId());
                return credentials;
            } catch (Throwable e) {
                Log.w(TAG, "getCredentials: Failed to getCredentials from Cognito Identity", e);
                throw new AmazonClientException(str, e);
            } catch (Throwable e2) {
                throw new AmazonClientException(str, e2);
            }
        }
        throw new AmazonClientException("Cognito Identity not configured");
    }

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
        return (AWSCredentials) _getAWSCredentials().await();
    }

    @AnyThread
    public void getAWSCredentials(Callback<AWSCredentials> callback) {
        _getAWSCredentials().async(callback);
    }

    private ReturningRunnable<AWSCredentials> _getAWSCredentials() {
        return new ReturningRunnable<AWSCredentials>() {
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
            if (cachedIdentityId == null) {
                cachedIdentityId = this.mStore.get(IDENTITY_ID_KEY);
            }
            return cachedIdentityId;
        }
        throw new RuntimeException("Cognito Identity not configured");
    }

    boolean isLegacyMode() {
        return this.mIsLegacyMode;
    }

    @AnyThread
    public void initialize(Context context, Callback<UserStateDetails> callback) {
        context = context.getApplicationContext();
        initialize(context, new AWSConfiguration(context), callback);
    }

    @AnyThread
    public void initialize(Context context, AWSConfiguration aWSConfiguration, Callback<UserStateDetails> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_initialize(context, aWSConfiguration, internalCallback));
    }

    CountDownLatch getSignInUILatch() {
        return this.showSignInWaitLatch;
    }

    protected Runnable _initialize(final Context context, final AWSConfiguration aWSConfiguration, final Callback<UserStateDetails> callback) {
        return new Runnable() {
            public void run() {
                synchronized (AWSMobileClient.this.initLockObject) {
                    if (AWSMobileClient.this.awsConfiguration != null) {
                        callback.onResult(AWSMobileClient.this.getUserStateDetails(true));
                        return;
                    }
                    AWSMobileClient.this.mIsPersistenceEnabled = true;
                    try {
                        JSONObject jSONObject;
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
                            public void onUserSignedIn() {
                                Log.d(AWSMobileClient.TAG, "onUserSignedIn: Updating user state from drop-in UI");
                                AWSMobileClient.this.signInState = SignInState.DONE;
                                IdentityProvider currentIdentityProvider = identityManager.getCurrentIdentityProvider();
                                String token = currentIdentityProvider.getToken();
                                AWSMobileClient.this.federatedSignInWithoutAssigningState(currentIdentityProvider.getCognitoLoginKey(), token, new Callback<UserStateDetails>() {
                                    public void onResult(UserStateDetails userStateDetails) {
                                        Log.d(AWSMobileClient.TAG, "onResult: showSignIn federated");
                                        userStateDetails = AWSMobileClient.this;
                                        userStateDetails.setUserState(userStateDetails.getUserStateDetails(false));
                                        AWSMobileClient.this.getSignInUILatch().countDown();
                                    }

                                    public void onError(Exception exception) {
                                        Log.w(AWSMobileClient.TAG, "onError: User sign-in had errors from drop-in UI", exception);
                                        exception = AWSMobileClient.this;
                                        exception.setUserState(exception.getUserStateDetails(false));
                                        AWSMobileClient.this.getSignInUILatch().countDown();
                                    }
                                });
                            }

                            public void onUserSignedOut() {
                                Log.d(AWSMobileClient.TAG, "onUserSignedOut: Updating user state from drop-in UI");
                                AWSMobileClient aWSMobileClient = AWSMobileClient.this;
                                aWSMobileClient.setUserState(aWSMobileClient.getUserStateDetails(false));
                                AWSMobileClient.this.showSignInWaitLatch.countDown();
                            }
                        });
                        if (!(aWSConfiguration.optJsonObject("CredentialsProvider") == null || aWSConfiguration.optJsonObject("CredentialsProvider").optJSONObject("CognitoIdentity") == null)) {
                            try {
                                jSONObject = aWSConfiguration.optJsonObject("CredentialsProvider").getJSONObject("CognitoIdentity").getJSONObject(aWSConfiguration.getConfiguration());
                                String string = jSONObject.getString("PoolId");
                                String string2 = jSONObject.getString("Region");
                                ClientConfiguration clientConfiguration = new ClientConfiguration();
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("AWSMobileClient ");
                                stringBuilder.append(aWSConfiguration.getUserAgent());
                                clientConfiguration.setUserAgent(stringBuilder.toString());
                                AmazonCognitoIdentity amazonCognitoIdentityClient = new AmazonCognitoIdentityClient(new AnonymousAWSCredentials());
                                amazonCognitoIdentityClient.setRegion(Region.getRegion(string2));
                                AWSMobileClient.this.provider = new AWSMobileClientCognitoIdentityProvider(null, string, amazonCognitoIdentityClient);
                                AWSMobileClient.this.cognitoIdentity = new CognitoCachingCredentialsProvider(AWSMobileClient.this.mContext, AWSMobileClient.this.provider, Regions.fromName(string2));
                                AWSMobileClient.this.cognitoIdentity.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                            } catch (Throwable e) {
                                callback.onError(new RuntimeException("Failed to initialize Cognito Identity; please check your awsconfiguration.json", e));
                                return;
                            }
                        }
                        jSONObject = aWSConfiguration.optJsonObject(AWSMobileClient.USER_POOLS);
                        if (jSONObject != null) {
                            try {
                                AWSMobileClient.this.mUserPoolPoolId = jSONObject.getString("PoolId");
                                String string3 = jSONObject.getString("AppClientId");
                                String optString = jSONObject.optString("AppClientSecret");
                                String pinpointEndpoint = CognitoPinpointSharedContext.getPinpointEndpoint(context, jSONObject.optString("PinpointAppId"));
                                ClientConfiguration clientConfiguration2 = new ClientConfiguration();
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("AWSMobileClient ");
                                stringBuilder2.append(aWSConfiguration.getUserAgent());
                                clientConfiguration2.setUserAgent(stringBuilder2.toString());
                                AWSMobileClient.this.userpoolLL = new AmazonCognitoIdentityProviderClient(new AnonymousAWSCredentials(), clientConfiguration2);
                                AWSMobileClient.this.userpoolLL.setRegion(Region.getRegion(Regions.fromName(jSONObject.getString("Region"))));
                                AWSMobileClient.this.userpoolsLoginKey = String.format("cognito-idp.%s.amazonaws.com/%s", new Object[]{jSONObject.getString("Region"), jSONObject.getString("PoolId")});
                                AWSMobileClient.this.userpool = new CognitoUserPool(AWSMobileClient.this.mContext, AWSMobileClient.this.mUserPoolPoolId, string3, optString, AWSMobileClient.this.userpoolLL, pinpointEndpoint);
                                AWSMobileClient.this.userpool.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                                AWSMobileClient.this.mDeviceOperations = new DeviceOperations(AWSMobileClient.this, AWSMobileClient.this.userpoolLL);
                            } catch (Throwable e2) {
                                callback.onError(new RuntimeException("Failed to initialize Cognito Userpool; please check your awsconfiguration.json", e2));
                                return;
                            }
                        }
                        jSONObject = AWSMobileClient.this.getHostedUIJSON(aWSConfiguration);
                        if (jSONObject != null) {
                            try {
                                if (jSONObject.has("TokenURI")) {
                                    Log.d(AWSMobileClient.TAG, "initialize: OAuth2 client detected");
                                    AWSMobileClient.this.mOAuth2Client = new OAuth2Client(AWSMobileClient.this.mContext, AWSMobileClient.this);
                                    AWSMobileClient.this.mOAuth2Client.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled);
                                } else {
                                    AWSMobileClient.this._initializeHostedUI(jSONObject);
                                }
                            } catch (Throwable e22) {
                                callback.onError(new RuntimeException("Failed to initialize OAuth, please check your awsconfiguration.json", e22));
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
                    } catch (Throwable e222) {
                        callback.onError(new RuntimeException("Failed to initialize AWSMobileClient; please check your awsconfiguration.json", e222));
                    }
                }
            }
        };
    }

    private void _initializeHostedUI(JSONObject jSONObject) throws JSONException {
        Log.d(TAG, "initialize: Cognito HostedUI client detected");
        JSONArray jSONArray = jSONObject.getJSONArray("Scopes");
        Set hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.getString(i));
        }
        if (this.mUserPoolPoolId != null) {
            this.hostedUI = getHostedUI(jSONObject).setPersistenceEnabled(this.mIsPersistenceEnabled).setAuthHandler(new AuthHandler() {
                public void onFailure(Exception exception) {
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

    JSONObject getHostedUIJSONFromJSON() {
        return getHostedUIJSONFromJSON(this.awsConfiguration);
    }

    JSONObject getHostedUIJSONFromJSON(AWSConfiguration aWSConfiguration) {
        aWSConfiguration = aWSConfiguration.optJsonObject("Auth");
        if (aWSConfiguration != null) {
            String str = "OAuth";
            if (aWSConfiguration.has(str)) {
                try {
                    return aWSConfiguration.getJSONObject(str);
                } catch (AWSConfiguration aWSConfiguration2) {
                    Log.w(TAG, "getHostedUIJSONFromJSON: Failed to read config", aWSConfiguration2);
                }
            }
        }
        return null;
    }

    JSONObject getHostedUIJSON() {
        return getHostedUIJSON(this.awsConfiguration);
    }

    JSONObject getHostedUIJSON(AWSConfiguration aWSConfiguration) {
        String str = HOSTED_UI_KEY;
        try {
            aWSConfiguration = getHostedUIJSONFromJSON(aWSConfiguration);
            if (aWSConfiguration == null) {
                return null;
            }
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject(this.mStore.get(str));
            } catch (Throwable e) {
                Log.w(TAG, "Failed to parse HostedUI settings from store. Defaulting to awsconfiguration.json", e);
                jSONObject = null;
            }
            if (jSONObject == null && aWSConfiguration != null) {
                jSONObject = new JSONObject(aWSConfiguration.toString());
                this.mStore.set(str, jSONObject.toString());
            }
            return jSONObject;
        } catch (AWSConfiguration aWSConfiguration2) {
            Log.d(TAG, "getHostedUIJSON: Failed to read config", aWSConfiguration2);
            return null;
        }
    }

    Builder getHostedUI(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("Scopes");
        Set hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.getString(i));
        }
        return new Builder().setApplicationContext(this.mContext).setUserPoolId(this.mUserPoolPoolId).setAppClientId(jSONObject.getString("AppClientId")).setAppClientSecret(jSONObject.optString("AppClientSecret", null)).setAppCognitoWebDomain(jSONObject.getString("WebDomain")).setSignInRedirect(jSONObject.getString("SignInRedirectURI")).setSignOutRedirect(jSONObject.getString("SignOutRedirectURI")).setScopes(hashSet).setAdvancedSecurityDataCollection(false).setIdentityProvider(jSONObject.optString("IdentityProvider")).setIdpIdentifier(jSONObject.optString("IdpIdentifier"));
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

    protected void setUserState(final UserStateDetails userStateDetails) {
        int equals = userStateDetails.equals(this.userStateDetails) ^ 1;
        this.userStateDetails = userStateDetails;
        if (equals != 0) {
            synchronized (this.listeners) {
                for (final UserStateListener userStateListener : this.listeners) {
                    new Thread(new Runnable() {
                        public void run() {
                            userStateListener.onUserStateChanged(userStateDetails);
                        }
                    }).start();
                }
            }
        }
    }

    protected boolean isNetworkAvailable(Context context) {
        try {
            Class.forName("androidx.core.content.ContextCompat");
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                return false;
            }
        } catch (Throwable e) {
            Log.w(TAG, "Could not check if ACCESS_NETWORK_STATE permission is available.", e);
        }
        try {
            context = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (!(context == null || context.isConnected() == null)) {
                return true;
            }
        } catch (Context context2) {
            Log.w(TAG, "Could not access network state", context2);
        }
        return false;
    }

    boolean isUserpoolsSignedIn() {
        return this.userpoolsLoginKey.equals(this.mStore.get("provider"));
    }

    @androidx.annotation.AnyThread
    public java.lang.String getUsername() {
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
        r4 = this;
        r0 = 0;
        r1 = r4.userpoolsLoginKey;	 Catch:{ Exception -> 0x001b }
        r2 = r4.mStore;	 Catch:{ Exception -> 0x001b }
        r3 = "provider";	 Catch:{ Exception -> 0x001b }
        r2 = r2.get(r3);	 Catch:{ Exception -> 0x001b }
        r1 = r1.equals(r2);	 Catch:{ Exception -> 0x001b }
        if (r1 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x0011:
        r1 = r4.userpool;	 Catch:{ Exception -> 0x001b }
        r1 = r1.getCurrentUser();	 Catch:{ Exception -> 0x001b }
        r0 = r1.getUserId();	 Catch:{ Exception -> 0x001b }
    L_0x001b:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.AWSMobileClient.getUsername():java.lang.String");
    }

    @WorkerThread
    public UserStateDetails currentUserState() {
        try {
            return (UserStateDetails) _currentUserState().await();
        } catch (Throwable e) {
            throw new RuntimeException("Failed to retrieve user state.", e);
        }
    }

    @AnyThread
    public void currentUserState(Callback<UserStateDetails> callback) {
        _currentUserState().async(callback);
    }

    ReturningRunnable<UserStateDetails> _currentUserState() {
        return new ReturningRunnable<UserStateDetails>() {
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
            userStateListener = this.listeners.indexOf(userStateListener);
            if (userStateListener != -1) {
                this.listeners.remove(userStateListener);
                return true;
            }
            return null;
        }
    }

    String getLoginKey() {
        return this.userpoolsLoginKey;
    }

    @AnyThread
    public boolean isSignedIn() {
        int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$UserState[getUserStateDetails(true).getUserState().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i != 4) {
            if (i != 5) {
                throw new IllegalStateException("Unknown user state, please report this exception");
            }
        }
        return false;
    }

    protected boolean waitForSignIn() {
        try {
            this.mWaitForSignInLock.lock();
            this.mSignedOutWaitLatch = new CountDownLatch(1);
            boolean z = false;
            UserStateDetails userStateDetails = getUserStateDetails(false);
            String str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("waitForSignIn: userState:");
            stringBuilder.append(userStateDetails.getUserState());
            Log.d(str, stringBuilder.toString());
            int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$UserState[userStateDetails.getUserState().ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    if (userStateDetails.getException() != null) {
                        if (!isSignedOutRelatedException(userStateDetails.getException())) {
                            throw userStateDetails.getException();
                        }
                    }
                    setUserState(userStateDetails);
                    this.mSignedOutWaitLatch.await();
                    z = getUserStateDetails(false).getUserState().equals(UserState.SIGNED_IN);
                } else if (i == 4 || i == 5) {
                    setUserState(userStateDetails);
                } else {
                    this.mWaitForSignInLock.unlock();
                    return false;
                }
                this.mWaitForSignInLock.unlock();
                return z;
            }
            setUserState(userStateDetails);
            this.mWaitForSignInLock.unlock();
            return true;
        } catch (Throwable e) {
            throw new AmazonClientException("Operation requires a signed-in state", e);
        } catch (Throwable th) {
            this.mWaitForSignInLock.unlock();
        }
    }

    Map<String, String> getSignInDetailsMap() {
        return this.mStore.get("provider", TOKEN_KEY);
    }

    String _getCachedIdentityId() {
        return this.mStore.get(IDENTITY_ID_KEY);
    }

    boolean isSignedOutRelatedException(Exception exception) {
        if (exception == null) {
            return false;
        }
        if (exception instanceof NotAuthorizedException) {
            return true;
        }
        return "No cached session.".equals(exception.getMessage()) && exception.getCause() == null;
    }

    boolean isFederationEnabled() {
        String str = this.mStore.get(FEDERATION_ENABLED_KEY);
        return str != null ? str.equals("true") : true;
    }

    SignInMode getSignInMode() {
        return SignInMode.fromString(this.mStore.get(SIGN_IN_MODE));
    }

    private boolean hasFederatedToken(String str, String str2) {
        if (str2 != null) {
            if (!str2.isEmpty()) {
                str2 = str2.equals(this.mFederatedLoginsMap.get(str));
                String str3 = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("hasFederatedToken: ");
                stringBuilder.append(str2);
                stringBuilder.append(" provider: ");
                stringBuilder.append(str);
                Log.d(str3, stringBuilder.toString());
                return str2;
            }
        }
        return null;
    }

    @AnyThread
    public void signIn(String str, String str2, Map<String, String> map, Callback<SignInResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_signIn(str, str2, map, internalCallback));
    }

    @WorkerThread
    public SignInResult signIn(String str, String str2, Map<String, String> map) throws Exception {
        Object internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_signIn(str, str2, map, internalCallback));
    }

    private Runnable _signIn(String str, String str2, Map<String, String> map, Callback<SignInResult> callback) {
        this.signInCallback = callback;
        this.signInState = null;
        this.mStore.set(SIGN_IN_MODE, SignInMode.SIGN_IN.toString());
        final String str3 = str;
        final String str4 = str2;
        final Map<String, String> map2 = map;
        final Callback<SignInResult> callback2 = callback;
        return new Runnable() {
            public void run() {
                try {
                    AWSMobileClient.this.userpool.getUser(str3).getSession(new AuthenticationHandler() {
                        public void onSuccess(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice) {
                            try {
                                AWSMobileClient.this.mCognitoUserSession = cognitoUserSession;
                                AWSMobileClient.this.signInState = SignInState.DONE;
                            } catch (CognitoUserSession cognitoUserSession2) {
                                AWSMobileClient.this.signInCallback.onError(cognitoUserSession2);
                                AWSMobileClient.this.signInCallback = null;
                            }
                            try {
                                if (AWSMobileClient.this.isFederationEnabled() != null) {
                                    AWSMobileClient.this.federatedSignInWithoutAssigningState(AWSMobileClient.this.userpoolsLoginKey, AWSMobileClient.this.mCognitoUserSession.getIdToken().getJWTToken());
                                }
                                AWSMobileClient.this.releaseSignInWait();
                                cognitoUserSession2 = AWSMobileClient.this;
                                cognitoDevice = new UserStateDetails(UserState.SIGNED_IN, cognitoUserSession2.getSignInDetailsMap());
                            } catch (CognitoUserSession cognitoUserSession22) {
                                Log.w(AWSMobileClient.TAG, "Failed to federate tokens during sign-in", cognitoUserSession22);
                                cognitoUserSession22 = AWSMobileClient.this;
                                cognitoDevice = new UserStateDetails(UserState.SIGNED_IN, cognitoUserSession22.getSignInDetailsMap());
                            } catch (Throwable th) {
                                cognitoDevice = AWSMobileClient.this;
                                cognitoDevice.setUserState(new UserStateDetails(UserState.SIGNED_IN, cognitoDevice.getSignInDetailsMap()));
                            }
                            cognitoUserSession22.setUserState(cognitoDevice);
                            AWSMobileClient.this.signInCallback.onResult(SignInResult.DONE);
                        }

                        public void getAuthenticationDetails(AuthenticationContinuation authenticationContinuation, String str) {
                            str = "authenticationFlowType";
                            String str2 = "Auth";
                            Log.d(AWSMobileClient.TAG, "Sending password.");
                            try {
                                if (AWSMobileClient.this.awsConfiguration.optJsonObject(str2) == null || !AWSMobileClient.this.awsConfiguration.optJsonObject(str2).has(str) || AWSMobileClient.this.awsConfiguration.optJsonObject(str2).getString(str).equals(CognitoServiceConstants.AUTH_TYPE_INIT_CUSTOM_AUTH) == null) {
                                    authenticationContinuation.setAuthenticationDetails(new AuthenticationDetails(str3, str4, map2));
                                    authenticationContinuation.continueTask();
                                }
                                authenticationContinuation.setAuthenticationDetails(new AuthenticationDetails(str3, str4, new HashMap(), map2));
                                authenticationContinuation.continueTask();
                            } catch (String str3) {
                                str3.printStackTrace();
                            }
                        }

                        public void getMFACode(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                            AWSMobileClient.this.signInMfaContinuation = multiFactorAuthenticationContinuation;
                            multiFactorAuthenticationContinuation = multiFactorAuthenticationContinuation.getParameters();
                            AWSMobileClient.this.signInState = SignInState.SMS_MFA;
                            AWSMobileClient.this.signInCallback.onResult(new SignInResult(SignInState.SMS_MFA, new UserCodeDeliveryDetails(multiFactorAuthenticationContinuation.getDestination(), multiFactorAuthenticationContinuation.getDeliveryMedium(), multiFactorAuthenticationContinuation.getAttributeName())));
                        }

                        public void authenticationChallenge(ChallengeContinuation challengeContinuation) {
                            try {
                                AWSMobileClient.this.signInState = SignInState.valueOf(challengeContinuation.getChallengeName());
                                AWSMobileClient.this.signInChallengeContinuation = challengeContinuation;
                                AWSMobileClient.this.signInCallback.onResult(new SignInResult(AWSMobileClient.this.signInState, challengeContinuation.getParameters()));
                            } catch (ChallengeContinuation challengeContinuation2) {
                                AWSMobileClient.this.signInCallback.onError(challengeContinuation2);
                            }
                        }

                        public void onFailure(Exception exception) {
                            AWSMobileClient.this.signInCallback.onError(exception);
                        }
                    });
                } catch (Exception e) {
                    callback2.onError(e);
                }
            }
        };
    }

    @AnyThread
    public void confirmSignIn(String str, Callback<SignInResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmSignIn(str, internalCallback));
    }

    @WorkerThread
    public SignInResult confirmSignIn(String str) throws Exception {
        Object internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_confirmSignIn(str, internalCallback));
    }

    private Runnable _confirmSignIn(final String str, final Callback<SignInResult> callback) {
        return new Runnable() {
            public void run() {
                if (AWSMobileClient.this.signInState == null) {
                    callback.onError(new IllegalStateException("Cannot call confirmSignIn(String, Callback) without initiating sign-in. This call is used for SMS_MFA and NEW_PASSWORD_REQUIRED sign-in state."));
                    return;
                }
                CognitoIdentityProviderContinuation access$600;
                int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$results$SignInState[AWSMobileClient.this.signInState.ordinal()];
                if (i == 1) {
                    AWSMobileClient.this.signInMfaContinuation.setMfaCode(str);
                    access$600 = AWSMobileClient.this.signInMfaContinuation;
                    AWSMobileClient.this.signInCallback = new InternalCallback(callback);
                } else if (i == 2) {
                    ((NewPasswordContinuation) AWSMobileClient.this.signInChallengeContinuation).setPassword(str);
                    access$600 = AWSMobileClient.this.signInChallengeContinuation;
                    AWSMobileClient.this.signInCallback = new InternalCallback(callback);
                } else if (i != 3) {
                    callback.onError(new IllegalStateException("confirmSignIn called on unsupported operation, please file a feature request"));
                    return;
                } else {
                    callback.onError(new IllegalStateException("confirmSignIn called after signIn has succeeded"));
                    return;
                }
                if (access$600 != null) {
                    access$600.continueTask();
                }
            }
        };
    }

    @AnyThread
    public void confirmSignIn(Map<String, String> map, Map<String, String> map2, Callback<SignInResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmSignIn(map, internalCallback, map2));
    }

    @WorkerThread
    public SignInResult confirmSignIn(Map<String, String> map, Map<String, String> map2) throws Exception {
        Object internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_confirmSignIn(map, internalCallback, map2));
    }

    @AnyThread
    public void confirmSignIn(Map<String, String> map, Callback<SignInResult> callback) {
        confirmSignIn(map, null, callback);
    }

    @WorkerThread
    public SignInResult confirmSignIn(Map<String, String> map) throws Exception {
        Object internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.await(_confirmSignIn(map, internalCallback, null));
    }

    private Runnable _confirmSignIn(final Map<String, String> map, final Callback<SignInResult> callback, final Map<String, String> map2) {
        return new Runnable() {
            public void run() {
                if (AWSMobileClient.this.signInState == null) {
                    callback.onError(new IllegalStateException("Cannot call confirmSignIn(Map<String, String>, Callback) without initiating sign-in. This call is used for CUSTOM_CHALLENGE sign-in state."));
                    return;
                }
                CognitoIdentityProviderContinuation cognitoIdentityProviderContinuation;
                int i = AnonymousClass27.$SwitchMap$com$amazonaws$mobile$client$results$SignInState[AWSMobileClient.this.signInState.ordinal()];
                if (i == 1) {
                    callback.onError(new IllegalStateException("Please use confirmSignIn(String, Callback) for SMS_MFA challenges"));
                } else if (i != 2) {
                    if (i == 3) {
                        cognitoIdentityProviderContinuation = null;
                        callback.onError(new IllegalStateException("confirmSignIn called after signIn has succeeded"));
                        if (cognitoIdentityProviderContinuation != null) {
                            cognitoIdentityProviderContinuation.continueTask();
                        }
                    } else if (i != 4) {
                        callback.onError(new IllegalStateException("confirmSignIn called on unsupported operation, please file a feature request"));
                        return;
                    }
                }
                for (String str : map.keySet()) {
                    AWSMobileClient.this.signInChallengeContinuation.setChallengeResponse(str, (String) map.get(str));
                }
                cognitoIdentityProviderContinuation = AWSMobileClient.this.signInChallengeContinuation;
                AWSMobileClient.this.signInCallback = new InternalCallback(callback);
                if (SignInState.CUSTOM_CHALLENGE.equals(AWSMobileClient.this.signInState)) {
                    AWSMobileClient.this.signInChallengeContinuation.setClientMetaData(map2);
                }
                if (cognitoIdentityProviderContinuation != null) {
                    cognitoIdentityProviderContinuation.continueTask();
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
        String str2 = "Auth";
        if (this.awsConfiguration.optJsonObject(str2) != null) {
            String str3 = "OAuth";
            if (this.awsConfiguration.optJsonObject(str2).has(str3)) {
                try {
                    str = this.awsConfiguration.optJsonObject(str2).getJSONObject(str3).toString();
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
            public Void run() throws Exception {
                if (signOutOptions.isSignOutGlobally()) {
                    GlobalSignOutRequest globalSignOutRequest = new GlobalSignOutRequest();
                    globalSignOutRequest.setAccessToken(AWSMobileClient.this.getTokens().getAccessToken().getTokenString());
                    AWSMobileClient.this.userpoolLL.globalSignOut(globalSignOutRequest);
                }
                if (signOutOptions.isInvalidateTokens()) {
                    AWSMobileClient aWSMobileClient = AWSMobileClient.this;
                    Auth auth = aWSMobileClient.hostedUI;
                    if (auth != null) {
                        auth.signOut();
                    } else if (aWSMobileClient.mOAuth2Client != null) {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        JSONObject hostedUIJSON = AWSMobileClient.this.getHostedUIJSON();
                        Uri.Builder buildUpon = Uri.parse(hostedUIJSON.getString("SignOutURI")).buildUpon();
                        String str = "SignOutRedirectURI";
                        if (AWSMobileClient.this.getHostedUIJSON().optString(str, null) != null) {
                            buildUpon.appendQueryParameter("redirect_uri", AWSMobileClient.this.getHostedUIJSON().getString(str));
                        }
                        hostedUIJSON = hostedUIJSON.getJSONObject("SignOutQueryParameters");
                        if (hostedUIJSON != null) {
                            Iterator keys = hostedUIJSON.keys();
                            while (keys.hasNext()) {
                                str = (String) keys.next();
                                buildUpon.appendQueryParameter(str, hostedUIJSON.getString(str));
                            }
                        }
                        final Exception[] exceptionArr = new Exception[1];
                        AWSMobileClient.this.mOAuth2Client.signOut(buildUpon.build(), new Callback<Void>() {
                            public void onResult(Void voidR) {
                                countDownLatch.countDown();
                            }

                            public void onError(Exception exception) {
                                exceptionArr[0] = exception;
                                countDownLatch.countDown();
                            }
                        });
                        countDownLatch.await();
                        if (exceptionArr[0] != null) {
                            throw exceptionArr[0];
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

    protected void federatedSignInWithoutAssigningState(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.await(_federatedSignIn(str, str2, null, internalCallback, false));
    }

    protected void federatedSignInWithoutAssigningState(String str, String str2, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.async(_federatedSignIn(str, str2, null, internalCallback, false));
    }

    private Runnable _federatedSignIn(String str, String str2, FederatedSignInOptions federatedSignInOptions, Callback<UserStateDetails> callback, boolean z) {
        final Map hashMap = new HashMap();
        this.mStore.set(SIGN_IN_MODE, SignInMode.FEDERATED_SIGN_IN.toString());
        try {
            hashMap.put(str, str2);
            Log.d(TAG, String.format("_federatedSignIn: Putting provider and token in store", new Object[0]));
            Map hashMap2 = new HashMap();
            hashMap2.put("provider", str);
            hashMap2.put(TOKEN_KEY, str2);
            hashMap2.put(FEDERATION_ENABLED_KEY, "true");
            if (IdentityProvider.DEVELOPER.equals(str)) {
                if (federatedSignInOptions == null) {
                    callback.onError(new Exception("Developer authenticated identities require theidentity id to be specified in FederatedSignInOptions"));
                }
                hashMap2.put(IDENTITY_ID_KEY, federatedSignInOptions.getCognitoIdentityId());
            }
            if (!(federatedSignInOptions == null || StringUtils.isBlank(federatedSignInOptions.getCustomRoleARN()))) {
                hashMap2.put(CUSTOM_ROLE_ARN_KEY, federatedSignInOptions.getCustomRoleARN());
            }
            this.mStore.set(hashMap2);
        } catch (FederatedSignInOptions federatedSignInOptions2) {
            callback.onError(federatedSignInOptions2);
        }
        final Callback<UserStateDetails> callback2 = callback;
        final String str3 = str2;
        final String str4 = str;
        final boolean z2 = z;
        return new Runnable() {
            public void run() {
                try {
                    if (AWSMobileClient.this.cognitoIdentity == null) {
                        callback2.onError(new Exception("Federation is not enabled, please check if you have CognitoIdentity configured."));
                        return;
                    }
                    if (!str3.equals(AWSMobileClient.this.mFederatedLoginsMap.get(str4))) {
                        AWSMobileClient.this.cognitoIdentity.clear();
                        AWSMobileClient.this.cognitoIdentity.setLogins(hashMap);
                    }
                    UserStateDetails userStateDetails = AWSMobileClient.this.getUserStateDetails(true);
                    AWSMobileClient.this.federateWithCognitoIdentity(str4, str3);
                    callback2.onResult(userStateDetails);
                    end(userStateDetails);
                } catch (Throwable e) {
                    Map hashMap = new HashMap();
                    hashMap.put("provider", null);
                    hashMap.put(AWSMobileClient.TOKEN_KEY, null);
                    hashMap.put(AWSMobileClient.FEDERATION_ENABLED_KEY, null);
                    hashMap.put(AWSMobileClient.IDENTITY_ID_KEY, null);
                    hashMap.put(AWSMobileClient.CUSTOM_ROLE_ARN_KEY, null);
                    AWSMobileClient.this.mStore.set(hashMap);
                    callback2.onError(new RuntimeException("Error in federating the token.", e));
                }
            }

            private void end(UserStateDetails userStateDetails) {
                if (z2) {
                    AWSMobileClient.this.setUserState(userStateDetails);
                }
            }
        };
    }

    protected void federateWithCognitoIdentity(String str, String str2) {
        synchronized (this.federateWithCognitoIdentityLockObject) {
            if (!hasFederatedToken(str, str2)) {
                if (IdentityProvider.DEVELOPER.equals(str)) {
                    this.provider.setDeveloperAuthenticated(this.mStore.get(IDENTITY_ID_KEY), str2);
                } else {
                    this.provider.setNotDeveloperAuthenticated();
                }
                Object obj = this.mStore.get(CUSTOM_ROLE_ARN_KEY);
                if (!StringUtils.isBlank(obj)) {
                    this.cognitoIdentity.setCustomRoleArn(obj);
                }
                Map hashMap = new HashMap();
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
        Object internalCallback = new InternalCallback();
        return (Tokens) internalCallback.await(_getTokens(internalCallback, true));
    }

    @AnyThread
    public void getTokens(Callback<Tokens> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_getTokens(internalCallback, true));
    }

    protected Tokens getTokens(boolean z) throws Exception {
        Object internalCallback = new InternalCallback();
        return (Tokens) internalCallback.await(_getTokens(internalCallback, z));
    }

    private Runnable _getTokens(final Callback<Tokens> callback, final boolean z) {
        return new Runnable() {
            public void run() {
                String str = (String) AWSMobileClient.this.getSignInDetailsMap().get("provider");
                if (str != null) {
                    if (!AWSMobileClient.this.userpoolsLoginKey.equals(str)) {
                        callback.onError(new Exception("getTokens does not support retrieving tokens for federated sign-in"));
                        return;
                    }
                }
                if (!z || AWSMobileClient.this.waitForSignIn()) {
                    if (!AWSMobileClient.this.isUserpoolsSignedIn()) {
                        callback.onError(new Exception("You must be signed-in with Cognito Userpools to be able to use getTokens"));
                    }
                    if (AWSMobileClient.this.getSignInMode().equals(SignInMode.HOSTED_UI)) {
                        AWSMobileClient.this._getHostedUITokens(callback);
                        return;
                    } else if (AWSMobileClient.this.getSignInMode().equals(SignInMode.OAUTH2)) {
                        callback.onError(new Exception("Tokens are not supported for OAuth2"));
                        return;
                    } else {
                        try {
                            AWSMobileClient.this.userpool.getCurrentUser().getSession(new AuthenticationHandler() {
                                public void onSuccess(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice) {
                                    try {
                                        AWSMobileClient.this.mCognitoUserSession = cognitoUserSession;
                                        callback.onResult(new Tokens(cognitoUserSession.getAccessToken().getJWTToken(), cognitoUserSession.getIdToken().getJWTToken(), cognitoUserSession.getRefreshToken().getToken()));
                                    } catch (CognitoUserSession cognitoUserSession2) {
                                        callback.onError(cognitoUserSession2);
                                    }
                                }

                                public void getAuthenticationDetails(AuthenticationContinuation authenticationContinuation, String str) {
                                    signalTokensNotAvailable(null);
                                }

                                public void getMFACode(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                                    signalTokensNotAvailable(null);
                                }

                                public void authenticationChallenge(ChallengeContinuation challengeContinuation) {
                                    signalTokensNotAvailable(null);
                                }

                                public void onFailure(Exception exception) {
                                    signalTokensNotAvailable(exception);
                                }

                                private void signalTokensNotAvailable(Exception exception) {
                                    Log.w(AWSMobileClient.TAG, "signalTokensNotAvailable");
                                    callback.onError(new Exception("No cached session.", exception));
                                }
                            });
                        } catch (Exception e) {
                            callback.onError(e);
                        }
                        return;
                    }
                }
                callback.onError(new Exception("getTokens does not support retrieving tokens while signed-out"));
            }
        };
    }

    private void _getHostedUITokens(final Callback<Tokens> callback) {
        this.hostedUI = this.hostedUI.getCurrentUser();
        this.hostedUI.setAuthHandler(new AuthHandler() {
            public void onSuccess(AuthUserSession authUserSession) {
                callback.onResult(new Tokens(authUserSession.getAccessToken().getJWTToken(), authUserSession.getIdToken().getJWTToken(), authUserSession.getRefreshToken().getToken()));
            }

            public void onSignout() {
                callback.onError(new Exception("No cached session."));
            }

            public void onFailure(Exception exception) {
                callback.onError(new Exception("No cached session.", exception));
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

    private Runnable _signUp(String str, String str2, Map<String, String> map, Map<String, String> map2, Callback<SignUpResult> callback) {
        final Map<String, String> map3 = map;
        final String str3 = str;
        final String str4 = str2;
        final Map<String, String> map4 = map2;
        final Callback<SignUpResult> callback2 = callback;
        return new Runnable() {
            public void run() {
                CognitoUserAttributes cognitoUserAttributes = new CognitoUserAttributes();
                for (String str : map3.keySet()) {
                    cognitoUserAttributes.addAttribute(str, (String) map3.get(str));
                }
                AWSMobileClient.this.userpool.signUp(str3, str4, cognitoUserAttributes, map4, new SignUpHandler() {
                    public void onSuccess(CognitoUser cognitoUser, com.amazonaws.services.cognitoidentityprovider.model.SignUpResult signUpResult) {
                        AWSMobileClient.this.signUpUser = cognitoUser;
                        if (signUpResult == null) {
                            callback2.onError(new Exception("SignUpResult received is null"));
                            return;
                        }
                        if (signUpResult.getCodeDeliveryDetails() == null) {
                            callback2.onResult(new SignUpResult(signUpResult.getUserConfirmed().booleanValue(), null, signUpResult.getUserSub()));
                        } else {
                            callback2.onResult(new SignUpResult(signUpResult.getUserConfirmed().booleanValue(), new UserCodeDeliveryDetails(signUpResult.getCodeDeliveryDetails().getDestination(), signUpResult.getCodeDeliveryDetails().getDeliveryMedium(), signUpResult.getCodeDeliveryDetails().getAttributeName()), signUpResult.getUserSub()));
                        }
                    }

                    public void onFailure(Exception exception) {
                        callback2.onError(exception);
                    }
                });
            }
        };
    }

    @AnyThread
    public void confirmSignUp(String str, String str2, Callback<SignUpResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmSignUp(str, str2, internalCallback));
    }

    @WorkerThread
    public SignUpResult confirmSignUp(String str, String str2) throws Exception {
        Object internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.await(_confirmSignUp(str, str2, internalCallback));
    }

    private Runnable _confirmSignUp(final String str, final String str2, final Callback<SignUpResult> callback) {
        return new Runnable() {
            public void run() {
                AWSMobileClient.this.userpool.getUser(str).confirmSignUp(str2, false, new GenericHandler() {
                    public void onSuccess() {
                        callback.onResult(new SignUpResult(true, null, null));
                        AWSMobileClient.this.signUpUser = null;
                    }

                    public void onFailure(Exception exception) {
                        callback.onError(exception);
                    }
                });
            }
        };
    }

    @AnyThread
    public void resendSignUp(String str, Callback<SignUpResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_resendSignUp(str, internalCallback));
    }

    @WorkerThread
    public SignUpResult resendSignUp(String str) throws Exception {
        Object internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.await(_resendSignUp(str, internalCallback));
    }

    private Runnable _resendSignUp(final String str, final Callback<SignUpResult> callback) {
        return new Runnable() {
            public void run() {
                AWSMobileClient.this.userpool.getUser(str).resendConfirmationCodeInBackground(new VerificationHandler() {
                    public void onSuccess(CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails) {
                        callback.onResult(new SignUpResult(false, new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.getDestination(), cognitoUserCodeDeliveryDetails.getDeliveryMedium(), cognitoUserCodeDeliveryDetails.getAttributeName()), null));
                    }

                    public void onFailure(Exception exception) {
                        callback.onError(exception);
                    }
                });
            }
        };
    }

    @AnyThread
    public void forgotPassword(String str, Callback<ForgotPasswordResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_forgotPassword(str, internalCallback));
    }

    @WorkerThread
    public ForgotPasswordResult forgotPassword(String str) throws Exception {
        Object internalCallback = new InternalCallback();
        return (ForgotPasswordResult) internalCallback.await(_forgotPassword(str, internalCallback));
    }

    private Runnable _forgotPassword(final String str, final Callback<ForgotPasswordResult> callback) {
        return new Runnable() {
            public void run() {
                AWSMobileClient.this.forgotPasswordCallback = new InternalCallback(callback);
                AWSMobileClient.this.userpool.getUser(str).forgotPasswordInBackground(new ForgotPasswordHandler() {
                    public void onSuccess() {
                        AWSMobileClient.this.forgotPasswordCallback.onResult(new ForgotPasswordResult(ForgotPasswordState.DONE));
                    }

                    public void getResetCode(ForgotPasswordContinuation forgotPasswordContinuation) {
                        AWSMobileClient.this.forgotPasswordContinuation = forgotPasswordContinuation;
                        ForgotPasswordResult forgotPasswordResult = new ForgotPasswordResult(ForgotPasswordState.CONFIRMATION_CODE);
                        forgotPasswordContinuation = forgotPasswordContinuation.getParameters();
                        forgotPasswordResult.setParameters(new UserCodeDeliveryDetails(forgotPasswordContinuation.getDestination(), forgotPasswordContinuation.getDeliveryMedium(), forgotPasswordContinuation.getAttributeName()));
                        AWSMobileClient.this.forgotPasswordCallback.onResult(forgotPasswordResult);
                    }

                    public void onFailure(Exception exception) {
                        AWSMobileClient.this.forgotPasswordCallback.onError(exception);
                    }
                });
            }
        };
    }

    @AnyThread
    public void confirmForgotPassword(String str, String str2, Callback<ForgotPasswordResult> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmForgotPassword(str, str2, internalCallback));
    }

    @WorkerThread
    public ForgotPasswordResult confirmForgotPassword(String str, String str2) throws Exception {
        Object internalCallback = new InternalCallback();
        return (ForgotPasswordResult) internalCallback.await(_confirmForgotPassword(str, str2, internalCallback));
    }

    private Runnable _confirmForgotPassword(final String str, final String str2, final Callback<ForgotPasswordResult> callback) {
        return new Runnable() {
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
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_changePassword(str, str2, internalCallback));
    }

    @WorkerThread
    public void changePassword(String str, String str2) throws Exception {
        Object internalCallback = new InternalCallback();
        internalCallback.await(_changePassword(str, str2, internalCallback));
    }

    private Runnable _changePassword(final String str, final String str2, final Callback<Void> callback) {
        return new Runnable() {
            public void run() {
                AWSMobileClient.this.userpool.getCurrentUser().changePassword(str, str2, new GenericHandler() {
                    public void onSuccess() {
                        callback.onResult(null);
                    }

                    public void onFailure(Exception exception) {
                        callback.onError(exception);
                    }
                });
            }
        };
    }

    @AnyThread
    public void getUserAttributes(Callback<Map<String, String>> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_getUserAttributes(internalCallback));
    }

    @WorkerThread
    public Map<String, String> getUserAttributes() throws Exception {
        Object internalCallback = new InternalCallback();
        return (Map) internalCallback.await(_getUserAttributes(internalCallback));
    }

    private Runnable _getUserAttributes(final Callback<Map<String, String>> callback) {
        return new Runnable() {
            public void run() {
                if (AWSMobileClient.this.waitForSignIn()) {
                    AWSMobileClient.this.userpool.getCurrentUser().getDetails(new GetDetailsHandler() {
                        public void onSuccess(CognitoUserDetails cognitoUserDetails) {
                            callback.onResult(cognitoUserDetails.getAttributes().getAttributes());
                        }

                        public void onFailure(Exception exception) {
                            callback.onError(exception);
                        }
                    });
                } else {
                    callback.onError(new Exception("Operation requires a signed-in state"));
                }
            }
        };
    }

    @AnyThread
    public void updateUserAttributes(Map<String, String> map, Callback<List<UserCodeDeliveryDetails>> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_updateUserAttributes(map, internalCallback));
    }

    @WorkerThread
    public List<UserCodeDeliveryDetails> updateUserAttributes(Map<String, String> map) throws Exception {
        Object internalCallback = new InternalCallback();
        return (List) internalCallback.await(_updateUserAttributes(map, internalCallback));
    }

    private Runnable _updateUserAttributes(final Map<String, String> map, final Callback<List<UserCodeDeliveryDetails>> callback) {
        return new Runnable() {
            public void run() {
                if (AWSMobileClient.this.waitForSignIn()) {
                    CognitoUserAttributes cognitoUserAttributes = new CognitoUserAttributes();
                    Map map = map;
                    if (map != null) {
                        for (String str : map.keySet()) {
                            cognitoUserAttributes.addAttribute(str, (String) map.get(str));
                        }
                    }
                    AWSMobileClient.this.userpool.getCurrentUser().updateAttributes(cognitoUserAttributes, new UpdateAttributesHandler() {
                        public void onSuccess(List<CognitoUserCodeDeliveryDetails> list) {
                            List linkedList = new LinkedList();
                            for (CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails : list) {
                                linkedList.add(new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.getDestination(), cognitoUserCodeDeliveryDetails.getDeliveryMedium(), cognitoUserCodeDeliveryDetails.getAttributeName()));
                            }
                            callback.onResult(linkedList);
                        }

                        public void onFailure(Exception exception) {
                            callback.onError(exception);
                        }
                    });
                    return;
                }
                callback.onError(new Exception("Operation requires a signed-in state"));
            }
        };
    }

    @AnyThread
    public void verifyUserAttribute(String str, Callback<UserCodeDeliveryDetails> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_verifyUserAttribute(str, internalCallback));
    }

    @WorkerThread
    public UserCodeDeliveryDetails verifyUserAttribute(String str) throws Exception {
        Object internalCallback = new InternalCallback();
        return (UserCodeDeliveryDetails) internalCallback.await(_verifyUserAttribute(str, internalCallback));
    }

    private Runnable _verifyUserAttribute(final String str, final Callback<UserCodeDeliveryDetails> callback) {
        return new Runnable() {
            public void run() {
                if (AWSMobileClient.this.waitForSignIn()) {
                    AWSMobileClient.this.userpool.getCurrentUser().getAttributeVerificationCodeInBackground(str, new VerificationHandler() {
                        public void onSuccess(CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails) {
                            callback.onResult(new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.getDestination(), cognitoUserCodeDeliveryDetails.getDeliveryMedium(), cognitoUserCodeDeliveryDetails.getAttributeName()));
                        }

                        public void onFailure(Exception exception) {
                            callback.onError(exception);
                        }
                    });
                } else {
                    callback.onError(new Exception("Operation requires a signed-in state"));
                }
            }
        };
    }

    @AnyThread
    public void confirmUpdateUserAttribute(String str, String str2, Callback<Void> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmUserAttribute(str, str2, internalCallback));
    }

    @WorkerThread
    public void confirmUpdateUserAttribute(String str, String str2) throws Exception {
        Object internalCallback = new InternalCallback();
        internalCallback.await(_confirmUserAttribute(str, str2, internalCallback));
    }

    @AnyThread
    public void confirmVerifyUserAttribute(String str, String str2, Callback<Void> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_confirmUserAttribute(str, str2, internalCallback));
    }

    @WorkerThread
    public void confirmVerifyUserAttribute(String str, String str2) throws Exception {
        Object internalCallback = new InternalCallback();
        internalCallback.await(_confirmUserAttribute(str, str2, internalCallback));
    }

    private Runnable _confirmUserAttribute(final String str, final String str2, final Callback<Void> callback) {
        return new Runnable() {
            public void run() {
                if (AWSMobileClient.this.waitForSignIn()) {
                    AWSMobileClient.this.userpool.getCurrentUser().verifyAttribute(str, str2, new GenericHandler() {
                        public void onSuccess() {
                            callback.onResult(null);
                        }

                        public void onFailure(Exception exception) {
                            callback.onError(exception);
                        }
                    });
                } else {
                    callback.onError(new Exception("Operation requires a signed-in state"));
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
        if (oAuth2Client == null || oAuth2Client.handleRedirect(intent.getData()) == null) {
            return null;
        }
        return true;
    }

    @AnyThread
    public void showSignIn(Activity activity, Callback<UserStateDetails> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_showSignIn(activity, SignInUIOptions.builder().build(), internalCallback));
    }

    @WorkerThread
    public UserStateDetails showSignIn(Activity activity) throws Exception {
        Object internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.await(_showSignIn(activity, SignInUIOptions.builder().build(), internalCallback));
    }

    @AnyThread
    public void showSignIn(Activity activity, SignInUIOptions signInUIOptions, Callback<UserStateDetails> callback) {
        Object internalCallback = new InternalCallback(callback);
        internalCallback.async(_showSignIn(activity, signInUIOptions, internalCallback));
    }

    @WorkerThread
    public UserStateDetails showSignIn(Activity activity, SignInUIOptions signInUIOptions) throws Exception {
        Object internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.await(_showSignIn(activity, signInUIOptions, internalCallback));
    }

    private Runnable _showSignIn(Activity activity, SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        if (signInUIOptions.getHostedUIOptions() == null) {
            return _showSignInDropInUI(activity, signInUIOptions, callback);
        }
        JSONObject hostedUIJSON = getHostedUIJSON();
        if (hostedUIJSON == null) {
            return new Runnable() {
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
            public void run() {
                JSONObject jSONObject;
                String str = "AppClientId";
                String str2 = "client_id";
                String str3 = "SignInRedirectURI";
                String str4 = "redirect_uri";
                final HostedUIOptions hostedUIOptions = signInUIOptions.getHostedUIOptions();
                JSONObject hostedUIJSONFromJSON = AWSMobileClient.this.getHostedUIJSONFromJSON();
                if (hostedUIJSONFromJSON == null) {
                    callback.onError(new Exception("Could not create OAuth configuration object"));
                }
                Boolean federationEnabled = hostedUIOptions.getFederationEnabled();
                String str5 = "true";
                String str6 = AWSMobileClient.FEDERATION_ENABLED_KEY;
                if (federationEnabled != null) {
                    AWSMobileClientStore aWSMobileClientStore = AWSMobileClient.this.mStore;
                    if (!hostedUIOptions.getFederationEnabled().booleanValue()) {
                        str5 = "false";
                    }
                    aWSMobileClientStore.set(str6, str5);
                } else {
                    AWSMobileClient.this.mStore.set(str6, str5);
                }
                AWSMobileClient.this.mStore.set(AWSMobileClient.SIGN_IN_MODE, SignInMode.OAUTH2.toString());
                if (AWSMobileClient.this.isFederationEnabled()) {
                    if (hostedUIOptions.getFederationProviderName() == null) {
                        throw new IllegalArgumentException("OAuth flow requires a federation provider name if federation is enabled.");
                    }
                }
                if (hostedUIOptions.getSignOutQueryParameters() != null) {
                    try {
                        jSONObject = new JSONObject();
                        for (Entry entry : hostedUIOptions.getSignOutQueryParameters().entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                        hostedUIJSONFromJSON.put("SignOutQueryParameters", jSONObject);
                    } catch (Throwable e) {
                        callback.onError(new Exception("Failed to construct sign-out query parameters", e));
                        return;
                    }
                }
                if (hostedUIOptions.getTokenQueryParameters() != null) {
                    try {
                        jSONObject = new JSONObject();
                        for (Entry entry2 : hostedUIOptions.getTokenQueryParameters().entrySet()) {
                            jSONObject.put((String) entry2.getKey(), entry2.getValue());
                        }
                        hostedUIJSONFromJSON.put("TokenQueryParameters", jSONObject);
                    } catch (Throwable e2) {
                        callback.onError(new Exception("Failed to construct token query parameters", e2));
                        return;
                    }
                }
                AWSMobileClient.this.mStore.set(AWSMobileClient.HOSTED_UI_KEY, hostedUIJSONFromJSON.toString());
                try {
                    Uri.Builder buildUpon = Uri.parse(hostedUIJSONFromJSON.getString("SignInURI")).buildUpon();
                    if (hostedUIOptions.getSignInQueryParameters() != null) {
                        for (Entry entry22 : hostedUIOptions.getSignInQueryParameters().entrySet()) {
                            buildUpon.appendQueryParameter((String) entry22.getKey(), (String) entry22.getValue());
                        }
                    }
                    buildUpon.appendQueryParameter(str4, hostedUIJSONFromJSON.getString(str3));
                    buildUpon.appendQueryParameter(OAuth2Constants.SCOPES, hostedUIJSONFromJSON.getJSONArray("Scopes").join(ConstantUtils.PLACEHOLDER_STR_ONE));
                    buildUpon.appendQueryParameter(str2, hostedUIJSONFromJSON.getString(str));
                    final Map hashMap = new HashMap();
                    try {
                        Uri.Builder buildUpon2 = Uri.parse(hostedUIJSONFromJSON.getString("TokenURI")).buildUpon();
                        if (hostedUIOptions.getSignInQueryParameters() != null) {
                            for (Entry entry3 : hostedUIOptions.getTokenQueryParameters().entrySet()) {
                                buildUpon2.appendQueryParameter((String) entry3.getKey(), (String) entry3.getValue());
                            }
                        }
                        hashMap.put(str2, hostedUIJSONFromJSON.getString(str));
                        hashMap.put(str4, hostedUIJSONFromJSON.getString(str3));
                        final Uri build = buildUpon2.build();
                        AWSMobileClient.this.mOAuth2Client.authorize(buildUpon.build(), new Callback<AuthorizeResponse>() {
                            public void onResult(AuthorizeResponse authorizeResponse) {
                                Log.i(AWSMobileClient.TAG, "onResult: OAuth2 callback occurred, exchanging code for token");
                                AWSMobileClient.this.mOAuth2Client.requestTokens(build, new HashMap(), hashMap, authorizeResponse.getCode(), new Callback<OAuth2Tokens>() {
                                    public void onResult(OAuth2Tokens oAuth2Tokens) {
                                        if (AWSMobileClient.this.isFederationEnabled()) {
                                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                            AWSMobileClient.this.federatedSignInWithoutAssigningState(hostedUIOptions.getFederationProviderName(), oAuth2Tokens.getIdToken(), new Callback<UserStateDetails>() {
                                                public void onResult(UserStateDetails userStateDetails) {
                                                    userStateDetails = AWSMobileClient.this.getUserStateDetails(false);
                                                    callback.onResult(userStateDetails);
                                                    AWSMobileClient.this.setUserState(userStateDetails);
                                                }

                                                public void onError(Exception exception) {
                                                    exception = AWSMobileClient.this.getUserStateDetails(false);
                                                    callback.onResult(exception);
                                                    AWSMobileClient.this.setUserState(exception);
                                                }
                                            });
                                            return;
                                        }
                                        oAuth2Tokens = AWSMobileClient.this.getUserStateDetails(false);
                                        callback.onResult(oAuth2Tokens);
                                        AWSMobileClient.this.setUserState(oAuth2Tokens);
                                    }

                                    public void onError(Exception exception) {
                                        callback.onError(exception);
                                    }
                                });
                            }

                            public void onError(Exception exception) {
                                callback.onError(exception);
                            }
                        });
                    } catch (Throwable e22) {
                        throw new RuntimeException("Failed to construct tokens url for OAuth", e22);
                    }
                } catch (Throwable e222) {
                    throw new RuntimeException("Failed to construct authorization url for OAuth", e222);
                }
            }
        };
    }

    private Runnable _showSignInHostedUI(Activity activity, final SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        return new Runnable() {
            public void run() {
                JSONObject jSONObject;
                JSONObject jSONObject2;
                HostedUIOptions hostedUIOptions = signInUIOptions.getHostedUIOptions();
                Set set = null;
                try {
                    jSONObject = new JSONObject(AWSMobileClient.this.getHostedUIJSONFromJSON().toString());
                } catch (Throwable e) {
                    callback.onError(new Exception("Could not create OAuth configuration object", e));
                    jSONObject = null;
                }
                Boolean federationEnabled = hostedUIOptions.getFederationEnabled();
                String str = "true";
                String str2 = AWSMobileClient.FEDERATION_ENABLED_KEY;
                if (federationEnabled != null) {
                    AWSMobileClientStore aWSMobileClientStore = AWSMobileClient.this.mStore;
                    if (!hostedUIOptions.getFederationEnabled().booleanValue()) {
                        str = "false";
                    }
                    aWSMobileClientStore.set(str2, str);
                } else {
                    AWSMobileClient.this.mStore.set(str2, str);
                }
                if (hostedUIOptions.getSignOutQueryParameters() != null) {
                    try {
                        jSONObject2 = new JSONObject();
                        for (Entry entry : hostedUIOptions.getSignOutQueryParameters().entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("SignOutQueryParameters", jSONObject2);
                    } catch (Throwable e2) {
                        callback.onError(new Exception("Failed to construct sign-out query parameters", e2));
                        return;
                    }
                }
                if (hostedUIOptions.getTokenQueryParameters() != null) {
                    try {
                        jSONObject2 = new JSONObject();
                        for (Entry entry2 : hostedUIOptions.getTokenQueryParameters().entrySet()) {
                            jSONObject2.put((String) entry2.getKey(), entry2.getValue());
                        }
                        jSONObject.put("TokenQueryParameters", jSONObject2);
                    } catch (Throwable e22) {
                        callback.onError(new Exception("Failed to construct token query parameters", e22));
                        return;
                    }
                }
                AWSMobileClient.this.mStore.set(AWSMobileClient.HOSTED_UI_KEY, jSONObject.toString());
                if (hostedUIOptions.getScopes() != null) {
                    set = new HashSet();
                    Collections.addAll(set, hostedUIOptions.getScopes());
                }
                String identityProvider = hostedUIOptions.getIdentityProvider();
                String idpIdentifier = hostedUIOptions.getIdpIdentifier();
                AWSMobileClient.this.mStore.set(AWSMobileClient.SIGN_IN_MODE, SignInMode.HOSTED_UI.toString());
                try {
                    Builder hostedUI = AWSMobileClient.this.getHostedUI(jSONObject);
                    hostedUI.setPersistenceEnabled(AWSMobileClient.this.mIsPersistenceEnabled).setAuthHandler(new AuthHandler() {
                        boolean hasSucceededOnce = null;

                        public void onSuccess(AuthUserSession authUserSession) {
                            Log.d(AWSMobileClient.TAG, "onSuccess: HostedUI signed-in");
                            this.hasSucceededOnce = true;
                            if (AWSMobileClient.this.isFederationEnabled()) {
                                AWSMobileClient aWSMobileClient = AWSMobileClient.this;
                                aWSMobileClient.federatedSignInWithoutAssigningState(aWSMobileClient.userpoolsLoginKey, authUserSession.getIdToken().getJWTToken(), new Callback<UserStateDetails>() {
                                    public void onResult(UserStateDetails userStateDetails) {
                                        Log.d(AWSMobileClient.TAG, "onResult: Federation from the Hosted UI succeeded");
                                    }

                                    public void onError(Exception exception) {
                                        Log.e(AWSMobileClient.TAG, "onError: Federation from the Hosted UI failed", exception);
                                    }
                                });
                            }
                            new Thread(new Runnable() {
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

                        public void onFailure(final Exception exception) {
                            if (this.hasSucceededOnce) {
                                Log.d(AWSMobileClient.TAG, "onFailure: Ignoring failure because HostedUI has signaled success at least once.");
                            } else {
                                new Thread(new Runnable() {
                                    public void run() {
                                        callback.onError(exception);
                                    }
                                }).start();
                            }
                        }
                    });
                    if (set != null) {
                        hostedUI.setScopes(set);
                    }
                    if (identityProvider != null) {
                        hostedUI.setIdentityProvider(identityProvider);
                    }
                    if (idpIdentifier != null) {
                        hostedUI.setIdpIdentifier(idpIdentifier);
                    }
                    AWSMobileClient.this.hostedUI = hostedUI.build();
                    AWSMobileClient.this.hostedUI.getSession();
                } catch (Throwable e222) {
                    throw new RuntimeException("Failed to construct HostedUI from awsconfiguration.json", e222);
                }
            }
        };
    }

    private Runnable _showSignInDropInUI(final Activity activity, final SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        return new Runnable() {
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
                    ((SignInUI) AWSMobileClient.this.getClient(AWSMobileClient.this.mContext, SignInUI.class)).login(activity, signInUIOptions.nextActivity() == null ? activity.getClass() : signInUIOptions.nextActivity()).authUIConfiguration(isBackgroundColorFullScreen.build()).enableFederation(false).execute();
                    AWSMobileClient.this.showSignInWaitLatch = new CountDownLatch(1);
                    try {
                        AWSMobileClient.this.showSignInWaitLatch.await();
                        callback.onResult(AWSMobileClient.this.getUserStateDetails(false));
                        Log.d(AWSMobileClient.TAG, "run: showSignIn completed");
                    } catch (Exception e) {
                        callback.onError(e);
                    }
                }
            }
        };
    }

    private void initializeWithBuilder(com.amazonaws.mobile.client.AWSMobileClient.InitializeBuilder r2) {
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
        r1 = this;
        r0 = r2.getAwsConfiguration();
        if (r0 == 0) goto L_0x000c;
    L_0x0006:
        r0 = r2.getAwsConfiguration();
        r1.awsConfiguration = r0;
    L_0x000c:
        r0 = r2.getSignInProviderConfig();
        if (r0 == 0) goto L_0x0018;
    L_0x0012:
        r0 = r2.getSignInProviderConfig();
        r1.signInProviderConfig = r0;
    L_0x0018:
        r2 = r2.getContext();	 Catch:{ Exception -> 0x0022 }
        r0 = r1.startupAuthResultHandler;	 Catch:{ Exception -> 0x0022 }
        r1.fetchCognitoIdentity(r2, r0);	 Catch:{ Exception -> 0x0022 }
        goto L_0x0029;
    L_0x0022:
        r2 = TAG;
        r0 = "Error in initializing the AWSMobileClient. Check if AWS Cloud Config `awsconfiguration.json` is present in the application.";
        android.util.Log.e(r2, r0);
    L_0x0029:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.AWSMobileClient.initializeWithBuilder(com.amazonaws.mobile.client.AWSMobileClient$InitializeBuilder):void");
    }

    public AWSConfigurable getClient(Context context, Class<? extends AWSConfigurable> cls) {
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Retrieving the client instance for class: ");
        stringBuilder.append(cls);
        Log.d(str, stringBuilder.toString());
        AWSConfigurable aWSConfigurable = (AWSConfigurable) this.clientMap.get(cls);
        if (aWSConfigurable == null) {
            try {
                aWSConfigurable = ((AWSConfigurable) cls.newInstance()).initialize(context.getApplicationContext(), this.awsConfiguration);
                this.clientMap.put(cls, aWSConfigurable);
                context = TAG;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Created the new client: ");
                stringBuilder.append(aWSConfigurable.toString());
                Log.d(context, stringBuilder.toString());
            } catch (Context context2) {
                String str2 = TAG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Error occurred in creating and initializing client. Check the context and the clientClass passed in: ");
                stringBuilder2.append(cls);
                Log.e(str2, stringBuilder2.toString(), context2);
            }
        }
        return aWSConfigurable;
    }

    private void fetchCognitoIdentity(Context context, StartupAuthResultHandler startupAuthResultHandler) {
        try {
            Log.d(TAG, "Fetching the Cognito Identity.");
            IdentityManager.setDefaultIdentityManager(new IdentityManager(context, this.awsConfiguration));
            if (this.signInProviderConfig == null) {
                registerConfigSignInProviders();
            } else {
                registerUserSignInProvidersWithPermissions();
            }
            resumeSession((Activity) context, startupAuthResultHandler);
        } catch (Context context2) {
            Log.e(TAG, "Error occurred in fetching the Cognito Identity and resuming the auth session", context2);
        }
    }

    private void registerUserSignInProvidersWithPermissions() {
        Log.d(TAG, "Using the SignInProviderConfig supplied by the user.");
        IdentityManager defaultIdentityManager = IdentityManager.getDefaultIdentityManager();
        for (SignInProviderConfig signInProviderConfig : this.signInProviderConfig) {
            defaultIdentityManager.addSignInProvider(signInProviderConfig.getSignInProviderClass());
            if (signInProviderConfig.getProviderPermissions() != null) {
                if (FacebookSignInProvider.class.isInstance(signInProviderConfig.getSignInProviderClass())) {
                    FacebookSignInProvider.setPermissions(signInProviderConfig.getProviderPermissions());
                }
                if (GoogleSignInProvider.class.isInstance(signInProviderConfig.getSignInProviderClass())) {
                    GoogleSignInProvider.setPermissions(signInProviderConfig.getProviderPermissions());
                }
            }
        }
    }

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

    private boolean isConfigurationKeyPresent(String str) {
        return isConfigurationKeyPresent(str, this.awsConfiguration);
    }

    private boolean isConfigurationKeyPresent(java.lang.String r4, com.amazonaws.mobile.config.AWSConfiguration r5) {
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
        r3 = this;
        r0 = 0;
        r5 = r5.optJsonObject(r4);	 Catch:{ Exception -> 0x001e }
        r1 = "GoogleSignIn";	 Catch:{ Exception -> 0x001e }
        r1 = r4.equals(r1);	 Catch:{ Exception -> 0x001e }
        r2 = 1;	 Catch:{ Exception -> 0x001e }
        if (r1 == 0) goto L_0x001a;	 Catch:{ Exception -> 0x001e }
    L_0x000e:
        if (r5 == 0) goto L_0x0019;	 Catch:{ Exception -> 0x001e }
    L_0x0010:
        r1 = "ClientId-WebApp";	 Catch:{ Exception -> 0x001e }
        r4 = r5.getString(r1);	 Catch:{ Exception -> 0x001e }
        if (r4 == 0) goto L_0x0019;
    L_0x0018:
        r0 = 1;
    L_0x0019:
        return r0;
    L_0x001a:
        if (r5 == 0) goto L_0x001d;
    L_0x001c:
        r0 = 1;
    L_0x001d:
        return r0;
    L_0x001e:
        r5 = TAG;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r4 = " not found in `awsconfiguration.json`";
        r1.append(r4);
        r4 = r1.toString();
        android.util.Log.d(r5, r4);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.AWSMobileClient.isConfigurationKeyPresent(java.lang.String, com.amazonaws.mobile.config.AWSConfiguration):boolean");
    }

    private void resumeSession(Activity activity, StartupAuthResultHandler startupAuthResultHandler) {
        IdentityManager.getDefaultIdentityManager().resumeSession(activity, startupAuthResultHandler);
    }
}
