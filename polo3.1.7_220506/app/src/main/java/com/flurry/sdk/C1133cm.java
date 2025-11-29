package com.flurry.sdk;

import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import com.flurry.sdk.C1120cc;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.flurry.sdk.cm */
/* loaded from: classes.dex */
public final class C1133cm extends AbstractRunnableC1136cp {

    /* renamed from: i */
    public static String f2587i;

    /* renamed from: j */
    public HttpsURLConnection f2588j;

    /* renamed from: k */
    public String f2589k;

    /* renamed from: l */
    public boolean f2590l;

    public C1133cm(String str) {
        this.f2592a = str;
        f2587i = "Flurry-Config/1.0 (Android " + Build.VERSION.RELEASE + "/" + Build.ID + ")";
    }

    @Override // com.flurry.sdk.AbstractRunnableC1136cp
    /* renamed from: a */
    public final InputStream mo19644a() throws IOException {
        Throwable th;
        OutputStream outputStream;
        BufferedWriter bufferedWriter;
        this.f2588j = (HttpsURLConnection) new URL(this.f2592a).openConnection();
        this.f2588j.setReadTimeout(10000);
        this.f2588j.setConnectTimeout(15000);
        this.f2588j.setRequestMethod("POST");
        this.f2588j.setRequestProperty("User-Agent", f2587i);
        this.f2588j.setRequestProperty("Content-Type", HttpConstants.ContentType.JSON);
        this.f2588j.setDoInput(true);
        this.f2588j.setDoOutput(true);
        TrafficStats.setThreadStatsTag(1234);
        this.f2588j.connect();
        C1166dg.m19559a(this.f2588j);
        this.f2594c = UUID.randomUUID().toString().toUpperCase(Locale.ENGLISH);
        BufferedWriter bufferedWriter2 = null;
        try {
            outputStream = this.f2588j.getOutputStream();
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
        try {
            bufferedWriter.write(C1135co.m19645a(this.f2594c));
            bufferedWriter.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = this.f2588j.getResponseCode();
            if (responseCode < 400) {
                this.f2589k = this.f2588j.getHeaderField("Content-Signature");
                this.f2598g = this.f2588j.getHeaderField(HttpHeaders.HEAD_KEY_E_TAG);
                C1150cy.m19607a("HttpTransport", "Content-Signature: " + this.f2589k + ", ETag: " + this.f2598g);
                if (responseCode == 304) {
                    if (mo19643a(this.f2594c)) {
                        this.f2593b = C1120cc.f2547b;
                        C1150cy.m19607a("HttpTransport", "Empty 304 payload; No Change.");
                    } else {
                        this.f2593b = new C1120cc(C1120cc.EnumC1121a.AUTHENTICATE, "GUID Signature Error.");
                        C1150cy.m19601b("HttpTransport", "Authentication error: " + this.f2593b);
                    }
                }
                return this.f2588j.getInputStream();
            }
            throw new IOException("Server response code is ".concat(String.valueOf(responseCode)));
        } catch (Throwable th4) {
            th = th4;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                bufferedWriter2.close();
            }
            if (outputStream != null) {
                outputStream.close();
            }
            throw th;
        }
    }

    @Override // com.flurry.sdk.AbstractRunnableC1136cp
    /* renamed from: b */
    public final void mo19642b() {
        HttpsURLConnection httpsURLConnection = this.f2588j;
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
    }

    @Override // com.flurry.sdk.AbstractRunnableC1136cp
    /* renamed from: c */
    public final boolean mo19641c() {
        return "https://cfg.flurry.com/sdk/v1/config".equals(this.f2592a);
    }

    /* renamed from: b */
    private boolean m19646b(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            C1150cy.m19601b("HttpTransport", "Content-Signature is empty.");
            return false;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(";")) {
            int indexOf = str2.indexOf("=");
            if (indexOf > 0) {
                hashMap.put(str2.substring(0, indexOf), str2.substring(indexOf + 1));
            }
        }
        this.f2595d = (String) hashMap.get("keyid");
        if (TextUtils.isEmpty(this.f2595d)) {
            C1150cy.m19601b("HttpTransport", "Error to get keyid from Signature.");
            return false;
        }
        this.f2596e = C1139cs.f2601a.get(this.f2595d);
        C1150cy.m19607a("HttpTransport", "Signature keyid: " + this.f2595d + ", key: " + this.f2596e);
        if (this.f2596e == null) {
            C1150cy.m19601b("HttpTransport", "Unknown keyid from Signature.");
            return false;
        }
        String str3 = "sha256ecdsa";
        this.f2590l = hashMap.containsKey(str3);
        if (!this.f2590l) {
            str3 = "sha256rsa";
        }
        this.f2597f = (String) hashMap.get(str3);
        if (TextUtils.isEmpty(this.f2597f)) {
            C1150cy.m19601b("HttpTransport", "Error to get rsa from Signature.");
            return false;
        }
        C1150cy.m19607a("HttpTransport", "Signature rsa: " + this.f2597f);
        return true;
    }

    @Override // com.flurry.sdk.AbstractRunnableC1136cp
    /* renamed from: a */
    public final boolean mo19643a(String str) {
        boolean z;
        if (!m19646b(this.f2589k)) {
            return false;
        }
        if (this.f2590l) {
            z = C1138cr.m19624c(this.f2596e, str, this.f2597f);
        } else {
            z = C1138cr.m19626b(this.f2596e, str, this.f2597f);
        }
        if (z) {
            return true;
        }
        C1150cy.m19601b("HttpTransport", "Incorrect signature for response.");
        return false;
    }
}
