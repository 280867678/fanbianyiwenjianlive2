package e.n.a.i;

import android.text.TextUtils;
import e.n.a.i.f;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: ProgressManager.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    public static OkHttpClient f11475b;

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, d> f11474a = Collections.synchronizedMap(new HashMap());

    /* renamed from: c  reason: collision with root package name */
    public static final f.b f11476c = a.f11471a;

    public static OkHttpClient a() {
        if (f11475b == null) {
            f11475b = new OkHttpClient.Builder().addNetworkInterceptor(b.f11472a).build();
        }
        return f11475b;
    }

    public static void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            f11474a.remove(str);
        }
    }

    public static /* synthetic */ Response a(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        return proceed.newBuilder().body(new f(request.url().toString(), f11476c, proceed.body())).build();
    }

    public static /* synthetic */ void a(String str, long j, long j2) {
        d a2 = a(str);
        if (a2 != null) {
            int i2 = (int) (((((float) j) * 1.0f) / ((float) j2)) * 100.0f);
            boolean z = i2 >= 100;
            a2.a(z, i2, j, j2);
            if (z) {
                b(str);
            }
        }
    }

    public static d a(String str) {
        Map<String, d> map;
        d dVar;
        if (TextUtils.isEmpty(str) || (map = f11474a) == null || map.size() == 0 || (dVar = f11474a.get(str)) == null) {
            return null;
        }
        return dVar;
    }
}
