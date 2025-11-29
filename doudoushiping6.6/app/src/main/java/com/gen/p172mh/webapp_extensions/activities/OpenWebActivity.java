package com.gen.p172mh.webapp_extensions.activities;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.app.AppCompatActivity;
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
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.plugins.C5309e;
import com.gen.p172mh.webapp_extensions.plugins.C5313h;
import com.gen.p172mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p172mh.webapp_extensions.utils.C5450c;
import com.gen.p172mh.webapp_extensions.views.p178a.DialogC5523d;
import com.gen.p172mh.webapps.listener.PhotoSwitchListener;
import com.gen.p172mh.webapps.utils.SoftKeyBoardListener;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.views.DefaultWebChromeClient;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapp_extensions.activities.OpenWebActivity */
/* loaded from: classes3.dex */
public class OpenWebActivity extends AppCompatActivity {

    /* renamed from: a */
    FrameLayout f15489a;

    /* renamed from: b */
    WebView f15490b;

    /* renamed from: c */
    String f15491c = "#5489E0";

    /* renamed from: d */
    DefaultWebChromeClient f15492d;

    /* renamed from: e */
    LinearLayout f15493e;

    /* renamed from: f */
    TextView f15494f;

    /* renamed from: g */
    ImageView f15495g;

    /* renamed from: h */
    View f15496h;

