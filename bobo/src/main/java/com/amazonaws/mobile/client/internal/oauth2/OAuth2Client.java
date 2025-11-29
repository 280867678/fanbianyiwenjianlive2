package com.amazonaws.mobile.client.internal.oauth2;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.customtabs.CustomTabsCallback;
import android.support.customtabs.CustomTabsClient;
import android.support.customtabs.CustomTabsIntent;
import android.support.customtabs.CustomTabsServiceConnection;
import android.support.customtabs.CustomTabsSession;
import android.util.Log;
import com.amazonaws.mobile.client.AWSMobileClient;
import com.amazonaws.mobile.client.Callback;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Constants;
import com.amazonaws.mobileconnectors.cognitoauth.util.Pkce;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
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

    public OAuth2Client(Context context, AWSMobileClient aWSMobileClient) {
        this.mMobileClient = aWSMobileClient;
        this.mContext = context;
        this.mPKCEMode = PKCEMode.S256;
        this.mStore = new OAuth2ClientStore(this);
        this.mCustomTabsCallback = new CustomTabsCallback() {
            /* class com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.AnonymousClass1 */

            public void onNavigationEvent(int i, Bundle bundle) {
                OAuth2Client.super.onNavigationEvent(i, bundle);
                if (i == 6 && !OAuth2Client.this.mAuthorizeOrSignOutRedirectReceived) {
                    if (OAuth2Client.this.mSignOutCallback != null) {
                        OAuth2Client.this.mSignOutCallback.onError(new Exception("User cancelled flow or flow interrupted."));
                        OAuth2Client.this.mSignOutCallback = null;
                    } else if (OAuth2Client.this.mAuthorizeCallback != null) {
                        OAuth2Client.this.mAuthorizeCallback.onError(new Exception("User cancelled flow or flow interrupted."));
                        OAuth2Client.this.mAuthorizeCallback = null;
                    }
                }
            }
        };
        this.mCustomTabsServiceConnection = new CustomTabsServiceConnection() {
            /* class com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.AnonymousClass2 */

            public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
                OAuth2Client oAuth2Client = OAuth2Client.this;
                oAuth2Client.mCustomTabsClient = customTabsClient;
                oAuth2Client.mCustomTabsClient.warmup(0);
                OAuth2Client oAuth2Client2 = OAuth2Client.this;
                oAuth2Client2.mCustomTabsSession = oAuth2Client2.mCustomTabsClient.newSession(OAuth2Client.this.mCustomTabsCallback);
            }

            public void onServiceDisconnected(ComponentName componentName) {
                OAuth2Client.this.mCustomTabsClient = null;
            }
        };
        if (!CustomTabsClient.bindCustomTabsService(this.mContext, CUSTOM_TABS_PACKAGE_NAME, this.mCustomTabsServiceConnection)) {
            Log.d(TAG, "OAuth2Client: Failed to pre-warm custom tab, first page load may be slower");
        }
    }

    public void setPersistenceEnabled(boolean z) {
        this.mIsPersistenceEnabled = z;
        this.mStore.setPersistenceEnabled(z);
    }

    public void signOut(Uri uri, Callback<Void> callback) {
        this.mSignOutCallback = callback;
        String queryParameter = uri.getQueryParameter("redirect_uri");
        if (queryParameter != null) {
            this.mStore.set(SIGN_OUT_REDIRECT_URI_KEY, queryParameter);
            Uri.parse(queryParameter);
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

    public enum PKCEMode {
        NONE(""),
        S256("S256");
        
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

    public void setPKCEMode(PKCEMode pKCEMode) {
        this.mPKCEMode = pKCEMode;
    }

    public void authorize(Uri uri, Callback<AuthorizeResponse> callback) {
        this.mAuthorizeCallback = callback;
        try {
            Uri.Builder buildUpon = uri.buildUpon();
            int i = AnonymousClass3.$SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode[this.mPKCEMode.ordinal()];
            if (i == 1) {
                String generateRandom = Pkce.generateRandom();
                String generateHash = Pkce.generateHash(generateRandom);
                this.mStore.set("proofKey", generateRandom);
                this.mStore.set("proofKeyHash", generateHash);
                buildUpon.appendQueryParameter("code_challenge_method", this.mPKCEMode.toString()).appendQueryParameter("code_challenge", generateHash).build();
            } else if (i != 2) {
                throw new IllegalArgumentException("Unsupported PKCE mode was chosen, please choose another");
            }
            Uri build = buildUpon.build();
            this.mClientId = build.getQueryParameter("client_id");
            if (this.mClientId != null) {
                String queryParameter = build.getQueryParameter("redirect_uri");
                if (queryParameter != null) {
                    this.mStore.set(SIGN_IN_REDIRECT_URI_KEY, queryParameter);
                    Uri.parse(queryParameter);
                    if (build.getQueryParameter("response_type") == null) {
                        buildUpon.appendQueryParameter("response_type", "code").build();
                    }
                    this.mState = build.getQueryParameter(TransferTable.COLUMN_STATE);
                    if (this.mState == null) {
                        this.mState = Pkce.generateRandom();
                        buildUpon.appendQueryParameter(TransferTable.COLUMN_STATE, this.mState).build();
                    }
                    this.mStore.set(TransferTable.COLUMN_STATE, this.mState);
                    open(buildUpon.build());
                    return;
                }
                throw new IllegalArgumentException("The authorize URI must contain a redirect_uri");
            }
            throw new IllegalArgumentException("The authorize URI must contain a client_id");
        } catch (Exception e) {
            callback.onError(e);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.internal.oauth2.OAuth2Client$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode = new int[PKCEMode.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        static {
            $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode[PKCEMode.S256.ordinal()] = 1;
            $SwitchMap$com$amazonaws$mobile$client$internal$oauth2$OAuth2Client$PKCEMode[PKCEMode.NONE.ordinal()] = 2;
        }
    }

    public void open(Uri uri) {
        CustomTabsIntent build = new CustomTabsIntent.Builder(this.mCustomTabsSession).build();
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
        String str = this.mStore.get(SIGN_IN_REDIRECT_URI_KEY);
        String str2 = this.mStore.get(SIGN_OUT_REDIRECT_URI_KEY);
        if (str != null) {
            Uri parse = Uri.parse(str);
            if (uri.getScheme().equals(parse.getScheme()) && uri.getAuthority().equals(parse.getAuthority()) && uri.getPath().equals(parse.getPath()) && uri.getQueryParameterNames().containsAll(parse.getQueryParameterNames())) {
                String queryParameter = uri.getQueryParameter("code");
                if (!this.mStore.get(TransferTable.COLUMN_STATE).equals(uri.getQueryParameter(TransferTable.COLUMN_STATE))) {
                    return false;
                }
                this.mError = uri.getQueryParameter("error");
                this.mErrorDescription = uri.getQueryParameter("error_description");
                this.mErrorUriString = uri.getQueryParameter("error_uri");
                this.mAuthorizeOrSignOutRedirectReceived = true;
                String str3 = this.mError;
                if (str3 != null) {
                    Callback<AuthorizeResponse> callback = this.mAuthorizeCallback;
                    if (callback != null) {
                        callback.onError(new OAuth2Exception("Authorization call failed with response from authorization server", str3, this.mErrorDescription, this.mErrorUriString));
                        this.mAuthorizeCallback = null;
                    }
                    return true;
                } else if (queryParameter == null) {
                    return false;
                } else {
                    if (this.mAuthorizeCallback != null) {
                        AuthorizeResponse authorizeResponse = new AuthorizeResponse();
                        authorizeResponse.code = queryParameter;
                        authorizeResponse.responseUri = uri;
                        this.mAuthorizeCallback.onResult(authorizeResponse);
                        this.mAuthorizeCallback = null;
                    }
                    return true;
                }
            }
        }
        if (str2 != null) {
            Uri parse2 = Uri.parse(str2);
            if (uri.getScheme().equals(parse2.getScheme()) && uri.getAuthority().equals(parse2.getAuthority()) && uri.getPath().equals(parse2.getPath()) && uri.getQueryParameterNames().containsAll(parse2.getQueryParameterNames())) {
                this.mAuthorizeOrSignOutRedirectReceived = true;
                Callback<Void> callback2 = this.mSignOutCallback;
                if (callback2 != null) {
                    callback2.onResult(null);
                    this.mSignOutCallback = null;
                }
                return true;
            }
        }
        return false;
    }

    public void requestTokens(Uri uri, Map<String, String> map, Map<String, String> map2, String str, Callback<OAuth2Tokens> callback) {
        String str2 = this.mStore.get("proofKey");
        if (str2 == null && !this.mPKCEMode.equals(PKCEMode.NONE)) {
            callback.onError(new Exception("Proof key could not be found from current session."));
        }
        try {
            if (map2.get("client_id") == null) {
                throw new IllegalArgumentException("The token exchange must contain a client_id");
            } else if (map2.get("redirect_uri") != null) {
                if (map2.get("code") == null) {
                    if (str != null) {
                        map2.put("code", str);
                    } else {
                        throw new IllegalArgumentException("The token exchange must contain a code");
                    }
                }
                if (map2.get("code_verifier") == null) {
                    if (str2 != null) {
                        map2.put("code_verifier", str2);
                    } else {
                        throw new IllegalStateException("The token exchange must contain a code verifier");
                    }
                }
                if (map2.get(OAuth2Constants.GRANT_TYPE) == null) {
                    map2.put(OAuth2Constants.GRANT_TYPE, OAuth2Constants.GrantTypes.AUTHORIZATION_CODE.toString());
                }
                this.mStore.set(TOKEN_URI_KEY, uri.toString());
                OAuth2Tokens parseHttpResponse = HTTPUtil.parseHttpResponse(HTTPUtil.httpPost(new URL(uri.toString()), map, map2));
                this.mStore.set(parseHttpResponse);
                callback.onResult(parseHttpResponse);
            } else {
                throw new IllegalArgumentException("The token exchange must contain a redirect_uri");
            }
        } catch (Exception e) {
            callback.onError(new Exception("Failed to exchange code for tokens", e));
        }
    }

    public void refresh(Uri uri, Map<String, String> map, Map<String, String> map2, Callback<OAuth2Tokens> callback) {
        String str = this.mStore.get(OAuth2Constants.TokenResponseFields.REFRESH_TOKEN.toString());
        if (str == null) {
            callback.onError(new IllegalStateException("Refresh called without refresh token available"));
        }
        try {
            if (map2.get(OAuth2Constants.GRANT_TYPE) == null) {
                map2.put(OAuth2Constants.GRANT_TYPE, OAuth2Constants.GrantTypes.REFRESH_TOKEN.toString());
            }
            if (map2.get("refresh_token") == null) {
                if (str != null) {
                    map2.put("refresh_token", str);
                } else {
                    throw new IllegalArgumentException("The refresh flow must contain a refresh_token");
                }
            }
            OAuth2Tokens parseHttpResponse = HTTPUtil.parseHttpResponse(HTTPUtil.httpPost(new URL(uri.toString()), map, map2));
            this.mStore.set(parseHttpResponse);
            callback.onResult(parseHttpResponse);
        } catch (Exception e) {
            callback.onError(new Exception("Failed to refresh tokens with service", e));
        }
    }

    public void getTokens(Callback<OAuth2Tokens> callback) {
        String str;
        try {
            OAuth2Tokens tokens = this.mStore.getTokens();
            if (tokens.expiresIn != null && (tokens.createDate.longValue() + tokens.expiresIn.longValue()) - System.currentTimeMillis() < 60000) {
                if (tokens.refreshToken == null || (str = this.mStore.get(TOKEN_URI_KEY)) == null) {
                    callback.onError(new Exception("No cached tokens available, refresh not available."));
                } else {
                    refresh(Uri.parse(str), new HashMap(), new HashMap(), callback);
                }
            }
            callback.onResult(tokens);
        } catch (Exception e) {
            callback.onError(e);
        }
    }
}
