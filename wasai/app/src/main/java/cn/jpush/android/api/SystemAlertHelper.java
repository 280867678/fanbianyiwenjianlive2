package cn.jpush.android.api;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageButton;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p162ui.C1493a;
import cn.jpush.android.webview.bridge.C1518a;
import cn.jpush.android.webview.bridge.HostJsScope;
import java.io.IOException;
import java.io.InputStream;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes.dex */
public class SystemAlertHelper {

    /* renamed from: a */
    private static int f6551a = 400;

    /* renamed from: b */
    private static int f6552b = 600;

    /* renamed from: c */
    private static ImageButton f6553c;

    /* renamed from: d */
    private static WindowManager f6554d;

    /* renamed from: e */
    private static WebView f6555e;

    /* renamed from: a */
    private static DisplayMetrics m18567a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics == null) {
            return null;
        }
        Logger.m18398d("SystemAlertHelper", "width : " + displayMetrics.widthPixels);
        Logger.m18398d("SystemAlertHelper", "height : " + displayMetrics.heightPixels);
        Logger.m18398d("SystemAlertHelper", "density : " + displayMetrics.density);
        Logger.m18398d("SystemAlertHelper", "densityDpi : " + displayMetrics.densityDpi);
        Logger.m18398d("SystemAlertHelper", "xdpi : " + displayMetrics.xdpi);
        Logger.m18398d("SystemAlertHelper", "ydpi : " + displayMetrics.ydpi);
        return displayMetrics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m18561b(Context context, WindowManager windowManager, WebView webView, ImageButton imageButton) {
        int i;
        int i2;
        DisplayMetrics a = m18567a(context);
        if (a != null) {
            f6551a = (a.widthPixels * 3) / 4;
            f6552b = a.heightPixels / 2;
            i2 = f6551a / 2;
            i = -(f6552b / 2);
        } else {
            i2 = 200;
            i = -300;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.format = 1;
        layoutParams.gravity = 17;
        layoutParams.type = 2003;
        layoutParams.flags |= 552;
        layoutParams.width = f6551a;
        layoutParams.height = f6552b;
        layoutParams.x = -1;
        layoutParams.y = -1;
        windowManager.addView(webView, layoutParams);
        imageButton.setBackgroundColor(context.getResources().getColor(17170445));
        imageButton.setImageBitmap(getImageFromAssetsFile(context, "jpush_close.png"));
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.y = i;
        layoutParams.x = i2;
        windowManager.addView(imageButton, layoutParams);
    }

    public static void close() {
        WindowManager windowManager = f6554d;
        if (windowManager != null) {
            try {
                if (f6555e != null) {
                    windowManager.removeView(f6555e);
                }
                if (f6553c != null) {
                    f6554d.removeView(f6553c);
                }
            } catch (Throwable unused) {
            }
            f6554d = null;
            f6555e = null;
            f6553c = null;
        }
    }

    public static Bitmap getImageFromAssetsFile(Context context, String str) {
        Bitmap bitmap = null;
        try {
            InputStream open = context.getResources().getAssets().open(str);
            bitmap = BitmapFactory.decodeStream(open);
            open.close();
            return bitmap;
        } catch (IOException e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    public static int getWindowHeight() {
        return f6552b;
    }

    public static int getWindowWidth() {
        return f6551a;
    }

    public static void startActivityByName(WebView webView, String str, String str2) {
        Context appContext;
        Logger.m18398d("SystemAlertHelper", "action --- startActivityByName--------activityName : " + str + "----- params : " + str2);
        if (TextUtils.isEmpty(str)) {
            Logger.m18394ee("SystemAlertHelper", "The activity name is null or empty, Give up..");
        }
        if (webView != null && (appContext = JPushConstants.getAppContext(webView.getContext())) != null) {
            try {
                Class<?> cls = Class.forName(str);
                if (cls != null) {
                    Intent intent = new Intent(webView.getContext(), cls);
                    intent.putExtra(JPushInterface.EXTRA_ACTIVITY_PARAM, str2);
                    intent.setFlags(268435456);
                    appContext.startActivity(intent);
                    close();
                }
            } catch (Exception unused) {
                Logger.m18394ee("SystemAlertHelper", "The activity name is invalid, Give up..");
            }
        }
    }

    public static void systemAlert() {
    }

    public static void systemAlert(final Context context, final C1356d dVar) {
        new Handler(Looper.getMainLooper()).post(new AbstractRunnableC1327e("SystemAlertHelper#systemAlert") { // from class: cn.jpush.android.api.SystemAlertHelper.1
            @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
            @SuppressLint({"NewApi"})
            /* renamed from: a */
            public void mo17533a() {
                String str = dVar.f6637U;
                if (TextUtils.isEmpty(str)) {
                    Logger.m18396e("SystemAlertHelper", " not Rich Notification");
                    return;
                }
                WindowManager unused = SystemAlertHelper.f6554d = (WindowManager) context.getSystemService("window");
                WebView unused2 = SystemAlertHelper.f6555e = new WebView(context);
                ImageButton unused3 = SystemAlertHelper.f6553c = new ImageButton(context);
                SystemAlertHelper.m18561b(context, SystemAlertHelper.f6554d, SystemAlertHelper.f6555e, SystemAlertHelper.f6553c);
                SystemAlertHelper.f6555e.setHorizontalScrollBarEnabled(false);
                SystemAlertHelper.f6555e.setVerticalScrollBarEnabled(false);
                SystemAlertHelper.f6555e.setScrollbarFadingEnabled(true);
                SystemAlertHelper.f6555e.setScrollBarStyle(NTLMConstants.FLAG_UNIDENTIFIED_8);
                C1320a.m18667a(SystemAlertHelper.f6555e.getSettings());
                C1320a.m18666a(SystemAlertHelper.f6555e);
                SystemAlertHelper.f6555e.setWebChromeClient(new C1518a("JPushWeb", HostJsScope.class, null, null));
                SystemAlertHelper.f6555e.setWebViewClient(new C1493a(dVar, context));
                if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
                    SystemAlertHelper.f6555e.loadUrl(str);
                }
                SystemAlertHelper.f6553c.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.api.SystemAlertHelper.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        SystemAlertHelper.close();
                    }
                });
            }
        });
    }
}
