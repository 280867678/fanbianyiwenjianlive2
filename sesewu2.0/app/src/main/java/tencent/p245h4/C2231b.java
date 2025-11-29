package tencent.p245h4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import tencent.p030aa.EncodingException;
import tencent.p093ca.JsonDataEncoderBuilder;
import tencent.p245h4.CctTransportBackend;
import tencent.p276i4.AutoValue_LogResponse;
import tencent.p276i4.LogResponse;
import tencent.p676v1.C5708a;

/* compiled from: lambda */
/* renamed from: tencent.h4.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2231b {

    /* renamed from: a */
    public final /* synthetic */ CctTransportBackend f10078a;

    public /* synthetic */ C2231b(CctTransportBackend dVar) {
        this.f10078a = dVar;
    }

    /* renamed from: a */
    public final Object m8350a(Object obj) {
        Throwable e;
        Throwable e2;
        CctTransportBackend dVar = this.f10078a;
        CctTransportBackend.C2232a aVar = (CctTransportBackend.C2232a) obj;
        Objects.requireNonNull(dVar);
        C5708a.m2921M("CctTransportBackend", "Making request to: %s", aVar.f10092a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f10092a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(dVar.f10091g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.2"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f10094c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                ((JsonDataEncoderBuilder) dVar.f10085a).m9384a(aVar.f10093b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                C5708a.m2900d0("CctTransportBackend", "Status Code: " + responseCode);
                C5708a.m2900d0("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                C5708a.m2900d0("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                    return new CctTransportBackend.C2233b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                }
                if (responseCode != 200) {
                    return new CctTransportBackend.C2233b(responseCode, null, 0L);
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                    CctTransportBackend.C2233b bVar = new CctTransportBackend.C2233b(responseCode, null, ((AutoValue_LogResponse) LogResponse.m8170a(new BufferedReader(new InputStreamReader(gZIPInputStream)))).f10584a);
                    if (gZIPInputStream != null) {
                        gZIPInputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    return bVar;
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (ConnectException e3) {
            e = e3;
            C5708a.m2918P("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new CctTransportBackend.C2233b(500, null, 0L);
        } catch (UnknownHostException e4) {
            e = e4;
            C5708a.m2918P("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new CctTransportBackend.C2233b(500, null, 0L);
        } catch (IOException e5) {
            e2 = e5;
            C5708a.m2918P("CctTransportBackend", "Couldn't encode request, returning with 400", e2);
            return new CctTransportBackend.C2233b(400, null, 0L);
        } catch (EncodingException e6) {
            e2 = e6;
            C5708a.m2918P("CctTransportBackend", "Couldn't encode request, returning with 400", e2);
            return new CctTransportBackend.C2233b(400, null, 0L);
        }
    }
}
