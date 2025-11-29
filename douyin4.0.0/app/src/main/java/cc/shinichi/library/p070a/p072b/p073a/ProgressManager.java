package cc.shinichi.library.p070a.p072b.p073a;

import android.text.TextUtils;
import cc.shinichi.library.p070a.SSLSocketClient;
import cc.shinichi.library.p070a.p072b.p073a.ProgressResponseBody;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* renamed from: cc.shinichi.library.a.b.a.b */
/* loaded from: classes.dex */
public class ProgressManager {

    /* renamed from: b */
    private static Map<String, OnProgressListener> f10120b = Collections.synchronizedMap(new HashMap());

    /* renamed from: a */
    public static final ProgressResponseBody.AbstractC1436a f10119a = new ProgressResponseBody.AbstractC1436a() { // from class: cc.shinichi.library.a.b.a.b.1
        @Override // cc.shinichi.library.p070a.p072b.p073a.ProgressResponseBody.AbstractC1436a
        /* renamed from: a */
        public void mo34234a(String str, long j, long j2) {
            OnProgressListener b = ProgressManager.m34239b(str);
            if (b != null) {
                int i = (int) (((((float) j) * 1.0f) / ((float) j2)) * 100.0f);
                boolean z = i >= 100;
                b.mo6384a(str, z, i, j, j2);
                if (z) {
                    ProgressManager.m34241a(str);
                }
            }
        }
    };

    private ProgressManager() {
    }

    /* renamed from: a */
    public static OkHttpClient m34242a() {
        OkHttpClient.C7587a aVar = new OkHttpClient.C7587a();
        aVar.m839b(new Interceptor() { // from class: cc.shinichi.library.a.b.a.b.2
            @Override // okhttp3.Interceptor
            /* renamed from: a */
            public C7483ad mo544a(Interceptor.AbstractC7583a aVar2) throws IOException {
                C7478ab a = aVar2.mo951a();
                C7483ad a2 = aVar2.mo949a(a);
                return a2.m1845i().m1827a(new ProgressResponseBody(a.m1892a().toString(), ProgressManager.f10119a, a2.m1846h())).m1836a();
            }
        }).m858a(SSLSocketClient.m34233a()).m859a(SSLSocketClient.m34232b());
        aVar.m843b(30L, TimeUnit.SECONDS);
        aVar.m833d(30L, TimeUnit.SECONDS);
        aVar.m836c(30L, TimeUnit.SECONDS);
        return aVar.m837c();
    }

    /* renamed from: a */
    public static void m34240a(String str, OnProgressListener aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            f10120b.put(str, aVar);
            aVar.mo6384a(str, false, 1, 0L, 0L);
        }
    }

    /* renamed from: a */
    public static void m34241a(String str) {
        if (!TextUtils.isEmpty(str)) {
            f10120b.remove(str);
        }
    }

    /* renamed from: b */
    public static OnProgressListener m34239b(String str) {
        Map<String, OnProgressListener> map;
        OnProgressListener aVar;
        if (TextUtils.isEmpty(str) || (map = f10120b) == null || map.size() == 0 || (aVar = f10120b.get(str)) == null) {
            return null;
        }
        return aVar;
    }
}
