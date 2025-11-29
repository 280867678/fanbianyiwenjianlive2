package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase;
import com.tencent.smtt.export.external.interfaces.IconListener;

@Deprecated
/* loaded from: classes9.dex */
public class WebIconDatabase {

    /* renamed from: a */
    private static WebIconDatabase f3599a;

    @Deprecated
    /* renamed from: com.tencent.smtt.sdk.WebIconDatabase$a */
    /* loaded from: classes9.dex */
    public interface AbstractC8532a {
        /* renamed from: a */
        void m918a(String str, Bitmap bitmap);
    }

    private WebIconDatabase() {
    }

    /* renamed from: a */
    private static synchronized WebIconDatabase m919a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (f3599a == null) {
                f3599a = new WebIconDatabase();
            }
            webIconDatabase = f3599a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return m919a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, AbstractC8532a aVar) {
    }

    public void close() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.m521c().m469m();
        }
    }

    public void open(String str) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.m521c().m500b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.m521c().m491d(str);
        }
    }

    public void removeAllIcons() {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.m521c().m471l();
        }
    }

    public void requestIconForPageUrl(String str, final AbstractC8532a aVar) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new WebIconDatabase.IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.2
                @Override // android.webkit.WebIconDatabase.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m918a(str2, bitmap);
                }
            });
        } else {
            a.m521c().m509a(str, new IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.1
                @Override // com.tencent.smtt.export.external.interfaces.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m918a(str2, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        C8615w a = C8615w.m526a();
        if (a == null || !a.m523b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.m521c().m495c(str);
        }
    }
}
