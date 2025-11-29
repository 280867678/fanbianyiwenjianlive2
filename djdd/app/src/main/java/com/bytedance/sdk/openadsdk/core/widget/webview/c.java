package com.bytedance.sdk.openadsdk.core.widget.webview;

import a.b.a.l0;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.utils.p;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTWebViewClient.java */
/* loaded from: classes.dex */
public class c extends WebViewClient {

    /* renamed from: b  reason: collision with root package name */
    protected final w f2877b;

    /* renamed from: c  reason: collision with root package name */
    protected final Context f2878c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f2879d;

    /* renamed from: e  reason: collision with root package name */
    protected j f2880e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f2881f = true;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f2882g = true;

    public c(Context context, w wVar, String str, j jVar) {
        this.f2878c = context;
        this.f2877b = wVar;
        this.f2879d = str;
        this.f2880e = jVar;
    }

    /* renamed from: ًًًًٌٌٍٍٍُُُِْْْْْٜٕٜٜٜٜٖٟٚٙٝٞ٘٘ٝٔٝٔ٘ٓٙٔ  reason: not valid java name and contains not printable characters */
    private static int m1895(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-157477073);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُّّّّّْْْٟٕٟٜٖٟٖٜٕٗٚٛٔٛٗٔٓٝٔٝٓ٘ٛٞٙ  reason: not valid java name and contains not printable characters */
    private static String m1896(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60526));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60286));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31967));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (s.a()) {
            s.a(m1896("\uec39\ueb1b粽ﾼ\uec06\ueb0c粰ﾒ\uec0b\ueb3d粳ﾖ\uec0b\ueb10粫").intern(), m1896("\uec01\ueb10粏ﾞ\uec09\ueb1b粙ﾖ\uec00\ueb17粬ﾗ\uec0b\ueb1a糿").intern() + str);
        }
        j jVar = this.f2880e;
        if (jVar != null) {
            jVar.a(webView, str);
        }
        if (webView != null && this.f2881f) {
            try {
                String a2 = a.a(n.h().f(), this.f2879d);
                if (!TextUtils.isEmpty(a2)) {
                    r.a(webView, a2);
                }
            } catch (Throwable unused) {
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        j jVar = this.f2880e;
        if (jVar != null) {
            jVar.a(webView, str, bitmap);
        }
        if (this.f2882g) {
            a.a(this.f2878c).a(Build.VERSION.SDK_INT >= 19).a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        j jVar = this.f2880e;
        if (jVar != null) {
            jVar.a(webView, i2, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        j jVar = this.f2880e;
        if (jVar != null && webResourceResponse != null) {
            jVar.a(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), null);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.proceed();
            } catch (Throwable unused) {
            }
        }
        if (this.f2880e != null) {
            int i2 = 0;
            String intern = m1896("\uec3d\ueb0d粳ﾺ\uec1c\ueb0c粰ﾍ\uec54\ueb5e粪ﾑ\uec05\ueb10粰ﾈ\uec00").intern();
            if (sslError != null) {
                try {
                    i2 = sslError.getPrimaryError();
                    intern = m1896("\uec3d\ueb0d粳ﾺ\uec1c\ueb0c粰ﾍ\uec54\ueb5e").intern() + String.valueOf(sslError);
                } catch (Throwable unused2) {
                }
            }
            this.f2880e.a(webView, i2, intern, null);
        }
    }

    @Override // android.webkit.WebViewClient
    @l0(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        j jVar = this.f2880e;
        if (jVar != null) {
            jVar.a(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        String intern = m1896("\uec39\ueb1b粽ﾼ\uec06\ueb0c粰ﾒ\uec0b\ueb3d粳ﾖ\uec0b\ueb10粫").intern();
        s.b(intern, m1896("\uec1d\ueb16粰ﾊ\uec02\ueb1a粐ﾉ\uec0b\ueb0c粭ﾖ\uec0a\ueb1b粊ﾍ\uec02\ueb32粰ﾞ\uec0a\ueb17粱ﾘ\uec4e").intern() + str);
        try {
            parse = Uri.parse(str);
        } catch (Exception e2) {
            s.b(intern, m1896("\uec1d\ueb16粰ﾊ\uec02\ueb1a粐ﾉ\uec0b\ueb0c粭ﾖ\uec0a\ueb1b粊ﾍ\uec02\ueb32粰ﾞ\uec0a\ueb17粱ﾘ").intern(), e2);
            w wVar = this.f2877b;
            if (wVar != null && wVar.a()) {
                return true;
            }
        }
        if (m1896("\uec0c\ueb07粫ﾚ\uec0a\ueb1f粱ﾜ\uec0b").intern().equals(parse.getScheme().toLowerCase())) {
            p.a(parse, this.f2877b);
            return true;
        }
        if (!u.a(str)) {
            Intent intent = new Intent(m1896("\uec0f\ueb10粻ﾍ\uec01\ueb17粻\uffd1\uec07\ueb10粫ﾚ\uec00\ueb0a糱ﾞ\uec0d\ueb0a粶ﾐ\uec00\ueb50粉ﾶ\uec2b\ueb29").intern());
            intent.setData(parse);
            intent.addFlags(268435456);
            this.f2878c.startActivity(intent);
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        j jVar = this.f2880e;
        if (jVar != null && webResourceError != null) {
            jVar.a(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), null);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }
}
