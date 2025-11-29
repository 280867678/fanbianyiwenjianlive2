package com.ali.auth.third.ui.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ali.auth.third.core.util.CommonUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.HashMap;
import java.util.Map;

@SuppressLint({"SetJavaScriptEnabled"})
/* loaded from: classes.dex */
public class AuthWebView extends WebView {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1198a = AuthWebView.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private Map<String, Object> f1199b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, String> f1200c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private String f1201d;

    public AuthWebView(Context context) {
        super(context);
        a(context, true);
    }

    public AuthWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, true);
    }

    public AuthWebView(Context context, boolean z) {
        super(context);
        a(context, z);
    }

    @TargetApi(21)
    private void a(Context context, boolean z) {
        WebSettings settings = getSettings();
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception unused) {
        }
        settings.setSavePassword(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setDomStorageEnabled(true);
        this.f1201d = StubApp.getOrigApplicationContext(context.getApplicationContext()).getDir(m477("첂륚魘ﾗ첄").intern(), 0).getPath();
        settings.setAppCachePath(this.f1201d);
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAppCacheEnabled(true);
        if (CommonUtils.isNetworkAvailable(context)) {
            settings.setCacheMode(-1);
        } else {
            settings.setCacheMode(1);
        }
        settings.setBuiltInZoomControls(false);
        try {
            removeJavascriptInterface(m477("첒륞魚ﾍ첂륓魹ﾐ척륱魚ﾉ첀륹魉ﾖ첅륜魞ﾠ").intern());
            removeJavascriptInterface(m477("첀류魘ﾚ첒륈魒ﾝ첈륗魒ﾋ처").intern());
            removeJavascriptInterface(m477("첀류魘ﾚ첒륈魒ﾝ첈륗魒ﾋ처륯魉ﾞ첗륞魉ﾌ첀륗").intern());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
                settings.setMixedContentMode(0);
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: ًًًٌٌٌٌٍٍَََُِِِّْْٜٖٖٜٖٙٗٓٓ٘ٗٚٚٚٞٛٞٓ٘٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m476(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 421039559;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌََُّّّْٜٜٕٖٖٕٖٕٜٙٞٛٓٓٛٙٝٗٛٔٓٗٝٙٙٝٚٙٔٛٛ  reason: not valid java name and contains not printable characters */
    private static String m477(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52449));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47419));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39739));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public final void addBridgeObject(String str, Object obj) {
        this.f1199b.put(str, obj);
    }

    @Override // android.webkit.WebView
    public final void addJavascriptInterface(Object obj, String str) {
    }

    public Object getBridgeObj(String str) {
        return this.f1199b.get(str);
    }

    public HashMap<String, String> getContextParameters() {
        return this.f1200c;
    }
}
