package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.a;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.e;
import com.bytedance.sdk.openadsdk.core.widget.webview.c;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;

/* compiled from: ExpressClient.java */
/* loaded from: classes.dex */
public class d extends c {

    /* renamed from: a  reason: collision with root package name */
    private k f2351a;

    public d(Context context, w wVar, k kVar) {
        super(context, wVar, kVar.G(), null);
        this.f2351a = kVar;
    }

    private WebResourceResponse a(WebView webView, String str) {
        j jVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e.a a2 = e.a(str);
        if (a2 != e.a.f2870d) {
            Iterator<j> it = this.f2351a.z().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                j next = it.next();
                if (!TextUtils.isEmpty(next.a()) && !TextUtils.isEmpty(str)) {
                    String a3 = next.a();
                    String intern = m1488("䑿ⳕ왰ﾏ䑤").intern();
                    boolean startsWith = a3.startsWith(intern);
                    String intern2 = m1488("䑿ⳕ왰ﾏ").intern();
                    if (startsWith) {
                        a3 = a3.replaceFirst(intern, intern2);
                    }
                    if ((str.startsWith(intern) ? str.replaceFirst(intern, intern2) : str).equals(a3)) {
                        jVar = next;
                        break;
                    }
                }
            }
        }
        if (a2 == e.a.f2870d || jVar != null) {
            return a(str);
        }
        return a.a(str, a2);
    }

    /* renamed from: ًًٍٍٍٍََِِِِّّّّْْْْٟٖٕٞٛٓ٘٘ٛٙٚٙٓٞٚٛٙٓٓٙ  reason: not valid java name and contains not printable characters */
    private static int m1487(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1992245614;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌَُُُِِٖٖٟٜٟٟٜٙٗٝٓٗٛٙٓٞٞٝٙٝٚٓٔٝٙٞٙٙ  reason: not valid java name and contains not printable characters */
    private static String m1488(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17431));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11425));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50692));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f2881f = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f2882g = false;
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            s.c(m1488("䑒ⳙ왴ﾍ䑲Ⳓ왷ﾼ䑻Ⳉ왡ﾑ䑣").intern(), m1488("䑤ⳉ왫ﾊ䑻ⳅ왍ﾑ䑣Ⳅ왶ﾜ䑲ⳑ왰ﾭ䑲Ⳑ왱ﾚ䑤ⳕ오ﾚ䑥ⳓ왫ﾍ䐦").intern(), th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            WebResourceResponse a2 = a(webView, str);
            if (a2 != null) {
                return a2;
            }
        } catch (Throwable th) {
            s.c(m1488("䑒ⳙ왴ﾍ䑲Ⳓ왷ﾼ䑻Ⳉ왡ﾑ䑣").intern(), m1488("䑤ⳉ왫ﾊ䑻ⳅ왍ﾑ䑣Ⳅ왶ﾜ䑲ⳑ왰ﾭ䑲Ⳑ왱ﾚ䑤ⳕ오ﾚ䑥ⳓ왫ﾍ䐥").intern(), th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private WebResourceResponse a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File a2 = com.bytedance.sdk.openadsdk.g.a.a.a().a(com.bytedance.sdk.openadsdk.g.a.a.a().a(str, 0, 0, null));
            if (a2 == null || !a2.exists() || a2.length() <= 0) {
                return null;
            }
            return new WebResourceResponse(e.a.f2870d.a(), m1488("䑢ⳕ왢ￒ䐯").intern(), new FileInputStream(a2));
        } catch (Throwable th) {
            s.c(m1488("䑒ⳙ왴ﾍ䑲Ⳓ왷ﾼ䑻Ⳉ왡ﾑ䑣").intern(), m1488("䑰Ⳅ왰\uffdf䑾Ⳍ왥ﾘ䑲ⲁ왓ﾚ䑵ⳳ왡ﾌ䑸Ⳕ왶ﾜ䑲ⳳ왡ﾌ䑧Ⳏ왪ﾌ䑲ⲁ왡ﾍ䑥Ⳏ왶").intern(), th);
            return null;
        }
    }
}
