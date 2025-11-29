package tencent.p679v4;

import android.os.Build;
import java.util.HashSet;

/* renamed from: tencent.v4.w0 */
/* loaded from: classes.dex */
public final class ExoPlayerLibraryInfo {

    /* renamed from: a */
    public static final HashSet<String> f22121a = new HashSet<>();

    /* renamed from: b */
    public static String f22122b = "goog.exo.core";

    static {
        String.valueOf(Build.VERSION.RELEASE).length();
    }

    /* renamed from: a */
    public static synchronized void m2647a(String str) {
        synchronized (ExoPlayerLibraryInfo.class) {
            if (f22121a.add(str)) {
                String str2 = f22122b;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
                sb.append(str2);
                sb.append(", ");
                sb.append(str);
                f22122b = sb.toString();
            }
        }
    }
}
