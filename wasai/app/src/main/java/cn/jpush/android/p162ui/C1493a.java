package cn.jpush.android.p162ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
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
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p159s.C1438g;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Queue;

/* renamed from: cn.jpush.android.ui.a */
/* loaded from: classes.dex */
public class C1493a extends WebViewClient {

    /* renamed from: a */
    private final C1356d f7165a;

    /* renamed from: b */
    private final Context f7166b;

    /* renamed from: c */
    private boolean f7167c = false;

    /* renamed from: d */
    private String f7168d = "";

    /* renamed from: f */
    private boolean f7170f = false;

    /* renamed from: e */
    private Queue<String> f7169e = new PriorityQueue();

    public C1493a(C1356d dVar, Context context) {
        this.f7165a = dVar;
        this.f7166b = context;
    }

    /* renamed from: a */
    private void m17744a(String str, int i, int i2) {
        String str2;
        try {
            if (this.f7170f && this.f7165a != null && !TextUtils.isEmpty(this.f7165a.f6697ba)) {
                String str3 = this.f7165a.f6711c;
                if (TextUtils.isEmpty(str3)) {
                    str2 = "";
                } else {
                    str2 = C1320a.m18645d(str3 + i2 + i);
                }
                if (!TextUtils.isEmpty(str2) && !this.f7169e.contains(str2)) {
                    this.f7169e.add(str2);
                    C1374c.m18376a(str3, i, String.format(Locale.ENGLISH, "{\"url\":\"%s\", \"err_code\":\"%d\"}", str, Integer.valueOf(i2)), this.f7166b);
                }
            }
        } catch (Throwable unused) {
            Logger.m18388w("JPushWebViewClient", "report code failed");
        }
    }

    /* renamed from: a */
    private boolean m17745a(String str) {
        boolean z = false;
        try {
            Intent parseUri = str.startsWith("android-app://") ? Build.VERSION.SDK_INT >= 22 ? Intent.parseUri(str, 2) : null : Intent.parseUri(str, 1);
            if (!(this.f7166b == null || parseUri == null)) {
                PackageManager packageManager = this.f7166b.getPackageManager();
                if (packageManager == null || packageManager.resolveActivity(parseUri, 0) != null) {
                    parseUri.addCategory("android.intent.category.BROWSABLE");
                    if (!str.startsWith("android-app://")) {
                        parseUri.setComponent(null);
                    }
                    Intent parseUri2 = Intent.parseUri(str, 0);
                    parseUri2.setFlags(268435456);
                    this.f7166b.startActivity(parseUri2);
                    Logger.m18398d("JPushWebViewClient", "h5 open deeplink success, url: " + str);
                } else {
                    Logger.m18388w("JPushWebViewClient", "open deeplink intent can be not resolved, url: " + str);
                    return true;
                }
            }
            z = true;
        } catch (Throwable th) {
            Logger.m18388w("JPushWebViewClient", "[openDeeplink] Bad URI " + str + ": " + th.getMessage());
        }
        int i = TextUtils.isEmpty(this.f7165a.f6697ba) ? 976 : 1214;
        if (!z) {
            i = TextUtils.isEmpty(this.f7165a.f6697ba) ? 977 : 1215;
        }
        C1374c.m18377a(this.f7165a.f6711c, i, this.f7166b);
        return z;
    }

    /* renamed from: a */
    public String m17747a() {
        return this.f7168d;
    }

