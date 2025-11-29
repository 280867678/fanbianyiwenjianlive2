package com.gen.mh.webapp_extensions.activities;

import android.app.AlertDialog.Builder;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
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
import java.util.HashMap;
import java.util.Map;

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

    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.frameLayout = new FrameLayout(this);
        setContentView(this.frameLayout);
        initLayoutView();
        intConfig();
    }

    private void intConfig() {
        String str = "open_option";
        if (getIntent().hasExtra(str)) {
            HashMap hashMap = (HashMap) getIntent().getSerializableExtra(str);
            if (hashMap != null) {
                str = "context";
                if (hashMap.containsKey(str)) {
                    if ("fullscreen".equals(hashMap.get(str).toString()) && this.navigationBar != null) {
                        WebView webView = this.webView;
                        if (webView != null) {
                            LayoutParams layoutParams = (LayoutParams) webView.getLayoutParams();
                            layoutParams.topMargin = 0;
                            this.webView.setLayoutParams(layoutParams);
                        }
                        this.navigationBar.setVisibility(8);
                    }
                }
            }
            if (hashMap != null) {
                str = "nav-bar";
                if (hashMap.containsKey(str)) {
                    int i;
                    String obj = hashMap.get(str).toString();
                    int hashCode = obj.hashCode();
                    if (hashCode != -1726194350) {
                        if (hashCode != 93818879) {
                            if (hashCode == 113101865) {
                                if (obj.equals("white")) {
                                    i = 0;
                                    if (i == 0) {
                                        this.navigationBar.setBackgroundColor(-1);
                                    } else if (i == 1) {
                                        this.navigationBar.setBackgroundColor(-16777216);
                                    } else if (i == 2) {
                                        transparentNavBar();
                                    }
                                }
                            }
                        } else if (obj.equals("black")) {
                            i = 1;
                            if (i == 0) {
                                this.navigationBar.setBackgroundColor(-1);
                            } else if (i == 1) {
                                this.navigationBar.setBackgroundColor(-16777216);
                            } else if (i == 2) {
                                transparentNavBar();
                            }
                        }
                    } else if (obj.equals("transparent")) {
                        i = 2;
                        if (i == 0) {
                            this.navigationBar.setBackgroundColor(-1);
                        } else if (i == 1) {
                            this.navigationBar.setBackgroundColor(-16777216);
                        } else if (i == 2) {
                            transparentNavBar();
                        }
                    }
                    i = -1;
                    if (i == 0) {
                        this.navigationBar.setBackgroundColor(-1);
                    } else if (i == 1) {
                        this.navigationBar.setBackgroundColor(-16777216);
                    } else if (i == 2) {
                        transparentNavBar();
                    }
                }
            }
        }
        if (getIntent().getBooleanExtra("fitSystemWindow", false)) {
            this.frameLayout.setPadding(0, Utils.getStatusBarHeight(this), 0, 0);
        }
    }

    public void transparentNavBar() {
        LayoutParams layoutParams = (LayoutParams) this.webView.getLayoutParams();
        layoutParams.topMargin = 0;
        this.webView.setLayoutParams(layoutParams);
        this.navigationBar.setBackgroundColor(0);
        this.tvTitle.setVisibility(8);
        this.line.setVisibility(8);
        this.ivOpen.setVisibility(8);
    }

    private void initLayoutView() {
        Window window = getWindow();
        new SoftKeyBoardListener(this).addListener(new OpenWebActivity$1(this));
        if (VERSION.SDK_INT >= 19) {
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
        view = new RelativeLayout(this);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(this, 46.0f)));
        view.setPadding(20, 0, 20, 0);
        this.navigationBar.addView(view);
        View imageView = new ImageView(this);
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        imageView.setLayoutParams(layoutParams2);
        imageView.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(this, R.mipmap.icon_player_pop_cancel), ColorStateList.valueOf(Color.parseColor(this.themeColor))));
        view.addView(imageView);
        imageView.setOnClickListener(new OpenWebActivity$2(this));
        this.tvTitle = new TextView(this);
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        this.tvTitle.setLayoutParams(layoutParams3);
        this.tvTitle.setFilters(new InputFilter[]{new LengthFilter(12)});
        String str = "open_url";
        this.tvTitle.setText(getIntent().getStringExtra(str));
        this.tvTitle.setTextColor(-16777216);
        this.tvTitle.setTextSize(14.0f);
        view.addView(this.tvTitle);
        this.ivOpen = new ImageView(this);
        layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        this.ivOpen.setLayoutParams(layoutParams3);
        this.ivOpen.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(this, R.mipmap.share), ColorStateList.valueOf(Color.parseColor(this.themeColor))));
        view.addView(this.ivOpen);
        this.ivOpen.setOnClickListener(new OpenWebActivity$3(this));
        this.line = new View(this);
        this.line.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(this, 1.0f)));
        this.line.setBackgroundColor(Color.parseColor("#f1f1f1"));
        this.navigationBar.addView(this.line);
        this.webView = new WebView(this);
        this.webView.setScrollContainer(false);
        this.webView.setVerticalScrollBarEnabled(false);
        this.webView.setHorizontalScrollBarEnabled(false);
        layoutParams = new LayoutParams(-1, -1);
        layoutParams.topMargin = (int) DeviceUtils.dpToPixel(this, 73.0f);
        this.webView.setLayoutParams(layoutParams);
        this.frameLayout.addView(this.webView);
        this.frameLayout.addView(this.navigationBar);
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.getSettings().setGeolocationEnabled(true);
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setAllowFileAccess(true);
        if (VERSION.SDK_INT >= 16) {
            this.webView.getSettings().setAllowFileAccessFromFileURLs(true);
            this.webView.getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
        this.webView.getSettings().setAllowContentAccess(true);
        this.webView.requestFocus(130);
        this.chromeClient = new DefaultWebChromeClient(this) {
            public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                webView = OpenWebActivity.this;
                if (webView == null) {
                    return null;
                }
                str2 = "NO";
                new Builder(webView).setMessage(str2).setPositiveButton("YES", new OpenWebActivity$4$3(this, jsResult)).setNegativeButton(str2, new OpenWebActivity$4$2(this, jsResult)).setCancelable(true).setOnCancelListener(new OpenWebActivity$4$1(this, jsResult)).create().show();
                return true;
            }

            public void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
                new SwitchPhotoDialog(OpenWebActivity.this, photoSwitchListener).show();
            }

            public void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
                OpenWebActivity.this.checkPermissionAndStart(intent, i, photoSwitchListener);
            }

            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                webView = OpenWebActivity.this.tvTitle;
                if (webView != null && str != null) {
                    webView.setText(str);
                }
            }
        };
        this.webView.setWebChromeClient(this.chromeClient);
        this.webView.setWebViewClient(new OpenWebActivity$5(this));
        this.webappOpenerId = getIntent().getIntExtra("webapp_opener_id", -1);
        this.webView.loadUrl(getIntent().getStringExtra(str));
    }

    public void checkPermissionAndStart(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
        new RxPermissions(this).request(PickImagePlugin.CAMERA).subscribe(new OpenWebActivity$6(this, intent, i, photoSwitchListener));
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != DefaultWebChromeClient.CHOOSE_REQUEST_CODE) {
            if (i != DefaultWebChromeClient.CAMERA_REQUEST_CODE) {
                super.onActivityResult(i, i2, intent);
                return;
            }
        }
        this.chromeClient.onActivityResult(i, i2, intent);
    }

    public void unload() {
        int i = this.webappOpenerId;
        if (i != -1 && Open2Plugin.openerMap.containsKey(Integer.valueOf(i))) {
            Open2Plugin open2Plugin = (Open2Plugin) Open2Plugin.openerMap.get(Integer.valueOf(this.webappOpenerId));
            Open2Plugin.openerMap.remove(Integer.valueOf(this.webappOpenerId));
            Map hashMap = new HashMap();
            hashMap.put("type", "unload");
            hashMap.put(ApiConstant.FROM, "subwindow");
            hashMap.put("id", Integer.valueOf(this.webappOpenerId));
            open2Plugin.executor.executeEvent("open2.event", hashMap, null);
        }
    }
}
