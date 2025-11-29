package com.tencent.beacon.base.net.adapter;

import com.tencent.beacon.base.net.BResponse;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.BodyType;
import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.HttpRequestEntity;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* renamed from: com.tencent.beacon.base.net.adapter.b */
/* loaded from: classes2.dex */
public class HttpAdapter extends NetAdapter {

    /* compiled from: HttpAdapter.java */
    /* renamed from: com.tencent.beacon.base.net.adapter.b$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3285a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9950a = new int[BodyType.values().length];

        static {
            try {
                f9950a[BodyType.DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9950a[BodyType.FORM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9950a[BodyType.JSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.tencent.beacon.base.net.adapter.NetAdapter
    /* renamed from: a */
    public void mo12826a(JceRequestEntity kVar, Callback<byte[]> bVar) {
        String name = kVar.m12848g().name();
        try {
            BResponse a = m12830a(kVar.m12847h(), "POST", kVar.m12851d(), kVar.m12853b());
            if (a.f9901b != 200) {
                int i = a.f9901b;
                StringBuilder sb = new StringBuilder();
                sb.append("response status code != 2XX. msg: ");
                sb.append(a.f9902c);
                bVar.mo985a(new NetFailure(name, "452", i, sb.toString()));
            } else if (!NetUtils.m12777a(a.f9900a)) {
                bVar.mo985a(new NetFailure(name, "454", a.f9901b, "server encrypt-status error!"));
            } else {
                bVar.mo983a((Callback<byte[]>) a.f9903d);
            }
        } catch (ConnectException e) {
            ELog.m12908a(e);
            bVar.mo985a(new NetFailure(name, "451", -1, "https connect timeout: " + e.getMessage(), e));
            BeaconNet.m12758c().m12759b(this);
        } catch (Throwable th) {
            ELog.m12908a(th);
            bVar.mo985a(new NetFailure(name, "499", -1, "https connect error: " + th.getMessage(), th));
            BeaconNet.m12758c().m12759b(this);
        }
    }

    @Override // com.tencent.beacon.base.net.adapter.NetAdapter
    /* renamed from: a */
    public void mo12827a(HttpRequestEntity fVar, Callback<BResponse> bVar) {
        String h = fVar.m12866h();
        try {
            BResponse a = m12830a(fVar.m12865i(), fVar.m12867g().name(), fVar.m12869e(), m12833a(fVar));
            if (a.f9901b != 200) {
                int i = a.f9901b;
                StringBuilder sb = new StringBuilder();
                sb.append("response status code != 2XX. msg: ");
                sb.append(a.f9902c);
                bVar.mo985a(new NetFailure(h, "452", i, sb.toString()));
            } else {
                bVar.mo983a((Callback<BResponse>) a);
            }
        } catch (ConnectException e) {
            ELog.m12908a(e);
            bVar.mo985a(new NetFailure(h, "451", -1, "https connect timeout: " + e.getMessage(), e));
        } catch (Throwable th) {
            ELog.m12908a(th);
            bVar.mo985a(new NetFailure(h, "499", -1, "https connect error: " + th.getMessage(), th));
        }
    }

    /* renamed from: a */
    private BResponse m12830a(String str, String str2, Map<String, String> map, byte[] bArr) throws IOException {
        HttpURLConnection a = m12831a(str, str2, map);
        a.connect();
        OutputStream outputStream = a.getOutputStream();
        if (!(outputStream == null || bArr == null)) {
            outputStream.write(bArr);
            outputStream.close();
        }
        return new BResponse(a.getHeaderFields(), a.getResponseCode(), a.getResponseMessage(), m12832a(a.getInputStream()));
    }

    /* renamed from: a */
    private byte[] m12833a(HttpRequestEntity fVar) throws UnsupportedEncodingException {
        int i = C3285a.f9950a[fVar.m12873a().ordinal()];
        if (i == 1) {
            return fVar.m12871c();
        }
        if (i == 2) {
            return NetUtils.m12775b(fVar.m12870d()).getBytes("UTF-8");
        }
        if (i != 3) {
            return null;
        }
        return fVar.m12868f().getBytes("UTF-8");
    }

    /* renamed from: a */
    private byte[] m12832a(InputStream inputStream) throws IOException {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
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
                            CoreUtils.m12923a(inputStream, byteArrayOutputStream);
                            return byteArray;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    ELog.m12908a(e);
                    CoreUtils.m12923a(inputStream, byteArrayOutputStream);
                    throw e;
                }
            } catch (Throwable th2) {
                th = th2;
                CoreUtils.m12923a(inputStream, null);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            CoreUtils.m12923a(inputStream, null);
            throw th;
        }
    }

    /* renamed from: a */
    private HttpURLConnection m12831a(String str, String str2, Map<String, String> map) throws IOException {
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
