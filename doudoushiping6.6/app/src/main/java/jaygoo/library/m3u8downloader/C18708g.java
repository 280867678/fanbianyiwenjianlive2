package jaygoo.library.m3u8downloader;

import android.text.TextUtils;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.io.File;
import jaygoo.library.m3u8downloader.p476b.C18687a;
import jaygoo.library.m3u8downloader.p476b.C18690d;

/* renamed from: jaygoo.library.m3u8downloader.g */
/* loaded from: classes.dex */
public class C18708g {
    /* renamed from: a */
    public static void m14761a(String str, String str2) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            C18690d.m14864b(C18687a.m14886a(str, C18690d.m14871a(str2)), str2);
        }
    }

    /* renamed from: b */
    public static void m14760b(String str, String str2) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            C18690d.m14864b(C18687a.m14883b(str, C18690d.m14871a(str2)), str2);
        }
    }

    /* renamed from: c */
    public static String m14759c(String str, String str2) throws Exception {
        return TextUtils.isEmpty(str) ? str2 : C18687a.m14885a(C18687a.m14887a(str, str2));
    }

    /* renamed from: d */
    public static String m14758d(String str, String str2) throws Exception {
        return TextUtils.isEmpty(str) ? str2 : new String(C18687a.m14883b(str, C18687a.m14888a(str2)));
    }

    /* renamed from: e */
    public static void m14757e(String str, String str2) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str2);
            if (file.exists() && file.isDirectory()) {
                File[] listFiles = file.listFiles();
                for (int i = 0; i < listFiles.length; i++) {
                    if (!listFiles[i].getName().contains(IjkMediaMeta.IJKM_KEY_M3U8)) {
                        listFiles[i].renameTo(new File(str2, m14759c(str, listFiles[i].getName())));
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public static void m14756f(String str, String str2) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str2);
            if (file.exists() && file.isDirectory()) {
                File[] listFiles = file.listFiles();
                for (int i = 0; i < listFiles.length; i++) {
                    if (!listFiles[i].getName().contains(IjkMediaMeta.IJKM_KEY_M3U8)) {
                        listFiles[i].renameTo(new File(str2, m14758d(str, listFiles[i].getName())));
                    }
                }
            }
        }
    }
}
