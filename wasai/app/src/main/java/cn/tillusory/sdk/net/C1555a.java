package cn.tillusory.sdk.net;

import cn.tillusory.sdk.common.C1547a;
import com.google.gson.Gson;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManagerFactory;

/* renamed from: cn.tillusory.sdk.net.a */
/* loaded from: classes.dex */
public class C1555a {

    /* renamed from: a */
    private static final C1555a f7368a = new C1555a();

    /* renamed from: b */
    private final String f7369b = "TiNet";

    /* renamed from: c */
    private final String f7370c = "authsdk.tillusory.com";

    /* renamed from: d */
    private final ExecutorService f7371d = Executors.newFixedThreadPool(5);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.sdk.net.a$a */
    /* loaded from: classes.dex */
    public class RunnableC1556a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f7372a;

        /* renamed from: b */
        final /* synthetic */ String f7373b;

        /* renamed from: c */
        final /* synthetic */ AbstractC1558c f7374c;

        RunnableC1556a(String str, String str2, AbstractC1558c cVar) {
            this.f7372a = str;
            this.f7373b = str2;
            this.f7374c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1555a.this.m17451a(this.f7372a, this.f7373b, this.f7374c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.sdk.net.a$b */
    /* loaded from: classes.dex */
    public class C1557b implements HostnameVerifier {
        C1557b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return str.equals("authsdk.tillusory.com");
        }
    }

    /* renamed from: cn.tillusory.sdk.net.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC1558c {
        /* renamed from: a */
        void mo17449a();

        /* renamed from: a */
        void mo17448a(String str);

        void failure();
    }

    private C1555a() {
    }

    /* renamed from: a */
    public static synchronized C1555a m17455a() {
        C1555a aVar;
        synchronized (C1555a.class) {
            aVar = f7368a;
        }
        return aVar;
    }

    /* renamed from: a */
    private String m17453a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                inputStream.close();
                String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                byteArrayOutputStream.close();
                return byteArrayOutputStream2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17451a(String str, String str2, AbstractC1558c cVar) {
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("-----BEGIN CERTIFICATE-----\nMIIDjzCCAnegAwIBAgIEYVd5tTANBgkqhkiG9w0BAQsFADB3MQswCQYDVQQGEwJD\nTjEQMA4GA1UECBMHSmlhbmdTdTEQMA4GA1UEBxMHTmFuSmluZzEVMBMGA1UEChMM\ndGlsbHVzb3J5LmNuMRkwFwYDVQQLExBUaWxsdXNvcnkuY28ubHRkMRIwEAYDVQQD\nEwlUaWxsdXNvcnkwIBcNMTgxMjEyMDM1MDM1WhgPMjExODExMTgwMzUwMzVaMHcx\nCzAJBgNVBAYTAkNOMRAwDgYDVQQIEwdKaWFuZ1N1MRAwDgYDVQQHEwdOYW5KaW5n\nMRUwEwYDVQQKEwx0aWxsdXNvcnkuY24xGTAXBgNVBAsTEFRpbGx1c29yeS5jby5s\ndGQxEjAQBgNVBAMTCVRpbGx1c29yeTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCC\nAQoCggEBAJkg/YVxztQgUJ+a0hGB0bAnGl/36hTPx4D8xnqFo0l3Mh1oZ6W1lr5V\nhzmLlCSvK72XXbXQM/6/teEdCcuLtR9MEAqjMin8nDEW0UpWadDnkUYeduRO7fUW\nalkc5gHRIspk9g/plxvaS+L9au2WH54NH40iALrUTI1ZJjtb5Hh6LS+0gNuhq6yW\nNgp2IY5vtdc+6qZAj9SKtuSOStf2dF+3+ixExL2hiYTPBIVhDLwOrxkkXCdvs4T4\nMU7rfjM81no7fTR89edQDtRAi9n0NGXneaTkWK/7biR1R1x89izrn/zratHWAkY/\nvozsuJ5sI4gQ/etS5zL17JSTFZuEMVsCAwEAAaMhMB8wHQYDVR0OBBYEFLZt/ZAz\nHkyfLznuHdO9fTDbLoGWMA0GCSqGSIb3DQEBCwUAA4IBAQA3cYMXXCj57yrFN11l\nkviC7eve2OvNMt1eypl3pj9OL/8OwUcEevfBeGyzSp21a7JDSTSU3vtJuBHvj21U\njJ6jR3V2DVgb+LKlwq6T8/12wksymSDhgHAwHKOYOa04+ytGweOxY3UuA/akFo5S\ngYfDoMoCzHmSnE3WyDSOJDBxYeTf9dnQ3AJV0cy2zZELEgxQu9P4sqXR5nPUcvUp\ndoTuZJVpZJliuNVF/jljhYd2nQlk7mkiik6pXpryaZ6Um6gChoMB/RsercBflMBt\nG3D7sjw1RDOZg2p5E2CbH/QgFN6q8mfBjh4T8dlJCUXRXlawgjl5hsWfTq5/eq49\nTs7t\n-----END CERTIFICATE-----".getBytes());
            Certificate generateCertificate = instance.generateCertificate(byteArrayInputStream);
            byteArrayInputStream.close();
            KeyStore instance2 = KeyStore.getInstance(KeyStore.getDefaultType());
            instance2.load(null, null);
            instance2.setCertificateEntry("ca", generateCertificate);
            TrustManagerFactory instance3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance3.init(instance2);
            SSLContext instance4 = SSLContext.getInstance("TLS");
            instance4.init(null, instance3.getTrustManagers(), null);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
            httpsURLConnection.setSSLSocketFactory(instance4.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(new C1557b());
            httpsURLConnection.setConnectTimeout(3000);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty(HttpConstants.Header.CONTENT_TYPE, HttpConstants.ContentType.JSON);
            httpsURLConnection.setRequestProperty("charset", "UTF-8");
            httpsURLConnection.setRequestProperty("Accept", HttpConstants.ContentType.JSON);
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(str2.getBytes("UTF-8"));
            outputStream.flush();
            outputStream.close();
            if (httpsURLConnection.getResponseCode() == 200) {
                cVar.mo17448a(m17453a(httpsURLConnection.getInputStream()));
            } else {
                cVar.failure();
            }
            cVar.mo17449a();
            httpsURLConnection.disconnect();
        } catch (Exception e) {
            C1547a.m17467a("TiNet", e.getMessage());
            cVar.failure();
            cVar.mo17449a();
        }
    }

    /* renamed from: a */
    public void m17452a(String str, AbstractC1558c cVar) {
        m17450b("https://authsdk.tillusory.com/app/v1/auth/init", new Gson().toJson(new C1553Q(str)), cVar);
    }

    /* renamed from: b */
    public void m17450b(String str, String str2, AbstractC1558c cVar) {
        this.f7371d.execute(new RunnableC1556a(str, str2, cVar));
    }
}
