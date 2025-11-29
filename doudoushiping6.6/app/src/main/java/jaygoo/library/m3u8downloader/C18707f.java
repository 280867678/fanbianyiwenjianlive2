package jaygoo.library.m3u8downloader;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import jaygoo.library.m3u8downloader.p476b.C18691e;

/* renamed from: jaygoo.library.m3u8downloader.f */
/* loaded from: classes3.dex */
public class C18707f {

    /* renamed from: a */
    private static final String f59511a = "TAG_SAVE_DIR_M3U8";

    /* renamed from: b */
    private static final String f59512b = "TAG_THREAD_COUNT_M3U8";

    /* renamed from: c */
    private static final String f59513c = "TAG_CONN_TIMEOUT_M3U8";

    /* renamed from: d */
    private static final String f59514d = "TAG_READ_TIMEOUT_M3U8";

    /* renamed from: e */
    private static final String f59515e = "TAG_DEBUG_M3U8";

    /* renamed from: a */
    public static C18707f m14770a(Context context) {
        C18691e.m14862a(context);
        return new C18707f();
    }

    /* renamed from: a */
    public C18707f m14769a(String str) {
        C18691e.m14856a(f59511a, str);
        return this;
    }

    /* renamed from: a */
    public static String m14772a() {
        return C18691e.m14848b(f59511a, Environment.getExternalStorageDirectory().getPath() + File.separator + "M3u8Downloader");
    }

    /* renamed from: a */
    public C18707f m14771a(int i) {
        if (i > 5) {
            i = 5;
        }
        if (i <= 0) {
            i = 1;
        }
        C18691e.m14859a(f59512b, i);
        return this;
    }

    /* renamed from: b */
    public static int m14767b() {
        return C18691e.m14850b(f59512b, 3);
    }

    /* renamed from: b */
    public C18707f m14766b(int i) {
        C18691e.m14859a(f59513c, i);
        return this;
    }

    /* renamed from: c */
    public static int m14765c() {
        return C18691e.m14850b(f59513c, 10000);
    }

    /* renamed from: c */
    public C18707f m14764c(int i) {
        C18691e.m14859a(f59514d, i);
        return this;
    }

    /* renamed from: d */
    public static int m14763d() {
        return C18691e.m14850b(f59514d, 1800000);
    }

    /* renamed from: a */
    public C18707f m14768a(boolean z) {
        C18691e.m14854a(f59515e, z);
        return this;
    }

    /* renamed from: e */
    public static boolean m14762e() {
        return C18691e.m14846b(f59515e, false);
    }
}
