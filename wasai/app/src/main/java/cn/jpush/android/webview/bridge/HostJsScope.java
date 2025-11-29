package cn.jpush.android.webview.bridge;

import android.webkit.WebView;
import cn.jpush.android.api.SystemAlertHelper;

/* loaded from: classes.dex */
public class HostJsScope {

    /* renamed from: a */
    private static C1521d f7296a;

    public static void click(WebView webView, String str, String str2, String str3) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.click(str, str2, str3);
        }
    }

    public static void close(WebView webView) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.close();
        }
    }

    public static void createShortcut(WebView webView, String str, String str2, String str3) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.createShortcut(str, str2, str3);
        }
    }

    public static void download(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.download(str);
        }
    }

    public static void download(WebView webView, String str, String str2) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.download(str, str2);
        }
    }

    public static void download(WebView webView, String str, String str2, String str3) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.download(str, str2, str3);
        }
    }

    public static void executeMsgMessage(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.executeMsgMessage(str);
        }
    }

    public static String getDevInfo(WebView webView) {
        C1521d dVar = f7296a;
        return dVar != null ? dVar.getDevInfo() : "";
    }

    public static String getTplData(WebView webView) {
        C1521d dVar = f7296a;
        return dVar != null ? dVar.getTplData() : "";
    }

    public static void inAppClick(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.inAppClick(str);
        }
    }

    public static void onLoadCallback(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.onLoadCallback(str);
        }
    }

    public static void reportData(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.reportData(str);
        }
    }

    public static void setWebViewHelper(C1521d dVar) {
        if (dVar != null) {
            f7296a = dVar;
        }
    }

    public static void showTitleBar(WebView webView) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.showTitleBar();
        }
    }

    public static void showToast(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.showToast(str);
        }
    }

    public static void startActivityByIntent(WebView webView, String str, String str2) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.startActivityByIntent(str, str2);
        }
    }

    public static void startActivityByName(WebView webView, String str, String str2) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.startActivityByName(str, str2);
        }
    }

    public static void startActivityByNameWithSystemAlert(WebView webView, String str, String str2) {
        SystemAlertHelper.startActivityByName(webView, str, str2);
    }

    public static void startMainActivity(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.startMainActivity(str);
        }
    }

    public static void startPushActivity(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.startPushActivity(str);
        }
    }

    public static void triggerNativeAction(WebView webView, String str) {
        C1521d dVar = f7296a;
        if (dVar != null) {
            dVar.triggerNativeAction(str);
        }
    }
}
