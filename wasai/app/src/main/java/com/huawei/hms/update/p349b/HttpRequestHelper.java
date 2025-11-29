package com.huawei.hms.update.p349b;

import android.content.Context;
import com.huawei.hms.p331i.C3416f;
import com.huawei.hms.support.p344d.HMSLog;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.huawei.hms.update.b.b */
/* loaded from: classes.dex */
public class HttpRequestHelper implements IHttpRequestHelper {

    /* renamed from: a */
    private HttpURLConnection f16333a;

    /* renamed from: b */
    private volatile int f16334b = -1;

    @Override // com.huawei.hms.update.p349b.IHttpRequestHelper
    /* renamed from: a */
    public void mo7931a() {
        this.f16334b = -1;
        HttpURLConnection httpURLConnection = this.f16333a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.huawei.hms.update.p349b.IHttpRequestHelper
    /* renamed from: b */
    public void mo7929b() {
        this.f16334b = 1;
    }

    @Override // com.huawei.hms.update.p349b.IHttpRequestHelper
    /* renamed from: a */
    public int mo7930a(String str, OutputStream outputStream, int i, int i2, Context context) throws IOException, CanceledException {
        InputStream inputStream = null;
        try {
            m7933a(str, context);
            this.f16333a.setRequestMethod("GET");
            if (i > 0) {
                HttpURLConnection httpURLConnection = this.f16333a;
                httpURLConnection.addRequestProperty("Range", "bytes=" + i + "-" + i2);
            }
            int responseCode = this.f16333a.getResponseCode();
            if ((i > 0 && responseCode == 206) || (i <= 0 && responseCode == 200)) {
                inputStream = this.f16333a.getInputStream();
                m7934a(new BufferedInputStream(inputStream, 4096), outputStream);
                outputStream.flush();
            }
            return responseCode;
        } finally {
            C3416f.m8270a(inputStream);
        }
    }

    /* renamed from: a */
    private void m7933a(String str, Context context) throws IOException {
        if (this.f16334b == 0) {
            HMSLog.m7975d("HttpRequestHelper", "Not allowed to repeat open http(s) connection.");
        }
        this.f16333a = (HttpURLConnection) new URL(str).openConnection();
        HttpURLConnection httpURLConnection = this.f16333a;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsUtils.m7932a((HttpsURLConnection) httpURLConnection, context);
        }
        this.f16333a.setConnectTimeout(30000);
        this.f16333a.setReadTimeout(30000);
        this.f16333a.setDoInput(true);
        this.f16333a.setDoOutput(true);
        this.f16333a.setUseCaches(false);
        this.f16333a.setInstanceFollowRedirects(true);
        this.f16334b = 0;
    }

    /* renamed from: a */
    private void m7934a(InputStream inputStream, OutputStream outputStream) throws IOException, CanceledException {
        byte[] bArr = new byte[4096];
        do {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        } while (this.f16334b != 1);
        throw new CanceledException("HTTP(s) request was canceled.");
    }
}
