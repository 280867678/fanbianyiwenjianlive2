package com.gen.mh.webapp_extensions.activities;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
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
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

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

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.support.v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.frameLayout = new FrameLayout(this);
        setContentView(this.frameLayout);
        initLayoutView();
        intConfig();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007d, code lost:
        if (r0.equals("white") == false) goto L_0x0095;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a9  */
    private void intConfig() {
        if (getIntent().hasExtra("open_option")) {
            HashMap hashMap = (HashMap) getIntent().getSerializableExtra("open_option");
            char c = 0;
            if (hashMap != null && hashMap.containsKey("context") && "fullscreen".equals(hashMap.get("context").toString()) && this.navigationBar != null) {
                WebView webView2 = this.webView;
                if (webView2 != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView2.getLayoutParams();
                    layoutParams.topMargin = 0;
                    this.webView.setLayoutParams(layoutParams);
                }
                this.navigationBar.setVisibility(8);
            }
            if (hashMap != null && hashMap.containsKey("nav-bar")) {
                String obj = hashMap.get("nav-bar").toString();
                int hashCode = obj.hashCode();
                if (hashCode != -1726194350) {
                    if (hashCode != 93818879) {
                        if (hashCode == 113101865) {
                        }
                    } else if (obj.equals("black")) {
                        c = 1;
                        if (c == 0) {
                            this.navigationBar.setBackgroundColor(-1);
                            return;
                        } else if (c == 1) {
                            this.navigationBar.setBackgroundColor(-16777216);
                            return;
                        } else if (c == 2) {
                            transparentNavBar();
                            return;
                        } else {
                            return;
                        }
                    }
                } else if (obj.equals("transparent")) {
                    c = 2;
                    if (c == 0) {
                    }
                }
                c = 65535;
                if (c == 0) {
                }
            }
        }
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
        new SoftKeyBoardListener(this).addListener(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() {
            /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass1 */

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
        imageView.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass2 */

            public void onClick(View view) {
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
        this.ivOpen.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass3 */

            public void onClick(View view) {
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
        this.chromeClient = new DefaultWebChromeClient(this) {
            /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass4 */

            public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
                OpenWebActivity openWebActivity = OpenWebActivity.this;
                if (openWebActivity == null) {
                    return false;
                }
                new AlertDialog.Builder(openWebActivity).setMessage(str2).setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass4.AnonymousClass3 */

                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                    }
                }).setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass4.AnonymousClass2 */

                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.cancel();
                    }
                }).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() {
                    /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass4.AnonymousClass1 */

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

            @Override // com.gen.mh.webapps.views.DefaultWebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (OpenWebActivity.this.tvTitle != null && str != null) {
                    OpenWebActivity.this.tvTitle.setText(str);
                }
            }
        };
        this.webView.setWebChromeClient(this.chromeClient);
        this.webView.setWebViewClient(new WebViewClient() {
            /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass5 */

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
        new RxPermissions(this).request(PickImagePlugin.CAMERA).subscribe(new Observer<Boolean>() {
            /* class com.gen.mh.webapp_extensions.activities.OpenWebActivity.AnonymousClass6 */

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
                PhotoSwitchListener photoSwitchListener = photoSwitchListener;
                if (photoSwitchListener != null) {
                    photoSwitchListener.cancel();
                }
            }
        });
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 36865 || i == 36866) {
            this.chromeClient.onActivityResult(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    public void unload() {
        if (this.webappOpenerId != -1 && Open2Plugin.openerMap.containsKey(Integer.valueOf(this.webappOpenerId))) {
            Open2Plugin.openerMap.remove(Integer.valueOf(this.webappOpenerId));
            HashMap hashMap = new HashMap();
            hashMap.put("type", "unload");
            hashMap.put("from", "subwindow");
            hashMap.put("id", Integer.valueOf(this.webappOpenerId));
            Open2Plugin.openerMap.get(Integer.valueOf(this.webappOpenerId)).executor.executeEvent("open2.event", hashMap, null);
        }
    }
}
