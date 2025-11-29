package c.a.b.f;

import android.content.Context;
import android.os.SystemClock;
import c.a.b.i.b;
import com.alipay.sdk.util.e;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static long f2612a;

    /* renamed from: c.a.b.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0090a {
        void a(String str);
    }

    public static void a(AbstractC0090a aVar) {
        e.a(aVar);
    }

    public static boolean a(Context context) {
        try {
            b.d().a(context);
            long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (elapsedRealtime - f2612a < 600) {
                return false;
            }
            f2612a = elapsedRealtime;
            com.alipay.sdk.app.c.a.a(context);
            return true;
        } catch (Exception e) {
            e.a(e);
            return false;
        }
    }
}
