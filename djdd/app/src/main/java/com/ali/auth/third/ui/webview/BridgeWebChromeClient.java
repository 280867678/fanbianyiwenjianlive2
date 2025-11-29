package com.ali.auth.third.ui.webview;

import android.annotation.TargetApi;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.SystemMessageConstants;
import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class BridgeWebChromeClient extends WebChromeClient {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1214a = BridgeWebChromeClient.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f1215b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public WebView f1216a;

        /* renamed from: b  reason: collision with root package name */
        public String f1217b;

        public a(WebView webView, String str) {
            this.f1216a = webView;
            this.f1217b = str;
        }

        /* renamed from: ٌٌٍٍُُِّّْْْْٖٕٕٟٖٜٟٜٕٕٟٕٖٕٛٗٔٓٙٙٗ٘ٚٛٗٚٛ  reason: not valid java name and contains not printable characters */
        private static String m498(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20824));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39099));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50816));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍٍَُُِِّْٖٕٖٖٟٟٜٖٜٓٗٞٚٝٔٓٗٓٚٔٓٙٝٓٓٞٞٝ  reason: not valid java name and contains not printable characters */
        private static int m499(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1004411663;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        @TargetApi(19)
        public void run() {
            try {
                if (BridgeWebChromeClient.f1215b) {
                    try {
                        this.f1216a.evaluateJavascript(this.f1217b, null);
                        return;
                    } catch (Exception e2) {
                        String intern = m498("儭飒").intern();
                        SDKLogger.e(intern, m498("儾飚웩ﾓ典飏웯\uffdf儽飍웡ﾓ儭飚웴ﾚ典飏웨ﾚ典飈웣ﾍ儱飋웴\uffdf").intern() + e2.getMessage(), e2);
                    }
                }
                (this.f1216a instanceof AuthWebView ? (AuthWebView) this.f1216a : this.f1216a).loadUrl(m498("儲飚웶ﾞ儫飘웲ﾖ儨飏욺").intern() + this.f1217b);
            } catch (Exception unused) {
            }
        }
    }

    static {
        f1215b = Build.VERSION.SDK_INT >= 19;
    }

    private com.ali.auth.third.ui.webview.a a(String str) {
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        int port = parse.getPort();
        String lastPathSegment = parse.getLastPathSegment();
        parse.getQuery();
        int indexOf = str.indexOf(m496("⨗").intern());
        String substring = indexOf == -1 ? null : str.substring(indexOf + 1);
        com.ali.auth.third.ui.webview.a aVar = new com.ali.auth.third.ui.webview.a();
        aVar.f1219b = lastPathSegment;
        aVar.f1218a = host;
        aVar.f1220c = substring;
        aVar.f1221d = port;
        return aVar;
    }

    private void a(WebView webView, String str) {
        try {
            int indexOf = str.indexOf(58, 9);
            webView.post(new a(webView, String.format(m496("⩟育\uf8b1ﾛ⩇肬\uf8f1ﾨ⩁肵\uf8bbﾩ⩉肵\uf8ba\uffd9⨎肬\uf8b6ﾑ⩌肴\uf8a8\uffd1⩿育\uf8b1ﾛ⩾肺\uf8b1ﾚ⨆肴\uf8b1ﾹ⩉育\uf8b3ﾊ⩚肾\uf8f7ￚ⩛胷\uf8f8ﾄ⨊肩\uf8baﾋ⨊胡\uf8fdﾷ⩱肄\uf891ﾰ⩷肓\uf89eﾱ⩬肗\uf89aﾭ⨊胼\uf8f6ￄ").intern(), str.substring(indexOf + 1, str.indexOf(47, indexOf)))));
        } catch (Exception e2) {
            SDKLogger.e(m496("⩝育").intern(), m496("⩎肺\uf8b6ﾓ⨈肯\uf8b0\uffdf⩀肺\uf8b1ﾛ⩄肾\uf8ad\uffdf⩟育\uf8b1ﾛ⩞肺\uf8b1ﾚ⨈肩\uf8baﾎ⩝肾\uf8acﾋ⨄胻\uf8abﾗ⩍胻\uf8baﾍ⩚肴\uf8ad\uffdf⩅肾\uf8acﾌ⩉肼\uf8ba\uffdf⩁肨\uf8ff").intern() + e2.getMessage(), e2);
        }
    }

    /* renamed from: ًٌٍَََََِّّّّٟٕٕٜٛٛٝٓ٘٘ٚٞٞٗٙٔٙٚٝٞٗٙٝٚٞٓٙ  reason: not valid java name and contains not printable characters */
    private static String m496(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10792));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32987));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63711));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََََُِِّّّّْٕٖٟٕٖٜٕٖٖٚٙٚٓٛٗ٘ٔٙٛٙٛٔٗ  reason: not valid java name and contains not printable characters */
    private static int m497(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-315469329);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        String intern = m496("⨄").intern();
        if (str3 == null) {
            return false;
        }
        if (str3.equals(m496("⩟肭\uf880ﾗ⩑肹\uf8adﾖ⩌胡").intern())) {
            a(webView, str2);
        } else if (!TextUtils.equals(str3, m496("⩀肭\uf880ﾗ⩑肹\uf8adﾖ⩌胡").intern()) || !(webView instanceof AuthWebView)) {
            return false;
        } else {
            AuthWebView authWebView = (AuthWebView) webView;
            com.ali.auth.third.ui.webview.a a2 = a(str2);
            com.ali.auth.third.ui.context.a aVar = new com.ali.auth.third.ui.context.a();
            aVar.f1160e = a2.f1221d;
            aVar.f1159d = authWebView;
            Object bridgeObj = authWebView.getBridgeObj(a2.f1218a);
            if (bridgeObj == null) {
                Message createMessage = MessageUtils.createMessage(10000, a2.f1218a);
                SDKLogger.e(f1214a, createMessage.toString());
                aVar.a(createMessage.code, createMessage.message);
            } else {
                try {
                    Method method = bridgeObj.getClass().getMethod(a2.f1219b, com.ali.auth.third.ui.context.a.class, String.class);
                    if (method.isAnnotationPresent(BridgeMethod.class)) {
                        try {
                            Object[] objArr = new Object[2];
                            objArr[0] = aVar;
                            objArr[1] = TextUtils.isEmpty(a2.f1220c) ? m496("⩓肦").intern() : a2.f1220c;
                            method.invoke(bridgeObj, objArr);
                        } catch (Exception e2) {
                            Message createMessage2 = MessageUtils.createMessage(KernelMessageConstants.GENERIC_SYSTEM_ERROR, e2.getMessage());
                            String str4 = f1214a;
                            SDKLogger.e(str4, createMessage2.toString() + intern + e2.toString());
                            aVar.a(createMessage2.code, createMessage2.message);
                        }
                    } else {
                        Message createMessage3 = MessageUtils.createMessage(SystemMessageConstants.JS_BRIDGE_ANNOTATION_NOT_PRESENT, a2.f1218a, a2.f1219b);
                        SDKLogger.e(f1214a, createMessage3.toString());
                        aVar.a(createMessage3.code, createMessage3.message);
                    }
                    jsPromptResult.confirm("");
                    return true;
                } catch (NoSuchMethodException e3) {
                    Message createMessage4 = MessageUtils.createMessage(SystemMessageConstants.JS_BRIDGE_METHOD_NOT_FOUND, a2.f1218a, a2.f1219b);
                    String str5 = f1214a;
                    SDKLogger.e(str5, createMessage4 + intern + e3.toString());
                    aVar.a(createMessage4.code, createMessage4.message);
                }
            }
        }
        jsPromptResult.confirm("");
        return true;
    }
}
