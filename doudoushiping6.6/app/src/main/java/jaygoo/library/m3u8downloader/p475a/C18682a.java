package jaygoo.library.m3u8downloader.p475a;

import android.text.TextUtils;
import java.io.File;
import jaygoo.library.m3u8downloader.C18702e;
import jaygoo.library.m3u8downloader.C18708g;
import jaygoo.library.m3u8downloader.p476b.C18688b;

/* renamed from: jaygoo.library.m3u8downloader.a.a */
/* loaded from: classes.dex */
public class C18682a extends C18685b {
    /* renamed from: a */
    public void m14895a() {
        if (!TextUtils.isEmpty(this.f59423a) && !m14893e(this.f59423a)) {
            new Thread(new Runnable() { // from class: jaygoo.library.m3u8downloader.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C18708g.m14757e(C18702e.m14791a().m14779c(), C18682a.this.f59423a);
                    } catch (Exception e) {
                        C18688b.m14881b("M3u8Server encrypt: " + e.getMessage());
                    }
                }
            }).start();
        }
    }

    /* renamed from: b */
    public void m14894b() {
        if (!TextUtils.isEmpty(this.f59423a) && m14893e(this.f59423a)) {
            new Thread(new Runnable() { // from class: jaygoo.library.m3u8downloader.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C18708g.m14756f(C18702e.m14791a().m14779c(), C18682a.this.f59423a);
                    } catch (Exception e) {
                        C18688b.m14881b("M3u8Server decrypt: " + e.getMessage());
                    }
                }
            }).start();
        }
    }

    /* renamed from: e */
    private boolean m14893e(String str) {
        try {
            File file = new File(str);
            if (!file.exists() || !file.isDirectory()) {
                return true;
            }
            for (File file2 : file.listFiles()) {
                if (file2.getName().contains(".ts")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }
}
