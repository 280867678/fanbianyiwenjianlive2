package cn.jpush.android.webview.bridge;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p162ui.PopWinActivity;
import cn.jpush.android.p162ui.PushActivity;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.p166y.C1526c;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.webview.bridge.d */
/* loaded from: classes.dex */
public class C1521d {

    /* renamed from: a */
    private final WeakReference<Activity> f7305a;

    /* renamed from: b */
    private final C1356d f7306b;

    /* renamed from: c */
    private C1508c f7307c;

    /* renamed from: d */
    private boolean f7308d = false;

    public C1521d(Context context, C1356d dVar) {
        this.f7305a = new WeakReference<>((Activity) context);
        this.f7306b = dVar;
    }

    /* renamed from: a */
    private void m17634a(String str) {
        int i = 1100;
        try {
            try {
                i = Integer.parseInt(str);
            } catch (Exception unused) {
                Logger.m18396e("WebViewHelper", "Invalid actionId from Web - " + str);
            }
            C1374c.m18377a(this.f7306b.f6711c, i, JPushConstants.mApplicationContext);
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    public void m17635a(C1508c cVar) {
        this.f7307c = cVar;
        this.f7308d = false;
    }

    @JavascriptInterface
    public void click(String str, String str2, String str3) {
        Logger.m18398d("WebViewHelper", "Web callback:click - actionId:" + str + ", shouldClose:" + str2 + ", shouldCancelNotification:" + str3);
        try {
            m17634a(str);
            boolean parseBoolean = Boolean.parseBoolean(str2);
            if (Boolean.parseBoolean(str3)) {
                C1526c.m17553e(JPushConstants.mApplicationContext, this.f7306b);
            }
            if (parseBoolean && this.f7305a.get() != null) {
                this.f7305a.get().finish();
            }
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void close() {
        if (this.f7305a.get() != null) {
            Logger.m18398d("WebViewHelper", "Web callback:close");
            this.f7305a.get().finish();
        }
    }

    @JavascriptInterface
    public void createShortcut(String str, String str2, String str3) {
    }

    @JavascriptInterface
    public void download(String str) {
        if (this.f7305a.get() != null) {
            Logger.m18398d("WebViewHelper", "Web callback:download - " + str);
        }
    }

    @JavascriptInterface
    public void download(String str, String str2) {
        if (this.f7305a.get() != null) {
            m17634a(str);
            download(str2);
            C1526c.m17553e(JPushConstants.mApplicationContext, this.f7306b);
            this.f7305a.get().finish();
        }
    }

    @JavascriptInterface
    public void download(String str, String str2, String str3) {
        Logger.m18390v("WebViewHelper", "msgType from web: " + str3);
        download(str, str2);
    }

    @JavascriptInterface
    public void executeMsgMessage(String str) {
    }

    @JavascriptInterface
    public String getDevInfo() {
        return "";
    }

    @JavascriptInterface
    public String getTplData() {
        C1508c cVar = this.f7307c;
        if (cVar == null) {
            return "";
        }
        String q = cVar.m17692q();
        Logger.m18398d("WebViewHelper", "[getTplData] js get template data: " + q);
        return q;
    }

    @JavascriptInterface
    public void inAppClick(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("actionType");
            String optString = jSONObject.optString("param");
            Logger.m18398d("WebViewHelper", "h5 click, actionType: " + optInt + ", actionKey: " + optString + ", param: " + str);
            C1408b.m18203a().m18188a(this.f7307c, optInt, optString);
        } catch (Throwable th) {
            Logger.m18388w("WebViewHelper", "h5 click failed, " + th.getMessage());
        }
    }

    @JavascriptInterface
    public void onLoadCallback(String str) {
        try {
            if (this.f7308d) {
                Logger.m18398d("WebViewHelper", "js callback already, param: " + str);
                return;
            }
            this.f7308d = true;
            Context context = JPushConstants.mApplicationContext;
            if (context == null && this.f7305a.get() != null) {
                context = this.f7305a.get().getApplicationContext();
            }
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("statusCode");
            String optString = jSONObject.optString("msg");
            if (optInt != 0) {
                Logger.m18387ww("WebViewHelper", "msg tpl load failed, code: " + optInt + ", errMsg: " + optString);
            }
            C1408b.m18203a().m18197a(context, this.f7307c, optInt);
        } catch (Throwable th) {
            Logger.m18388w("WebViewHelper", "[onLoadCallback] parse param error. " + th.getMessage());
        }
    }

    @JavascriptInterface
    public void reportData(String str) {
        try {
            Context context = JPushConstants.mApplicationContext;
            if (context == null && this.f7305a.get() != null) {
                context = this.f7305a.get().getApplicationContext();
            }
            Logger.m18398d("WebViewHelper", "[reportData] report data: " + str);
            String optString = new JSONObject(str).optString("content");
            if (!TextUtils.isEmpty(optString) && this.f7307c != null) {
                C1408b.m18203a().m18196a(context, this.f7307c, optString);
            }
        } catch (Throwable th) {
            Logger.m18388w("WebViewHelper", "[reportData] report data failed. " + th.getMessage());
        }
    }

    @JavascriptInterface
    public void showTitleBar() {
        try {
            if (this.f7305a.get() != null && (this.f7305a.get() instanceof PushActivity)) {
                ((PushActivity) this.f7305a.get()).showTitleBar();
            }
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void showToast(String str) {
        if (this.f7305a.get() != null) {
            Logger.m18398d("WebViewHelper", "Web callback:showToast - " + str);
            Toast.makeText(this.f7305a.get(), str, 1).show();
        }
    }

    @JavascriptInterface
    public void startActivityByIntent(String str, String str2) {
        Context context = JPushConstants.mApplicationContext;
        if (context != null) {
            try {
                Intent intent = new Intent(str);
                intent.addCategory(context.getPackageName());
                intent.putExtra(JPushInterface.EXTRA_EXTRA, str2);
                intent.setFlags(268435456);
                context.startActivity(intent);
            } catch (Throwable unused) {
                Logger.m18394ee("WebViewHelper", "Unhandle intent : " + str);
            }
        }
    }

    @JavascriptInterface
    public void startActivityByName(String str, String str2) {
        Logger.m18398d("WebViewHelper", "activityName = " + str);
        try {
            if (TextUtils.isEmpty(str)) {
                Logger.m18394ee("WebViewHelper", "The activity name is null or empty, Give up..");
            }
            Context context = JPushConstants.mApplicationContext;
            if (context != null) {
                try {
                    Intent intent = new Intent(context, Class.forName(str));
                    intent.putExtra(JPushInterface.EXTRA_ACTIVITY_PARAM, str2);
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                } catch (Exception unused) {
                    Logger.m18394ee("WebViewHelper", "The activity name is invalid, Give up..");
                }
            }
        } catch (Throwable unused2) {
        }
    }

    @JavascriptInterface
    public void startMainActivity(String str) {
        Activity activity = this.f7305a.get();
        if (activity != null) {
            try {
                activity.finish();
                C1320a.m18650c(activity, str);
            } catch (Exception unused) {
                Logger.m18394ee("WebViewHelper", "startMainActivity failed");
            }
        }
    }

    @JavascriptInterface
    public void startPushActivity(String str) {
        try {
            Logger.m18398d("WebViewHelper", "[startPushActivity]:" + str + ",activity:" + this.f7305a.get());
            if (this.f7305a.get() != null && (this.f7305a.get() instanceof PopWinActivity)) {
                ((PopWinActivity) this.f7305a.get()).startPushActivity(str);
            }
        } catch (Throwable unused) {
        }
    }

    @JavascriptInterface
    public void triggerNativeAction(String str) {
        if (this.f7305a.get() == null) {
        }
    }
}
