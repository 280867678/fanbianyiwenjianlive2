package f.d.h;

import f.d.h.a;
import java.io.Closeable;
import java.util.List;
import java.util.Map;

/* compiled from: NetworkUtils.java */
/* loaded from: classes.dex */
public final class b {
    private b() {
    }

    public static boolean a(String str) {
        return str.equals(a.b.POST) || str.equals("PUT") || str.equals("PATCH");
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a(Map<String, List<String>> map) {
        try {
            return "gzip".equalsIgnoreCase(com.taobao.tao.remotebusiness.b.a(map, a.b.CONTENT_ENCODING));
        } catch (Exception unused) {
            return false;
        }
    }
}
