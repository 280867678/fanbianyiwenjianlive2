package org.nanohttpd.protocols.http;

import com.alipay.sdk.p086g.C2773a;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.net.URLDecoder;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import org.nanohttpd.p590a.AbstractC21412a;
import org.nanohttpd.p590a.AbstractC21413b;
import org.nanohttpd.p590a.AbstractC21414c;
import org.nanohttpd.protocols.http.p592b.C21422a;
import org.nanohttpd.protocols.http.p592b.C21423b;
import org.nanohttpd.protocols.http.p593c.AbstractC21429e;
import org.nanohttpd.protocols.http.p593c.C21427c;
import org.nanohttpd.protocols.http.p594d.AbstractC21432b;
import org.nanohttpd.protocols.http.p594d.C21431a;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* loaded from: classes.dex */
public abstract class NanoHTTPD {

    /* renamed from: a */
    private static final String f66155a = "NanoHttpd.QUERY_STRING";

    /* renamed from: h */
    public static final int f66162h = 5000;

    /* renamed from: i */
    public static final String f66163i = "text/plain";

    /* renamed from: j */
    public static final String f66164j = "text/html";

    /* renamed from: l */
    protected static Map<String, String> f66166l;

    /* renamed from: m */
    public final String f66167m;

    /* renamed from: n */
    public final int f66168n;

    /* renamed from: o */
    protected List<AbstractC21414c<AbstractC21424c, Response>> f66169o;

    /* renamed from: p */
    protected AbstractC21432b f66170p;

    /* renamed from: q */
    private volatile ServerSocket f66171q;

    /* renamed from: r */
    private AbstractC21413b<ServerSocket, IOException> f66172r;

    /* renamed from: s */
    private Thread f66173s;

    /* renamed from: t */
    private AbstractC21414c<AbstractC21424c, Response> f66174t;

    /* renamed from: u */
    private AbstractC21412a<AbstractC21429e> f66175u;

    /* renamed from: b */
    public static final String f66156b = "([ |\t]*Content-Disposition[ |\t]*:)(.*)";

    /* renamed from: c */
    public static final Pattern f66157c = Pattern.compile(f66156b, 2);

    /* renamed from: d */
    public static final String f66158d = "([ |\t]*content-type[ |\t]*:)(.*)";

    /* renamed from: e */
    public static final Pattern f66159e = Pattern.compile(f66158d, 2);

    /* renamed from: f */
    public static final String f66160f = "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]";

    /* renamed from: g */
    public static final Pattern f66161g = Pattern.compile(f66160f);

    /* renamed from: k */
    public static final Logger f66165k = Logger.getLogger(NanoHTTPD.class.getName());

    /* loaded from: classes.dex */
    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;
        private final Status status;

        public ResponseException(Status status, String str) {
            super(str);
            this.status = status;
        }

        public ResponseException(Status status, String str, Exception exc) {
            super(str, exc);
            this.status = status;
        }

