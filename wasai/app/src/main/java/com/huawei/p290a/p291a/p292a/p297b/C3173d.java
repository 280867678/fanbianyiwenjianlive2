package com.huawei.p290a.p291a.p292a.p297b;

import android.content.Context;
import android.os.AsyncTask;
import com.huawei.p290a.p291a.p292a.p297b.p298a.AsyncTaskC3166d;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3163a;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3165c;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3168f;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* renamed from: com.huawei.a.a.a.b.d */
/* loaded from: classes.dex */
public class C3173d {

    /* renamed from: a */
    private static final String f15237a = "d";

    /* renamed from: b */
    private static volatile C3174e f15238b;

    private C3173d() {
    }

    /* renamed from: a */
    public static C3174e m9491a(Context context) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
        if (context != null) {
            C3165c.m9517a(context);
            if (f15238b == null) {
                synchronized (C3173d.class) {
                    if (f15238b == null) {
                        InputStream b = C3163a.m9525b(context);
                        if (b == null) {
                            C3168f.m9508b(f15237a, "get assets bks");
                            b = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            C3168f.m9508b(f15237a, "get files bks");
                        }
                        f15238b = new C3174e(b, "");
                        if (!(f15238b == null || f15238b.getAcceptedIssuers() == null)) {
                            String str = f15237a;
                            C3168f.m9509a(str, "first load , ca size is : " + f15238b.getAcceptedIssuers().length);
                        }
                        new AsyncTaskC3166d().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, context);
                    }
                }
            }
            return f15238b;
        }
        throw new NullPointerException("context is null");
    }

    /* renamed from: a */
    public static void m9490a(InputStream inputStream) {
        C3168f.m9508b(f15237a, "update bks");
        if (inputStream != null && f15238b != null) {
            f15238b = new C3174e(inputStream, "");
            C3172c.m9494a(f15238b);
            C3171b.m9499a(f15238b);
            if (f15238b != null && f15238b.getAcceptedIssuers() != null) {
                String str = f15237a;
                C3168f.m9509a(str, "after updata bks , ca size is : " + f15238b.getAcceptedIssuers().length);
            }
        }
    }
}
