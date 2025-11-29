package com.niming.weipa.update;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: com.niming.weipa.update.a */
/* loaded from: classes2.dex */
public class HttpRequest {

    /* renamed from: a */
    private String f32562a;

    public HttpRequest(String str) {
        this.f32562a = str;
    }

    /* renamed from: c */
    private HttpURLConnection m6698c() throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f32562a).openConnection();
        httpURLConnection.setConnectTimeout(8000);
        httpURLConnection.setReadTimeout(5000);
        return httpURLConnection;
    }

    /* renamed from: a */
    public int m6700a() {
        try {
            HttpURLConnection c = m6698c();
            c.connect();
            if (c.getResponseCode() == 200) {
                return c.getContentLength();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("Request Exception", "the connection is timeout or maybe the server was closed.");
            return 0;
        }
    }

    /* renamed from: b */
    public InputStream m6699b() {
        try {
            HttpURLConnection c = m6698c();
            c.connect();
            if (c.getResponseCode() == 200) {
                return c.getInputStream();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("Request Exception", "the connection is timeout or maybe the server was closed.");
            return null;
        }
    }
}
