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
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class OAuth2Client {

    /* renamed from: a */
    public static final String f6812a = "OAuth2Client";

    /* renamed from: b */
    public static final String f6813b = "com.android.chrome";

    /* renamed from: c */
    public static final String f6814c = "com.amazonaws.mobile.client.oauth2";

    /* renamed from: d */
    public static final String f6815d = "tokenUri";

    /* renamed from: e */
    public static final String f6816e = "createDate";

    /* renamed from: f */
    public static final String f6817f = "signOutRedirectUri";

    /* renamed from: g */
    public static final String f6818g = "signInRedirectUri";

    /* renamed from: r */
    private static final long f6819r = 60000;

    /* renamed from: h */
    final AWSMobileClient f6820h;

    /* renamed from: j */
    final Context f6822j;

    /* renamed from: l */
    CustomTabsClient f6824l;

    /* renamed from: m */
    CustomTabsSession f6825m;

    /* renamed from: p */
    Callback<AuthorizeResponse> f6828p;

    /* renamed from: q */
    String f6829q;

    /* renamed from: t */
    private String f6831t;

    /* renamed from: u */
    private String f6832u;

    /* renamed from: v */
    private String f6833v;

    /* renamed from: w */
    private String f6834w;

    /* renamed from: x */
    private Callback<Void> f6835x;

    /* renamed from: y */
    private boolean f6836y;

    /* renamed from: k */
    boolean f6823k = true;

    /* renamed from: o */
    PKCEMode f6827o = PKCEMode.S256;

    /* renamed from: s */
    private final OAuth2ClientStore f6830s = new OAuth2ClientStore(this);

    /* renamed from: n */
    CustomTabsCallback f6826n = new CustomTabsCallback() { // from class: com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.1
        /* renamed from: a */
        public void m65356a(int i, Bundle bundle) {
            OAuth2Client.super.onNavigationEvent(i, bundle);
            if (i == 6 && !OAuth2Client.this.f6836y) {
                if (OAuth2Client.this.f6835x != null) {
                    OAuth2Client.this.f6835x.mo65382a(new Exception("User cancelled flow or flow interrupted."));
                    OAuth2Client.this.f6835x = null;
                } else if (OAuth2Client.this.f6828p != null) {
                    OAuth2Client.this.f6828p.mo65382a(new Exception("User cancelled flow or flow interrupted."));
                    OAuth2Client.this.f6828p = null;
                }
            }
        }
    };

    /* renamed from: i */
    final CustomTabsServiceConnection f6821i = new CustomTabsServiceConnection() { // from class: com.amazonaws.mobile.client.internal.oauth2.OAuth2Client.2
        /* renamed from: a */
        public void m65354a(ComponentName componentName, CustomTabsClient customTabsClient) {
            OAuth2Client oAuth2Client = OAuth2Client.this;
            oAuth2Client.f6824l = customTabsClient;
            oAuth2Client.f6824l.warmup(0L);
            OAuth2Client oAuth2Client2 = OAuth2Client.this;
            oAuth2Client2.f6825m = oAuth2Client2.f6824l.newSession(OAuth2Client.this.f6826n);
        }

        /* renamed from: a */
        public void m65355a(ComponentName componentName) {
            OAuth2Client.this.f6824l = null;
        }
    };

    public OAuth2Client(Context context, AWSMobileClient aWSMobileClient) {
        this.f6820h = aWSMobileClient;
        this.f6822j = context;
        if (!CustomTabsClient.bindCustomTabsService(this.f6822j, f6813b, this.f6821i)) {
            Log.d(f6812a, "OAuth2Client: Failed to pre-warm custom tab, first page load may be slower");
        }
    }

    /* renamed from: a */
    public void m65360a(boolean z) {
        this.f6823k = z;
        this.f6830s.m65348a(z);
    }

    /* renamed from: a */
    public void m65367a(Uri uri, Callback<Void> callback) {
        this.f6835x = callback;
        String queryParameter = uri.getQueryParameter("redirect_uri");
        if (queryParameter != null) {
            this.f6830s.m65350a(f6817f, queryParameter);
            Uri.parse(queryParameter);
            m65368a(uri);
            return;
        }
        throw new IllegalArgumentException("The sign-out URI must contain a redirect_uri");
    }

    /* renamed from: a */
    public void m65369a() {
        this.f6830s.m65346b();
        this.f6835x = null;
        this.f6828p = null;
        this.f6827o = PKCEMode.S256;
        this.f6829q = null;
        this.f6831t = null;
        this.f6832u = null;
        this.f6833v = null;
        this.f6834w = null;
    }

    /* loaded from: classes2.dex */
    public enum PKCEMode {
        NONE(""),
        S256("S256");
        
        private String encode;

        PKCEMode(String str) {
            this.encode = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.encode;
        }

        public boolean equals(PKCEMode pKCEMode) {
            return pKCEMode.encode.equals(this.encode);
        }
    }

    /* renamed from: a */
    public void m65363a(PKCEMode pKCEMode) {
        this.f6827o = pKCEMode;
    }

    /* renamed from: b */
    public void m65358b(Uri uri, Callback<AuthorizeResponse> callback) {
        this.f6828p = callback;
        try {
            Uri.Builder buildUpon = uri.buildUpon();
            int i = C29223.f6839a[this.f6827o.ordinal()];
            if (i == 1) {
                String generateRandom = Pkce.generateRandom();
                String generateHash = Pkce.generateHash(generateRandom);
                this.f6830s.m65350a("proofKey", generateRandom);
                this.f6830s.m65350a("proofKeyHash", generateHash);
                buildUpon.appendQueryParameter("code_challenge_method", this.f6827o.toString()).appendQueryParameter("code_challenge", generateHash).build();
            } else if (i != 2) {
                throw new IllegalArgumentException("Unsupported PKCE mode was chosen, please choose another");
            }
            Uri build = buildUpon.build();
            this.f6831t = build.getQueryParameter("client_id");
            if (this.f6831t != null) {
                String queryParameter = build.getQueryParameter("redirect_uri");
                if (queryParameter != null) {
                    this.f6830s.m65350a(f6818g, queryParameter);
                    Uri.parse(queryParameter);
                    if (build.getQueryParameter("response_type") == null) {
                        buildUpon.appendQueryParameter("response_type", C16323b.f50960t).build();
                    }
                    this.f6829q = build.getQueryParameter(TransferTable.f7661e);
                    if (this.f6829q == null) {
                        this.f6829q = Pkce.generateRandom();
                        buildUpon.appendQueryParameter(TransferTable.f7661e, this.f6829q).build();
                    }
                    this.f6830s.m65350a(TransferTable.f7661e, this.f6829q);
                    m65368a(buildUpon.build());
                    return;
                }
                throw new IllegalArgumentException("The authorize URI must contain a redirect_uri");
            }
            throw new IllegalArgumentException("The authorize URI must contain a client_id");
        } catch (Exception e) {
            callback.mo65382a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.client.internal.oauth2.OAuth2Client$3 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C29223 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6839a = new int[PKCEMode.values().length];

        static {
            try {
                f6839a[PKCEMode.S256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6839a[PKCEMode.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public void m65368a(Uri uri) {
        CustomTabsIntent build = new CustomTabsIntent.Builder(this.f6825m).build();
        build.intent.setPackage(f6813b);
        build.intent.addFlags(1073741824);
        build.intent.addFlags(C16398a.f51297ad);
        this.f6836y = false;
        build.launchUrl(this.f6822j, uri);
    }

    /* renamed from: b */
    public boolean m65359b(Uri uri) {
        if (uri == null) {
            return false;
        }
        String a = this.f6830s.m65351a(f6818g);
        String a2 = this.f6830s.m65351a(f6817f);
        if (a != null) {
            Uri parse = Uri.parse(a);
            if (uri.getScheme().equals(parse.getScheme()) && uri.getAuthority().equals(parse.getAuthority()) && uri.getPath().equals(parse.getPath()) && uri.getQueryParameterNames().containsAll(parse.getQueryParameterNames())) {
                String queryParameter = uri.getQueryParameter(C16323b.f50960t);
                if (!this.f6830s.m65351a(TransferTable.f7661e).equals(uri.getQueryParameter(TransferTable.f7661e))) {
                    return false;
                }
                this.f6832u = uri.getQueryParameter("error");
                this.f6833v = uri.getQueryParameter("error_description");
                this.f6834w = uri.getQueryParameter("error_uri");
                this.f6836y = true;
                String str = this.f6832u;
                if (str != null) {
                    Callback<AuthorizeResponse> callback = this.f6828p;
                    if (callback != null) {
                        callback.mo65382a(new OAuth2Exception("Authorization call failed with response from authorization server", str, this.f6833v, this.f6834w));
                        this.f6828p = null;
                    }
                    return true;
                } else if (queryParameter == null) {
                    return false;
                } else {
                    if (this.f6828p != null) {
                        AuthorizeResponse authorizeResponse = new AuthorizeResponse();
                        authorizeResponse.f6811b = queryParameter;
                        authorizeResponse.f6810a = uri;
                        this.f6828p.mo65381a((Callback<AuthorizeResponse>) authorizeResponse);
                        this.f6828p = null;
                    }
                    return true;
                }
            }
        }
        if (a2 != null) {
            Uri parse2 = Uri.parse(a2);
            if (uri.getScheme().equals(parse2.getScheme()) && uri.getAuthority().equals(parse2.getAuthority()) && uri.getPath().equals(parse2.getPath()) && uri.getQueryParameterNames().containsAll(parse2.getQueryParameterNames())) {
                this.f6836y = true;
                Callback<Void> callback2 = this.f6835x;
                if (callback2 != null) {
                    callback2.mo65381a((Callback<Void>) null);
                    this.f6835x = null;
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m65365a(Uri uri, Map<String, String> map, Map<String, String> map2, String str, Callback<OAuth2Tokens> callback) {
        String a = this.f6830s.m65351a("proofKey");
        if (a == null && !this.f6827o.equals(PKCEMode.NONE)) {
            callback.mo65382a(new Exception("Proof key could not be found from current session."));
        }
        try {
            if (map2.get("client_id") == null) {
                throw new IllegalArgumentException("The token exchange must contain a client_id");
            } else if (map2.get("redirect_uri") != null) {
                if (map2.get(C16323b.f50960t) == null) {
                    if (str != null) {
                        map2.put(C16323b.f50960t, str);
                    } else {
                        throw new IllegalArgumentException("The token exchange must contain a code");
                    }
                }
                if (map2.get("code_verifier") == null) {
                    if (a != null) {
                        map2.put("code_verifier", a);
                    } else {
                        throw new IllegalStateException("The token exchange must contain a code verifier");
                    }
                }
                if (map2.get(OAuth2Constants.f6844b) == null) {
                    map2.put(OAuth2Constants.f6844b, OAuth2Constants.GrantTypes.AUTHORIZATION_CODE.toString());
                }
                this.f6830s.m65350a(f6815d, uri.toString());
                OAuth2Tokens a2 = HTTPUtil.m65371a(HTTPUtil.m65370a(new URL(uri.toString()), map, map2));
                this.f6830s.m65352a(a2);
                callback.mo65381a((Callback<OAuth2Tokens>) a2);
            } else {
                throw new IllegalArgumentException("The token exchange must contain a redirect_uri");
            }
        } catch (Exception e) {
            callback.mo65382a(new Exception("Failed to exchange code for tokens", e));
        }
    }

    /* renamed from: a */
    public void m65366a(Uri uri, Map<String, String> map, Map<String, String> map2, Callback<OAuth2Tokens> callback) {
        String a = this.f6830s.m65351a(OAuth2Constants.TokenResponseFields.REFRESH_TOKEN.toString());
        if (a == null) {
            callback.mo65382a(new IllegalStateException("Refresh called without refresh token available"));
        }
        try {
            if (map2.get(OAuth2Constants.f6844b) == null) {
                map2.put(OAuth2Constants.f6844b, OAuth2Constants.GrantTypes.REFRESH_TOKEN.toString());
            }
            if (map2.get("refresh_token") == null) {
                if (a != null) {
                    map2.put("refresh_token", a);
                } else {
                    throw new IllegalArgumentException("The refresh flow must contain a refresh_token");
                }
            }
            OAuth2Tokens a2 = HTTPUtil.m65371a(HTTPUtil.m65370a(new URL(uri.toString()), map, map2));
            this.f6830s.m65352a(a2);
            callback.mo65381a((Callback<OAuth2Tokens>) a2);
        } catch (Exception e) {
            callback.mo65382a(new Exception("Failed to refresh tokens with service", e));
        }
    }

    /* renamed from: a */
    public void m65364a(Callback<OAuth2Tokens> callback) {
        String a;
        try {
            OAuth2Tokens a2 = this.f6830s.m65353a();
            if (a2.f6853f != null && (a2.f6854g.longValue() + a2.f6853f.longValue()) - System.currentTimeMillis() < 60000) {
                if (a2.f6851d == null || (a = this.f6830s.m65351a(f6815d)) == null) {
                    callback.mo65382a(new Exception("No cached tokens available, refresh not available."));
                } else {
                    m65366a(Uri.parse(a), new HashMap(), new HashMap(), callback);
                }
            }
            callback.mo65381a((Callback<OAuth2Tokens>) a2);
        } catch (Exception e) {
            callback.mo65382a(e);
        }
    }
}