    /* renamed from: i */
    private int f15497i;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.f15489a = new FrameLayout(this);
        setContentView(this.f15489a);
        m52311d();
        m52312c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
        if (r0.equals("white") == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m52312c() {
        /*
            r7 = this;
            android.content.Intent r0 = r7.getIntent()
            java.lang.String r1 = "open_option"
            boolean r0 = r0.hasExtra(r1)
            if (r0 == 0) goto Lac
            android.content.Intent r0 = r7.getIntent()
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            java.util.HashMap r0 = (java.util.HashMap) r0
            r1 = 0
            if (r0 == 0) goto L4d
            java.lang.String r2 = "context"
            boolean r3 = r0.containsKey(r2)
            if (r3 == 0) goto L4d
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "fullscreen"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L4d
            android.widget.LinearLayout r2 = r7.f15493e
            if (r2 == 0) goto L4d
            android.webkit.WebView r2 = r7.f15490b
            if (r2 == 0) goto L46
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            r2.topMargin = r1
            android.webkit.WebView r3 = r7.f15490b
            r3.setLayoutParams(r2)
        L46:
            android.widget.LinearLayout r2 = r7.f15493e
            r3 = 8
            r2.setVisibility(r3)
        L4d:
            if (r0 == 0) goto Lac
            java.lang.String r2 = "nav-bar"
            boolean r3 = r0.containsKey(r2)
            if (r3 == 0) goto Lac
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = r0.toString()
            int r2 = r0.hashCode()
            r3 = -1726194350(0xffffffff991c5d52, float:-8.083857E-24)
            r4 = 2
            r5 = 1
            r6 = -1
            if (r2 == r3) goto L89
            r3 = 93818879(0x5978fff, float:1.4252868E-35)
            if (r2 == r3) goto L7f
            r3 = 113101865(0x6bdcc29, float:7.1393885E-35)
            if (r2 == r3) goto L76
            goto L93
        L76:
            java.lang.String r2 = "white"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L93
            goto L94
        L7f:
            java.lang.String r1 = "black"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L93
            r1 = 1
            goto L94
        L89:
            java.lang.String r1 = "transparent"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L93
            r1 = 2
            goto L94
        L93:
            r1 = -1
        L94:
            if (r1 == 0) goto La7
            if (r1 == r5) goto L9f
            if (r1 == r4) goto L9b
            goto Lac
        L9b:
            r7.m52315a()
            goto Lac
        L9f:
            android.widget.LinearLayout r0 = r7.f15493e
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setBackgroundColor(r1)
            goto Lac
        La7:
            android.widget.LinearLayout r0 = r7.f15493e
            r0.setBackgroundColor(r6)
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapp_extensions.activities.OpenWebActivity.m52312c():void");
    }

    /* renamed from: a */
    public void m52315a() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15490b.getLayoutParams();
        layoutParams.topMargin = 0;
        this.f15490b.setLayoutParams(layoutParams);
        this.f15493e.setBackgroundColor(0);
        this.f15494f.setVisibility(8);
        this.f15496h.setVisibility(8);
        this.f15495g.setVisibility(8);
    }

    /* renamed from: d */
    private void m52311d() {
        Window window = getWindow();
        new SoftKeyBoardListener(this).addListener(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.1
            @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int i) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) OpenWebActivity.this.f15490b.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, i);
                OpenWebActivity.this.f15490b.setLayoutParams(layoutParams);
            }

            @Override // com.gen.p172mh.webapps.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int i) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) OpenWebActivity.this.f15490b.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, 0);
                OpenWebActivity.this.f15490b.setLayoutParams(layoutParams);
            }
        });
        if (Build.VERSION.SDK_INT >= 19) {
            window.addFlags(67108864);
        }
        ViewGroup.LayoutParams layoutParams = this.f15489a.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        this.f15489a.setLayoutParams(layoutParams);
        this.f15493e = new LinearLayout(this);
        this.f15493e.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f15493e.setOrientation(1);
        View view = new View(this);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) C5450c.m52105a(this, 26.0f)));
        this.f15493e.addView(view);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) C5450c.m52105a(this, 46.0f)));
        relativeLayout.setPadding(20, 0, 20, 0);
        this.f15493e.addView(relativeLayout);
        ImageView imageView = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        imageView.setLayoutParams(layoutParams2);
        imageView.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(this, C5201R.mipmap.icon_player_pop_cancel), ColorStateList.valueOf(Color.parseColor(this.f15491c))));
        relativeLayout.addView(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                OpenWebActivity.this.m52313b();
                OpenWebActivity.this.onBackPressed();
            }
        });
        this.f15494f = new TextView(this);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        this.f15494f.setLayoutParams(layoutParams3);
        this.f15494f.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
        this.f15494f.setText(getIntent().getStringExtra("open_url"));
        this.f15494f.setTextColor(-16777216);
        this.f15494f.setTextSize(14.0f);
        relativeLayout.addView(this.f15494f);
        this.f15495g = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        this.f15495g.setLayoutParams(layoutParams4);
        this.f15495g.setImageDrawable(Utils.tintDrawable(ContextCompat.getDrawable(this, C5201R.mipmap.share), ColorStateList.valueOf(Color.parseColor(this.f15491c))));
        relativeLayout.addView(this.f15495g);
        this.f15495g.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(OpenWebActivity.this.getIntent().getStringExtra("open_url")));
                OpenWebActivity.this.startActivity(intent);
            }
        });
        this.f15496h = new View(this);
        this.f15496h.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) C5450c.m52105a(this, 1.0f)));
        this.f15496h.setBackgroundColor(Color.parseColor("#f1f1f1"));
        this.f15493e.addView(this.f15496h);
        this.f15490b = new WebView(this);
        this.f15490b.setScrollContainer(false);
        this.f15490b.setVerticalScrollBarEnabled(false);
        this.f15490b.setHorizontalScrollBarEnabled(false);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams5.topMargin = (int) C5450c.m52105a(this, 73.0f);
        this.f15490b.setLayoutParams(layoutParams5);
        this.f15489a.addView(this.f15490b);
        this.f15489a.addView(this.f15493e);
        this.f15490b.getSettings().setDomStorageEnabled(true);
        this.f15490b.getSettings().setGeolocationEnabled(true);
        this.f15490b.getSettings().setJavaScriptEnabled(true);
        this.f15490b.getSettings().setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            this.f15490b.getSettings().setAllowFileAccessFromFileURLs(true);
            this.f15490b.getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
        this.f15490b.getSettings().setAllowContentAccess(true);
        this.f15490b.requestFocus(130);
        this.f15492d = new DefaultWebChromeClient(this) { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.4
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

            @Override // com.gen.p172mh.webapps.views.DefaultWebChromeClient
            public void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
                new DialogC5523d(OpenWebActivity.this, photoSwitchListener).show();
            }

            @Override // com.gen.p172mh.webapps.views.DefaultWebChromeClient
            public void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
                OpenWebActivity.this.m52314a(intent, i, photoSwitchListener);
            }

            @Override // com.gen.p172mh.webapps.views.DefaultWebChromeClient, android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (OpenWebActivity.this.f15494f != null && str != null) {
                    OpenWebActivity.this.f15494f.setText(str);
                }
            }
        };
        this.f15490b.setWebChromeClient(this.f15492d);
        this.f15490b.setWebViewClient(new WebViewClient() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.5
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
        });
        this.f15497i = getIntent().getIntExtra("webapp_opener_id", -1);
        this.f15490b.loadUrl(getIntent().getStringExtra("open_url"));
    }

    /* renamed from: a */
    public void m52314a(final Intent intent, final int i, final PhotoSwitchListener photoSwitchListener) {
        new RxPermissions(this).request(C5313h.f15696b).subscribe(new AbstractC17742ag<Boolean>() { // from class: com.gen.mh.webapp_extensions.activities.OpenWebActivity.6
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
            }

            /* renamed from: a */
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

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 36865 || i == 36866) {
            this.f15492d.onActivityResult(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    /* renamed from: b */
    public void m52313b() {
        if (this.f15497i != -1 && C5309e.f15692b.containsKey(Integer.valueOf(this.f15497i))) {
            C5309e.f15692b.remove(Integer.valueOf(this.f15497i));
            HashMap hashMap = new HashMap();
            hashMap.put("type", "unload");
            hashMap.put("from", "subwindow");
            hashMap.put("id", Integer.valueOf(this.f15497i));
            C5309e.f15692b.get(Integer.valueOf(this.f15497i)).executor.executeEvent("open2.event", hashMap, null);
        }
    }
}
