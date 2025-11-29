package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase;
import com.tencent.smtt.export.external.interfaces.IconListener;

@Deprecated
/* loaded from: classes2.dex */
public class WebIconDatabase {

    /* renamed from: a */
    public static WebIconDatabase f33419a;

    @Deprecated
    /* renamed from: com.tencent.smtt.sdk.WebIconDatabase$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4795a {
        /* renamed from: a */
        void m8079a(String str, Bitmap bitmap);
    }

    /* renamed from: a */
    public static synchronized WebIconDatabase m8080a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (f33419a == null) {
                f33419a = new WebIconDatabase();
            }
            webIconDatabase = f33419a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return m8080a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, AbstractC4795a aVar) {
    }

    public void close() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.m7798c().m7687m();
        }
    }

    public void open(String str) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.m7798c().m7718b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.m7798c().m7709d(str);
        }
    }

    public void removeAllIcons() {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.m7798c().m7689l();
        }
    }

    public void requestIconForPageUrl(String str, final AbstractC4795a aVar) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new WebIconDatabase.IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.2
                @Override // android.webkit.WebIconDatabase.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m8079a(str2, bitmap);
                }
            });
        } else {
            a.m7798c().m7727a(str, new IconListener() { // from class: com.tencent.smtt.sdk.WebIconDatabase.1
                @Override // com.tencent.smtt.export.external.interfaces.IconListener
                public void onReceivedIcon(String str2, Bitmap bitmap) {
                    aVar.m8079a(str2, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        C4851u a = C4851u.m7803a();
        if (a == null || !a.m7800b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.m7798c().m7713c(str);
        }
    }
}
