package com.amazonaws.mobile.client;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.support.customtabs.CustomTabsCallback;
import android.support.customtabs.CustomTabsClient;
import android.support.customtabs.CustomTabsIntent;
import android.support.customtabs.CustomTabsServiceConnection;
import android.support.customtabs.CustomTabsSession;
import com.amazonaws.mobile.client.internal.oauth2.OAuth2Client;
import com.amazonaws.mobileconnectors.cognitoauth.util.Pkce;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.util.Map;

/* loaded from: classes2.dex */
class OAuth2Utils {

    /* renamed from: a */
    private final Context f6772a;

    /* renamed from: b */
    private final Uri f6773b;

    /* renamed from: c */
    private CustomTabsServiceConnection f6774c;

    /* renamed from: d */
    private CustomTabsClient f6775d;

    /* renamed from: e */
    private CustomTabsSession f6776e;

    /* renamed from: f */
    private CustomTabsCallback f6777f = new CustomTabsCallback();

    /* renamed from: g */
    private String f6778g;

    /* renamed from: h */
    private String f6779h;

    /* renamed from: i */
    private String f6780i;

    /* renamed from: a */
    Uri m65419a(String str) {
        return null;
    }

    OAuth2Utils(Context context, Uri uri) {
        this.f6772a = context;
        this.f6773b = uri;
    }

    /* renamed from: a */
    void m65424a() {
        this.f6774c = new CustomTabsServiceConnection() { // from class: com.amazonaws.mobile.client.OAuth2Utils.1
            /* renamed from: a */
            public void m65414a(ComponentName componentName, CustomTabsClient customTabsClient) {
                OAuth2Utils.this.f6775d = customTabsClient;
                OAuth2Utils.this.f6775d.warmup(0L);
                OAuth2Utils oAuth2Utils = OAuth2Utils.this;
                oAuth2Utils.f6776e = oAuth2Utils.f6775d.newSession(OAuth2Utils.this.f6777f);
            }

            /* renamed from: a */
            public void m65415a(ComponentName componentName) {
                OAuth2Utils.this.f6775d = null;
            }
        };
        CustomTabsClient.bindCustomTabsService(this.f6772a, OAuth2Client.f6813b, this.f6774c);
    }

    /* renamed from: a */
    void m65418a(String str, String str2, Map<String, String> map) {
        this.f6778g = Pkce.generateRandom();
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        if (!map.containsKey(C16323b.f50960t)) {
            buildUpon.appendQueryParameter("response_type", C16323b.f50960t);
        }
        if (!map.containsKey("client_id")) {
            if (str2 != null) {
                buildUpon.appendQueryParameter("client_id", str2);
            } else {
                throw new IllegalArgumentException("Client id must be specified for an authorization request.");
            }
        }
        buildUpon.appendQueryParameter(TransferTable.f7661e, this.f6778g);
        m65423a(buildUpon.build());
    }

    /* renamed from: a */
    void m65423a(Uri uri) {
        CustomTabsIntent build = new CustomTabsIntent.Builder(this.f6776e).build();
        build.intent.setPackage(OAuth2Client.f6813b);
        build.intent.addFlags(1073741824);
        build.intent.addFlags(C16398a.f51297ad);
        build.launchUrl(this.f6772a, uri);
    }

    /* renamed from: b */
    boolean m65417b(Uri uri) {
        if (uri.getScheme().equals(this.f6773b.getScheme()) && uri.getAuthority().equals(this.f6773b.getAuthority()) && uri.getPath().equals(this.f6773b.getPath()) && uri.getQueryParameterNames().containsAll(this.f6773b.getQueryParameterNames())) {
            uri.getQueryParameter(C16323b.f50960t);
            if (!this.f6778g.equals(uri.getQueryParameter(TransferTable.f7661e))) {
                return false;
            }
            this.f6779h = uri.getQueryParameter("error");
            this.f6780i = uri.getQueryParameter("error_description");
            if (this.f6779h != null) {
                return true;
            }
        }
        return false;
    }
}
