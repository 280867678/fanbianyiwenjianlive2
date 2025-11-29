package com.amazonaws.mobile.client;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.support.annotation.AbstractC0226av;
import android.support.annotation.AbstractC0230d;
import android.support.p019v4.content.ContextCompat;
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
import com.tencent.bugly.Bugly;
import com.tomatolive.library.utils.ConstantUtils;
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

/* loaded from: classes2.dex */
public final class AWSMobileClient implements AWSCredentialsProvider {

    /* renamed from: A */
    private static final String f6567A = "AWSMobileClient";

    /* renamed from: B */
    private static final String f6568B = "customRoleArn";

    /* renamed from: C */
    private static final String f6569C = "CognitoUserPool";

    /* renamed from: D */
    private static final String f6570D = "FacebookSignIn";

    /* renamed from: E */
    private static final String f6571E = "GoogleSignIn";

    /* renamed from: F */
    private static final String f6572F = "ClientId-WebApp";

    /* renamed from: G */
    private static volatile AWSMobileClient f6573G = null;

    /* renamed from: a */
    public static final String f6574a = "AWSMobileClient";

    /* renamed from: b */
    static final String f6575b = "com.amazonaws.mobile.client";

    /* renamed from: c */
    static final String f6576c = "provider";

    /* renamed from: d */
    static final String f6577d = "token";

    /* renamed from: e */
    static final String f6578e = "cognitoIdentityId";

    /* renamed from: f */
    static final String f6579f = "signInMode";

    /* renamed from: g */
    public static final String f6580g = "hostedUI";

    /* renamed from: h */
    static final String f6581h = "isFederationEnabled";

    /* renamed from: i */
    public static final String f6582i = "NEW_PASSWORD";

    /* renamed from: j */
    public static final String f6583j = "userAttributes.";

    /* renamed from: H */
    private final LinkedHashMap<Class<? extends AWSConfigurable>, AWSConfigurable> f6584H;

    /* renamed from: I */
    private UserStateDetails f6585I;

    /* renamed from: J */
    private Lock f6586J;

    /* renamed from: K */
    private volatile CountDownLatch f6587K;

    /* renamed from: L */
    private Callback<SignInResult> f6588L;

    /* renamed from: M */
    private MultiFactorAuthenticationContinuation f6589M;

    /* renamed from: N */
    private ChallengeContinuation f6590N;

    /* renamed from: O */
    private SignInState f6591O;

    /* renamed from: P */
    private Callback<ForgotPasswordResult> f6592P;

    /* renamed from: Q */
    private ForgotPasswordContinuation f6593Q;

    /* renamed from: R */
    private CognitoUser f6594R;

    /* renamed from: S */
    private AWSCredentialsProvider f6595S;

    /* renamed from: T */
    private SignInProviderConfig[] f6596T;

    /* renamed from: U */
    private StartupAuthResultHandler f6597U;

    /* renamed from: V */
    private AWSStartupHandler f6598V;

    /* renamed from: W */
    private boolean f6599W;

    /* renamed from: X */
    private Object f6600X;

    /* renamed from: Y */
    private volatile CountDownLatch f6601Y;

    /* renamed from: Z */
    private Object f6602Z;

    /* renamed from: aa */
    private Object f6603aa;

    /* renamed from: k */
    AWSConfiguration f6604k;

    /* renamed from: l */
    CognitoCachingCredentialsProvider f6605l;

    /* renamed from: m */
    CognitoUserPool f6606m;

    /* renamed from: n */
    String f6607n;

    /* renamed from: o */
    Context f6608o;

    /* renamed from: p */
    Map<String, String> f6609p;

    /* renamed from: q */
    CognitoUserSession f6610q;

    /* renamed from: r */
    List<UserStateListener> f6611r;

    /* renamed from: s */
    AWSMobileClientStore f6612s;

    /* renamed from: t */
    AWSMobileClientCognitoIdentityProvider f6613t;

    /* renamed from: u */
    DeviceOperations f6614u;

    /* renamed from: v */
    AmazonCognitoIdentityProvider f6615v;

    /* renamed from: w */
    Auth f6616w;

    /* renamed from: x */
    OAuth2Client f6617x;

    /* renamed from: y */
    String f6618y;

