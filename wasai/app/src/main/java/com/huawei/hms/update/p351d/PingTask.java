package com.huawei.hms.update.p351d;

import android.content.Context;
import android.os.AsyncTask;
import com.huawei.hms.support.p344d.HMSLog;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.huawei.hms.update.d.c */
/* loaded from: classes.dex */
public final class PingTask {

    /* renamed from: a */
    private static boolean f16343a = false;

    /* renamed from: b */
    private CountDownLatch f16344b;

    /* renamed from: a */
    public boolean m7908a(long j, TimeUnit timeUnit, String str) {
        if (f16343a) {
            HMSLog.m7977b("PingTask", "ping google return cache");
            return true;
        }
        HMSLog.m7977b("PingTask", "start ping goole");
        this.f16344b = new CountDownLatch(1);
        new AsyncTaskC3453a(str).execute(new Context[0]);
        try {
            if (!this.f16344b.await(j, timeUnit)) {
                HMSLog.m7977b("PingTask", "await time out");
                return false;
            }
            HMSLog.m7977b("PingTask", "await:isReachable:" + f16343a);
            return f16343a;
        } catch (InterruptedException unused) {
            HMSLog.m7975d("PingTask", "await:InterruptedException:");
            return false;
        }
    }

    /* compiled from: PingTask.java */
    /* renamed from: com.huawei.hms.update.d.c$a */
    /* loaded from: classes.dex */
    private class AsyncTaskC3453a extends AsyncTask<Context, Integer, Boolean> {

        /* renamed from: b */
        private String f16346b;

        public AsyncTaskC3453a(String str) {
            this.f16346b = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(Context... contextArr) {
            boolean z = false;
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(this.f16346b).openConnection();
                if (httpsURLConnection != null) {
                    httpsURLConnection.setRequestMethod("GET");
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.setInstanceFollowRedirects(true);
                    int responseCode = httpsURLConnection.getResponseCode();
                    HMSLog.m7977b("PingTask", "GET google result:" + responseCode);
                    z = true;
                }
            } catch (IOException unused) {
                HMSLog.m7975d("PingTask", "GET google result:safe exception");
            } catch (RuntimeException unused2) {
                HMSLog.m7975d("PingTask", "GET google result:RuntimeException");
            } catch (Exception unused3) {
                HMSLog.m7975d("PingTask", "GET google result:Exception");
            }
            boolean unused4 = PingTask.f16343a = z;
            PingTask.this.f16344b.countDown();
            return Boolean.valueOf(z);
        }
    }
}