    /* renamed from: a */
    public void m17743a(boolean z) {
        this.f7170f = z;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f7168d = str;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        m17744a(str, 1312, 0);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        m17744a(str2, 1314, i);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (Build.VERSION.SDK_INT >= 23) {
            m17744a(webResourceRequest.getUrl().toString(), 1314, webResourceError.getErrorCode());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (Build.VERSION.SDK_INT >= 21) {
            m17744a(webResourceRequest.getUrl().toString(), 1314, 101);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        if (Build.VERSION.SDK_INT >= 21) {
            m17744a(sslError.getUrl(), 1314, 102);
        }
        if (this.f7167c) {
            sslErrorHandler.proceed();
            return;
        }
        Context context = this.f7166b;
        if (context == null || context.getClass().isAssignableFrom(Activity.class)) {
            sslErrorHandler.cancel();
            return;
        }
        boolean z = true;
        try {
            Locale locale = Locale.getDefault();
            if (locale != null && !locale.getLanguage().contains("zh")) {
                z = false;
            }
            String str = "提示";
            String str2 = "否";
            String str3 = "是";
            String str4 = "SSL 证书异常，是否继续加载？";
            if (!z) {
                str = "prompt";
                str2 = "no";
                str3 = "yes";
                str4 = "SSL certificate is abnormal. Do you want to continue loading?";
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f7166b);
            builder.setTitle(str);
            builder.setMessage(str4);
            builder.setNegativeButton(str2, new DialogInterface.OnClickListener() { // from class: cn.jpush.android.ui.a.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    sslErrorHandler.cancel();
                }
            });
            builder.setPositiveButton(str3, new DialogInterface.OnClickListener() { // from class: cn.jpush.android.ui.a.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    C1493a.this.f7167c = true;
                    sslErrorHandler.proceed();
                }
            });
            builder.setCancelable(false);
            builder.create().show();
        } catch (Throwable th) {
            sslErrorHandler.cancel();
            Logger.m18388w("JPushWebViewClient", "show dialog error:" + th);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        StringBuilder sb;
        Context context = webView.getContext();
        Logger.m18392i("JPushWebViewClient", "Url vaule is :" + str);
        try {
            webView.getSettings().setSavePassword(false);
            C1320a.m18666a(webView);
            String format = String.format(Locale.ENGLISH, "{\"url\":\"%s\"}", str);
            if (str.endsWith(".mp3")) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(Uri.parse(str), "audio/*");
                webView.getContext().startActivity(intent);
                return true;
            }
            if (!str.endsWith(".mp4") && !str.endsWith(".3gp")) {
                if (str.endsWith(".apk")) {
                    if (!TextUtils.isEmpty(this.f7165a.f6697ba)) {
                        this.f7165a.f6626J = str;
                        C1438g.m18012b(this.f7166b, this.f7165a);
                    } else {
                        webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    }
                    return true;
                }
                int i = 1016;
                if (str.startsWith("http")) {
                    if (!TextUtils.isEmpty(this.f7165a.f6697ba)) {
                        i = 1252;
                    }
                    C1374c.m18376a(this.f7165a.f6711c, i, format, this.f7166b);
                    return false;
                } else if (!str.startsWith("mailto")) {
                    return m17745a(str);
                } else {
                    if (str.lastIndexOf("direct=") < 0 && !str.startsWith("mailto")) {
                        if (str.indexOf("?") > 0) {
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append("&direct=false");
                        } else {
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append("?direct=false");
                        }
                        str = sb.toString();
                        str.lastIndexOf("direct=");
                    }
                    int indexOf = str.indexOf("?");
                    String substring = str.substring(0, indexOf);
                    String substring2 = str.substring(indexOf);
                    Logger.m18390v("JPushWebViewClient", "Uri: " + substring);
                    Logger.m18390v("JPushWebViewClient", "QueryString: " + substring2);
                    Intent intent2 = null;
                    if (substring.startsWith("mailto")) {
                        String[] split = substring.split(":");
                        if (split.length == 2) {
                            int indexOf2 = substring2.indexOf("&content=");
                            String substring3 = substring2.substring(substring2.indexOf("title=") + 6, indexOf2);
                            String substring4 = substring2.substring(indexOf2 + 9);
                            String[] strArr = {split[1]};
                            Intent intent3 = new Intent("android.intent.action.SEND");
                            intent3.setType("plain/text");
                            intent3.putExtra("android.intent.extra.EMAIL", strArr);
                            intent3.putExtra("android.intent.extra.SUBJECT", substring3);
                            intent3.putExtra("android.intent.extra.TEXT", substring4);
                            intent2 = intent3;
                        }
                    }
                    if (intent2 != null) {
                        context.startActivity(intent2);
                    }
                    C1374c.m18376a(this.f7165a.f6711c, 1016, format, JPushConstants.mApplicationContext);
                    return true;
                }
            }
            Intent intent4 = new Intent("android.intent.action.VIEW");
            intent4.setDataAndType(Uri.parse(str), "video/*");
            webView.getContext().startActivity(intent4);
            return true;
        } catch (Throwable unused) {
            Logger.m18396e("JPushWebViewClient", "Invalid url");
            return true;
        }
    }
}
