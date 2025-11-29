package com.amazonaws.mobile.client.internal.oauth2;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsIntent.Builder;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import com.amazonaws.mobile.client.AWSMobileClient;
import com.amazonaws.mobile.client.Callback;
import com.amazonaws.mobileconnectors.cognitoauth.util.Pkce;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class OAuth2Client {
    public static final String CREATE_DATE = "createDate";
    public static final String CUSTOM_TABS_PACKAGE_NAME = "com.android.chrome";
    private static final long REFRESH_THRESHOLD = 60000;
    public static final String SHARED_PREFERENCES_KEY = "com.amazonaws.mobile.client.oauth2";
    public static final String SIGN_IN_REDIRECT_URI_KEY = "signInRedirectUri";
    public static final String SIGN_OUT_REDIRECT_URI_KEY = "signOutRedirectUri";
    public static final String TAG = "OAuth2Client";
    public static final String TOKEN_URI_KEY = "tokenUri";
    Callback<AuthorizeResponse> mAuthorizeCallback;
    private boolean mAuthorizeOrSignOutRedirectReceived;
    private String mClientId;
    final Context mContext;
    CustomTabsCallback mCustomTabsCallback;
    CustomTabsClient mCustomTabsClient;
    final CustomTabsServiceConnection mCustomTabsServiceConnection;
    CustomTabsSession mCustomTabsSession;
    private String mError;
    private String mErrorDescription;
    private String mErrorUriString;
    boolean mIsPersistenceEnabled = true;
    final AWSMobileClient mMobileClient;
    PKCEMode mPKCEMode;
    private Callback<Void> mSignOutCallback;
    String mState;
    private final OAuth2ClientStore mStore;

    /* renamed from: com.amazonaws.mobile.client.internal.oauth2.OAuth2Client$3 */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode = new int[PKCEMode.values().length];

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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.PKCEMode.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode = r0;
            r0 = $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.PKCEMode.S256;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.PKCEMode.NONE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.3.<clinit>():void");
        }
    }

    public enum PKCEMode {
        NONE(""),
        S256(r3);
        
        private String encode;

        private PKCEMode(String str) {
            this.encode = str;
        }

        public String toString() {
            return this.encode;
        }

        public boolean equals(PKCEMode pKCEMode) {
            return pKCEMode.encode.equals(this.encode);
        }
    }

    public OAuth2Client(Context context, AWSMobileClient aWSMobileClient) {
        this.mMobileClient = aWSMobileClient;
        this.mContext = context;
        this.mPKCEMode = PKCEMode.S256;
        this.mStore = new OAuth2ClientStore(this);
        this.mCustomTabsCallback = new CustomTabsCallback() {
            public void onNavigationEvent(int i, Bundle bundle) {
                super.onNavigationEvent(i, bundle);
                if (i == 6 && OAuth2Client.this.mAuthorizeOrSignOutRedirectReceived == 0) {
                    String str = "User cancelled flow or flow interrupted.";
                    if (OAuth2Client.this.mSignOutCallback != 0) {
                        OAuth2Client.this.mSignOutCallback.onError(new Exception(str));
                        OAuth2Client.this.mSignOutCallback = null;
                        return;
                    }
                    i = OAuth2Client.this.mAuthorizeCallback;
                    if (i != 0) {
                        i.onError(new Exception(str));
                        OAuth2Client.this.mAuthorizeCallback = null;
                    }
                }
            }
        };
        this.mCustomTabsServiceConnection = new CustomTabsServiceConnection() {
            public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
                componentName = OAuth2Client.this;
                componentName.mCustomTabsClient = customTabsClient;
                componentName.mCustomTabsClient.warmup(0);
                componentName = OAuth2Client.this;
                componentName.mCustomTabsSession = componentName.mCustomTabsClient.newSession(componentName.mCustomTabsCallback);
            }

            public void onServiceDisconnected(ComponentName componentName) {
                OAuth2Client.this.mCustomTabsClient = null;
            }
        };
        if (CustomTabsClient.bindCustomTabsService(this.mContext, CUSTOM_TABS_PACKAGE_NAME, this.mCustomTabsServiceConnection) == null) {
            Log.d(TAG, "OAuth2Client: Failed to pre-warm custom tab, first page load may be slower");
        }
    }

    public void setPersistenceEnabled(boolean z) {
        this.mIsPersistenceEnabled = z;
        this.mStore.setPersistenceEnabled(z);
    }

    public void signOut(Uri uri, Callback<Void> callback) {
        this.mSignOutCallback = callback;
        callback = uri.getQueryParameter("redirect_uri");
        if (callback != null) {
            this.mStore.set(SIGN_OUT_REDIRECT_URI_KEY, callback);
            Uri.parse(callback);
            open(uri);
            return;
        }
        throw new IllegalArgumentException("The sign-out URI must contain a redirect_uri");
    }

    public void signOut() {
        this.mStore.clear();
        this.mSignOutCallback = null;
        this.mAuthorizeCallback = null;
        this.mPKCEMode = PKCEMode.S256;
        this.mState = null;
        this.mClientId = null;
        this.mError = null;
        this.mErrorDescription = null;
        this.mErrorUriString = null;
    }

    public void setPKCEMode(PKCEMode pKCEMode) {
        this.mPKCEMode = pKCEMode;
    }

    public void authorize(Uri uri, Callback<AuthorizeResponse> callback) {
        String str = "response_type";
        String str2 = TransferTable.COLUMN_STATE;
        this.mAuthorizeCallback = callback;
        try {
            String generateHash;
            uri = uri.buildUpon();
            int i = AnonymousClass3.$SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode[this.mPKCEMode.ordinal()];
            if (i == 1) {
                String generateRandom = Pkce.generateRandom();
                generateHash = Pkce.generateHash(generateRandom);
                this.mStore.set("proofKey", generateRandom);
                this.mStore.set("proofKeyHash", generateHash);
                uri.appendQueryParameter("code_challenge_method", this.mPKCEMode.toString()).appendQueryParameter("code_challenge", generateHash).build();
            } else if (i != 2) {
                throw new IllegalArgumentException("Unsupported PKCE mode was chosen, please choose another");
            }
            Uri build = uri.build();
            this.mClientId = build.getQueryParameter("client_id");
            if (this.mClientId != null) {
                generateHash = build.getQueryParameter("redirect_uri");
                if (generateHash != null) {
                    this.mStore.set(SIGN_IN_REDIRECT_URI_KEY, generateHash);
                    Uri.parse(generateHash);
                    if (build.getQueryParameter(str) == null) {
                        uri.appendQueryParameter(str, "code").build();
                    }
                    this.mState = build.getQueryParameter(str2);
                    if (this.mState == null) {
                        this.mState = Pkce.generateRandom();
                        uri.appendQueryParameter(str2, this.mState).build();
                    }
                    this.mStore.set(str2, this.mState);
                    open(uri.build());
                    return;
                }
                throw new IllegalArgumentException("The authorize URI must contain a redirect_uri");
            }
            throw new IllegalArgumentException("The authorize URI must contain a client_id");
        } catch (Uri uri2) {
            callback.onError(uri2);
        }
    }

    public void open(Uri uri) {
        CustomTabsIntent build = new Builder(this.mCustomTabsSession).build();
        build.intent.setPackage(CUSTOM_TABS_PACKAGE_NAME);
        build.intent.addFlags(1073741824);
        build.intent.addFlags(268435456);
        this.mAuthorizeOrSignOutRedirectReceived = false;
        build.launchUrl(this.mContext, uri);
    }

    public boolean handleRedirect(Uri uri) {
        if (uri == null) {
            return false;
        }
        Uri parse;
        String str = this.mStore.get(SIGN_IN_REDIRECT_URI_KEY);
        String str2 = this.mStore.get(SIGN_OUT_REDIRECT_URI_KEY);
        if (str != null) {
            parse = Uri.parse(str);
            if (uri.getScheme().equals(parse.getScheme()) && uri.getAuthority().equals(parse.getAuthority()) && uri.getPath().equals(parse.getPath()) && uri.getQueryParameterNames().containsAll(parse.getQueryParameterNames())) {
                str = uri.getQueryParameter("code");
                str2 = TransferTable.COLUMN_STATE;
                if (!this.mStore.get(str2).equals(uri.getQueryParameter(str2))) {
                    return false;
                }
                this.mError = uri.getQueryParameter("error");
                this.mErrorDescription = uri.getQueryParameter("error_description");
                this.mErrorUriString = uri.getQueryParameter("error_uri");
                this.mAuthorizeOrSignOutRedirectReceived = true;
                str2 = this.mError;
                if (str2 != null) {
                    uri = this.mAuthorizeCallback;
                    if (uri != null) {
                        uri.onError(new OAuth2Exception("Authorization call failed with response from authorization server", str2, this.mErrorDescription, this.mErrorUriString));
                        this.mAuthorizeCallback = null;
                    }
                    return true;
                } else if (str == null) {
                    return false;
                } else {
                    if (this.mAuthorizeCallback != null) {
                        AuthorizeResponse authorizeResponse = new AuthorizeResponse();
                        authorizeResponse.code = str;
                        authorizeResponse.responseUri = uri;
                        this.mAuthorizeCallback.onResult(authorizeResponse);
                        this.mAuthorizeCallback = null;
                    }
                    return true;
                }
            }
        }
        if (str2 != null) {
            parse = Uri.parse(str2);
            if (uri.getScheme().equals(parse.getScheme()) && uri.getAuthority().equals(parse.getAuthority()) && uri.getPath().equals(parse.getPath()) && uri.getQueryParameterNames().containsAll(parse.getQueryParameterNames()) != null) {
                this.mAuthorizeOrSignOutRedirectReceived = true;
                uri = this.mSignOutCallback;
                if (uri != null) {
                    uri.onResult(null);
                    this.mSignOutCallback = null;
                }
                return true;
            }
        }
        return false;
    }

    public void requestTokens(Uri uri, Map<String, String> map, Map<String, String> map2, String str, Callback<OAuth2Tokens> callback) {
        String str2 = OAuth2Constants.GRANT_TYPE;
        String str3 = "code_verifier";
        String str4 = "code";
        String str5 = this.mStore.get("proofKey");
        if (str5 == null && !this.mPKCEMode.equals(PKCEMode.NONE)) {
            callback.onError(new Exception("Proof key could not be found from current session."));
        }
        try {
            if (map2.get("client_id") == null) {
                throw new IllegalArgumentException("The token exchange must contain a client_id");
            } else if (map2.get("redirect_uri") != null) {
                if (map2.get(str4) == null) {
                    if (str != null) {
                        map2.put(str4, str);
                    } else {
                        throw new IllegalArgumentException("The token exchange must contain a code");
                    }
                }
                if (map2.get(str3) == null) {
                    if (str5 != null) {
                        map2.put(str3, str5);
                    } else {
                        throw new IllegalStateException("The token exchange must contain a code verifier");
                    }
                }
                if (map2.get(str2) == null) {
                    map2.put(str2, GrantTypes.AUTHORIZATION_CODE.toString());
                }
                this.mStore.set(TOKEN_URI_KEY, uri.toString());
                OAuth2Tokens parseHttpResponse = HTTPUtil.parseHttpResponse(HTTPUtil.httpPost(new URL(uri.toString()), map, map2));
                this.mStore.set(parseHttpResponse);
                callback.onResult(parseHttpResponse);
            } else {
                throw new IllegalArgumentException("The token exchange must contain a redirect_uri");
            }
        } catch (Uri uri2) {
            callback.onError(new Exception("Failed to exchange code for tokens", uri2));
        }
    }

    public void refresh(Uri uri, Map<String, String> map, Map<String, String> map2, Callback<OAuth2Tokens> callback) {
        String str = "refresh_token";
        String str2 = OAuth2Constants.GRANT_TYPE;
        String str3 = this.mStore.get(TokenResponseFields.REFRESH_TOKEN.toString());
        if (str3 == null) {
            callback.onError(new IllegalStateException("Refresh called without refresh token available"));
        }
        try {
            if (map2.get(str2) == null) {
                map2.put(str2, GrantTypes.REFRESH_TOKEN.toString());
            }
            if (map2.get(str) == null) {
                if (str3 != null) {
                    map2.put(str, str3);
                } else {
                    throw new IllegalArgumentException("The refresh flow must contain a refresh_token");
                }
            }
            OAuth2Tokens parseHttpResponse = HTTPUtil.parseHttpResponse(HTTPUtil.httpPost(new URL(uri.toString()), map, map2));
            this.mStore.set(parseHttpResponse);
            callback.onResult(parseHttpResponse);
        } catch (Uri uri2) {
            callback.onError(new Exception("Failed to refresh tokens with service", uri2));
        }
    }

    public void getTokens(Callback<OAuth2Tokens> callback) {
        try {
            OAuth2Tokens tokens = this.mStore.getTokens();
            if (tokens.expiresIn != null && (tokens.createDate.longValue() + tokens.expiresIn.longValue()) - System.currentTimeMillis() < 60000) {
                if (tokens.refreshToken != null) {
                    String str = this.mStore.get(TOKEN_URI_KEY);
                    if (str != null) {
                        refresh(Uri.parse(str), new HashMap(), new HashMap(), callback);
                    }
                }
                callback.onError(new Exception("No cached tokens available, refresh not available."));
            }
            callback.onResult(tokens);
        } catch (Exception e) {
            callback.onError(e);
        }
    }
}
