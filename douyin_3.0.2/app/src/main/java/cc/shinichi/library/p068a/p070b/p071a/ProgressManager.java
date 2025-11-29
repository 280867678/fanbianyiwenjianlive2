package cc.shinichi.library.p068a.p070b.p071a;

import android.text.TextUtils;
import cc.shinichi.library.p068a.SSLSocketClient;
import cc.shinichi.library.p068a.p070b.p071a.ProgressResponseBody;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* renamed from: cc.shinichi.library.a.b.a.b */
/* loaded from: classes.dex */
public class ProgressManager {

    /* renamed from: b */
    private static Map<String, OnProgressListener> f8596b = Collections.synchronizedMap(new HashMap());

    /* renamed from: a */
    public static final ProgressResponseBody.AbstractC1231a f8595a = new ProgressResponseBody.AbstractC1231a() { // from class: cc.shinichi.library.a.b.a.b.1
        @Override // cc.shinichi.library.p068a.p070b.p071a.ProgressResponseBody.AbstractC1231a
        /* renamed from: a */
        public void mo30377a(String str, long j, long j2) {
            OnProgressListener b = ProgressManager.m30382b(str);
            if (b != null) {
                int i = (int) (((((float) j) * 1.0f) / ((float) j2)) * 100.0f);
                boolean z = i >= 100;
                b.mo6351a(str, z, i, j, j2);
                if (z) {
                    ProgressManager.m30384a(str);
                }
            }
        }
    };

    private ProgressManager() {
    }

    /* renamed from: a */
    public static OkHttpClient m30385a() {
        OkHttpClient.C6519a aVar = new OkHttpClient.C6519a();
        aVar.m839b(new Interceptor() { // from class: cc.shinichi.library.a.b.a.b.2
            @Override // okhttp3.Interceptor
            /* renamed from: a */
            public C6415ad mo544a(Interceptor.AbstractC6515a aVar2) throws IOException {
                C6410ab a = aVar2.mo951a();
                C6415ad a2 = aVar2.mo949a(a);
                return a2.m1845i().m1827a(new ProgressResponseBody(a.m1892a().toString(), ProgressManager.f8595a, a2.m1846h())).m1836a();
            }
        }).m858a(SSLSocketClient.m30376a()).m859a(SSLSocketClient.m30375b());
        aVar.m843b(30L, TimeUnit.SECONDS);
        aVar.m833d(30L, TimeUnit.SECONDS);
        aVar.m836c(30L, TimeUnit.SECONDS);
        return aVar.m837c();
    }

    /* renamed from: a */
    public static void m30383a(String str, OnProgressListener aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            f8596b.put(str, aVar);
            aVar.mo6351a(str, false, 1, 0L, 0L);
        }
    }

    /* renamed from: a */
    public static void m30384a(String str) {
        if (!TextUtils.isEmpty(str)) {
            f8596b.remove(str);
        }
    }

    /* renamed from: b */
    public static OnProgressListener m30382b(String str) {
        Map<String, OnProgressListener> map;
        OnProgressListener aVar;
        if (TextUtils.isEmpty(str) || (map = f8596b) == null || map.size() == 0 || (aVar = f8596b.get(str)) == null) {
            return null;
        }
        return aVar;
    }
}
