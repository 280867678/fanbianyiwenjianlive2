package d.c.b.a;

import android.content.Context;
import android.text.TextUtils;
import d.c.b.a.e.n;
import d.c.b.a.e.o;
import d.c.b.a.e.q;
import d.c.b.a.e.r;
import d.c.b.a.g.a;
import java.io.File;

/* compiled from: AdNetSdk.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static q f7362a;

    /* renamed from: b  reason: collision with root package name */
    private static String f7363b;

    public static o a(Context context, a aVar) {
        return n.a(context, aVar);
    }

    public static String a(Context context) {
        try {
            if (TextUtils.isEmpty(f7363b)) {
                File file = new File(context.getCacheDir(), "VAdNetSdk");
                file.mkdirs();
                f7363b = file.getAbsolutePath();
            }
        } catch (Throwable th) {
            r.a(th, "init adnetsdk default directory error ", new Object[0]);
        }
        return f7363b;
    }

    public static void a(q qVar) {
        f7362a = qVar;
    }
}
