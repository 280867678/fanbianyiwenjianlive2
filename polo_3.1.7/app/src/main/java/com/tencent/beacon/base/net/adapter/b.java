package com.tencent.beacon.base.net.adapter;

import com.tencent.beacon.a.e.c;
import com.tencent.beacon.base.net.BodyType;
import com.tencent.beacon.base.net.a.f;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.base.net.c.d;
import com.tencent.beacon.base.net.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpAdapter.java */
/* loaded from: classes2.dex */
public class b extends c {

    /* compiled from: HttpAdapter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6040a = new int[BodyType.values().length];

        static {
            try {
                f6040a[BodyType.DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6040a[BodyType.FORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6040a[BodyType.JSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.tencent.beacon.base.net.adapter.c
    public void a(k kVar, com.tencent.beacon.base.net.a.b<byte[]> bVar) {
        String name = kVar.g().name();
        try {
            com.tencent.beacon.base.net.a a2 = a(kVar.h(), "POST", kVar.d(), kVar.b());
            if (a2.f5993b != 200) {
                int i2 = a2.f5993b;
                StringBuilder sb = new StringBuilder();
                sb.append("response status code != 2XX. msg: ");
                sb.append(a2.f5994c);
                bVar.a(new e(name, "452", i2, sb.toString()));
            } else if (!d.a(a2.f5992a)) {
                bVar.a(new e(name, "454", a2.f5993b, "server encrypt-status error!"));
            } else {
                bVar.a((com.tencent.beacon.base.net.a.b<byte[]>) a2.f5995d);
            }
        } catch (ConnectException e2) {
            c.a(e2);
            bVar.a(new e(name, "451", -1, "https connect timeout: " + e2.getMessage(), e2));
            com.tencent.beacon.base.net.d.c().b(this);
        } catch (Throwable th) {
            c.a(th);
            bVar.a(new e(name, "499", -1, "https connect error: " + th.getMessage(), th));
            com.tencent.beacon.base.net.d.c().b(this);
        }
    }

    @Override // com.tencent.beacon.base.net.adapter.c
    public void a(f fVar, com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a> bVar) {
        String h2 = fVar.h();
        try {
            com.tencent.beacon.base.net.a a2 = a(fVar.i(), fVar.g().name(), fVar.e(), a(fVar));
            if (a2.f5993b != 200) {
                int i2 = a2.f5993b;
                StringBuilder sb = new StringBuilder();
                sb.append("response status code != 2XX. msg: ");
                sb.append(a2.f5994c);
                bVar.a(new e(h2, "452", i2, sb.toString()));
            } else {
                bVar.a((com.tencent.beacon.base.net.a.b<com.tencent.beacon.base.net.a>) a2);
            }
        } catch (ConnectException e2) {
            c.a(e2);
            bVar.a(new e(h2, "451", -1, "https connect timeout: " + e2.getMessage(), e2));
        } catch (Throwable th) {
            c.a(th);
            bVar.a(new e(h2, "499", -1, "https connect error: " + th.getMessage(), th));
        }
    }

    private com.tencent.beacon.base.net.a a(String str, String str2, Map<String, String> map, byte[] bArr) throws IOException {
        HttpURLConnection a2 = a(str, str2, map);
        a2.connect();
        OutputStream outputStream = a2.getOutputStream();
        if (!(outputStream == null || bArr == null)) {
            outputStream.write(bArr);
            outputStream.close();
        }
        return new com.tencent.beacon.base.net.a(a2.getHeaderFields(), a2.getResponseCode(), a2.getResponseMessage(), a(a2.getInputStream()));
    }

    private byte[] a(f fVar) throws UnsupportedEncodingException {
        int i2 = a.f6040a[fVar.a().ordinal()];
        if (i2 == 1) {
            return fVar.c();
        }
        if (i2 == 2) {
            return d.b(fVar.d()).getBytes("UTF-8");
        }
        if (i2 != 3) {
            return null;
        }
        return fVar.f().getBytes("UTF-8");
    }

    private byte[] a(InputStream inputStream) throws IOException {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e2;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byteArrayOutputStream.flush();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            com.tencent.beacon.a.e.b.a(inputStream, byteArrayOutputStream);
                            return byteArray;
                        }
                    }
                } catch (IOException e3) {
                    e2 = e3;
                    c.a(e2);
                    com.tencent.beacon.a.e.b.a(inputStream, byteArrayOutputStream);
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                com.tencent.beacon.a.e.b.a(inputStream, null);
                throw th;
            }
        } catch (IOException e4) {
            e2 = e4;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            com.tencent.beacon.a.e.b.a(inputStream, null);
            throw th;
        }
    }

    private HttpURLConnection a(String str, String str2, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return httpURLConnection;
    }
}
