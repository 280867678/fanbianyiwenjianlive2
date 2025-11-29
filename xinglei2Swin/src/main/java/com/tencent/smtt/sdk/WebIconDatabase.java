package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase.IconListener;

@Deprecated
public class WebIconDatabase {
    private static WebIconDatabase a;

    @Deprecated
    public interface a {
        void a(String str, Bitmap bitmap);
    }

    private WebIconDatabase() {
    }

    private static synchronized WebIconDatabase a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (a == null) {
                a = new WebIconDatabase();
            }
            webIconDatabase = a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, a aVar) {
    }

    public void close() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.c().m();
        }
    }

    public void open(String str) {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.c().b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.c().d(str);
        }
    }

    public void removeAllIcons() {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.c().l();
        }
    }

    public void requestIconForPageUrl(String str, final a aVar) {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new IconListener(this) {
                final /* synthetic */ WebIconDatabase b;

                public void onReceivedIcon(String str, Bitmap bitmap) {
                    aVar.a(str, bitmap);
                }
            });
        } else {
            a.c().a(str, new com.tencent.smtt.export.external.interfaces.IconListener(this) {
                final /* synthetic */ WebIconDatabase b;

                public void onReceivedIcon(String str, Bitmap bitmap) {
                    aVar.a(str, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        w a = w.a();
        if (a == null || !a.b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.c().c(str);
        }
    }
}
