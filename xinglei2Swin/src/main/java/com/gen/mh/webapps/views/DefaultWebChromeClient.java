package com.gen.mh.webapps.views;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebChromeClient.FileChooserParams;
import android.webkit.WebView;
import androidx.core.content.FileProvider;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.listener.WebViewClientLoadListener;
import com.gen.mh.webapps.utils.Logger;
import com.iceteck.silicompressorr.FileUtils;
import java.io.File;
import java.util.UUID;

public abstract class DefaultWebChromeClient extends WebChromeClient implements PhotoSwitchListener {
    public static final int CAMERA_REQUEST_CODE = 36866;
    public static final int CHOOSE_REQUEST_CODE = 36865;
    private Context mContext;
    PhotoSwitchListener photoSwitchListener = this;
    private ValueCallback<Uri> uploadFile;
    private ValueCallback<Uri[]> uploadFiles;
    Uri uri;
    WebViewClientLoadListener webViewClientLoadListener;

    public abstract void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener);

    public abstract void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener);

    public void setWebViewClientLoadListener(WebViewClientLoadListener webViewClientLoadListener) {
        this.webViewClientLoadListener = webViewClientLoadListener;
    }

    public DefaultWebChromeClient(Context context) {
        this.mContext = context;
    }

    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        webView = this.webViewClientLoadListener;
        if (webView != null) {
            if (i == 100) {
                webView.show(0);
            } else {
                webView.show(1);
            }
        }
    }

    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        webView = this.webViewClientLoadListener;
        if (webView != null) {
            webView.receiveTitle(str);
        }
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        this.uploadFile = this.uploadFile;
        switchPhotoOrAlbum(this.photoSwitchListener);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        this.uploadFile = this.uploadFile;
        switchPhotoOrAlbum(this.photoSwitchListener);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        this.uploadFile = this.uploadFile;
        switchPhotoOrAlbum(this.photoSwitchListener);
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, FileChooserParams fileChooserParams) {
        webView = "onShowFileChooser";
        Logger.e(webView, webView);
        this.uploadFiles = valueCallback;
        switchPhotoOrAlbum(this.photoSwitchListener);
        return true;
    }

    private void openFileChooseProcess() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(FileUtils.MIME_TYPE_IMAGE);
        startActivity(intent, CHOOSE_REQUEST_CODE, this);
    }

    private void takePhoto() {
        UUID randomUUID = UUID.randomUUID();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(randomUUID);
        stringBuilder.append(".jpg");
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(Environment.getExternalStorageDirectory());
        stringBuilder3.append("/web_app");
        File file = new File(stringBuilder3.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, stringBuilder2);
        this.uri = Uri.fromFile(file2);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (VERSION.SDK_INT >= 24) {
            String packageName = this.mContext.getPackageName();
            Context context = this.mContext;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(packageName);
            stringBuilder4.append(".websdk.fileprovider");
            this.uri = FileProvider.getUriForFile(context, stringBuilder4.toString(), file2);
            intent.addFlags(1);
        }
        intent.putExtra("output", this.uri);
        intent.putExtra("outputFormat", CompressFormat.JPEG.toString());
        startActivity(intent, CAMERA_REQUEST_CODE, this);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            switch (i) {
                case CHOOSE_REQUEST_CODE /*36865*/:
                    if (this.uploadFile != 0) {
                        if (intent != null) {
                            if (i2 == -1) {
                                i = intent.getData();
                                this.uploadFile.onReceiveValue(i);
                                this.uploadFile = null;
                            }
                        }
                        i = 0;
                        this.uploadFile.onReceiveValue(i);
                        this.uploadFile = null;
                    }
                    if (this.uploadFiles != 0) {
                        if (intent != null) {
                            if (i2 == -1) {
                                i = intent.getData();
                                this.uploadFiles.onReceiveValue(new Uri[]{i});
                                this.uploadFiles = null;
                                return;
                            }
                        }
                        i = 0;
                        this.uploadFiles.onReceiveValue(new Uri[]{i});
                        this.uploadFiles = null;
                        return;
                    }
                    return;
                case CAMERA_REQUEST_CODE /*36866*/:
                    i = this.uploadFile;
                    if (i != 0) {
                        i.onReceiveValue(this.uri);
                    }
                    i = this.uploadFiles;
                    if (i != 0) {
                        i.onReceiveValue(new Uri[]{this.uri});
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else if (i2 == 0) {
            i = this.uploadFile;
            if (i != 0) {
                i.onReceiveValue(null);
                this.uploadFile = null;
            }
            i = this.uploadFiles;
            if (i != 0) {
                i.onReceiveValue(null);
                this.uploadFiles = null;
            }
        }
    }

    public void onCamera() {
        takePhoto();
    }

    public void onAlbum() {
        openFileChooseProcess();
    }

    public void cancel() {
        ValueCallback valueCallback = this.uploadFile;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.uploadFile = null;
        }
        valueCallback = this.uploadFiles;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.uploadFiles = null;
        }
    }
}
