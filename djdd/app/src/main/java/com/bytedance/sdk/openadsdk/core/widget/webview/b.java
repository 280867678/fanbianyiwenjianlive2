package com.bytedance.sdk.openadsdk.core.widget.webview;

import a.b.a.g0;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.c.j;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.utils.p;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTWebChromeClient.java */
/* loaded from: classes.dex */
public class b extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2874a = WebChromeClient.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final w f2875b;

    /* renamed from: c  reason: collision with root package name */
    private j f2876c;

    public b(w wVar, j jVar) {
        this.f2875b = wVar;
        this.f2876c = jVar;
    }

    private boolean a(@g0 String str) {
        try {
            Uri parse = Uri.parse(str);
            if (!m1894("ㆭ昅\uf714ﾚㆫ昝\uf70eﾜㆪ").intern().equals(parse.getScheme().toLowerCase())) {
                return false;
            }
            p.a(parse, this.f2875b);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ًًًًٌٍٍٍٍَُُُُٟٖٜٜٜٕٟٜٖٜٖٜ٘ٛٝٛٞٙٚٛٗٗٚٗٓٞ  reason: not valid java name and contains not printable characters */
    private static int m1893(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2041146546);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍَّّْٜٕٕٖٟٖٜٜٜٜٜٕٙٔٞٞٔ٘ٝٙٗٓٚٞٛٔٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static String m1894(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12751));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26236));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63328));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i2, String str2) {
        if (!TextUtils.isEmpty(str)) {
            a(str);
        }
        super.onConsoleMessage(str, i2, str2);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        j jVar = this.f2876c;
        if (jVar != null) {
            jVar.a(webView, i2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !a(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }
}
