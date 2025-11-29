package com.gen.mh.webapp_extensions.activities;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.JsResult;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.plugins.Open2Plugin;
import com.gen.mh.webapp_extensions.plugins.PickImagePlugin;
import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.views.dialog.SwitchPhotoDialog;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.utils.SoftKeyBoardListener;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.views.DefaultWebChromeClient;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class OpenWebActivity extends AppCompatActivity {
    DefaultWebChromeClient chromeClient;
    FrameLayout frameLayout;
    ImageView ivOpen;
    View line;
    LinearLayout navigationBar;
    String themeColor = "#5489E0";
    TextView tvTitle;
    WebView webView;
    private int webappOpenerId;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.frameLayout = new FrameLayout(this);
        setContentView(this.frameLayout);
        initLayoutView();
        intConfig();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void intConfig() {
        /*
            r7 = this;
            android.content.Intent r0 = r7.getIntent()
            java.lang.String r1 = "open_option"
            boolean r0 = r0.hasExtra(r1)
            r2 = 0
            if (r0 == 0) goto L_0x00ae
            android.content.Intent r0 = r7.getIntent()
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 == 0) goto L_0x004d
            java.lang.String r1 = "context"
            boolean r3 = r0.containsKey(r1)
            if (r3 == 0) goto L_0x004d
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "fullscreen"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x004d
            android.widget.LinearLayout r1 = r7.navigationBar
            if (r1 == 0) goto L_0x004d
            android.webkit.WebView r1 = r7.webView
            if (r1 == 0) goto L_0x0046
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            r1.topMargin = r2
            android.webkit.WebView r3 = r7.webView
            r3.setLayoutParams(r1)
        L_0x0046:
            android.widget.LinearLayout r1 = r7.navigationBar
            r3 = 8
            r1.setVisibility(r3)
        L_0x004d:
            if (r0 == 0) goto L_0x00ae
            java.lang.String r1 = "nav-bar"
            boolean r3 = r0.containsKey(r1)
            if (r3 == 0) goto L_0x00ae
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = r0.toString()
            int r1 = r0.hashCode()
            r3 = -1726194350(0xffffffff991c5d52, float:-8.083857E-24)
            r4 = 2
            r5 = 1
            r6 = -1
            if (r1 == r3) goto L_0x008b
            r3 = 93818879(0x5978fff, float:1.4252868E-35)
            if (r1 == r3) goto L_0x0081
            r3 = 113101865(0x6bdcc29, float:7.1393885E-35)
            if (r1 == r3) goto L_0x0076
            goto L_0x0095
        L_0x0076:
            java.lang.String r1 = "white"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0095
            r0 = 0
            goto L_0x0096
        L_0x0081:
            java.lang.String r1 = "black"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0095
            r0 = 1
            goto L_0x0096
        L_0x008b:
            java.lang.String r1 = "transparent"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0095
            r0 = 2
            goto L_0x0096
        L_0x0095:
            r0 = -1
        L_0x0096:
            if (r0 == 0) goto L_0x00a9
            if (r0 == r5) goto L_0x00a1
            if (r0 == r4) goto L_0x009d
            goto L_0x00ae
        L_0x009d:
            r7.transparentNavBar()
            goto L_0x00ae
        L_0x00a1:
            android.widget.LinearLayout r0 = r7.navigationBar
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setBackgroundColor(r1)
            goto L_0x00ae
        L_0x00a9:
            android.widget.LinearLayout r0 = r7.navigationBar
            r0.setBackgroundColor(r6)
        L_0x00ae:
            android.content.Intent r0 = r7.getIntent()
            java.lang.String r1 = "fitSystemWindow"
            boolean r0 = r0.getBooleanExtra(r1, r2)
            if (r0 == 0) goto L_0x00c3
            android.widget.FrameLayout r0 = r7.frameLayout
            int r1 = com.gen.mh.webapps.utils.Utils.getStatusBarHeight(r7)
            r0.setPadding(r2, r1, r2, r2)
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.activities.OpenWebActivity.intConfig():void");
    }

    public void transparentNavBar() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.webView.getLayoutParams();
        layoutParams.topMargin = 0;
        this.webView.setLayoutParams(layoutParams);
        this.navigationBar.setBackgroundColor(0);
        this.tvTitle.setVisibility(8);
        this.line.setVisibility(8);
        this.ivOpen.setVisibility(8);
    }

    private void initLayoutView() {
        Window window = getWindow();
        new SoftKeyBoardListener(this).addListener(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.1
            @Override // com.gen.mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int i) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) OpenWebActivity.this.webView.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, i);
                OpenWebActivity.this.webView.setLayoutParams(layoutParams);
            }

            @Override // com.gen.mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int i) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) OpenWebActivity.this.webView.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, 0);
                OpenWebActivity.this.webView.setLayoutParams(layoutParams);
            }
        });
        if (Build.VERSION.SDK_INT >= 19) {
            window.addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
        }
        ViewGroup.LayoutParams layoutParams = this.frameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        this.frameLayout.setLayoutParams(layoutParams);
        this.navigationBar = new LinearLayout(this);
        this.navigationBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.navigationBar.setOrientation(1);
        View view = new View(this);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(this, 26.0f)));
        this.navigationBar.addView(view);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(this, 46.0f)));
        relativeLayout.setPadding(20, 0, 20, 0);
        this.navigationBar.addView(relativeLayout);
        ImageView imageView = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        imageView.setLayoutParams(layoutParams2);
        imageView.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(this, R.mipmap.icon_player_pop_cancel), ColorStateList.valueOf(Color.parseColor(this.themeColor))));
        relativeLayout.addView(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                OpenWebActivity.this.unload();
                OpenWebActivity.this.onBackPressed();
            }
        });
        this.tvTitle = new TextView(this);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        this.tvTitle.setLayoutParams(layoutParams3);
        this.tvTitle.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
        this.tvTitle.setText(getIntent().getStringExtra("open_url"));
        this.tvTitle.setTextColor(-16777216);
        this.tvTitle.setTextSize(14.0f);
        relativeLayout.addView(this.tvTitle);
        this.ivOpen = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        this.ivOpen.setLayoutParams(layoutParams4);
        this.ivOpen.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(this, R.mipmap.share), ColorStateList.valueOf(Color.parseColor(this.themeColor))));
        relativeLayout.addView(this.ivOpen);
        this.ivOpen.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(OpenWebActivity.this.getIntent().getStringExtra("open_url")));
                OpenWebActivity.this.startActivity(intent);
            }
        });
        this.line = new View(this);
        this.line.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(this, 1.0f)));
        this.line.setBackgroundColor(Color.parseColor("#f1f1f1"));
        this.navigationBar.addView(this.line);
        this.webView = new WebView(this);
        this.webView.setScrollContainer(false);
        this.webView.setVerticalScrollBarEnabled(false);
        this.webView.setHorizontalScrollBarEnabled(false);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams5.topMargin = (int) DeviceUtils.dpToPixel(this, 73.0f);
        this.webView.setLayoutParams(layoutParams5);
        this.frameLayout.addView(this.webView);
        this.frameLayout.addView(this.navigationBar);
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.getSettings().setGeolocationEnabled(true);
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            this.webView.getSettings().setAllowFileAccessFromFileURLs(true);
            this.webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
        this.webView.getSettings().setAllowContentAccess(true);
        this.webView.requestFocus(130);
        this.chromeClient = new DefaultWebChromeClient(this) { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.4
            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
                OpenWebActivity openWebActivity = OpenWebActivity.this;
                if (openWebActivity == null) {
                    return false;
                }
                new AlertDialog.Builder(openWebActivity).setMessage(str2).setPositiveButton("YES", new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.4.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                    }
                }).setNegativeButton("NO", new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.4.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.cancel();
                    }
                }).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.4.1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        jsResult.cancel();
                    }
                }).create().show();
                return true;
            }

            @Override // com.gen.mh.webapps.views.DefaultWebChromeClient
            public void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
                new SwitchPhotoDialog(OpenWebActivity.this, photoSwitchListener).show();
            }

            @Override // com.gen.mh.webapps.views.DefaultWebChromeClient
            public void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
                OpenWebActivity.this.checkPermissionAndStart(intent, i, photoSwitchListener);
            }

            @Override // com.gen.mh.webapps.views.DefaultWebChromeClient, android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                TextView textView = OpenWebActivity.this.tvTitle;
                if (textView != null && str != null) {
                    textView.setText(str);
                }
            }
        };
        this.webView.setWebChromeClient(this.chromeClient);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.5
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
        });
        this.webappOpenerId = getIntent().getIntExtra("webapp_opener_id", -1);
        this.webView.loadUrl(getIntent().getStringExtra("open_url"));
    }

    public void checkPermissionAndStart(final Intent intent, final int i, final PhotoSwitchListener photoSwitchListener) {
        new RxPermissions(this).request(PickImagePlugin.CAMERA).subscribe(new Observer<Boolean>() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.6
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(Boolean bool) {
                if (bool.booleanValue()) {
                    OpenWebActivity.this.startActivityForResult(intent, i);
                    return;
                }
                PhotoSwitchListener photoSwitchListener2 = photoSwitchListener;
                if (photoSwitchListener2 != null) {
                    photoSwitchListener2.cancel();
                }
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 36865 || i == 36866) {
            this.chromeClient.onActivityResult(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    public void unload() {
        int i = this.webappOpenerId;
        if (i != -1 && Open2Plugin.openerMap.containsKey(Integer.valueOf(i))) {
            Open2Plugin.openerMap.remove(Integer.valueOf(this.webappOpenerId));
            HashMap hashMap = new HashMap();
            hashMap.put("type", "unload");
            hashMap.put(ApiConstant.FROM, "subwindow");
            hashMap.put("id", Integer.valueOf(this.webappOpenerId));
            Open2Plugin.openerMap.get(Integer.valueOf(this.webappOpenerId)).executor.executeEvent("open2.event", hashMap, null);
        }
    }
}