        public Status getStatus() {
            return this.status;
        }
    }

    /* renamed from: e */
    public static Map<String, String> m1627e() {
        if (f66166l == null) {
            f66166l = new HashMap();
            m1640a(f66166l, "META-INF/nanohttpd/default-mimetypes.properties");
            m1640a(f66166l, "META-INF/nanohttpd/mimetypes.properties");
            if (f66166l.isEmpty()) {
                f66165k.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return f66166l;
    }

    /* renamed from: a */
    private static void m1640a(Map<String, String> map, String str) {
        try {
            Enumeration<URL> resources = NanoHTTPD.class.getClassLoader().getResources(str);
            while (resources.hasMoreElements()) {
                URL nextElement = resources.nextElement();
                Properties properties = new Properties();
                InputStream inputStream = null;
                try {
                    inputStream = nextElement.openStream();
                    properties.load(inputStream);
                } catch (IOException e) {
                    Logger logger = f66165k;
                    Level level = Level.SEVERE;
                    logger.log(level, "could not load mimetypes from " + nextElement, (Throwable) e);
                }
                m1646a(inputStream);
                map.putAll(properties);
            }
        } catch (IOException unused) {
            Logger logger2 = f66165k;
            Level level2 = Level.INFO;
            logger2.log(level2, "no mime types available at " + str);
        }
    }

    /* renamed from: a */
    public static SSLServerSocketFactory m1642a(KeyStore keyStore, KeyManager[] keyManagerArr) throws IOException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(keyManagerArr, trustManagerFactory.getTrustManagers(), null);
            return sSLContext.getServerSocketFactory();
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    public static SSLServerSocketFactory m1643a(KeyStore keyStore, KeyManagerFactory keyManagerFactory) throws IOException {
        try {
            return m1642a(keyStore, keyManagerFactory.getKeyManagers());
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    public static SSLServerSocketFactory m1645a(String str, char[] cArr) throws IOException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            InputStream resourceAsStream = NanoHTTPD.class.getResourceAsStream(str);
            if (resourceAsStream != null) {
                keyStore.load(resourceAsStream, cArr);
                KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                keyManagerFactory.init(keyStore, cArr);
                return m1643a(keyStore, keyManagerFactory);
            }
            throw new IOException("Unable to load keystore from classpath: " + str);
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: b */
    public static String m1632b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        String str2 = lastIndexOf >= 0 ? m1627e().get(str.substring(lastIndexOf + 1).toLowerCase()) : null;
        return str2 == null ? "application/octet-stream" : str2;
    }

    /* renamed from: a */
    public static final void m1646a(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else if (obj instanceof ServerSocket) {
                    ((ServerSocket) obj).close();
                } else {
                    throw new IllegalArgumentException("Unknown object to close");
                }
            } catch (IOException e) {
                f66165k.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    /* renamed from: f */
    public ServerSocket m1626f() {
        return this.f66171q;
    }

    public NanoHTTPD(int i) {
        this(null, i);
    }

    public NanoHTTPD(String str, int i) {
        this.f66172r = new C21422a();
        this.f66169o = new ArrayList(4);
        this.f66167m = str;
        this.f66168n = i;
        m1638a((AbstractC21412a<AbstractC21429e>) new C21427c());
        m1634a((AbstractC21432b) new C21431a());
        this.f66174t = new AbstractC21414c<AbstractC21424c, Response>() { // from class: org.nanohttpd.protocols.http.NanoHTTPD.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Response mo1616a(AbstractC21424c cVar) {
                return NanoHTTPD.this.mo1630b(cVar);
            }
        };
    }

    /* renamed from: a */
    public void m1636a(AbstractC21414c<AbstractC21424c, Response> cVar) {
        this.f66174t = cVar;
    }

    /* renamed from: b */
    public void m1631b(AbstractC21414c<AbstractC21424c, Response> cVar) {
        this.f66169o.add(cVar);
    }

    /* renamed from: g */
    public synchronized void m1625g() {
        m1618n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public RunnableC21417a m1644a(Socket socket, InputStream inputStream) {
        return new RunnableC21417a(this, inputStream, socket);
    }

    /* renamed from: a */
    protected RunnableC21430d m1648a(int i) {
        return new RunnableC21430d(this, i);
    }

    /* renamed from: a */
    protected static Map<String, List<String>> m1641a(Map<String, String> map) {
        return m1629c(map.get(f66155a));
    }

    /* renamed from: c */
    protected static Map<String, List<String>> m1629c(String str) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, C2773a.f5664b);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                String trim = (indexOf >= 0 ? m1628d(nextToken.substring(0, indexOf)) : m1628d(nextToken)).trim();
                if (!hashMap.containsKey(trim)) {
                    hashMap.put(trim, new ArrayList());
                }
                String d = indexOf >= 0 ? m1628d(nextToken.substring(indexOf + 1)) : null;
                if (d != null) {
                    ((List) hashMap.get(trim)).add(d);
                }
            }
        }
        return hashMap;
    }

    /* renamed from: d */
    public static String m1628d(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            f66165k.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    /* renamed from: h */
    public final int m1624h() {
        if (this.f66171q == null) {
            return -1;
        }
        return this.f66171q.getLocalPort();
    }

    /* renamed from: i */
    public final boolean m1623i() {
        return m1617o() && !this.f66171q.isClosed() && this.f66173s.isAlive();
    }

    /* renamed from: j */
    public AbstractC21413b<ServerSocket, IOException> m1622j() {
        return this.f66172r;
    }

    /* renamed from: a */
    public void m1637a(AbstractC21413b<ServerSocket, IOException> bVar) {
        this.f66172r = bVar;
    }

    /* renamed from: k */
    public String m1621k() {
        return this.f66167m;
    }

    /* renamed from: l */
    public AbstractC21412a<AbstractC21429e> m1620l() {
        return this.f66175u;
    }

    /* renamed from: a */
    public void m1639a(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
        this.f66172r = new C21423b(sSLServerSocketFactory, strArr);
    }

    /* renamed from: a */
    public Response mo1635a(AbstractC21424c cVar) {
        for (AbstractC21414c<AbstractC21424c, Response> cVar2 : this.f66169o) {
            Response a = cVar2.mo1616a(cVar);
            if (a != null) {
                return a;
            }
        }
        return this.f66174t.mo1616a(cVar);
    }

    @Deprecated
    /* renamed from: b */
    protected Response mo1630b(AbstractC21424c cVar) {
        return Response.m1548a(Status.NOT_FOUND, "text/plain", "Not Found");
    }

    /* renamed from: a */
    public void m1634a(AbstractC21432b bVar) {
        this.f66170p = bVar;
    }

    /* renamed from: a */
    public void m1638a(AbstractC21412a<AbstractC21429e> aVar) {
        this.f66175u = aVar;
    }

    /* renamed from: m */
    public void m1619m() throws IOException {
        m1633b(5000);
    }

    /* renamed from: b */
    public void m1633b(int i) throws IOException {
        m1647a(i, true);
    }

    /* renamed from: a */
    public void m1647a(int i, boolean z) throws IOException {
        this.f66171q = m1622j().mo1588b();
        this.f66171q.setReuseAddress(true);
        RunnableC21430d a = m1648a(i);
        this.f66173s = new Thread(a);
        this.f66173s.setDaemon(z);
        this.f66173s.setName("NanoHttpd Main Listener");
        this.f66173s.start();
        while (!a.m1567b() && a.m1568a() == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (a.m1568a() != null) {
            throw a.m1568a();
        }
    }

    /* renamed from: n */
    public void m1618n() {
        try {
            m1646a(this.f66171q);
            this.f66170p.mo1563b();
            if (this.f66173s != null) {
                this.f66173s.join();
            }
        } catch (Exception e) {
            f66165k.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
        }
    }

    /* renamed from: o */
    public final boolean m1617o() {
        return (this.f66171q == null || this.f66173s == null) ? false : true;
    }
}
