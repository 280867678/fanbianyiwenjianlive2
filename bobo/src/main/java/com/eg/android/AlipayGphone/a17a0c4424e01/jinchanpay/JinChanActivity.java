package com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.content.FileProvider;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.eg.android.AlipayGphone.a17a0c4424e01.R;
import com.eg.android.AlipayGphone.a17a0c4424e01.apkInstall.PermissionUtils;
import com.facebook.react.ReactActivity;
import com.iceteck.silicompressorr.FileUtils;
import java.io.File;

public class JinChanActivity extends ReactActivity {
    private static final int FILE_CHOOSER_RESULT_CODE = 10000;
    private Uri contentUri;
    private WebSettings settings;
    private ValueCallback<Uri> uploadMessage;
    private ValueCallback<Uri[]> uploadMessageAboveL;
    private WebView webView;

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.SupportActivity, com.facebook.react.ReactActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    @SuppressLint({"JavascriptInterface"})
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.jinchan_layout);
        addTheWebview();
    }

    private void addTheWebview() {
        this.webView = (WebView) findViewById(R.id.web_view);
        this.settings = this.webView.getSettings();
        this.settings.setJavaScriptEnabled(true);
        this.settings.setAllowFileAccess(true);
        this.settings.setJavaScriptCanOpenWindowsAutomatically(true);
        this.settings.setSupportMultipleWindows(true);
        this.webView.addJavascriptInterface(this, "jcInterface");
        this.webView.setWebChromeClient(new WebChromeClient() {
            /* class com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay.JinChanActivity.AnonymousClass1 */

            public void openFileChooser(ValueCallback<Uri> valueCallback) {
                JinChanActivity.this.uploadMessage = valueCallback;
                JinChanActivity.this.openImageChooserActivity();
            }

            public void openFileChooser(ValueCallback valueCallback, String str) {
                JinChanActivity.this.uploadMessage = valueCallback;
                JinChanActivity.this.openImageChooserActivity();
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                JinChanActivity.this.uploadMessage = valueCallback;
                JinChanActivity.this.openImageChooserActivity();
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                JinChanActivity.this.uploadMessageAboveL = valueCallback;
                JinChanActivity.this.openImageChooserActivity();
                return true;
            }

            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                webView2.setWebViewClient(new WebViewClient() {
                    /* class com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay.JinChanActivity.AnonymousClass1.AnonymousClass1 */

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                        JinChanActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        return true;
                    }
                });
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                return true;
            }

            public void onCloseWindow(WebView webView) {
                super.onCloseWindow(webView);
            }
        });
        this.webView.loadUrl(getIntent().getStringExtra("url"));
    }

    @JavascriptInterface
    public void jcLogoutMall(String str) {
        finish();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void openImageChooserActivity() {
        new AlertDialog.Builder(this).setTitle("选择图片").setCancelable(false).setItems(new CharSequence[]{"相册", "拍照", "取消"}, new DialogInterface.OnClickListener() {
            /* class com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay.JinChanActivity.AnonymousClass2 */

            public void onClick(DialogInterface dialogInterface, int i) {
                if (i == 0) {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType(FileUtils.MIME_TYPE_IMAGE);
                    JinChanActivity.this.startActivityForResult(Intent.createChooser(intent, "Image Chooser"), 10000);
                } else if (i == 1) {
                    PermissionUtils.permissionsCheck(JinChanActivity.this, new String[]{"android.permission.CAMERA"}, new PermissionUtils.OnPermissionListener() {
                        /* class com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay.JinChanActivity.AnonymousClass2.AnonymousClass1 */

                        @Override // com.eg.android.AlipayGphone.a17a0c4424e01.apkInstall.PermissionUtils.OnPermissionListener
                        public void onPermissionGranted() {
                            new Thread() {
                                /* class com.eg.android.AlipayGphone.a17a0c4424e01.jinchanpay.JinChanActivity.AnonymousClass2.AnonymousClass1.AnonymousClass1 */

                                public void run() {
                                    JinChanActivity.this.startActivityForResult(Intent.createChooser(JinChanActivity.this.getCameraIntent(), "Image Chooser"), 10000);
                                }
                            }.start();
                        }

                        @Override // com.eg.android.AlipayGphone.a17a0c4424e01.apkInstall.PermissionUtils.OnPermissionListener
                        public void onPermissionDenied(String[] strArr) {
                            Toast.makeText(JinChanActivity.this, "读写权限不够,无法拍照！", 0).show();
                        }
                    });
                } else if (i == 2) {
                    if (JinChanActivity.this.uploadMessageAboveL != null) {
                        JinChanActivity.this.uploadMessageAboveL.onReceiveValue(null);
                        JinChanActivity.this.uploadMessageAboveL = null;
                    }
                    if (JinChanActivity.this.uploadMessage != null) {
                        JinChanActivity.this.uploadMessage.onReceiveValue(null);
                        JinChanActivity.this.uploadMessage = null;
                    }
                }
            }
        }).create().show();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private Intent getCameraIntent() {
        File file = new File(getExternalCacheDir(), "Pictures");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.contentUri = FileProvider.getUriForFile(this, "com.eg.android.AlipayGphone.a17a0c4424e01.myfileprovider", new File(file, "mycamera.jpg"));
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", this.contentUri);
        return intent;
    }

    @Override // com.facebook.react.ReactActivity, android.support.v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 10000) {
            return;
        }
        if (this.uploadMessage != null || this.uploadMessageAboveL != null) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            if (this.uploadMessageAboveL != null) {
                onActivityResultAboveL(i, i2, intent);
                return;
            }
            ValueCallback<Uri> valueCallback = this.uploadMessage;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(data);
                this.uploadMessage = null;
            }
        }
    }

    @TargetApi(21)
    private void onActivityResultAboveL(int i, int i2, Intent intent) {
        Uri[] uriArr;
        Uri[] uriArr2;
        if (i == 10000 && this.uploadMessageAboveL != null) {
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
                uriArr = new Uri[]{this.contentUri};
            }
            this.uploadMessageAboveL.onReceiveValue(uriArr);
            this.uploadMessageAboveL = null;
        }
    }
}
