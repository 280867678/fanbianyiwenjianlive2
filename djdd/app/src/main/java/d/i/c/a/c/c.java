package d.i.c.a.c;

import com.ali.auth.third.login.LoginConstants;
import d.g.a.a.t;
import e.a.a.d.c.b;
import f.d.h.a;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f9556a;

    /* renamed from: b  reason: collision with root package name */
    private static HostnameVerifier f9557b = new a();

    public static String a(String str, Map map, byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    sb.append((String) entry.getKey());
                    sb.append(LoginConstants.EQUAL);
                    sb.append(URLEncoder.encode((String) entry.getValue(), "utf-8"));
                    sb.append(LoginConstants.AND);
                } catch (Throwable unused) {
                }
            }
        }
        if (!map.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }
        URL url = null;
        try {
            url = new URL(str + "?" + sb.toString());
        } catch (Throwable unused2) {
        }
        return a(url, bArr, t.APPLICATION_OCTET_STREAM);
    }

    private static String a(URL url, byte[] bArr, String str) {
        HttpURLConnection httpURLConnection;
        TrustManager[] trustManagerArr = {new b()};
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(null, trustManagerArr, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
            if (b.SCHEME_HTTPS_TAG.equals(url.getProtocol().toLowerCase())) {
                httpURLConnection = (HttpURLConnection) (f9556a ? url.openConnection(Proxy.NO_PROXY) : url.openConnection());
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f9557b);
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setRequestProperty("Content-Type", str);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(com.github.mjdev.libaums.g.c.TRANSFER_TIMEOUT);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod(a.b.POST);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode != 200) {
                return String.format("{\"code\":%d}", Integer.valueOf(responseCode));
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    inputStream.close();
                    outputStream.close();
                    return sb.toString();
                }
            }
        } catch (Throwable unused) {
            return "";
        }
    }
}
