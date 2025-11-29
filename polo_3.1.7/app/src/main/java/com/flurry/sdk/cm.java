package com.flurry.sdk;

import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import com.flurry.sdk.cc;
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

/* loaded from: classes.dex */
public final class cm extends cp {

    /* renamed from: i  reason: collision with root package name */
    public static String f1808i;
    public HttpsURLConnection j;
    public String k;
    public boolean l;

    public cm(String str) {
        this.f1810a = str;
        f1808i = "Flurry-Config/1.0 (Android " + Build.VERSION.RELEASE + "/" + Build.ID + ")";
    }

    @Override // com.flurry.sdk.cp
    public final InputStream a() throws IOException {
        Throwable th;
        OutputStream outputStream;
        BufferedWriter bufferedWriter;
        this.j = (HttpsURLConnection) new URL(this.f1810a).openConnection();
        this.j.setReadTimeout(10000);
        this.j.setConnectTimeout(15000);
        this.j.setRequestMethod("POST");
        this.j.setRequestProperty("User-Agent", f1808i);
        this.j.setRequestProperty("Content-Type", HttpConstants.ContentType.JSON);
        this.j.setDoInput(true);
        this.j.setDoOutput(true);
        TrafficStats.setThreadStatsTag(1234);
        this.j.connect();
        dg.a(this.j);
        this.f1812c = UUID.randomUUID().toString().toUpperCase(Locale.ENGLISH);
        BufferedWriter bufferedWriter2 = null;
        try {
            outputStream = this.j.getOutputStream();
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
            bufferedWriter.write(co.a(this.f1812c));
            bufferedWriter.close();
            if (outputStream != null) {
                outputStream.close();
            }
            int responseCode = this.j.getResponseCode();
            if (responseCode < 400) {
                this.k = this.j.getHeaderField("Content-Signature");
                this.f1816g = this.j.getHeaderField(HttpHeaders.HEAD_KEY_E_TAG);
                cy.a("HttpTransport", "Content-Signature: " + this.k + ", ETag: " + this.f1816g);
                if (responseCode == 304) {
                    if (a(this.f1812c)) {
                        this.f1811b = cc.f1768b;
                        cy.a("HttpTransport", "Empty 304 payload; No Change.");
                    } else {
                        this.f1811b = new cc(cc.a.AUTHENTICATE, "GUID Signature Error.");
                        cy.b("HttpTransport", "Authentication error: " + this.f1811b);
                    }
                }
                return this.j.getInputStream();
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

    @Override // com.flurry.sdk.cp
    public final void b() {
        HttpsURLConnection httpsURLConnection = this.j;
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
    }

    @Override // com.flurry.sdk.cp
    public final boolean c() {
        return "https://cfg.flurry.com/sdk/v1/config".equals(this.f1810a);
    }

    private boolean b(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            cy.b("HttpTransport", "Content-Signature is empty.");
            return false;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(";")) {
            int indexOf = str2.indexOf("=");
            if (indexOf > 0) {
                hashMap.put(str2.substring(0, indexOf), str2.substring(indexOf + 1));
            }
        }
        this.f1813d = (String) hashMap.get("keyid");
        if (TextUtils.isEmpty(this.f1813d)) {
            cy.b("HttpTransport", "Error to get keyid from Signature.");
            return false;
        }
        this.f1814e = cs.f1819a.get(this.f1813d);
        cy.a("HttpTransport", "Signature keyid: " + this.f1813d + ", key: " + this.f1814e);
        if (this.f1814e == null) {
            cy.b("HttpTransport", "Unknown keyid from Signature.");
            return false;
        }
        String str3 = "sha256ecdsa";
        this.l = hashMap.containsKey(str3);
        if (!this.l) {
            str3 = "sha256rsa";
        }
        this.f1815f = (String) hashMap.get(str3);
        if (TextUtils.isEmpty(this.f1815f)) {
            cy.b("HttpTransport", "Error to get rsa from Signature.");
            return false;
        }
        cy.a("HttpTransport", "Signature rsa: " + this.f1815f);
        return true;
    }

    @Override // com.flurry.sdk.cp
    public final boolean a(String str) {
        boolean z;
        if (!b(this.k)) {
            return false;
        }
        if (this.l) {
            z = cr.c(this.f1814e, str, this.f1815f);
        } else {
            z = cr.b(this.f1814e, str, this.f1815f);
        }
        if (z) {
            return true;
        }
        cy.b("HttpTransport", "Incorrect signature for response.");
        return false;
    }
}
