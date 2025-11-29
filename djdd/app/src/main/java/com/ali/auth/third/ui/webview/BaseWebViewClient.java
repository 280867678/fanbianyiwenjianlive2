package com.ali.auth.third.ui.webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ali.auth.third.ui.R;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class BaseWebViewClient extends WebViewClient {

    /* renamed from: b  reason: collision with root package name */
    protected WeakReference<Activity> f1207b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f1208c = true;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f1209d = false;

    public BaseWebViewClient(Activity activity) {
        this.f1207b = new WeakReference<>(activity);
    }

    /* renamed from: ًًٌٍٍٍَُُِِّْْٕٖٜٜٖٕٖٖٟٔٔٙٛٛٛٝٓٗٞ٘ٙٗ٘ٗٚٝ  reason: not valid java name and contains not printable characters */
    private static String m488(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40113));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3263));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15207));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍََََََُُِْْْٖٖٟٖٜٞ٘ٔٚٗٗٙٗٞٛٔٔٙٓٗٙٙٛ٘  reason: not valid java name and contains not printable characters */
    private static int m489(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-592887602);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f1207b.get();
        if (this.f1208c) {
            String string = webView.getContext().getResources().getString(R.string.aliuser_ssl_error_title);
            String string2 = webView.getContext().getResources().getString(R.string.aliuser_ssl_error_info);
            String string3 = webView.getContext().getResources().getString(R.string.aliuser_common_ok);
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ali.auth.third.ui.webview.BaseWebViewClient.1
                /* renamed from: ًًًًٍََََُُِِّْْٜٕٜٖٟٟٟٔٗٞٛٓٚ٘ٛٞ٘ٓٙٗٚٔٞٓ  reason: not valid java name and contains not printable characters */
                private static int m490(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1926941795;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٌٍََِِِِّْٕٜٕٜٕٕٟٟٜٟٙٞٛٙٚ٘ٔٙٗٙٗٝٞٛٝٞ  reason: not valid java name and contains not printable characters */
                private static String m491(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 33574));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 30480));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 38945));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    sslErrorHandler.proceed();
                    BaseWebViewClient.this.f1209d = true;
                }
            };
            String string4 = webView.getContext().getResources().getString(R.string.aliuser_cancel);
            DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: com.ali.auth.third.ui.webview.BaseWebViewClient.2
                /* renamed from: ًًٌٍٍٍَُِِّْٖٟٖٟٕٕٕٟٛٙٛٚٔٔٞٔٞٞٗٔٔٓٗٞٔ٘ٝ٘  reason: not valid java name and contains not printable characters */
                private static String m492(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 5446));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 50050));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 53967));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٌََُُِِّّّّّْْْٟٕٜٟٜٖٜٟٔٞٗٙٗٗٝٛ٘ٔٔٗٙٙٚٔ  reason: not valid java name and contains not printable characters */
                private static int m493(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 30277019;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    sslErrorHandler.cancel();
                    BaseWebViewClient.this.f1209d = false;
                }
            };
            AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
            builder.setPositiveButton(string3, onClickListener);
            builder.setNeutralButton(string4, onClickListener2);
            try {
                AlertDialog create = builder.create();
                create.setTitle(string);
                create.setMessage(string2);
                create.show();
                this.f1208c = false;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (this.f1209d) {
            sslErrorHandler.proceed();
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }
}
