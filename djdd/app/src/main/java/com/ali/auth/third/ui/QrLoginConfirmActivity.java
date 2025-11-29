package com.ali.auth.third.ui;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ali.auth.third.core.MemberSDK;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.login.LoginService;
import com.ali.auth.third.ui.webview.BaseWebViewActivity;
import com.ali.auth.third.ui.webview.BaseWebViewClient;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class QrLoginConfirmActivity extends BaseWebViewActivity {
    static {
        StubApp.interface11(2520);
    }

    /* renamed from: ًٌٍُُُُُِِِّّْْْٜٖٕٜٟٜٜٖٜٖٗٝٙٝٔٛ٘ٓٝ٘ٓٞٚ٘  reason: not valid java name and contains not printable characters */
    private static String m392(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21658));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58246));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38520));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍَُُُِِِِِٕٕٜٖٜٟٕٜٕٕٙٙٔٓٙٚٔٛٞٗٓٙٓٛٞٗٙ  reason: not valid java name and contains not printable characters */
    private static int m393(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 588323426;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity
    protected WebViewClient createWebViewClient() {
        return new BaseWebViewClient(this) { // from class: com.ali.auth.third.ui.QrLoginConfirmActivity.1
            /* renamed from: ًًٍٍٍٍََُُُُُُِِّّْْٕٕٗٚٞٔٚٛ٘ٗٚٙٗٛ٘ٞٛٚٝٚ  reason: not valid java name and contains not printable characters */
            private static int m394(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1458886774;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٍٍَََُِّّٖٜٜٕٕٜٖٜٛ٘ٙٓٓٗٗٛٗٙٚٙٞٓٔٞٞٙٙٔٗ  reason: not valid java name and contains not printable characters */
            private static String m395(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 33250));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 51977));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 18284));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(final WebView webView, String str) {
                if (!((LoginService) MemberSDK.getService(LoginService.class)).isLoginUrl(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                ((LoginService) MemberSDK.getService(LoginService.class)).auth(new LoginCallback() { // from class: com.ali.auth.third.ui.QrLoginConfirmActivity.1.1
                    /* renamed from: ًٌٌٍٍٍٍٍٍَََُِّّّْْْْٜٕٟٕٕٚٚٙ٘ٔ٘ٞٝٞٔٔٔٓٛ  reason: not valid java name and contains not printable characters */
                    private static String m396(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 36978));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 12831));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 17272));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًٌٌٌٌٌٌٍٍٍَََُُُُّّْٕٖٕٜٕٕٕٝٗٙٛٛٓٝٓٙٞٙ  reason: not valid java name and contains not printable characters */
                    private static int m397(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-1379005913);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.ali.auth.third.core.callback.FailureCallback
                    public void onFailure(int i2, String str2) {
                    }

                    @Override // com.ali.auth.third.core.callback.LoginCallback
                    public void onSuccess(Session session) {
                        webView.reload();
                    }
                });
                return true;
            }
        };
    }

    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity, android.app.Activity
    protected native void onCreate(Bundle bundle);
}