    /* renamed from: z */
    boolean f6619z = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum SignInMode {
        SIGN_IN("0"),
        FEDERATED_SIGN_IN("1"),
        HOSTED_UI("2"),
        OAUTH2("3"),
        UNKNOWN("-1");
        
        String encode;

        SignInMode(String str) {
            this.encode = str;
        }

        @Override // java.lang.Enum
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
        if (f6573G == null) {
            this.f6584H = new LinkedHashMap<>();
            this.f6607n = "";
            this.f6586J = new ReentrantLock();
            this.f6609p = new HashMap();
            this.f6611r = new ArrayList();
            this.f6600X = new Object();
            this.f6602Z = new Object();
            this.f6601Y = new CountDownLatch(1);
            this.f6603aa = new Object();
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    public static synchronized AWSMobileClient m65596c() {
        AWSMobileClient aWSMobileClient;
        synchronized (AWSMobileClient.class) {
            if (f6573G == null) {
                f6573G = new AWSMobileClient();
            }
            aWSMobileClient = f6573G;
        }
        return aWSMobileClient;
    }

    /* renamed from: d */
    public AWSConfiguration m65586d() {
        return this.f6604k;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        if (m65564g()) {
            return IdentityManager.m65797a().m65768d().mo65666a();
        }
        if (this.f6605l != null) {
            try {
                if (m65538s()) {
                    Log.d(f6567A, "getCredentials: Validated user is signed-in");
                }
                AWSSessionCredentials d = this.f6605l.mo65666a();
                this.f6612s.m65493a(f6578e, this.f6605l.mo66204c());
                return d;
            } catch (NotAuthorizedException e) {
                Log.w(f6567A, "getCredentials: Failed to getCredentials from Cognito Identity", e);
                throw new AmazonClientException("Failed to get credentials from Cognito Identity", e);
            } catch (Exception e2) {
                throw new AmazonClientException("Failed to get credentials from Cognito Identity", e2);
            }
        } else {
            throw new AmazonClientException("Cognito Identity not configured");
        }
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        if (m65564g()) {
            IdentityManager.m65797a().m65768d().mo65615b();
            return;
        }
        CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = this.f6605l;
        if (cognitoCachingCredentialsProvider != null) {
            cognitoCachingCredentialsProvider.mo65615b();
            this.f6612s.m65493a(f6578e, this.f6605l.mo66204c());
            return;
        }
        throw new AmazonClientException("Cognito Identity not configured");
    }

    @AbstractC0226av
    /* renamed from: e */
    public AWSCredentials m65578e() throws Exception {
        return m65669B().m65374c();
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65642a(Callback<AWSCredentials> callback) {
        m65669B().m65377a(callback);
    }

    /* renamed from: B */
    private ReturningRunnable<AWSCredentials> m65669B() {
        return new ReturningRunnable<AWSCredentials>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.1
            /* renamed from: a */
            public AWSCredentials mo65375b() {
                return AWSMobileClient.this.mo65666a();
            }
        };
    }

    @AbstractC0230d
    /* renamed from: f */
    public String m65570f() {
        if (m65564g()) {
            return IdentityManager.m65797a().m65764f();
        }
        CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = this.f6605l;
        if (cognitoCachingCredentialsProvider != null) {
            String g = cognitoCachingCredentialsProvider.m66222g();
            return g == null ? this.f6612s.m65494a(f6578e) : g;
        }
        throw new RuntimeException("Cognito Identity not configured");
    }

    /* renamed from: g */
    boolean m65564g() {
        return this.f6599W;
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65658a(Context context, Callback<UserStateDetails> callback) {
        Context applicationContext = context.getApplicationContext();
        m65657a(applicationContext, new AWSConfiguration(applicationContext), callback);
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65657a(Context context, AWSConfiguration aWSConfiguration, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65613b(context, aWSConfiguration, internalCallback));
    }

    /* renamed from: h */
    CountDownLatch m65559h() {
        return this.f6601Y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$2 */
    /* loaded from: classes2.dex */
    public class RunnableC28772 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callback f6665a;

        /* renamed from: b */
        final /* synthetic */ AWSConfiguration f6666b;

        /* renamed from: c */
        final /* synthetic */ Context f6667c;

        RunnableC28772(Callback callback, AWSConfiguration aWSConfiguration, Context context) {
            this.f6665a = callback;
            this.f6666b = aWSConfiguration;
            this.f6667c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (AWSMobileClient.this.f6603aa) {
                if (AWSMobileClient.this.f6604k != null) {
                    this.f6665a.mo65381a((Callback) AWSMobileClient.this.m65616a(true));
                    return;
                }
                AWSMobileClient.this.f6619z = true;
                try {
                    if (this.f6666b.m65304a("Auth") != null && this.f6666b.m65304a("Auth").has("Persistence")) {
                        AWSMobileClient.this.f6619z = this.f6666b.m65304a("Auth").getBoolean("Persistence");
                    }
                    AWSMobileClient.this.f6608o = this.f6667c.getApplicationContext();
                    AWSMobileClient.this.f6612s = new AWSMobileClientStore(AWSMobileClient.this);
                    final IdentityManager identityManager = new IdentityManager(AWSMobileClient.this.f6608o);
                    identityManager.m65771b(false);
                    identityManager.m65781a(this.f6666b);
                    identityManager.m65778a(AWSMobileClient.this.f6619z);
                    IdentityManager.m65789a(identityManager);
                    identityManager.m65783a(new SignInStateChangeListener() { // from class: com.amazonaws.mobile.client.AWSMobileClient.2.1
                        @Override // com.amazonaws.mobile.auth.core.SignInStateChangeListener
                        /* renamed from: a */
                        public void mo65524a() {
                            Log.d(AWSMobileClient.f6567A, "onUserSignedIn: Updating user state from drop-in UI");
                            AWSMobileClient.this.f6591O = SignInState.DONE;
                            IdentityProvider i = identityManager.m65760i();
                            String d = i.m65742d();
                            AWSMobileClient.this.m65603b(i.m65744b(), d, new Callback<UserStateDetails>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.2.1.1
                                /* renamed from: a  reason: avoid collision after fix types in other method */
                                public void mo65381a(UserStateDetails userStateDetails) {
                                    Log.d(AWSMobileClient.f6567A, "onResult: showSignIn federated");
                                    AWSMobileClient.this.m65638a(AWSMobileClient.this.m65616a(false));
                                    AWSMobileClient.this.m65559h().countDown();
                                }

                                @Override // com.amazonaws.mobile.client.Callback
                                /* renamed from: a */
                                public void mo65382a(Exception exc) {
                                    Log.w(AWSMobileClient.f6567A, "onError: User sign-in had errors from drop-in UI", exc);
                                    AWSMobileClient.this.m65638a(AWSMobileClient.this.m65616a(false));
                                    AWSMobileClient.this.m65559h().countDown();
                                }
                            });
                        }

                        @Override // com.amazonaws.mobile.auth.core.SignInStateChangeListener
                        /* renamed from: b */
                        public void mo65523b() {
                            Log.d(AWSMobileClient.f6567A, "onUserSignedOut: Updating user state from drop-in UI");
                            AWSMobileClient.this.m65638a(AWSMobileClient.this.m65616a(false));
                            AWSMobileClient.this.f6601Y.countDown();
                        }
                    });
                    if (!(this.f6666b.m65304a("CredentialsProvider") == null || this.f6666b.m65304a("CredentialsProvider").optJSONObject("CognitoIdentity") == null)) {
                        try {
                            JSONObject jSONObject = this.f6666b.m65304a("CredentialsProvider").getJSONObject("CognitoIdentity").getJSONObject(this.f6666b.m65303b());
                            String string = jSONObject.getString("PoolId");
                            String string2 = jSONObject.getString("Region");
                            ClientConfiguration clientConfiguration = new ClientConfiguration();
                            clientConfiguration.m66393a("AWSMobileClient " + this.f6666b.m65307a());
                            AmazonCognitoIdentityClient amazonCognitoIdentityClient = new AmazonCognitoIdentityClient(new AnonymousAWSCredentials());
                            amazonCognitoIdentityClient.mo63583a(Region.m64597a(string2));
                            AWSMobileClient.this.f6613t = new AWSMobileClientCognitoIdentityProvider((String) null, string, amazonCognitoIdentityClient);
                            AWSMobileClient.this.f6605l = new CognitoCachingCredentialsProvider(AWSMobileClient.this.f6608o, AWSMobileClient.this.f6613t, Regions.fromName(string2));
                            AWSMobileClient.this.f6605l.m66225a(AWSMobileClient.this.f6619z);
                        } catch (Exception e) {
                            this.f6665a.mo65382a((Exception) new RuntimeException("Failed to initialize Cognito Identity; please check your awsconfiguration.json", e));
                            return;
                        }
                    }
                    JSONObject a = this.f6666b.m65304a(AWSMobileClient.f6569C);
                    if (a != null) {
                        try {
                            AWSMobileClient.this.f6618y = a.getString("PoolId");
                            String string3 = a.getString("AppClientId");
                            String optString = a.optString("AppClientSecret");
                            String a2 = CognitoPinpointSharedContext.m64996a(this.f6667c, a.optString("PinpointAppId"));
                            ClientConfiguration clientConfiguration2 = new ClientConfiguration();
                            clientConfiguration2.m66393a("AWSMobileClient " + this.f6666b.m65307a());
                            AWSMobileClient.this.f6615v = new AmazonCognitoIdentityProviderClient(new AnonymousAWSCredentials(), clientConfiguration2);
                            AWSMobileClient.this.f6615v.m64436a(Region.m64599a(Regions.fromName(a.getString("Region"))));
                            AWSMobileClient.this.f6607n = String.format("cognito-idp.%s.amazonaws.com/%s", a.getString("Region"), a.getString("PoolId"));
                            AWSMobileClient.this.f6606m = new CognitoUserPool(AWSMobileClient.this.f6608o, AWSMobileClient.this.f6618y, string3, optString, AWSMobileClient.this.f6615v, a2);
                            AWSMobileClient.this.f6606m.m65126b(AWSMobileClient.this.f6619z);
                            AWSMobileClient.this.f6614u = new DeviceOperations(AWSMobileClient.this, AWSMobileClient.this.f6615v);
                        } catch (Exception e2) {
                            this.f6665a.mo65382a((Exception) new RuntimeException("Failed to initialize Cognito Userpool; please check your awsconfiguration.json", e2));
                            return;
                        }
                    }
                    JSONObject b = AWSMobileClient.this.m65607b(this.f6666b);
                    if (b != null) {
                        try {
                            if (b.has("TokenURI")) {
                                Log.d(AWSMobileClient.f6567A, "initialize: OAuth2 client detected");
                                AWSMobileClient.this.f6617x = new OAuth2Client(AWSMobileClient.this.f6608o, AWSMobileClient.this);
                                AWSMobileClient.this.f6617x.m65360a(AWSMobileClient.this.f6619z);
                            } else {
                                AWSMobileClient.this.m65598b(b);
                            }
                        } catch (Exception e3) {
                            this.f6665a.mo65382a((Exception) new RuntimeException("Failed to initialize OAuth, please check your awsconfiguration.json", e3));
                        }
                    }
                    if (AWSMobileClient.this.f6605l == null && AWSMobileClient.this.f6606m == null) {
                        this.f6665a.mo65382a((Exception) new RuntimeException("Neither Cognito Identity or Cognito UserPool was used. At least one must be present to use AWSMobileClient."));
                        return;
                    }
                    AWSMobileClient.this.f6604k = this.f6666b;
                    UserStateDetails a3 = AWSMobileClient.this.m65616a(true);
                    this.f6665a.mo65381a((Callback) a3);
                    AWSMobileClient.this.m65638a(a3);
                } catch (Exception e4) {
                    this.f6665a.mo65382a((Exception) new RuntimeException("Failed to initialize AWSMobileClient; please check your awsconfiguration.json", e4));
                }
            }
        }
    }

    /* renamed from: b */
    protected Runnable m65613b(Context context, AWSConfiguration aWSConfiguration, Callback<UserStateDetails> callback) {
        return new RunnableC28772(callback, aWSConfiguration, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m65598b(JSONObject jSONObject) throws JSONException {
        Log.d(f6567A, "initialize: Cognito HostedUI client detected");
        JSONArray jSONArray = jSONObject.getJSONArray("Scopes");
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.getString(i));
        }
        if (this.f6618y != null) {
            this.f6616w = m65617a(jSONObject).setPersistenceEnabled(this.f6619z).setAuthHandler(new AuthHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.3
                /* renamed from: a */
                public void m65514a() {
                }

                /* renamed from: a */
                public void m65513a(AuthUserSession authUserSession) {
                }

                /* renamed from: a */
                public void m65512a(Exception exc) {
                }
            }).build();
            return;
        }
        throw new IllegalStateException("User pool Id must be available through user pool setting");
    }

    /* renamed from: i */
    JSONObject m65554i() {
        return m65636a(this.f6604k);
    }

    /* renamed from: a */
    JSONObject m65636a(AWSConfiguration aWSConfiguration) {
        JSONObject a = aWSConfiguration.m65304a("Auth");
        if (a == null || !a.has("OAuth")) {
            return null;
        }
        try {
            return a.getJSONObject("OAuth");
        } catch (Exception e) {
            Log.w(f6567A, "getHostedUIJSONFromJSON: Failed to read config", e);
            return null;
        }
    }

    /* renamed from: j */
    JSONObject m65550j() {
        return m65607b(this.f6604k);
    }

    /* renamed from: b */
    JSONObject m65607b(AWSConfiguration aWSConfiguration) {
        JSONObject jSONObject;
        try {
            JSONObject a = m65636a(aWSConfiguration);
            if (a == null) {
                return null;
            }
            try {
                jSONObject = new JSONObject(this.f6612s.m65494a(f6580g));
            } catch (Exception e) {
                Log.w(f6567A, "Failed to parse HostedUI settings from store. Defaulting to awsconfiguration.json", e);
                jSONObject = null;
            }
            if (jSONObject != null || a == null) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(a.toString());
            this.f6612s.m65493a(f6580g, jSONObject2.toString());
            return jSONObject2;
        } catch (Exception e2) {
            Log.d(f6567A, "getHostedUIJSON: Failed to read config", e2);
            return null;
        }
    }

    /* renamed from: a */
    Auth.Builder m65617a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("Scopes");
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.getString(i));
        }
        return new Auth.Builder().setApplicationContext(this.f6608o).setUserPoolId(this.f6618y).setAppClientId(jSONObject.getString("AppClientId")).setAppClientSecret(jSONObject.optString("AppClientSecret", null)).setAppCognitoWebDomain(jSONObject.getString("WebDomain")).setSignInRedirect(jSONObject.getString("SignInRedirectURI")).setSignOutRedirect(jSONObject.getString("SignOutRedirectURI")).setScopes(hashSet).setAdvancedSecurityDataCollection(false).setIdentityProvider(jSONObject.optString("IdentityProvider")).setIdpIdentifier(jSONObject.optString("IdpIdentifier"));
    }

    @AbstractC0230d
    /* renamed from: k */
    public DeviceOperations m65547k() {
        DeviceOperations deviceOperations = this.f6614u;
        if (deviceOperations != null) {
            return deviceOperations;
        }
        throw new AmazonClientException("Please check if userpools is configured.");
    }

    @AbstractC0230d
    /* renamed from: l */
    public void m65545l() {
        if (this.f6587K != null) {
            this.f6587K.countDown();
        }
    }

    /* renamed from: a */
    protected void m65638a(final UserStateDetails userStateDetails) {
        boolean z = !userStateDetails.equals(this.f6585I);
        this.f6585I = userStateDetails;
        if (z) {
            synchronized (this.f6611r) {
                for (final UserStateListener userStateListener : this.f6611r) {
                    new Thread(new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.4
                        @Override // java.lang.Runnable
                        public void run() {
                            userStateListener.m65384a(userStateDetails);
                        }
                    }).start();
                }
            }
        }
    }

    /* renamed from: a */
    protected boolean m65660a(Context context) {
        try {
            Class.forName("android.support.v4.content.ContextCompat");
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                return false;
            }
        } catch (ClassNotFoundException e) {
            Log.w(f6567A, "Could not check if ACCESS_NETWORK_STATE permission is available.", e);
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return true;
                }
            }
        } catch (Exception e2) {
            Log.w(f6567A, "Could not access network state", e2);
        }
        return false;
    }

    /* renamed from: m */
    boolean m65544m() {
        return this.f6607n.equals(this.f6612s.m65494a(f6576c));
    }

    @AbstractC0230d
    /* renamed from: n */
    public String m65543n() {
        try {
            if (this.f6607n.equals(this.f6612s.m65494a(f6576c))) {
                return this.f6606m.m65125c().m65271a();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @AbstractC0226av
    /* renamed from: o */
    public UserStateDetails m65542o() {
        try {
            return m65541p().m65374c();
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve user state.", e);
        }
    }

    @AbstractC0230d
    /* renamed from: b */
    public void m65610b(Callback<UserStateDetails> callback) {
        m65541p().m65377a(callback);
    }

    /* renamed from: p */
    ReturningRunnable<UserStateDetails> m65541p() {
        return new ReturningRunnable<UserStateDetails>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.5
            /* renamed from: a */
            public UserStateDetails mo65375b() throws Exception {
                return AWSMobileClient.this.m65616a(false);
            }
        };
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65637a(UserStateListener userStateListener) {
        synchronized (this.f6611r) {
            this.f6611r.add(userStateListener);
        }
    }

    @AbstractC0230d
    /* renamed from: b */
    public boolean m65608b(UserStateListener userStateListener) {
        synchronized (this.f6611r) {
            int indexOf = this.f6611r.indexOf(userStateListener);
            if (indexOf == -1) {
                return false;
            }
            this.f6611r.remove(indexOf);
            return true;
        }
    }

    /* renamed from: q */
    String m65540q() {
        return this.f6607n;
    }

    @AbstractC0230d
    /* renamed from: r */
    public boolean m65539r() {
        int i = C289727.f6709a[m65616a(true).m65388a().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4 || i == 5) {
            return false;
        }
        throw new IllegalStateException("Unknown user state, please report this exception");
    }

    /* renamed from: s */
    protected boolean m65538s() {
        try {
            try {
                this.f6586J.lock();
                this.f6587K = new CountDownLatch(1);
                boolean z = false;
                UserStateDetails a = m65616a(false);
                String str = f6567A;
                Log.d(str, "waitForSignIn: userState:" + a.m65388a());
                int i = C289727.f6709a[a.m65388a().ordinal()];
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        if (a.m65385c() != null && !m65635a(a.m65385c())) {
                            throw a.m65385c();
                        }
                        m65638a(a);
                        this.f6587K.await();
                        z = m65616a(false).m65388a().equals(UserState.SIGNED_IN);
                    } else if (i != 4 && i != 5) {
                        return false;
                    } else {
                        m65638a(a);
                    }
                    return z;
                }
                m65638a(a);
                return true;
            } catch (Exception e) {
                throw new AmazonClientException("Operation requires a signed-in state", e);
            }
        } finally {
            this.f6586J.unlock();
        }
    }

    /* renamed from: t */
    Map<String, String> m65537t() {
        return this.f6612s.m65491a(f6576c, "token");
    }

    /* renamed from: u */
    String m65536u() {
        return this.f6612s.m65494a(f6578e);
    }

    /* renamed from: a */
    protected UserStateDetails m65616a(boolean z) {
        Tokens tokens;
        Exception e;
        UserStateDetails userStateDetails;
        Map<String, String> t = m65537t();
        String str = t.get(f6576c);
        String str2 = t.get("token");
        String u = m65536u();
        boolean v = m65535v();
        Log.d(f6567A, "Inspecting user state details");
        boolean z2 = (str == null || str2 == null) ? false : true;
        if (z || !m65660a(this.f6608o)) {
            if (z2) {
                return new UserStateDetails(UserState.SIGNED_IN, t);
            }
            if (u != null) {
                return new UserStateDetails(UserState.GUEST, t);
            }
            return new UserStateDetails(UserState.SIGNED_OUT, null);
        } else if (z2 && !this.f6607n.equals(str)) {
            if (v) {
                try {
                    SignInProvider d = SignInManager.m65717a(this.f6608o).m65711d();
                    if (d != null && str.equals(d.m65744b())) {
                        str2 = d.m65742d();
                        Log.i(f6567A, "Token was refreshed using drop-in UI internal mechanism");
                    }
                    if (str2 == null) {
                        Log.i(f6567A, "Token used for federation has become null");
                        return new UserStateDetails(UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID, t);
                    } else if (m65552i(str, str2)) {
                        Log.d(f6567A, "getUserStateDetails: token already federated just fetch credentials");
                        if (this.f6605l != null) {
                            this.f6605l.mo65666a();
                        }
                    } else {
                        m65589c(str, str2);
                    }
                } catch (Exception e2) {
                    Log.w(f6567A, "Failed to federate the tokens.", e2);
                    UserState userState = UserState.SIGNED_IN;
                    if (m65635a(e2)) {
                        userState = UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID;
                    }
                    UserStateDetails userStateDetails2 = new UserStateDetails(userState, t);
                    userStateDetails2.m65387a(e2);
                    return userStateDetails2;
                }
            }
            return new UserStateDetails(UserState.SIGNED_IN, t);
        } else if (z2 && this.f6606m != null) {
            try {
                try {
                    tokens = m65597b(false);
                    try {
                        String a = tokens.m65315b().m65322a();
                        t.put("token", a);
                        if (v) {
                            if (m65552i(str, a)) {
                                try {
                                    if (this.f6605l != null) {
                                        this.f6605l.mo65666a();
                                    }
                                } catch (Exception e3) {
                                    Log.w(f6567A, "Failed to get or refresh credentials from Cognito Identity", e3);
                                }
                            } else if (this.f6605l != null) {
                                m65589c(str, a);
                            }
                        }
                        UserState userState2 = UserState.SIGNED_IN;
                        if (m65635a((Exception) null)) {
                            userState2 = UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
                        }
                        userStateDetails = new UserStateDetails(userState2, t);
                    } catch (Exception e4) {
                        e = e4;
                        Log.w(f6567A, tokens == null ? "Tokens are invalid, please sign-in again." : "Failed to federate the tokens", e);
                        UserState userState3 = UserState.SIGNED_IN;
                        if (m65635a(e)) {
                            userState3 = UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
                        }
                        UserStateDetails userStateDetails3 = new UserStateDetails(userState3, t);
                        userStateDetails3.m65387a(e);
                        return userStateDetails3;
                    }
                } catch (Throwable unused) {
                    UserState userState4 = UserState.SIGNED_IN;
                    if (m65635a((Exception) null)) {
                        userState4 = UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID;
                    }
                    userStateDetails = new UserStateDetails(userState4, t);
                }
                userStateDetails.m65387a(null);
                return userStateDetails;
            } catch (Exception e5) {
                e = e5;
                tokens = null;
            }
        } else if (this.f6605l == null) {
            return new UserStateDetails(UserState.SIGNED_OUT, t);
        } else {
            if (u != null) {
                return new UserStateDetails(UserState.GUEST, t);
            }
            return new UserStateDetails(UserState.SIGNED_OUT, null);
        }
    }

    /* renamed from: a */
    boolean m65635a(Exception exc) {
        if (exc == null) {
            return false;
        }
        if (exc instanceof NotAuthorizedException) {
            return true;
        }
        return "No cached session.".equals(exc.getMessage()) && exc.getCause() == null;
    }

    /* renamed from: v */
    boolean m65535v() {
        String a = this.f6612s.m65494a(f6581h);
        if (a != null) {
            return a.equals("true");
        }
        return true;
    }

    /* renamed from: w */
    SignInMode m65534w() {
        return SignInMode.fromString(this.f6612s.m65494a(f6579f));
    }

    /* renamed from: i */
    private boolean m65552i(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        boolean equals = str2.equals(this.f6609p.get(str));
        String str3 = f6567A;
        Log.d(str3, "hasFederatedToken: " + equals + " provider: " + str);
        return equals;
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65625a(String str, String str2, Map<String, String> map, Callback<SignInResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65602b(str, str2, map, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: a */
    public SignInResult m65626a(String str, String str2, Map<String, String> map) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.m65378b(m65602b(str, str2, map, internalCallback));
    }

    /* renamed from: b */
    private Runnable m65602b(final String str, final String str2, final Map<String, String> map, final Callback<SignInResult> callback) {
        this.f6588L = callback;
        this.f6591O = null;
        this.f6612s.m65493a(f6579f, SignInMode.SIGN_IN.toString());
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AWSMobileClient.this.f6606m.m65133a(str).m65194b(new AuthenticationHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.6.1
                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        /* renamed from: a */
                        public void mo65060a(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice) {
                            UserStateDetails userStateDetails;
                            AWSMobileClient aWSMobileClient;
                            try {
                                AWSMobileClient.this.f6610q = cognitoUserSession;
                                AWSMobileClient.this.f6591O = SignInState.DONE;
                            } catch (Exception e) {
                                AWSMobileClient.this.f6588L.mo65382a(e);
                                AWSMobileClient.this.f6588L = null;
                            }
                            try {
                                try {
                                    if (AWSMobileClient.this.m65535v()) {
                                        AWSMobileClient.this.m65604b(AWSMobileClient.this.f6607n, AWSMobileClient.this.f6610q.m65122a().m65034a());
                                    }
                                    AWSMobileClient.this.m65545l();
                                    aWSMobileClient = AWSMobileClient.this;
                                    userStateDetails = new UserStateDetails(UserState.SIGNED_IN, AWSMobileClient.this.m65537t());
                                } catch (Exception e2) {
                                    Log.w(AWSMobileClient.f6567A, "Failed to federate tokens during sign-in", e2);
                                    aWSMobileClient = AWSMobileClient.this;
                                    userStateDetails = new UserStateDetails(UserState.SIGNED_IN, AWSMobileClient.this.m65537t());
                                }
                                aWSMobileClient.m65638a(userStateDetails);
                                AWSMobileClient.this.f6588L.mo65381a((Callback) SignInResult.f6866a);
                            } catch (Throwable th) {
                                AWSMobileClient.this.m65638a(new UserStateDetails(UserState.SIGNED_IN, AWSMobileClient.this.m65537t()));
                                throw th;
                            }
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        /* renamed from: a */
                        public void mo65059a(AuthenticationContinuation authenticationContinuation, String str3) {
                            Log.d(AWSMobileClient.f6567A, "Sending password.");
                            try {
                                if (AWSMobileClient.this.f6604k.m65304a("Auth") == null || !AWSMobileClient.this.f6604k.m65304a("Auth").has("authenticationFlowType") || !AWSMobileClient.this.f6604k.m65304a("Auth").getString("authenticationFlowType").equals(CognitoServiceConstants.f7332c)) {
                                    authenticationContinuation.m65111a(new AuthenticationDetails(str, str2, map));
                                } else {
                                    authenticationContinuation.m65111a(new AuthenticationDetails(str, str2, new HashMap(), map));
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            authenticationContinuation.mo65062b();
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        /* renamed from: a */
                        public void mo65057a(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                            AWSMobileClient.this.f6589M = multiFactorAuthenticationContinuation;
                            CognitoUserCodeDeliveryDetails a = multiFactorAuthenticationContinuation.mo65061c();
                            AWSMobileClient.this.f6591O = SignInState.SMS_MFA;
                            AWSMobileClient.this.f6588L.mo65381a((Callback) new SignInResult(SignInState.SMS_MFA, new UserCodeDeliveryDetails(a.m65142a(), a.m65141b(), a.m65140c())));
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        /* renamed from: a */
                        public void mo65058a(ChallengeContinuation challengeContinuation) {
                            try {
                                AWSMobileClient.this.f6591O = SignInState.valueOf(challengeContinuation.m65087e());
                                AWSMobileClient.this.f6590N = challengeContinuation;
                                AWSMobileClient.this.f6588L.mo65381a((Callback) new SignInResult(AWSMobileClient.this.f6591O, challengeContinuation.mo65061c()));
                            } catch (IllegalArgumentException e) {
                                AWSMobileClient.this.f6588L.mo65382a((Exception) e);
                            }
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                        /* renamed from: a */
                        public void mo65056a(Exception exc) {
                            AWSMobileClient.this.f6588L.mo65382a(exc);
                        }
                    });
                } catch (Exception e) {
                    callback.mo65382a(e);
                }
            }
        };
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65633a(String str, Callback<SignInResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65573e(str, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: a */
    public SignInResult m65634a(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.m65378b(m65573e(str, internalCallback));
    }

    /* renamed from: e */
    private Runnable m65573e(final String str, final Callback<SignInResult> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.7
            @Override // java.lang.Runnable
            public void run() {
                CognitoIdentityProviderContinuation cognitoIdentityProviderContinuation;
                if (AWSMobileClient.this.f6591O == null) {
                    callback.mo65382a((Exception) new IllegalStateException("Cannot call confirmSignIn(String, Callback) without initiating sign-in. This call is used for SMS_MFA and NEW_PASSWORD_REQUIRED sign-in state."));
                    return;
                }
                int i = C289727.f6710b[AWSMobileClient.this.f6591O.ordinal()];
                if (i == 1) {
                    AWSMobileClient.this.f6589M.m65078a(str);
                    cognitoIdentityProviderContinuation = AWSMobileClient.this.f6589M;
                    AWSMobileClient.this.f6588L = new InternalCallback(callback);
                } else if (i == 2) {
                    ((NewPasswordContinuation) AWSMobileClient.this.f6590N).m65073b(str);
                    cognitoIdentityProviderContinuation = AWSMobileClient.this.f6590N;
                    AWSMobileClient.this.f6588L = new InternalCallback(callback);
                } else if (i != 3) {
                    callback.mo65382a((Exception) new IllegalStateException("confirmSignIn called on unsupported operation, please file a feature request"));
                    return;
                } else {
                    callback.mo65382a((Exception) new IllegalStateException("confirmSignIn called after signIn has succeeded"));
                    return;
                }
                if (cognitoIdentityProviderContinuation != null) {
                    cognitoIdentityProviderContinuation.mo65062b();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$27 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C289727 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6709a;

        /* renamed from: b */
        static final /* synthetic */ int[] f6710b = new int[SignInState.values().length];

        static {
            try {
                f6710b[SignInState.SMS_MFA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6710b[SignInState.NEW_PASSWORD_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6710b[SignInState.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6710b[SignInState.CUSTOM_CHALLENGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f6709a = new int[UserState.values().length];
            try {
                f6709a[UserState.SIGNED_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6709a[UserState.SIGNED_OUT_USER_POOLS_TOKENS_INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6709a[UserState.SIGNED_OUT_FEDERATED_TOKENS_INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6709a[UserState.GUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6709a[UserState.SIGNED_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65618a(Map<String, String> map, Map<String, String> map2, Callback<SignInResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65620a(map, internalCallback, map2));
    }

    @AbstractC0226av
    /* renamed from: a */
    public SignInResult m65619a(Map<String, String> map, Map<String, String> map2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.m65378b(m65620a(map, internalCallback, map2));
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65621a(Map<String, String> map, Callback<SignInResult> callback) {
        m65618a(map, (Map<String, String>) null, callback);
    }

    @AbstractC0226av
    /* renamed from: a */
    public SignInResult m65622a(Map<String, String> map) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignInResult) internalCallback.m65378b(m65620a(map, internalCallback, (Map<String, String>) null));
    }

    /* renamed from: a */
    private Runnable m65620a(final Map<String, String> map, final Callback<SignInResult> callback, final Map<String, String> map2) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.8
            /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r4 = this;
                    com.amazonaws.mobile.client.AWSMobileClient r0 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobile.client.results.SignInState r0 = com.amazonaws.mobile.client.AWSMobileClient.m65584d(r0)
                    if (r0 != 0) goto L15
                    com.amazonaws.mobile.client.Callback r0 = r2
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "Cannot call confirmSignIn(Map<String, String>, Callback) without initiating sign-in. This call is used for CUSTOM_CHALLENGE sign-in state."
                    r1.<init>(r2)
                    r0.mo65382a(r1)
                    return
                L15:
                    int[] r0 = com.amazonaws.mobile.client.AWSMobileClient.C289727.f6710b
                    com.amazonaws.mobile.client.AWSMobileClient r1 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobile.client.results.SignInState r1 = com.amazonaws.mobile.client.AWSMobileClient.m65584d(r1)
                    int r1 = r1.ordinal()
                    r0 = r0[r1]
                    r1 = 1
                    if (r0 == r1) goto L4a
                    r1 = 2
                    if (r0 == r1) goto L56
                    r1 = 3
                    if (r0 == r1) goto L3c
                    r1 = 4
                    if (r0 == r1) goto L56
                    com.amazonaws.mobile.client.Callback r0 = r2
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "confirmSignIn called on unsupported operation, please file a feature request"
                    r1.<init>(r2)
                    r0.mo65382a(r1)
                    return
                L3c:
                    r0 = 0
                    com.amazonaws.mobile.client.Callback r1 = r2
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "confirmSignIn called after signIn has succeeded"
                    r2.<init>(r3)
                    r1.mo65382a(r2)
                    goto La9
                L4a:
                    com.amazonaws.mobile.client.Callback r0 = r2
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "Please use confirmSignIn(String, Callback) for SMS_MFA challenges"
                    r1.<init>(r2)
                    r0.mo65382a(r1)
                L56:
                    java.util.Map r0 = r3
                    java.util.Set r0 = r0.keySet()
                    java.util.Iterator r0 = r0.iterator()
                L60:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L7e
                    java.lang.Object r1 = r0.next()
                    java.lang.String r1 = (java.lang.String) r1
                    com.amazonaws.mobile.client.AWSMobileClient r2 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation r2 = com.amazonaws.mobile.client.AWSMobileClient.m65569f(r2)
                    java.util.Map r3 = r3
                    java.lang.Object r3 = r3.get(r1)
                    java.lang.String r3 = (java.lang.String) r3
                    r2.m65092a(r1, r3)
                    goto L60
                L7e:
                    com.amazonaws.mobile.client.AWSMobileClient r0 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation r0 = com.amazonaws.mobile.client.AWSMobileClient.m65569f(r0)
                    com.amazonaws.mobile.client.AWSMobileClient r1 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobile.client.internal.InternalCallback r2 = new com.amazonaws.mobile.client.internal.InternalCallback
                    com.amazonaws.mobile.client.Callback r3 = r2
                    r2.<init>(r3)
                    com.amazonaws.mobile.client.AWSMobileClient.m65651a(r1, r2)
                    com.amazonaws.mobile.client.results.SignInState r1 = com.amazonaws.mobile.client.results.SignInState.CUSTOM_CHALLENGE
                    com.amazonaws.mobile.client.AWSMobileClient r2 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobile.client.results.SignInState r2 = com.amazonaws.mobile.client.AWSMobileClient.m65584d(r2)
                    boolean r1 = r1.equals(r2)
                    if (r1 == 0) goto La9
                    com.amazonaws.mobile.client.AWSMobileClient r1 = com.amazonaws.mobile.client.AWSMobileClient.this
                    com.amazonaws.mobileconnectors.cognitoidentityprovider.continuations.ChallengeContinuation r1 = com.amazonaws.mobile.client.AWSMobileClient.m65569f(r1)
                    java.util.Map r2 = r4
                    r1.m65091a(r2)
                La9:
                    if (r0 == 0) goto Lae
                    r0.mo65062b()
                Lae:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.AWSMobileClient.RunnableC29048.run():void");
            }
        };
    }

    @AbstractC0230d
    /* renamed from: x */
    public void m65533x() {
        String str = null;
        this.f6610q = null;
        CognitoUserPool cognitoUserPool = this.f6606m;
        if (cognitoUserPool != null) {
            cognitoUserPool.m65125c().m65165e();
            this.f6606m.m65124d().m65165e();
        }
        CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = this.f6605l;
        if (cognitoCachingCredentialsProvider != null) {
            cognitoCachingCredentialsProvider.mo66197e();
        }
        if (IdentityManager.m65797a() != null) {
            IdentityManager.m65797a().m65761h();
        }
        this.f6609p.clear();
        this.f6612s.m65495a();
        if (this.f6604k.m65304a("Auth") != null && this.f6604k.m65304a("Auth").has("OAuth")) {
            try {
                str = this.f6604k.m65304a("Auth").getJSONObject("OAuth").toString();
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Auth auth = this.f6616w;
            if (auth != null) {
                auth.signOut(true);
            }
            OAuth2Client oAuth2Client = this.f6617x;
            if (oAuth2Client != null) {
                oAuth2Client.m65369a();
            }
        }
        this.f6612s.m65493a(f6580g, str);
        m65638a(m65616a(false));
        m65545l();
    }

    @AbstractC0226av
    /* renamed from: a */
    public void m65640a(SignOutOptions signOutOptions) throws Exception {
        m65609b(signOutOptions).m65374c();
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65639a(SignOutOptions signOutOptions, Callback<Void> callback) {
        m65609b(signOutOptions).m65377a(callback);
    }

    /* renamed from: b */
    private ReturningRunnable<Void> m65609b(final SignOutOptions signOutOptions) {
        return new ReturningRunnable<Void>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.9
            /* renamed from: a */
            public Void mo65375b() throws Exception {
                if (signOutOptions.m65396a()) {
                    GlobalSignOutRequest globalSignOutRequest = new GlobalSignOutRequest();
                    globalSignOutRequest.setAccessToken(AWSMobileClient.this.m65532y().m65316a().m65322a());
                    AWSMobileClient.this.f6615v.mo64367a(globalSignOutRequest);
                }
                if (signOutOptions.m65395b()) {
                    if (AWSMobileClient.this.f6616w != null) {
                        AWSMobileClient.this.f6616w.signOut();
                    } else if (AWSMobileClient.this.f6617x != null) {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        JSONObject j = AWSMobileClient.this.m65550j();
                        Uri.Builder buildUpon = Uri.parse(j.getString("SignOutURI")).buildUpon();
                        if (AWSMobileClient.this.m65550j().optString("SignOutRedirectURI", null) != null) {
                            buildUpon.appendQueryParameter("redirect_uri", AWSMobileClient.this.m65550j().getString("SignOutRedirectURI"));
                        }
                        JSONObject jSONObject = j.getJSONObject("SignOutQueryParameters");
                        if (jSONObject != null) {
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                buildUpon.appendQueryParameter(next, jSONObject.getString(next));
                            }
                        }
                        final Exception[] excArr = new Exception[1];
                        AWSMobileClient.this.f6617x.m65367a(buildUpon.build(), new Callback<Void>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.9.1
                            /* renamed from: a  reason: avoid collision after fix types in other method */
                            public void mo65381a(Void r1) {
                                countDownLatch.countDown();
                            }

                            @Override // com.amazonaws.mobile.client.Callback
                            /* renamed from: a */
                            public void mo65382a(Exception exc) {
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
                AWSMobileClient.this.m65533x();
                return null;
            }
        };
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65630a(String str, String str2, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65627a(str, str2, (FederatedSignInOptions) null, (Callback<UserStateDetails>) internalCallback, true));
    }

    @AbstractC0226av
    /* renamed from: a */
    public UserStateDetails m65631a(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.m65378b(m65627a(str, str2, (FederatedSignInOptions) null, (Callback<UserStateDetails>) internalCallback, true));
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65628a(String str, String str2, FederatedSignInOptions federatedSignInOptions, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65627a(str, str2, federatedSignInOptions, (Callback<UserStateDetails>) internalCallback, true));
    }

    @AbstractC0226av
    /* renamed from: a */
    public UserStateDetails m65629a(String str, String str2, FederatedSignInOptions federatedSignInOptions) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.m65378b(m65627a(str, str2, federatedSignInOptions, (Callback<UserStateDetails>) internalCallback, true));
    }

    /* renamed from: b */
    protected void m65604b(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.m65378b(m65627a(str, str2, (FederatedSignInOptions) null, (Callback<UserStateDetails>) internalCallback, false));
    }

    /* renamed from: b */
    protected void m65603b(String str, String str2, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65627a(str, str2, (FederatedSignInOptions) null, (Callback<UserStateDetails>) internalCallback, false));
    }

    /* renamed from: a */
    private Runnable m65627a(final String str, final String str2, FederatedSignInOptions federatedSignInOptions, final Callback<UserStateDetails> callback, final boolean z) {
        final HashMap hashMap = new HashMap();
        this.f6612s.m65493a(f6579f, SignInMode.FEDERATED_SIGN_IN.toString());
        try {
            hashMap.put(str, str2);
            Log.d(f6567A, String.format("_federatedSignIn: Putting provider and token in store", new Object[0]));
            HashMap hashMap2 = new HashMap();
            hashMap2.put(f6576c, str);
            hashMap2.put("token", str2);
            hashMap2.put(f6581h, "true");
            if (IdentityProvider.DEVELOPER.equals(str)) {
                if (federatedSignInOptions == null) {
                    callback.mo65382a(new Exception("Developer authenticated identities require theidentity id to be specified in FederatedSignInOptions"));
                }
                hashMap2.put(f6578e, federatedSignInOptions.m65457b());
            }
            if (federatedSignInOptions != null && !StringUtils.m61905a((CharSequence) federatedSignInOptions.m65458a())) {
                hashMap2.put(f6568B, federatedSignInOptions.m65458a());
            }
            this.f6612s.m65492a(hashMap2);
        } catch (Exception e) {
            callback.mo65382a(e);
        }
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AWSMobileClient.this.f6605l == null) {
                        callback.mo65382a(new Exception("Federation is not enabled, please check if you have CognitoIdentity configured."));
                        return;
                    }
                    if (!str2.equals(AWSMobileClient.this.f6609p.get(str))) {
                        AWSMobileClient.this.f6605l.mo66197e();
                        AWSMobileClient.this.f6605l.mo66210a(hashMap);
                    }
                    UserStateDetails a = AWSMobileClient.this.m65616a(true);
                    AWSMobileClient.this.m65589c(str, str2);
                    callback.mo65381a((Callback) a);
                    m65529a(a);
                } catch (Exception e2) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put(AWSMobileClient.f6576c, null);
                    hashMap3.put("token", null);
                    hashMap3.put(AWSMobileClient.f6581h, null);
                    hashMap3.put(AWSMobileClient.f6578e, null);
                    hashMap3.put(AWSMobileClient.f6568B, null);
                    AWSMobileClient.this.f6612s.m65492a(hashMap3);
                    callback.mo65382a((Exception) new RuntimeException("Error in federating the token.", e2));
                }
            }

            /* renamed from: a */
            private void m65529a(UserStateDetails userStateDetails) {
                if (z) {
                    AWSMobileClient.this.m65638a(userStateDetails);
                }
            }
        };
    }

    /* renamed from: c */
    protected void m65589c(String str, String str2) {
        synchronized (this.f6602Z) {
            if (!m65552i(str, str2)) {
                if (IdentityProvider.DEVELOPER.equals(str)) {
                    this.f6613t.m65499b(this.f6612s.m65494a(f6578e), str2);
                } else {
                    this.f6613t.m65496k();
                }
                String a = this.f6612s.m65494a(f6568B);
                if (!StringUtils.m61905a((CharSequence) a)) {
                    this.f6605l.m66206b(a);
                }
                HashMap hashMap = new HashMap();
                hashMap.put(str, str2);
                this.f6605l.mo66210a(hashMap);
                this.f6605l.mo65615b();
                this.f6612s.m65493a(f6578e, this.f6605l.mo66204c());
                this.f6609p = this.f6605l.m66185q();
            }
        }
    }

    @AbstractC0226av
    /* renamed from: y */
    public Tokens m65532y() throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (Tokens) internalCallback.m65378b(m65641a((Callback<Tokens>) internalCallback, true));
    }

    @AbstractC0230d
    /* renamed from: c */
    public void m65592c(Callback<Tokens> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65641a((Callback<Tokens>) internalCallback, true));
    }

    /* renamed from: b */
    protected Tokens m65597b(boolean z) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (Tokens) internalCallback.m65378b(m65641a(internalCallback, z));
    }

    /* renamed from: a */
    private Runnable m65641a(final Callback<Tokens> callback, final boolean z) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.11
            @Override // java.lang.Runnable
            public void run() {
                String str = AWSMobileClient.this.m65537t().get(AWSMobileClient.f6576c);
                if (str != null && !AWSMobileClient.this.f6607n.equals(str)) {
                    callback.mo65382a(new Exception("getTokens does not support retrieving tokens for federated sign-in"));
                } else if (!z || AWSMobileClient.this.m65538s()) {
                    if (!AWSMobileClient.this.m65544m()) {
                        callback.mo65382a(new Exception("You must be signed-in with Cognito Userpools to be able to use getTokens"));
                    }
                    if (AWSMobileClient.this.m65534w().equals(SignInMode.HOSTED_UI)) {
                        AWSMobileClient.this.m65575e(callback);
                    } else if (AWSMobileClient.this.m65534w().equals(SignInMode.OAUTH2)) {
                        callback.mo65382a(new Exception("Tokens are not supported for OAuth2"));
                    } else {
                        try {
                            AWSMobileClient.this.f6606m.m65125c().m65194b(new AuthenticationHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.11.1
                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                /* renamed from: a */
                                public void mo65060a(CognitoUserSession cognitoUserSession, CognitoDevice cognitoDevice) {
                                    try {
                                        AWSMobileClient.this.f6610q = cognitoUserSession;
                                        callback.mo65381a((Callback) new Tokens(cognitoUserSession.m65121b().m65037a(), cognitoUserSession.m65122a().m65034a(), cognitoUserSession.m65120c().mo65030a_()));
                                    } catch (Exception e) {
                                        callback.mo65382a(e);
                                    }
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                /* renamed from: a */
                                public void mo65059a(AuthenticationContinuation authenticationContinuation, String str2) {
                                    m65528b(null);
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                /* renamed from: a */
                                public void mo65057a(MultiFactorAuthenticationContinuation multiFactorAuthenticationContinuation) {
                                    m65528b(null);
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                /* renamed from: a */
                                public void mo65058a(ChallengeContinuation challengeContinuation) {
                                    m65528b(null);
                                }

                                @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.AuthenticationHandler
                                /* renamed from: a */
                                public void mo65056a(Exception exc) {
                                    m65528b(exc);
                                }

                                /* renamed from: b */
                                private void m65528b(Exception exc) {
                                    Log.w(AWSMobileClient.f6567A, "signalTokensNotAvailable");
                                    callback.mo65382a(new Exception("No cached session.", exc));
                                }
                            });
                        } catch (Exception e) {
                            callback.mo65382a(e);
                        }
                    }
                } else {
                    callback.mo65382a(new Exception("getTokens does not support retrieving tokens while signed-out"));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m65575e(final Callback<Tokens> callback) {
        this.f6616w = this.f6616w.getCurrentUser();
        this.f6616w.setAuthHandler(new AuthHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.12
            /* renamed from: a */
            public void m65526a(AuthUserSession authUserSession) {
                callback.mo65381a((Callback) new Tokens(authUserSession.getAccessToken().getJWTToken(), authUserSession.getIdToken().getJWTToken(), authUserSession.getRefreshToken().getToken()));
            }

            /* renamed from: a */
            public void m65527a() {
                callback.mo65382a(new Exception("No cached session."));
            }

            /* renamed from: a */
            public void m65525a(Exception exc) {
                callback.mo65382a(new Exception("No cached session.", exc));
            }
        });
        this.f6616w.getSession(false);
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65623a(String str, String str2, Map<String, String> map, Map<String, String> map2, Callback<SignUpResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65601b(str, str2, map, map2, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: a */
    public SignUpResult m65624a(String str, String str2, Map<String, String> map, Map<String, String> map2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.m65378b(m65601b(str, str2, map, map2, internalCallback));
    }

    /* renamed from: b */
    private Runnable m65601b(final String str, final String str2, final Map<String, String> map, final Map<String, String> map2, final Callback<SignUpResult> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.13
            @Override // java.lang.Runnable
            public void run() {
                CognitoUserAttributes cognitoUserAttributes = new CognitoUserAttributes();
                for (String str3 : map.keySet()) {
                    cognitoUserAttributes.m65144a(str3, (String) map.get(str3));
                }
                AWSMobileClient.this.f6606m.m65127b(str, str2, cognitoUserAttributes, map2, new SignUpHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.13.1
                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler
                    /* renamed from: a */
                    public void mo65043a(CognitoUser cognitoUser, com.amazonaws.services.cognitoidentityprovider.model.SignUpResult signUpResult) {
                        AWSMobileClient.this.f6594R = cognitoUser;
                        if (signUpResult == null) {
                            callback.mo65382a(new Exception("SignUpResult received is null"));
                        } else if (signUpResult.getCodeDeliveryDetails() == null) {
                            callback.mo65381a((Callback) new SignUpResult(signUpResult.getUserConfirmed().booleanValue(), null, signUpResult.getUserSub()));
                        } else {
                            callback.mo65381a((Callback) new SignUpResult(signUpResult.getUserConfirmed().booleanValue(), new UserCodeDeliveryDetails(signUpResult.getCodeDeliveryDetails().getDestination(), signUpResult.getCodeDeliveryDetails().getDeliveryMedium(), signUpResult.getCodeDeliveryDetails().getAttributeName()), signUpResult.getUserSub()));
                        }
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler
                    /* renamed from: a */
                    public void mo65042a(Exception exc) {
                        callback.mo65382a(exc);
                    }
                });
            }
        };
    }

    @AbstractC0230d
    /* renamed from: c */
    public void m65588c(String str, String str2, Callback<SignUpResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65555h(str, str2, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: d */
    public SignUpResult m65580d(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.m65378b(m65555h(str, str2, internalCallback));
    }

    /* renamed from: h */
    private Runnable m65555h(final String str, final String str2, final Callback<SignUpResult> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.14
            @Override // java.lang.Runnable
            public void run() {
                AWSMobileClient.this.f6606m.m65133a(str).m65183b(str2, false, new GenericHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.14.1
                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    /* renamed from: a */
                    public void mo65050a() {
                        callback.mo65381a((Callback) new SignUpResult(true, null, null));
                        AWSMobileClient.this.f6594R = null;
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    /* renamed from: a */
                    public void mo65049a(Exception exc) {
                        callback.mo65382a(exc);
                    }
                });
            }
        };
    }

    @AbstractC0230d
    /* renamed from: b */
    public void m65605b(String str, Callback<SignUpResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65567f(str, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: b */
    public SignUpResult m65606b(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (SignUpResult) internalCallback.m65378b(m65567f(str, internalCallback));
    }

    /* renamed from: f */
    private Runnable m65567f(final String str, final Callback<SignUpResult> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.15
            @Override // java.lang.Runnable
            public void run() {
                AWSMobileClient.this.f6606m.m65133a(str).m65235a(new VerificationHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.15.1
                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                    /* renamed from: a */
                    public void mo65039a(CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails) {
                        callback.mo65381a((Callback) new SignUpResult(false, new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.m65142a(), cognitoUserCodeDeliveryDetails.m65141b(), cognitoUserCodeDeliveryDetails.m65140c()), null));
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                    /* renamed from: a */
                    public void mo65038a(Exception exc) {
                        callback.mo65382a(exc);
                    }
                });
            }
        };
    }

    @AbstractC0230d
    /* renamed from: c */
    public void m65590c(String str, Callback<ForgotPasswordResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65562g(str, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: c */
    public ForgotPasswordResult m65591c(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (ForgotPasswordResult) internalCallback.m65378b(m65562g(str, internalCallback));
    }

    /* renamed from: g */
    private Runnable m65562g(final String str, final Callback<ForgotPasswordResult> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.16
            @Override // java.lang.Runnable
            public void run() {
                AWSMobileClient.this.f6592P = new InternalCallback(callback);
                AWSMobileClient.this.f6606m.m65133a(str).m65238a(new ForgotPasswordHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.16.1
                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler
                    /* renamed from: a */
                    public void mo65053a() {
                        AWSMobileClient.this.f6592P.mo65381a((Callback) new ForgotPasswordResult(ForgotPasswordState.DONE));
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler
                    /* renamed from: a */
                    public void mo65052a(ForgotPasswordContinuation forgotPasswordContinuation) {
                        AWSMobileClient.this.f6593Q = forgotPasswordContinuation;
                        ForgotPasswordResult forgotPasswordResult = new ForgotPasswordResult(ForgotPasswordState.CONFIRMATION_CODE);
                        CognitoUserCodeDeliveryDetails a = forgotPasswordContinuation.mo65061c();
                        forgotPasswordResult.m65332a(new UserCodeDeliveryDetails(a.m65142a(), a.m65141b(), a.m65140c()));
                        AWSMobileClient.this.f6592P.mo65381a((Callback) forgotPasswordResult);
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.ForgotPasswordHandler
                    /* renamed from: a */
                    public void mo65051a(Exception exc) {
                        AWSMobileClient.this.f6592P.mo65382a(exc);
                    }
                });
            }
        };
    }

    @AbstractC0230d
    /* renamed from: d */
    public void m65579d(String str, String str2, Callback<ForgotPasswordResult> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65551i(str, str2, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: e */
    public ForgotPasswordResult m65572e(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (ForgotPasswordResult) internalCallback.m65378b(m65551i(str, str2, internalCallback));
    }

    /* renamed from: i */
    private Runnable m65551i(final String str, final String str2, final Callback<ForgotPasswordResult> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.17
            @Override // java.lang.Runnable
            public void run() {
                if (AWSMobileClient.this.f6593Q == null) {
                    callback.mo65382a((Exception) new IllegalStateException("confirmForgotPassword called before initiating forgotPassword"));
                    return;
                }
                AWSMobileClient.this.f6593Q.m65082a(str);
                AWSMobileClient.this.f6593Q.m65081b(str2);
                AWSMobileClient.this.f6592P = new InternalCallback(callback);
                AWSMobileClient.this.f6593Q.mo65062b();
            }
        };
    }

    @AbstractC0230d
    /* renamed from: e */
    public void m65571e(String str, String str2, Callback<Void> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65548j(str, str2, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: f */
    public void m65566f(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.m65378b(m65548j(str, str2, internalCallback));
    }

    /* renamed from: j */
    private Runnable m65548j(final String str, final String str2, final Callback<Void> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.18
            @Override // java.lang.Runnable
            public void run() {
                AWSMobileClient.this.f6606m.m65125c().m65185b(str, str2, new GenericHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.18.1
                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    /* renamed from: a */
                    public void mo65050a() {
                        callback.mo65381a((Callback) null);
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                    /* renamed from: a */
                    public void mo65049a(Exception exc) {
                        callback.mo65382a(exc);
                    }
                });
            }
        };
    }

    @AbstractC0230d
    /* renamed from: d */
    public void m65583d(Callback<Map<String, String>> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65568f(internalCallback));
    }

    @AbstractC0226av
    /* renamed from: z */
    public Map<String, String> m65531z() throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (Map) internalCallback.m65378b(m65568f(internalCallback));
    }

    /* renamed from: f */
    private Runnable m65568f(final Callback<Map<String, String>> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.19
            @Override // java.lang.Runnable
            public void run() {
                if (!AWSMobileClient.this.m65538s()) {
                    callback.mo65382a(new Exception("Operation requires a signed-in state"));
                } else {
                    AWSMobileClient.this.f6606m.m65125c().m65191b(new GetDetailsHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.19.1
                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GetDetailsHandler
                        /* renamed from: a */
                        public void mo65048a(CognitoUserDetails cognitoUserDetails) {
                            callback.mo65381a((Callback) cognitoUserDetails.m65139a().m65145a());
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GetDetailsHandler
                        /* renamed from: a */
                        public void mo65047a(Exception exc) {
                            callback.mo65382a(exc);
                        }
                    });
                }
            }
        };
    }

    @AbstractC0230d
    /* renamed from: b */
    public void m65599b(Map<String, String> map, Callback<List<UserCodeDeliveryDetails>> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65587c(map, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: b */
    public List<UserCodeDeliveryDetails> m65600b(Map<String, String> map) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (List) internalCallback.m65378b(m65587c(map, internalCallback));
    }

    /* renamed from: c */
    private Runnable m65587c(final Map<String, String> map, final Callback<List<UserCodeDeliveryDetails>> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.20
            @Override // java.lang.Runnable
            public void run() {
                if (!AWSMobileClient.this.m65538s()) {
                    callback.mo65382a(new Exception("Operation requires a signed-in state"));
                    return;
                }
                CognitoUserAttributes cognitoUserAttributes = new CognitoUserAttributes();
                Map map2 = map;
                if (map2 != null) {
                    for (String str : map2.keySet()) {
                        cognitoUserAttributes.m65144a(str, (String) map.get(str));
                    }
                }
                AWSMobileClient.this.f6606m.m65125c().m65199b(cognitoUserAttributes, new UpdateAttributesHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.20.1
                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.UpdateAttributesHandler
                    /* renamed from: a */
                    public void mo65040a(List<CognitoUserCodeDeliveryDetails> list) {
                        LinkedList linkedList = new LinkedList();
                        for (CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails : list) {
                            linkedList.add(new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.m65142a(), cognitoUserCodeDeliveryDetails.m65141b(), cognitoUserCodeDeliveryDetails.m65140c()));
                        }
                        callback.mo65381a((Callback) linkedList);
                    }

                    @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.UpdateAttributesHandler
                    /* renamed from: a */
                    public void mo65041a(Exception exc) {
                        callback.mo65382a(exc);
                    }
                });
            }
        };
    }

    @AbstractC0230d
    /* renamed from: d */
    public void m65581d(String str, Callback<UserCodeDeliveryDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65557h(str, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: d */
    public UserCodeDeliveryDetails m65582d(String str) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserCodeDeliveryDetails) internalCallback.m65378b(m65557h(str, internalCallback));
    }

    /* renamed from: h */
    private Runnable m65557h(final String str, final Callback<UserCodeDeliveryDetails> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.21
            @Override // java.lang.Runnable
            public void run() {
                if (!AWSMobileClient.this.m65538s()) {
                    callback.mo65382a(new Exception("Operation requires a signed-in state"));
                } else {
                    AWSMobileClient.this.f6606m.m65125c().m65221a(str, new VerificationHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.21.1
                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                        /* renamed from: a */
                        public void mo65039a(CognitoUserCodeDeliveryDetails cognitoUserCodeDeliveryDetails) {
                            callback.mo65381a((Callback) new UserCodeDeliveryDetails(cognitoUserCodeDeliveryDetails.m65142a(), cognitoUserCodeDeliveryDetails.m65141b(), cognitoUserCodeDeliveryDetails.m65140c()));
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.VerificationHandler
                        /* renamed from: a */
                        public void mo65038a(Exception exc) {
                            callback.mo65382a(exc);
                        }
                    });
                }
            }
        };
    }

    @AbstractC0230d
    /* renamed from: f */
    public void m65565f(String str, String str2, Callback<Void> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65546k(str, str2, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: g */
    public void m65561g(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.m65378b(m65546k(str, str2, internalCallback));
    }

    @AbstractC0230d
    /* renamed from: g */
    public void m65560g(String str, String str2, Callback<Void> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65546k(str, str2, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: h */
    public void m65556h(String str, String str2) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        internalCallback.m65378b(m65546k(str, str2, internalCallback));
    }

    /* renamed from: k */
    private Runnable m65546k(final String str, final String str2, final Callback<Void> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.22
            @Override // java.lang.Runnable
            public void run() {
                if (!AWSMobileClient.this.m65538s()) {
                    callback.mo65382a(new Exception("Operation requires a signed-in state"));
                } else {
                    AWSMobileClient.this.f6606m.m65125c().m65166d(str, str2, new GenericHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.22.1
                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                        /* renamed from: a */
                        public void mo65050a() {
                            callback.mo65381a((Callback) null);
                        }

                        @Override // com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler
                        /* renamed from: a */
                        public void mo65049a(Exception exc) {
                            callback.mo65382a(exc);
                        }
                    });
                }
            }
        };
    }

    @AbstractC0230d
    /* renamed from: a */
    public boolean m65655a(Intent intent) {
        Auth auth = this.f6616w;
        if (auth != null) {
            auth.getTokens(intent.getData());
            return true;
        }
        OAuth2Client oAuth2Client = this.f6617x;
        return oAuth2Client != null && oAuth2Client.m65359b(intent.getData());
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65663a(Activity activity, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65614b(activity, SignInUIOptions.m65408f().m65407a(), internalCallback));
    }

    @AbstractC0226av
    /* renamed from: a */
    public UserStateDetails m65665a(Activity activity) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.m65378b(m65614b(activity, SignInUIOptions.m65408f().m65407a(), internalCallback));
    }

    @AbstractC0230d
    /* renamed from: a */
    public void m65661a(Activity activity, SignInUIOptions signInUIOptions, Callback<UserStateDetails> callback) {
        InternalCallback internalCallback = new InternalCallback(callback);
        internalCallback.m65379a(m65614b(activity, signInUIOptions, internalCallback));
    }

    @AbstractC0226av
    /* renamed from: a */
    public UserStateDetails m65662a(Activity activity, SignInUIOptions signInUIOptions) throws Exception {
        InternalCallback internalCallback = new InternalCallback();
        return (UserStateDetails) internalCallback.m65378b(m65614b(activity, signInUIOptions, internalCallback));
    }

    /* renamed from: b */
    private Runnable m65614b(Activity activity, SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        if (signInUIOptions.m65409e() == null) {
            return m65577e(activity, signInUIOptions, callback);
        }
        JSONObject j = m65550j();
        if (j == null) {
            return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.23
                @Override // java.lang.Runnable
                public void run() {
                    callback.mo65382a(new Exception("showSignIn called with HostedUI options in awsconfiguration.json"));
                }
            };
        }
        if (j.optString("TokenURI", null) != null) {
            return m65595c(activity, signInUIOptions, callback);
        }
        return m65585d(activity, signInUIOptions, callback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$24 */
    /* loaded from: classes2.dex */
    public class RunnableC288724 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SignInUIOptions f6687a;

        /* renamed from: b */
        final /* synthetic */ Callback f6688b;

        RunnableC288724(SignInUIOptions signInUIOptions, Callback callback) {
            this.f6687a = signInUIOptions;
            this.f6688b = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            HostedUIOptions e = this.f6687a.m65409e();
            JSONObject i = AWSMobileClient.this.m65554i();
            if (i == null) {
                this.f6688b.mo65382a(new Exception("Could not create OAuth configuration object"));
            }
            String str = "true";
            if (e.m65447d() != null) {
                AWSMobileClientStore aWSMobileClientStore = AWSMobileClient.this.f6612s;
                if (!e.m65447d().booleanValue()) {
                    str = Bugly.SDK_IS_DEV;
                }
                aWSMobileClientStore.m65493a(AWSMobileClient.f6581h, str);
            } else {
                AWSMobileClient.this.f6612s.m65493a(AWSMobileClient.f6581h, str);
            }
            AWSMobileClient.this.f6612s.m65493a(AWSMobileClient.f6579f, SignInMode.OAUTH2.toString());
            if (!AWSMobileClient.this.m65535v() || e.m65446e() != null) {
                if (e.m65444g() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : e.m65444g().entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        i.put("SignOutQueryParameters", jSONObject);
                    } catch (JSONException e2) {
                        this.f6688b.mo65382a(new Exception("Failed to construct sign-out query parameters", e2));
                        return;
                    }
                }
                if (e.m65443h() != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry<String, String> entry2 : e.m65443h().entrySet()) {
                            jSONObject2.put(entry2.getKey(), entry2.getValue());
                        }
                        i.put("TokenQueryParameters", jSONObject2);
                    } catch (JSONException e3) {
                        this.f6688b.mo65382a(new Exception("Failed to construct token query parameters", e3));
                        return;
                    }
                }
                AWSMobileClient.this.f6612s.m65493a(AWSMobileClient.f6580g, i.toString());
                try {
                    Uri.Builder buildUpon = Uri.parse(i.getString("SignInURI")).buildUpon();
                    if (e.m65445f() != null) {
                        for (Map.Entry<String, String> entry3 : e.m65445f().entrySet()) {
                            buildUpon.appendQueryParameter(entry3.getKey(), entry3.getValue());
                        }
                    }
                    buildUpon.appendQueryParameter("redirect_uri", i.getString("SignInRedirectURI"));
                    buildUpon.appendQueryParameter(OAuth2Constants.f6843a, i.getJSONArray("Scopes").join(ConstantUtils.PLACEHOLDER_STR_ONE));
                    buildUpon.appendQueryParameter("client_id", i.getString("AppClientId"));
                    HashMap hashMap = new HashMap();
                    try {
                        Uri.Builder buildUpon2 = Uri.parse(i.getString("TokenURI")).buildUpon();
                        if (e.m65445f() != null) {
                            for (Map.Entry<String, String> entry4 : e.m65443h().entrySet()) {
                                buildUpon2.appendQueryParameter(entry4.getKey(), entry4.getValue());
                            }
                        }
                        hashMap.put("client_id", i.getString("AppClientId"));
                        hashMap.put("redirect_uri", i.getString("SignInRedirectURI"));
                        AWSMobileClient.this.f6617x.m65358b(buildUpon.build(), new C28881(buildUpon2.build(), hashMap, e));
                    } catch (Exception e4) {
                        throw new RuntimeException("Failed to construct tokens url for OAuth", e4);
                    }
                } catch (Exception e5) {
                    throw new RuntimeException("Failed to construct authorization url for OAuth", e5);
                }
            } else {
                throw new IllegalArgumentException("OAuth flow requires a federation provider name if federation is enabled.");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$24$1 */
        /* loaded from: classes2.dex */
        public class C28881 implements Callback<AuthorizeResponse> {

            /* renamed from: a */
            final /* synthetic */ Uri f6690a;

            /* renamed from: b */
            final /* synthetic */ Map f6691b;

            /* renamed from: c */
            final /* synthetic */ HostedUIOptions f6692c;

            C28881(Uri uri, Map map, HostedUIOptions hostedUIOptions) {
                this.f6690a = uri;
                this.f6691b = map;
                this.f6692c = hostedUIOptions;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo65381a(AuthorizeResponse authorizeResponse) {
                Log.i(AWSMobileClient.f6567A, "onResult: OAuth2 callback occurred, exchanging code for token");
                AWSMobileClient.this.f6617x.m65365a(this.f6690a, new HashMap(), this.f6691b, authorizeResponse.m65372b(), new Callback<OAuth2Tokens>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.24.1.1
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo65381a(OAuth2Tokens oAuth2Tokens) {
                        if (AWSMobileClient.this.m65535v()) {
                            AWSMobileClient.this.m65603b(C28881.this.f6692c.m65446e(), oAuth2Tokens.m65344b(), new Callback<UserStateDetails>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.24.1.1.1
                                /* renamed from: a  reason: avoid collision after fix types in other method */
                                public void mo65381a(UserStateDetails userStateDetails) {
                                    UserStateDetails a = AWSMobileClient.this.m65616a(false);
                                    RunnableC288724.this.f6688b.mo65381a((Callback) a);
                                    AWSMobileClient.this.m65638a(a);
                                }

                                @Override // com.amazonaws.mobile.client.Callback
                                /* renamed from: a */
                                public void mo65382a(Exception exc) {
                                    UserStateDetails a = AWSMobileClient.this.m65616a(false);
                                    RunnableC288724.this.f6688b.mo65381a((Callback) a);
                                    AWSMobileClient.this.m65638a(a);
                                }
                            });
                            return;
                        }
                        UserStateDetails a = AWSMobileClient.this.m65616a(false);
                        RunnableC288724.this.f6688b.mo65381a((Callback) a);
                        AWSMobileClient.this.m65638a(a);
                    }

                    @Override // com.amazonaws.mobile.client.Callback
                    /* renamed from: a */
                    public void mo65382a(Exception exc) {
                        RunnableC288724.this.f6688b.mo65382a(exc);
                    }
                });
            }

            @Override // com.amazonaws.mobile.client.Callback
            /* renamed from: a */
            public void mo65382a(Exception exc) {
                RunnableC288724.this.f6688b.mo65382a(exc);
            }
        }
    }

    /* renamed from: c */
    private Runnable m65595c(Activity activity, SignInUIOptions signInUIOptions, Callback<UserStateDetails> callback) {
        return new RunnableC288724(signInUIOptions, callback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.AWSMobileClient$25 */
    /* loaded from: classes2.dex */
    public class RunnableC289125 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SignInUIOptions f6696a;

        /* renamed from: b */
        final /* synthetic */ Callback f6697b;

        RunnableC289125(SignInUIOptions signInUIOptions, Callback callback) {
            this.f6696a = signInUIOptions;
            this.f6697b = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            HostedUIOptions e = this.f6696a.m65409e();
            HashSet hashSet = null;
            try {
                jSONObject = new JSONObject(AWSMobileClient.this.m65554i().toString());
            } catch (JSONException e2) {
                this.f6697b.mo65382a(new Exception("Could not create OAuth configuration object", e2));
                jSONObject = null;
            }
            String str = "true";
            if (e.m65447d() != null) {
                AWSMobileClientStore aWSMobileClientStore = AWSMobileClient.this.f6612s;
                if (!e.m65447d().booleanValue()) {
                    str = Bugly.SDK_IS_DEV;
                }
                aWSMobileClientStore.m65493a(AWSMobileClient.f6581h, str);
            } else {
                AWSMobileClient.this.f6612s.m65493a(AWSMobileClient.f6581h, str);
            }
            if (e.m65444g() != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, String> entry : e.m65444g().entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                    jSONObject.put("SignOutQueryParameters", jSONObject2);
                } catch (JSONException e3) {
                    this.f6697b.mo65382a(new Exception("Failed to construct sign-out query parameters", e3));
                    return;
                }
            }
            if (e.m65443h() != null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, String> entry2 : e.m65443h().entrySet()) {
                        jSONObject3.put(entry2.getKey(), entry2.getValue());
                    }
                    jSONObject.put("TokenQueryParameters", jSONObject3);
                } catch (JSONException e4) {
                    this.f6697b.mo65382a(new Exception("Failed to construct token query parameters", e4));
                    return;
                }
            }
            AWSMobileClient.this.f6612s.m65493a(AWSMobileClient.f6580g, jSONObject.toString());
            if (e.m65450a() != null) {
                hashSet = new HashSet();
                Collections.addAll(hashSet, e.m65450a());
            }
            String b = e.m65449b();
            String c = e.m65448c();
            AWSMobileClient.this.f6612s.m65493a(AWSMobileClient.f6579f, SignInMode.HOSTED_UI.toString());
            try {
                Auth.Builder a = AWSMobileClient.this.m65617a(jSONObject);
                a.setPersistenceEnabled(AWSMobileClient.this.f6619z).setAuthHandler(new AuthHandler() { // from class: com.amazonaws.mobile.client.AWSMobileClient.25.1

                    /* renamed from: a */
                    boolean f6699a = false;

                    /* renamed from: a */
                    public void m65517a(AuthUserSession authUserSession) {
                        Log.d(AWSMobileClient.f6567A, "onSuccess: HostedUI signed-in");
                        this.f6699a = true;
                        if (AWSMobileClient.this.m65535v()) {
                            AWSMobileClient.this.m65603b(AWSMobileClient.this.f6607n, authUserSession.getIdToken().getJWTToken(), new Callback<UserStateDetails>() { // from class: com.amazonaws.mobile.client.AWSMobileClient.25.1.1
                                /* renamed from: a  reason: avoid collision after fix types in other method */
                                public void mo65381a(UserStateDetails userStateDetails) {
                                    Log.d(AWSMobileClient.f6567A, "onResult: Federation from the Hosted UI succeeded");
                                }

                                @Override // com.amazonaws.mobile.client.Callback
                                /* renamed from: a */
                                public void mo65382a(Exception exc) {
                                    Log.e(AWSMobileClient.f6567A, "onError: Federation from the Hosted UI failed", exc);
                                }
                            });
                        }
                        new Thread(new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.25.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                UserStateDetails a2 = AWSMobileClient.this.m65616a(false);
                                RunnableC289125.this.f6697b.mo65381a((Callback) a2);
                                AWSMobileClient.this.m65638a(a2);
                            }
                        }).start();
                    }

                    /* renamed from: a */
                    public void m65518a() {
                        Log.d(AWSMobileClient.f6567A, "onSignout: HostedUI signed-out");
                    }

                    /* renamed from: a */
                    public void m65516a(final Exception exc) {
                        if (this.f6699a) {
                            Log.d(AWSMobileClient.f6567A, "onFailure: Ignoring failure because HostedUI has signaled success at least once.");
                        } else {
                            new Thread(new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.25.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    RunnableC289125.this.f6697b.mo65382a(exc);
                                }
                            }).start();
                        }
                    }
                });
                if (hashSet != null) {
                    a.setScopes(hashSet);
                }
                if (b != null) {
                    a.setIdentityProvider(b);
                }
                if (c != null) {
                    a.setIdpIdentifier(c);
                }
                AWSMobileClient.this.f6616w = a.build();
                AWSMobileClient.this.f6616w.getSession();
            } catch (JSONException e5) {
                throw new RuntimeException("Failed to construct HostedUI from awsconfiguration.json", e5);
            }
        }
    }

    /* renamed from: d */
    private Runnable m65585d(Activity activity, SignInUIOptions signInUIOptions, Callback<UserStateDetails> callback) {
        return new RunnableC289125(signInUIOptions, callback);
    }

    /* renamed from: e */
    private Runnable m65577e(final Activity activity, final SignInUIOptions signInUIOptions, final Callback<UserStateDetails> callback) {
        return new Runnable() { // from class: com.amazonaws.mobile.client.AWSMobileClient.26
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AWSMobileClient.this.f6600X) {
                    if (UserState.SIGNED_IN.equals(AWSMobileClient.this.m65616a(false).m65388a())) {
                        callback.mo65382a((Exception) new RuntimeException("Called showSignIn while user is already signed-in"));
                        return;
                    }
                    AWSMobileClient.this.m65667D();
                    AuthUIConfiguration.Builder isBackgroundColorFullScreen = new AuthUIConfiguration.Builder().canCancel(signInUIOptions.m65411c()).isBackgroundColorFullScreen(false);
                    if (signInUIOptions.m65413a() != null) {
                        isBackgroundColorFullScreen.logoResId(signInUIOptions.m65413a().intValue());
                    }
                    if (signInUIOptions.m65412b() != null) {
                        isBackgroundColorFullScreen.backgroundColor(signInUIOptions.m65412b().intValue());
                    }
                    if (AWSMobileClient.this.m65574e(AWSMobileClient.f6569C)) {
                        isBackgroundColorFullScreen.userPools(true);
                    }
                    if (AWSMobileClient.this.m65574e(AWSMobileClient.f6570D)) {
                        isBackgroundColorFullScreen.signInButton(FacebookButton.class);
                    }
                    if (AWSMobileClient.this.m65574e(AWSMobileClient.f6571E)) {
                        isBackgroundColorFullScreen.signInButton(GoogleButton.class);
                    }
                    AWSMobileClient.this.m65656a(AWSMobileClient.this.f6608o, SignInUI.class).login(activity, signInUIOptions.m65410d() == null ? activity.getClass() : signInUIOptions.m65410d()).authUIConfiguration(isBackgroundColorFullScreen.build()).enableFederation(false).execute();
                    AWSMobileClient.this.f6601Y = new CountDownLatch(1);
                    try {
                        AWSMobileClient.this.f6601Y.await();
                        callback.mo65381a((Callback) AWSMobileClient.this.m65616a(false));
                        Log.d(AWSMobileClient.f6567A, "run: showSignIn completed");
                    } catch (InterruptedException e) {
                        callback.mo65382a((Exception) e);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65654a(InitializeBuilder initializeBuilder) {
        if (initializeBuilder.m65508a() != null) {
            this.f6604k = initializeBuilder.m65508a();
        }
        if (initializeBuilder.m65505b() != null) {
            this.f6596T = initializeBuilder.m65505b();
        }
        try {
            m65659a(initializeBuilder.m65504c(), this.f6597U);
        } catch (Exception unused) {
            Log.e(f6567A, "Error in initializing the AWSMobileClient. Check if AWS Cloud Config `awsconfiguration.json` is present in the application.");
        }
    }

    /* renamed from: a */
    public AWSConfigurable m65656a(Context context, Class<? extends AWSConfigurable> cls) {
        String str = f6567A;
        Log.d(str, "Retrieving the client instance for class: " + cls);
        AWSConfigurable aWSConfigurable = this.f6584H.get(cls);
        if (aWSConfigurable != null) {
            return aWSConfigurable;
        }
        try {
            aWSConfigurable = cls.newInstance().m65309a(context.getApplicationContext(), this.f6604k);
            this.f6584H.put(cls, aWSConfigurable);
            String str2 = f6567A;
            Log.d(str2, "Created the new client: " + aWSConfigurable.toString());
            return aWSConfigurable;
        } catch (Exception e) {
            String str3 = f6567A;
            Log.e(str3, "Error occurred in creating and initializing client. Check the context and the clientClass passed in: " + cls, e);
            return aWSConfigurable;
        }
    }

    /* renamed from: a */
    private void m65659a(Context context, StartupAuthResultHandler startupAuthResultHandler) {
        try {
            Log.d(f6567A, "Fetching the Cognito Identity.");
            IdentityManager.m65789a(new IdentityManager(context, this.f6604k));
            if (this.f6596T == null) {
                m65667D();
            } else {
                m65668C();
            }
            m65664a((Activity) context, startupAuthResultHandler);
        } catch (Exception e) {
            Log.e(f6567A, "Error occurred in fetching the Cognito Identity and resuming the auth session", e);
        }
    }

    /* renamed from: C */
    private void m65668C() {
        SignInProviderConfig[] signInProviderConfigArr;
        Log.d(f6567A, "Using the SignInProviderConfig supplied by the user.");
        IdentityManager a = IdentityManager.m65797a();
        for (SignInProviderConfig signInProviderConfig : this.f6596T) {
            a.m65780a(signInProviderConfig.m65502a());
            if (signInProviderConfig.m65501b() != null) {
                if (FacebookSignInProvider.class.isInstance(signInProviderConfig.m65502a())) {
                    FacebookSignInProvider.setPermissions(signInProviderConfig.m65501b());
                }
                if (GoogleSignInProvider.class.isInstance(signInProviderConfig.m65502a())) {
                    GoogleSignInProvider.setPermissions(signInProviderConfig.m65501b());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void m65667D() {
        Log.d(f6567A, "Using the SignInProviderConfig from `awsconfiguration.json`.");
        IdentityManager a = IdentityManager.m65797a();
        if (m65632a(f6569C, this.f6604k) && !a.m65759j().contains(CognitoUserPoolsSignInProvider.class)) {
            a.m65780a(CognitoUserPoolsSignInProvider.class);
        }
        if (m65632a(f6570D, this.f6604k) && !a.m65759j().contains(FacebookSignInProvider.class)) {
            a.m65780a(FacebookSignInProvider.class);
        }
        if (m65632a(f6571E, this.f6604k) && !a.m65759j().contains(GoogleSignInProvider.class)) {
            a.m65780a(GoogleSignInProvider.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m65574e(String str) {
        return m65632a(str, this.f6604k);
    }

    /* renamed from: a */
    private boolean m65632a(String str, AWSConfiguration aWSConfiguration) {
        try {
            JSONObject a = aWSConfiguration.m65304a(str);
            if (!str.equals(f6571E)) {
                return a != null;
            }
            if (a != null) {
                return a.getString(f6572F) != null;
            }
            return false;
        } catch (Exception unused) {
            String str2 = f6567A;
            Log.d(str2, str + " not found in `awsconfiguration.json`");
            return false;
        }
    }

    /* renamed from: a */
    private void m65664a(Activity activity, StartupAuthResultHandler startupAuthResultHandler) {
        IdentityManager.m65797a().m65796a(activity, startupAuthResultHandler);
    }

    @Deprecated
    /* loaded from: classes2.dex */
    public class InitializeBuilder {

        /* renamed from: b */
        private Context f6735b;

        /* renamed from: c */
        private AWSConfiguration f6736c;

        /* renamed from: d */
        private SignInProviderConfig[] f6737d;

        @Deprecated
        public InitializeBuilder() {
            this.f6735b = null;
            this.f6736c = null;
            this.f6737d = null;
        }

        @Deprecated
        public InitializeBuilder(Context context) {
            this.f6735b = context;
            this.f6736c = null;
            this.f6737d = null;
        }

        @Deprecated
        /* renamed from: a */
        public InitializeBuilder m65507a(AWSConfiguration aWSConfiguration) {
            this.f6736c = aWSConfiguration;
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public InitializeBuilder m65506a(SignInProviderConfig... signInProviderConfigArr) {
            this.f6737d = signInProviderConfigArr;
            return this;
        }

        @Deprecated
        /* renamed from: a */
        public AWSConfiguration m65508a() {
            return this.f6736c;
        }

        @Deprecated
        /* renamed from: b */
        public SignInProviderConfig[] m65505b() {
            return this.f6737d;
        }

        @Deprecated
        /* renamed from: c */
        public Context m65504c() {
            return this.f6735b;
        }

        @Deprecated
        /* renamed from: d */
        public void m65503d() {
            AWSMobileClient.this.m65654a(this);
        }
    }

    @Deprecated
    /* loaded from: classes2.dex */
    public class SignInProviderConfig {
        @Deprecated

        /* renamed from: b */
        private Class<? extends SignInProvider> f6740b;
        @Deprecated

        /* renamed from: c */
        private String[] f6741c;

        @Deprecated
        public SignInProviderConfig(Class<? extends SignInProvider> cls, String... strArr) {
            this.f6740b = cls;
            this.f6741c = strArr;
        }

        @Deprecated
        /* renamed from: a */
        public Class<? extends SignInProvider> m65502a() {
            return this.f6740b;
        }

        @Deprecated
        /* renamed from: b */
        public String[] m65501b() {
            return this.f6741c;
        }
    }
}
