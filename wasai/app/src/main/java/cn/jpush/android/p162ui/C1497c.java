package cn.jpush.android.p162ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.p140ac.C1314b;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1331g;
import cn.jpush.android.p141ad.C1333i;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p151k.C1388a;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.webview.bridge.C1518a;
import cn.jpush.android.webview.bridge.C1521d;
import cn.jpush.android.webview.bridge.HostJsScope;
import com.p416ut.device.AidConstants;
import java.io.File;
import java.util.Locale;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: cn.jpush.android.ui.c */
/* loaded from: classes.dex */
public class C1497c extends ProxyActivityAction {

    /* renamed from: a */
    public static C1521d f7179a;

    /* renamed from: d */
    private String f7182d;

    /* renamed from: f */
    private WebView f7184f;

    /* renamed from: g */
    private RelativeLayout f7185g;

    /* renamed from: h */
    private TextView f7186h;

    /* renamed from: i */
    private ImageButton f7187i;

    /* renamed from: j */
    private ProgressBar f7188j;

    /* renamed from: k */
    private C1493a f7189k;

    /* renamed from: b */
    private int f7180b = 0;

    /* renamed from: c */
    private boolean f7181c = false;

    /* renamed from: e */
    private boolean f7183e = false;

    /* renamed from: l */
    private View.OnClickListener f7190l = new View.OnClickListener() { // from class: cn.jpush.android.ui.c.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view != null) {
                try {
                    if (view.getContext() != null && (view.getContext() instanceof Activity)) {
                        ((Activity) view.getContext()).onBackPressed();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    };

    /* renamed from: a */
    private C1356d m17735a(Activity activity, Intent intent) {
        C1356d a = C1526c.m17594a(activity, activity.getIntent());
        if (a != null) {
            return a;
        }
        Logger.m18397dd("PushActivityImpl", "parse entity form plugin plateform");
        String str = null;
        if (intent.getData() != null) {
            str = intent.getData().toString();
        }
        if (TextUtils.isEmpty(str) && intent.getExtras() != null) {
            str = intent.getExtras().getString("JMessageExtra");
        }
        Logger.m18398d("PushActivityImpl", "content:" + str);
        return C1314b.m18704a(activity, str, "");
    }

    /* renamed from: a */
    private void m17733a(Activity activity, C1356d dVar) {
        if (dVar == null) {
            Logger.m18387ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else if (dVar.f6725q != 0) {
            Logger.m18388w("PushActivityImpl", "Invalid msg type to show - " + dVar.f6725q);
            C1526c.m17553e(activity, dVar);
        } else {
            activity.setRequestedOrientation(1);
            m17729b(activity, dVar);
            return;
        }
        activity.finish();
    }

    /* renamed from: b */
    private void m17731b() {
        try {
            C1331g.m18593a(this.f7184f, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{f7179a, "JPushWeb"});
        } catch (Throwable th) {
            th.printStackTrace();
            Logger.m18396e("PushActivityImpl", "addJavascriptInterface failed:" + th.toString());
        }
    }

    /* renamed from: b */
    private void m17730b(Activity activity) {
        if (activity.getIntent() != null) {
            try {
                this.f7181c = activity.getIntent().getBooleanExtra(PushActivity.FROM_OTHER_WAY, false);
                C1356d a = m17735a(activity, activity.getIntent());
                if (a != null) {
                    this.f7182d = a.f6711c;
                    this.f7183e = !TextUtils.isEmpty(a.f6697ba);
                    m17733a(activity, a);
                    C1388a.m18306a(activity);
                    if (this.f7183e) {
                        C1374c.m18376a(this.f7182d, 1311, String.format(Locale.ENGLISH, "{\"url\":\"%s\"}", a.f6637U), activity.getApplicationContext());
                    }
                } else {
                    Logger.m18387ww("PushActivityImpl", "Warning，null message entity! Close PushActivity!");
                    activity.finish();
                }
                return;
            } catch (Throwable th) {
                Logger.m18394ee("PushActivityImpl", "Extra data is not serializable!");
                th.printStackTrace();
            }
        } else {
            Logger.m18387ww("PushActivityImpl", "PushActivity get NULL intent!");
        }
        activity.finish();
    }

    /* renamed from: b */
    private void m17729b(Activity activity, C1356d dVar) {
        String str;
        String str2;
        Logger.m18392i("PushActivityImpl", "Action: processShow");
        if (dVar == null) {
            Logger.m18387ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else {
            if (dVar.f6642Z == 0) {
                this.f7180b = dVar.f6640X;
                int identifier = activity.getResources().getIdentifier("jpush_webview_layout", "layout", activity.getPackageName());
                if (identifier == 0) {
                    str = "PushActivityImpl";
                    str2 = "Please add layout resource jpush_webview_layout.xml to res/layout !";
                } else {
                    activity.setContentView(identifier);
                    String str3 = dVar.f6637U;
                    if (!C1320a.m18649c(str3)) {
                        C1526c.m17553e(activity, dVar);
                    } else {
                        String str4 = dVar.f6639W;
                        if (dVar.f6726r) {
                            int identifier2 = activity.getResources().getIdentifier("actionbarLayoutId", "id", activity.getPackageName());
                            if (identifier2 == 0) {
                                str = "PushActivityImpl";
                                str2 = "Please use default code in jpush_webview_layout.xml!";
                            } else {
                                View findViewById = activity.findViewById(identifier2);
                                if (findViewById != null) {
                                    m17734a(activity, findViewById, dVar);
                                    if (TextUtils.isEmpty(str4) || !new File(str4.replace("file://", "")).exists() || this.f7181c) {
                                        this.f7184f.loadUrl(str3);
                                    } else {
                                        this.f7184f.loadUrl(str4);
                                    }
                                }
                            }
                        }
                        if (!this.f7181c && !this.f7183e) {
                            C1374c.m18377a(this.f7182d, AidConstants.EVENT_REQUEST_STARTED, activity.getApplicationContext());
                        }
                    }
                }
                Logger.m18394ee(str, str2);
            }
            int i = dVar.f6641Y;
            return;
        }
        activity.finish();
    }

    /* renamed from: c */
    private void m17728c(Activity activity) {
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.flags &= -1025;
            activity.getWindow().setAttributes(attributes);
            activity.getWindow().clearFlags(512);
        } catch (Throwable unused) {
            Logger.m18388w("PushActivityImpl", "quitFullScreen errno");
        }
    }

    /* renamed from: a */
    public void m17737a() {
        try {
            if (this.f7185g != null && this.f7185g.getVisibility() == 8) {
                this.f7185g.setVisibility(0);
                m17728c((Activity) this.f7185g.getContext());
                this.f7187i.setOnClickListener(this.f7190l);
                if (this.f7184f != null) {
                    this.f7184f.postDelayed(new AbstractRunnableC1327e("PushActivityImpl#showTitleBar") { // from class: cn.jpush.android.ui.c.3
                        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
                        /* renamed from: a */
                        public void mo17533a() {
                            try {
                                if (C1497c.this.f7184f != null) {
                                    C1497c.this.f7184f.clearHistory();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }, 1000L);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m17736a(Activity activity) {
        activity.finish();
        if (1 == this.f7180b) {
            try {
                ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
                ComponentName componentName = activityManager.getRunningTasks(1).get(0).baseActivity;
                ComponentName componentName2 = activityManager.getRunningTasks(1).get(0).topActivity;
                Logger.m18398d("PushActivityImpl", "baseActivity  = " + componentName.toString());
                Logger.m18398d("PushActivityImpl", "topActivity  = " + componentName2.toString());
                if (componentName != null && componentName2 != null && componentName2.toString().equals(componentName.toString())) {
                    C1320a.m18642f(activity);
                }
            } catch (Throwable unused) {
                Logger.m18387ww("PushActivityImpl", "Get running tasks failed.");
                C1320a.m18642f(activity);
            }
        }
    }

    /* renamed from: a */
    public void m17734a(Activity activity, View view, C1356d dVar) {
        try {
            String str = dVar.f6638V;
            view.setFocusable(true);
            int identifier = activity.getResources().getIdentifier("fullWebView", "id", activity.getPackageName());
            if (identifier > 0) {
                ((LinearLayout) view).removeView(activity.findViewById(identifier));
            }
            this.f7184f = new WebView(activity.getApplicationContext());
            this.f7184f.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            this.f7184f.setBackgroundColor(Color.parseColor("#000000"));
            ((LinearLayout) view).addView(this.f7184f);
            this.f7185g = (RelativeLayout) activity.findViewById(activity.getResources().getIdentifier("rlRichpushTitleBar", "id", activity.getPackageName()));
            this.f7186h = (TextView) activity.findViewById(activity.getResources().getIdentifier("tvRichpushTitle", "id", activity.getPackageName()));
            this.f7187i = (ImageButton) activity.findViewById(activity.getResources().getIdentifier("imgRichpushBtnBack", "id", activity.getPackageName()));
            this.f7188j = (ProgressBar) activity.findViewById(activity.getResources().getIdentifier("pushPrograssBar", "id", activity.getPackageName()));
            if (this.f7184f == null || this.f7185g == null || this.f7186h == null || this.f7187i == null) {
                Logger.m18394ee("PushActivityImpl", "Please use default code in jpush_webview_layout.xml!");
                activity.finish();
            }
            if (1 == dVar.f6641Y) {
                this.f7185g.setVisibility(8);
                activity.getWindow().setFlags(1024, 1024);
            } else {
                this.f7186h.setText(str);
                this.f7187i.setOnClickListener(this.f7190l);
                C1333i.m18579a(activity.getApplicationContext(), this.f7187i, true, 10, 6, 10, 6);
            }
            this.f7184f.setScrollbarFadingEnabled(true);
            this.f7184f.setScrollBarStyle(NTLMConstants.FLAG_UNIDENTIFIED_8);
            WebSettings settings = this.f7184f.getSettings();
            settings.setAllowFileAccess(true);
            C1320a.m18667a(settings);
            C1320a.m18666a(this.f7184f);
            settings.setSavePassword(false);
            f7179a = new C1521d(activity, dVar);
            if (Build.VERSION.SDK_INT >= 17) {
                Logger.m18397dd("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
                m17731b();
            }
            this.f7184f.setWebChromeClient(new C1518a("JPushWeb", HostJsScope.class, this.f7188j, this.f7186h));
            this.f7189k = new C1493a(dVar, activity);
            this.f7189k.m17743a(this.f7183e);
            this.f7184f.setWebViewClient(this.f7189k);
            HostJsScope.setWebViewHelper(f7179a);
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onBackPressed(Activity activity) {
        WebView webView = this.f7184f;
        if (webView == null || !webView.canGoBack()) {
            C1374c.m18377a(this.f7182d, this.f7183e ? 1251 : 1006, activity);
            m17736a(activity);
            return;
        }
        this.f7184f.goBack();
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onConfigurationChanged(Activity activity, Configuration configuration) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onCreate(Activity activity, Bundle bundle) {
        C1320a.m18644e(activity);
        m17730b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onDestroy(Activity activity) {
        if (this.f7184f != null) {
            if (this.f7183e && !TextUtils.isEmpty(this.f7182d) && activity != null) {
                C1493a aVar = this.f7189k;
                C1374c.m18376a(this.f7182d, 1313, String.format(Locale.ENGLISH, "{\"url\":\"%s\"}", aVar != null ? aVar.m17747a() : ""), activity.getApplicationContext());
            }
            ViewParent parent = this.f7184f.getParent();
            if (parent != null) {
                Logger.m18398d("PushActivityImpl", "webview parent view " + parent.toString());
                ((ViewGroup) parent).removeView(this.f7184f);
            }
            this.f7184f.getSettings().setJavaScriptEnabled(false);
            this.f7184f.clearCache(true);
            this.f7184f.clearHistory();
            this.f7184f.clearView();
            this.f7184f.removeAllViews();
            this.f7184f.clearSslPreferences();
            this.f7184f.destroy();
            this.f7184f = null;
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onEvent(Activity activity, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str) && str.equals("push_show_titlebar")) {
            activity.runOnUiThread(new AbstractRunnableC1327e("PushActivityImpl#onEvent") { // from class: cn.jpush.android.ui.c.1
                @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
                /* renamed from: a */
                public void mo17533a() {
                    C1497c.this.m17737a();
                }
            });
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onKeyDown(Activity activity, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onNewIntent(Activity activity, Intent intent) {
        activity.setIntent(intent);
        m17730b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onPause(Activity activity) {
        if (this.f7184f != null && Build.VERSION.SDK_INT >= 11) {
            this.f7184f.onPause();
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onRestart(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onResume(Activity activity) {
        if (this.f7184f != null) {
            if (Build.VERSION.SDK_INT >= 11) {
                this.f7184f.onResume();
            }
            HostJsScope.setWebViewHelper(f7179a);
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStart(Activity activity, Intent intent) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStop(Activity activity) {
    }
}
