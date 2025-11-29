package javax.servlet.http;

import com.alipay.sdk.p086g.C2773a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;
import java.util.ResourceBundle;
import java.util.StringTokenizer;
import javax.servlet.ServletInputStream;

/* loaded from: classes.dex */
public class HttpUtils {

    /* renamed from: a */
    private static final String f59401a = "javax.servlet.http.LocalStrings";

    /* renamed from: b */
    private static ResourceBundle f59402b = ResourceBundle.getBundle(f59401a);

    /* renamed from: a */
    public static Hashtable<String, String[]> m14900a(String str) {
        String[] strArr;
        if (str != null) {
            Hashtable<String, String[]> hashtable = new Hashtable<>();
            StringBuilder sb = new StringBuilder();
            StringTokenizer stringTokenizer = new StringTokenizer(str, C2773a.f5664b);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                if (indexOf != -1) {
                    String a = m14899a(nextToken.substring(0, indexOf), sb);
                    String a2 = m14899a(nextToken.substring(indexOf + 1, nextToken.length()), sb);
                    if (hashtable.containsKey(a)) {
                        String[] strArr2 = hashtable.get(a);
                        strArr = new String[strArr2.length + 1];
                        for (int i = 0; i < strArr2.length; i++) {
                            strArr[i] = strArr2[i];
                        }
                        strArr[strArr2.length] = a2;
                    } else {
                        strArr = new String[]{a2};
                    }
                    hashtable.put(a, strArr);
                } else {
                    throw new IllegalArgumentException();
                }
            }
            return hashtable;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static Hashtable<String, String[]> m14901a(int i, ServletInputStream servletInputStream) {
        if (i <= 0) {
            return new Hashtable<>();
        }
        if (servletInputStream != null) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            do {
                try {
                    int read = servletInputStream.read(bArr, i2, i - i2);
                    if (read > 0) {
                        i2 += read;
                    } else {
                        throw new IllegalArgumentException(f59402b.getString("err.io.short_read"));
                    }
                } catch (IOException e) {
                    throw new IllegalArgumentException(e.getMessage());
                }
            } while (i - i2 > 0);
            try {
                return m14900a(new String(bArr, 0, i, "8859_1"));
            } catch (UnsupportedEncodingException e2) {
                throw new IllegalArgumentException(e2.getMessage());
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    private static String m14899a(String str, StringBuilder sb) {
        int i = 0;
        sb.setLength(0);
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt == '%') {
                int i2 = i + 1;
                try {
                    sb.append((char) Integer.parseInt(str.substring(i2, i + 3), 16));
                    i += 2;
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException();
                } catch (StringIndexOutOfBoundsException unused2) {
                    String substring = str.substring(i);
                    sb.append(substring);
                    if (substring.length() == 2) {
                        i = i2;
                    }
                }
            } else if (charAt != '+') {
                sb.append(charAt);
            } else {
                sb.append(' ');
            }
            i++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static StringBuffer m14898a(HttpServletRequest httpServletRequest) {
        StringBuffer stringBuffer = new StringBuffer();
        String i = httpServletRequest.mo4128i();
        int k = httpServletRequest.mo4126k();
        String M = httpServletRequest.mo3982M();
        stringBuffer.append(i);
        stringBuffer.append("://");
        stringBuffer.append(httpServletRequest.mo4127j());
        if ((i.equals("http") && k != 80) || (i.equals("https") && k != 443)) {
            stringBuffer.append(':');
            stringBuffer.append(httpServletRequest.mo4126k());
        }
        stringBuffer.append(M);
        return stringBuffer;
    }
}
