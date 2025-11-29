package javax.servlet.http;

import com.alipay.sdk.sys.a;
import java.util.Hashtable;
import java.util.ResourceBundle;
import java.util.StringTokenizer;
import javax.servlet.ServletInputStream;
import org.java_websocket.WebSocketImpl;

public class HttpUtils {
    private static final String LSTRING_FILE = "javax.servlet.http.LocalStrings";
    private static ResourceBundle lStrings = ResourceBundle.getBundle(LSTRING_FILE);

    private static java.lang.String parseName(java.lang.String r1, java.lang.StringBuilder r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: javax.servlet.http.HttpUtils.parseName(java.lang.String, java.lang.StringBuilder):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = 0;
        r5.setLength(r0);
        r1 = r4.length();
        if (r0 >= r1) goto L_0x004e;
        r1 = r4.charAt(r0);
        r2 = 37;
        if (r1 == r2) goto L_0x0020;
        r2 = 43;
        if (r1 == r2) goto L_0x001a;
        r5.append(r1);
        goto L_0x0045;
        r1 = 32;
        r5.append(r1);
        goto L_0x0045;
        r1 = r0 + 1;
        r2 = r0 + 3;
        r2 = r4.substring(r1, r2);
        r3 = 16;
        r2 = java.lang.Integer.parseInt(r2, r3);
        r2 = (char) r2;
        r5.append(r2);
        r0 = r0 + 2;
        goto L_0x0045;
        r2 = r4.substring(r0);
        r5.append(r2);
        r2 = r2.length();
        r3 = 2;
        if (r2 != r3) goto L_0x0045;
        r0 = r1;
        r0 = r0 + 1;
        goto L_0x0004;
    L_0x0048:
        r4 = new java.lang.IllegalArgumentException;
        r4.<init>();
        throw r4;
        r4 = r5.toString();
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.servlet.http.HttpUtils.parseName(java.lang.String, java.lang.StringBuilder):java.lang.String");
    }

    public static Hashtable<String, String[]> parseQueryString(String str) {
        if (str != null) {
            Hashtable<String, String[]> hashtable = new Hashtable();
            StringBuilder stringBuilder = new StringBuilder();
            StringTokenizer stringTokenizer = new StringTokenizer(str, a.b);
            while (stringTokenizer.hasMoreTokens() != null) {
                str = stringTokenizer.nextToken();
                int indexOf = str.indexOf(61);
                if (indexOf != -1) {
                    Object obj;
                    int i = 0;
                    String parseName = parseName(str.substring(0, indexOf), stringBuilder);
                    str = parseName(str.substring(indexOf + 1, str.length()), stringBuilder);
                    if (hashtable.containsKey(parseName)) {
                        String[] strArr = (String[]) hashtable.get(parseName);
                        obj = new String[(strArr.length + 1)];
                        while (i < strArr.length) {
                            obj[i] = strArr[i];
                            i++;
                        }
                        obj[strArr.length] = str;
                    } else {
                        obj = new String[]{str};
                    }
                    hashtable.put(parseName, obj);
                } else {
                    throw new IllegalArgumentException();
                }
            }
            return hashtable;
        }
        throw new IllegalArgumentException();
    }

    public static Hashtable<String, String[]> parsePostData(int i, ServletInputStream servletInputStream) {
        if (i <= 0) {
            return new Hashtable();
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
                        throw new IllegalArgumentException(lStrings.getString("err.io.short_read"));
                    }
                } catch (int i3) {
                    throw new IllegalArgumentException(i3.getMessage());
                }
            } while (i3 - i2 > 0);
            try {
                return parseQueryString(new String(bArr, 0, i3, "8859_1"));
            } catch (int i32) {
                throw new IllegalArgumentException(i32.getMessage());
            }
        }
        throw new IllegalArgumentException();
    }

    public static StringBuffer getRequestURL(HttpServletRequest httpServletRequest) {
        StringBuffer stringBuffer = new StringBuffer();
        String scheme = httpServletRequest.getScheme();
        int serverPort = httpServletRequest.getServerPort();
        String requestURI = httpServletRequest.getRequestURI();
        stringBuffer.append(scheme);
        stringBuffer.append("://");
        stringBuffer.append(httpServletRequest.getServerName());
        if ((scheme.equals("http") && serverPort != 80) || (scheme.equals("https") && serverPort != WebSocketImpl.DEFAULT_WSS_PORT)) {
            stringBuffer.append(':');
            stringBuffer.append(httpServletRequest.getServerPort());
        }
        stringBuffer.append(requestURI);
        return stringBuffer;
    }
}
