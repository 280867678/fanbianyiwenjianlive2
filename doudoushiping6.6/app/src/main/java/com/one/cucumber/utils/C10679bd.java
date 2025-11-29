package com.one.cucumber.utils;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.webkit.WebView;
import com.one.cucumber.base.BaseApplication;
import java.io.File;

/* renamed from: com.one.cucumber.utils.bd */
/* loaded from: classes4.dex */
public class C10679bd {

    /* renamed from: a */
    public static final String f36268a = "key_font_size";

    /* renamed from: b */
    public static final String f36269b = "key_have_set_font_size";

    /* renamed from: c */
    private static final String f36270c = "bd";

    /* renamed from: d */
    private static final String f36271d = "/webcache";

    /* renamed from: e */
    private static final int f36272e = 31457280;

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: a */
    public static void m36353a(@AbstractC0208af WebView webView, int i) {
    }

    /* renamed from: a */
    public static void m36354a(Context context) {
        File file = new File(BaseApplication.application().getCacheDir() + f36271d);
        if (file.exists()) {
            m36352a(file);
        }
        try {
            context.deleteDatabase("webview.db");
            context.deleteDatabase("webviewCache.db");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m36352a(File file) {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m36352a(file2);
                }
                file.delete();
                return;
            }
            file.delete();
        }
    }
}
