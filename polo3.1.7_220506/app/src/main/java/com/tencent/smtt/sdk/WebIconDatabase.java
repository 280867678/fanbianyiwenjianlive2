package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase;
import com.tencent.smtt.export.external.interfaces.IconListener;

@Deprecated
/* loaded from: classes2.dex */
public class WebIconDatabase {

    /* renamed from: a */
    public static WebIconDatabase f11004a;

    @Deprecated
    /* renamed from: com.tencent.smtt.sdk.WebIconDatabase$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3694a {
        /* renamed from: a */
        void m11858a(String str, Bitmap bitmap);
    }

    /* renamed from: a */
    public static synchronized WebIconDatabase m11859a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (f11004a == null) {
                f11004a = new WebIconDatabase();
            }
            webIconDatabase = f11004a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return m11859a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, AbstractC3694a aVar) {
    }

    public void close() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.m11461c().m11409m();
        }
    }

    public void open(String str) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.m11461c().m11440b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.m11461c().m11431d(str);
        }
    }

    public void removeAllIcons() {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.m11461c().m11411l();
        }
    }

    public void requestIconForPageUrl(String str, final AbstractC3694a aVar) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new WebIconDatabase.IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.2
                @Override // android.webkit.WebIconDatabase.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m11858a(str2, bitmap);
                }
            });
        } else {
            a.m11461c().m11449a(str, new IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.1
                @Override // com.tencent.smtt.export.external.interfaces.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m11858a(str2, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        C3777w a = C3777w.m11466a();
        if (a == null || !a.m11463b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.m11461c().m11435c(str);
        }
    }
}
