package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase;
import com.tencent.smtt.export.external.interfaces.IconListener;

@Deprecated
/* loaded from: classes5.dex */
public class WebIconDatabase {

    /* renamed from: a */
    private static WebIconDatabase f46056a;

    @Deprecated
    /* renamed from: com.tencent.smtt.sdk.WebIconDatabase$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13170a {
        /* renamed from: a */
        void m27119a(String str, Bitmap bitmap);
    }

    private WebIconDatabase() {
    }

    /* renamed from: a */
    private static synchronized WebIconDatabase m27120a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (f46056a == null) {
                f46056a = new WebIconDatabase();
            }
            webIconDatabase = f46056a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return m27120a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, AbstractC13170a aVar) {
    }

    public void close() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.m26722c().m26670m();
        }
    }

    public void open(String str) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.m26722c().m26701b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.m26722c().m26692d(str);
        }
    }

    public void removeAllIcons() {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.m26722c().m26672l();
        }
    }

    public void requestIconForPageUrl(String str, final AbstractC13170a aVar) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new WebIconDatabase.IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.2
                @Override // android.webkit.WebIconDatabase.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m27119a(str2, bitmap);
                }
            });
        } else {
            a.m26722c().m26710a(str, new IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.1
                @Override // com.tencent.smtt.export.external.interfaces.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m27119a(str2, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        C13253w a = C13253w.m26727a();
        if (a == null || !a.m26724b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.m26722c().m26696c(str);
        }
    }
}
