package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase;
import com.tencent.smtt.export.external.interfaces.IconListener;

@Deprecated
/* loaded from: classes4.dex */
public class WebIconDatabase {

    /* renamed from: a */
    public static WebIconDatabase f1569a;

    @Deprecated
    /* renamed from: com.tencent.smtt.sdk.WebIconDatabase$a */
    /* loaded from: classes4.dex */
    public interface AbstractC2578a {
        /* renamed from: a */
        void m769a(String str, Bitmap bitmap);
    }

    /* renamed from: a */
    public static synchronized WebIconDatabase m770a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (f1569a == null) {
                f1569a = new WebIconDatabase();
            }
            webIconDatabase = f1569a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return m770a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, AbstractC2578a aVar) {
    }

    public void close() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.m349c().m297m();
        }
    }

    public void open(String str) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.m349c().m328b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.m349c().m319d(str);
        }
    }

    public void removeAllIcons() {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.m349c().m299l();
        }
    }

    public void requestIconForPageUrl(String str, final AbstractC2578a aVar) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new WebIconDatabase.IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.2
                @Override // android.webkit.WebIconDatabase.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m769a(str2, bitmap);
                }
            });
        } else {
            a.m349c().m337a(str, new IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.1
                @Override // com.tencent.smtt.export.external.interfaces.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m769a(str2, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        C2661x a = C2661x.m354a();
        if (a == null || !a.m351b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.m349c().m323c(str);
        }
    }
}
