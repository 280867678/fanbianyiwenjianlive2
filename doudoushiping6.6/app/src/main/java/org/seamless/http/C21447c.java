package org.seamless.http;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import org.seamless.util.p595a.C21464c;

/* renamed from: org.seamless.http.c */
/* loaded from: classes.dex */
public class C21447c {

    /* renamed from: org.seamless.http.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC21451a<E> {
        /* renamed from: a */
        Representation<E> mo1475a(URLConnection uRLConnection, InputStream inputStream) throws IOException;
    }

    /* renamed from: a */
    public static Representation<byte[]> m1481a(URL url) throws IOException {
        return m1480a(url, 500, 500);
    }

    /* renamed from: a */
    public static Representation<byte[]> m1480a(URL url, int i, int i2) throws IOException {
        return m1479a(url, i, i2, new AbstractC21451a<byte[]>() { // from class: org.seamless.http.c.1
            @Override // org.seamless.http.C21447c.AbstractC21451a
            /* renamed from: a */
            public Representation<byte[]> mo1475a(URLConnection uRLConnection, InputStream inputStream) throws IOException {
                return new Representation<>(uRLConnection, C21464c.m1381a(inputStream));
            }
        });
    }

    /* renamed from: b */
    public static Representation<String> m1476b(URL url, int i, int i2) throws IOException {
        return m1479a(url, i, i2, new AbstractC21451a<String>() { // from class: org.seamless.http.c.2
            @Override // org.seamless.http.C21447c.AbstractC21451a
            /* renamed from: a */
            public Representation<String> mo1475a(URLConnection uRLConnection, InputStream inputStream) throws IOException {
                return new Representation<>(uRLConnection, C21464c.m1348b(inputStream));
            }
        });
    }

    /* renamed from: a */
    public static <E> Representation<E> m1479a(URL url, int i, int i2, AbstractC21451a<E> aVar) throws IOException {
        return m1478a(url, "GET", i, i2, aVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.net.HttpURLConnection, java.io.InputStream] */
    /* renamed from: a */
    public static <E> Representation<E> m1478a(URL url, String str, int i, int i2, AbstractC21451a<E> aVar) throws IOException {
        IOException e;
        HttpURLConnection httpURLConnection;
        InputStream inputStream = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            } finally {
                if (inputStream != 0) {
                    inputStream.close();
                }
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            httpURLConnection.setRequestMethod(str);
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i2);
            return aVar.mo1475a(httpURLConnection, httpURLConnection.getInputStream());
        } catch (IOException e3) {
            e = e3;
            if (inputStream != 0) {
                int responseCode = inputStream.getResponseCode();
                throw new IOException("Fetching resource failed, returned status code: " + responseCode);
            }
            throw e;
        }
    }

    /* renamed from: b */
    public static void m1477b(URL url) throws IOException {
        m1478a(url, "HEAD", 500, 500, new AbstractC21451a() { // from class: org.seamless.http.c.3
            @Override // org.seamless.http.C21447c.AbstractC21451a
            /* renamed from: a */
            public Representation mo1475a(URLConnection uRLConnection, InputStream inputStream) throws IOException {
                return new Representation(uRLConnection, null);
            }
        });
    }
}
