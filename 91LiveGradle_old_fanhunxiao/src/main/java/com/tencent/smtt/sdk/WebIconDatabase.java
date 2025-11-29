package com.tencent.smtt.sdk;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.webkit.WebIconDatabase;
import com.tencent.smtt.export.external.interfaces.IconListener;

@Deprecated
public class WebIconDatabase {

    /* renamed from: a */
    private static WebIconDatabase f2349a;

    @Deprecated
    /* renamed from: com.tencent.smtt.sdk.WebIconDatabase$a */
    public interface AbstractC4631a {
        /* renamed from: a */
        void mo51941a(String str, Bitmap bitmap);
    }

    private WebIconDatabase() {
    }

    /* renamed from: a */
    private static synchronized WebIconDatabase m2445a() {
        WebIconDatabase webIconDatabase;
        synchronized (WebIconDatabase.class) {
            if (f2349a == null) {
                f2349a = new WebIconDatabase();
            }
            webIconDatabase = f2349a;
        }
        return webIconDatabase;
    }

    public static WebIconDatabase getInstance() {
        return m2445a();
    }

    public void bulkRequestIconForPageUrl(ContentResolver contentResolver, String str, AbstractC4631a aVar) {
    }

    public void close() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebIconDatabase.getInstance().close();
        } else {
            a.mo52501c().mo52554m();
        }
    }

    public void open(String str) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebIconDatabase.getInstance().open(str);
        } else {
            a.mo52501c().mo52522b(str);
        }
    }

    public void releaseIconForPageUrl(String str) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebIconDatabase.getInstance().releaseIconForPageUrl(str);
        } else {
            a.mo52501c().mo52529d(str);
        }
    }

    public void removeAllIcons() {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } else {
            a.mo52501c().mo52552l();
        }
    }

    public void requestIconForPageUrl(String str, final AbstractC4631a aVar) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebIconDatabase.getInstance().requestIconForPageUrl(str, new WebIconDatabase.IconListener() {
                /* class com.tencent.smtt.sdk.WebIconDatabase.C46302 */

                public void onReceivedIcon(String str, Bitmap bitmap) {
                    aVar.mo51941a(str, bitmap);
                }
            });
        } else {
            a.mo52501c().mo52512a(str, new IconListener() {
                /* class com.tencent.smtt.sdk.WebIconDatabase.C46291 */

                @Override // com.tencent.smtt.export.external.interfaces.IconListener
                public void onReceivedIcon(String str, Bitmap bitmap) {
                    aVar.mo51941a(str, bitmap);
                }
            });
        }
    }

    public void retainIconForPageUrl(String str) {
        C4714w a = C4714w.m2839a();
        if (a == null || !a.mo52500b()) {
            android.webkit.WebIconDatabase.getInstance().retainIconForPageUrl(str);
        } else {
            a.mo52501c().mo52527c(str);
        }
    }
}
