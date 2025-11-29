package com.one.cucumber.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.FileProvider;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.entity.ParamBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;
import java.io.File;

/* loaded from: classes4.dex */
public class JcWebViewActivity extends BaseActivity {

    /* renamed from: e */
    private static final int f37377e = 10000;

    /* renamed from: a */
    private WebView f37378a;

    /* renamed from: b */
    private WebSettings f37379b;

    /* renamed from: c */
    private ValueCallback<Uri> f37380c;

    /* renamed from: d */
    private ValueCallback<Uri[]> f37381d;

    /* renamed from: f */
    private Uri f37382f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"JavascriptInterface"})
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
    }

    /* renamed from: a */
    private void m35288a() {
        String str;
        this.f37378a = (WebView) findViewById(C8607R.C8610id.webview);
        this.f37379b = this.f37378a.getSettings();
        this.f37379b.setJavaScriptEnabled(true);
        this.f37379b.setAllowFileAccess(true);
        this.f37379b.setJavaScriptCanOpenWindowsAutomatically(true);
        this.f37379b.setSupportMultipleWindows(true);
        this.f37378a.addJavascriptInterface(this, "jcInterface");
        this.f37378a.setWebChromeClient(new WebChromeClient() { // from class: com.one.cucumber.widget.JcWebViewActivity.1
            public void openFileChooser(ValueCallback<Uri> valueCallback) {
                JcWebViewActivity.this.f37380c = valueCallback;
                JcWebViewActivity.this.m35284b();
            }

            public void openFileChooser(ValueCallback valueCallback, String str2) {
                JcWebViewActivity.this.f37380c = valueCallback;
                JcWebViewActivity.this.m35284b();
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str2, String str3) {
                JcWebViewActivity.this.f37380c = valueCallback;
                JcWebViewActivity.this.m35284b();
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                JcWebViewActivity.this.f37381d = valueCallback;
                JcWebViewActivity.this.m35284b();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() { // from class: com.one.cucumber.widget.JcWebViewActivity.1.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str2) {
                        JcWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onCloseWindow(WebView webView) {
                super.onCloseWindow(webView);
            }
        });
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (!TextUtils.isEmpty(l.getAliasName())) {
            str = l.getAliasName();
        } else if (!TextUtils.isEmpty(l.getName())) {
            str = l.getName();
        } else {
            str = C10724x.m35991b(l.getPhone());
        }
        if (TextUtils.isEmpty(str)) {
            str = "游客";
        }
        ParamBean q = C10633an.m36595a().m36553q();
        String toad_application_url = q.getToad_application_url();
        q.getToad_application_url();
        String str2 = "{\"httpHost\":\"" + toad_application_url + "\",\"imHost\":\"" + q.getToad_tinode_url() + "\",\"appFlag\":\"" + C8890b.C8891a.f28922a + "\",\"apiKey\":\"" + C8890b.C8891a.f28923b + "\",\"secretKey\":\"" + C8890b.C8891a.f28924c + "\",\"thirdUserName\":\"" + str + "\",\"thirdUserId\":\"" + (l.getUserId() + "") + "\"}";
    }

    @JavascriptInterface
    public void jcLogoutMall(String str) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m35284b() {
        new AlertDialog.Builder(this).setTitle("选择图片").setCancelable(false).setItems(new CharSequence[]{"相册", "拍照", "取消"}, new DialogInterface.OnClickListener() { // from class: com.one.cucumber.widget.JcWebViewActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i == 0) {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType("image/*");
                    JcWebViewActivity.this.startActivityForResult(Intent.createChooser(intent, "Image Chooser"), 10000);
                } else if (i == 1) {
                    JcWebViewActivity jcWebViewActivity = JcWebViewActivity.this;
                    jcWebViewActivity.startActivityForResult(Intent.createChooser(jcWebViewActivity.m35281c(), "Image Chooser"), 10000);
                } else if (i == 2) {
                    if (JcWebViewActivity.this.f37381d != null) {
                        JcWebViewActivity.this.f37381d.onReceiveValue(null);
                        JcWebViewActivity.this.f37381d = null;
                    }
                    if (JcWebViewActivity.this.f37380c != null) {
                        JcWebViewActivity.this.f37380c.onReceiveValue(null);
                        JcWebViewActivity.this.f37380c = null;
                    }
                }
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public Intent m35281c() {
        File file = new File(getExternalCacheDir(), "Pictures");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f37382f = FileProvider.getUriForFile(this, "com.example.jch5demo.fileprovider", new File(file, "mycamera.jpg"));
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", this.f37382f);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 10000) {
            return;
        }
        if (this.f37380c != null || this.f37381d != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.f37381d != null) {
                m35287a(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback = this.f37380c;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(data);
                this.f37380c = null;
            }
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    private void m35287a(int i, int i2, Intent intent) {
        Uri[] uriArr;
        Uri[] uriArr2;
        if (i == 10000 && this.f37381d != null) {
            if (i2 != -1) {
                uriArr = null;
            } else if (intent != null) {
                String dataString = intent.getDataString();
                ClipData clipData = intent.getClipData();
                if (clipData != null) {
                    uriArr2 = new Uri[clipData.getItemCount()];
                    for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                        uriArr2[i3] = clipData.getItemAt(i3).getUri();
                    }
                } else {
                    uriArr2 = null;
                }
                uriArr = dataString != null ? new Uri[]{Uri.parse(dataString)} : uriArr2;
            } else {
                uriArr = new Uri[]{this.f37382f};
            }
            this.f37381d.onReceiveValue(uriArr);
            this.f37381d = null;
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_jc_webview;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        m35288a();
    }
}
