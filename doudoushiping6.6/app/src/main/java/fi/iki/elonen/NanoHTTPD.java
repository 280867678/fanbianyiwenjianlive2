package fi.iki.elonen;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.util.DateUtils;
import com.google.android.exoplayer2.C6011c;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20559q;
import org.jsoup.helper.C21214b;
import org.nanohttpd.protocols.http.C21421b;

/* loaded from: classes5.dex */
public abstract class NanoHTTPD {

    /* renamed from: d */
    public static final int f55623d = 5000;

    /* renamed from: e */
    public static final String f55624e = "text/plain";

    /* renamed from: f */
    public static final String f55625f = "text/html";

    /* renamed from: g */
    protected static Map<String, String> f55626g = null;

    /* renamed from: j */
    private static final String f55628j = "([ |\t]*Content-Disposition[ |\t]*:)(.*)";

    /* renamed from: l */
    private static final String f55630l = "([ |\t]*content-type[ |\t]*:)(.*)";

    /* renamed from: n */
    private static final String f55632n = "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]";

    /* renamed from: p */
    private static final String f55634p = "NanoHttpd.QUERY_STRING";

    /* renamed from: h */
    protected AbstractC17465a f55636h;

    /* renamed from: r */
    private final String f55637r;

    /* renamed from: s */
    private final int f55638s;

    /* renamed from: t */
    private volatile ServerSocket f55639t;

    /* renamed from: u */
    private AbstractC17478n f55640u;

    /* renamed from: v */
    private Thread f55641v;

    /* renamed from: w */
    private AbstractC17481q f55642w;

    /* renamed from: a */
    private static final String f55620a = "[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;]*)['|\"]?";

    /* renamed from: b */
    private static final Pattern f55621b = Pattern.compile(f55620a, 2);

    /* renamed from: c */
    private static final String f55622c = "[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;]*)['|\"]?";

    /* renamed from: i */
    private static final Pattern f55627i = Pattern.compile(f55622c, 2);

    /* renamed from: k */
    private static final Pattern f55629k = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);

    /* renamed from: m */
    private static final Pattern f55631m = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);

    /* renamed from: o */
    private static final Pattern f55633o = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");

    /* renamed from: q */
    private static final Logger f55635q = Logger.getLogger(NanoHTTPD.class.getName());

    /* renamed from: fi.iki.elonen.NanoHTTPD$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17465a {
        /* renamed from: a */
        void mo18140a();

        /* renamed from: a */
        void mo18139a(RunnableC17466b bVar);

        /* renamed from: b */
        void mo18137b(RunnableC17466b bVar);
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$k */
    /* loaded from: classes5.dex */
    public interface AbstractC17475k {
        /* renamed from: a */
        void mo18126a() throws IOException;

        /* renamed from: a */
        void mo18125a(Map<String, String> map) throws IOException, ResponseException;

        /* renamed from: b */
        C17468d mo18124b();

        /* renamed from: c */
        Map<String, String> mo18123c();

        /* renamed from: d */
        InputStream mo18122d();

        /* renamed from: e */
        Method mo18121e();

        /* renamed from: f */
        Map<String, String> mo18120f();

        /* renamed from: g */
        String mo18119g();

        /* renamed from: h */
        String mo18118h();
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$n */
    /* loaded from: classes5.dex */
    public interface AbstractC17478n {
        /* renamed from: a */
        ServerSocket mo18115a() throws IOException;
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$o */
    /* loaded from: classes5.dex */
    public interface AbstractC17479o {
        /* renamed from: a */
        void mo18114a() throws Exception;

        /* renamed from: b */
        String mo18113b();

        /* renamed from: c */
        OutputStream mo18112c() throws Exception;
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$p */
    /* loaded from: classes5.dex */
    public interface AbstractC17480p {
        /* renamed from: a */
        AbstractC17479o mo18110a(String str) throws Exception;

        /* renamed from: a */
        void mo18111a();
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$q */
    /* loaded from: classes5.dex */
    public interface AbstractC17481q {
        /* renamed from: a */
        AbstractC17480p mo18109a();
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$b */
    /* loaded from: classes5.dex */
    public class RunnableC17466b implements Runnable {

        /* renamed from: b */
        private final InputStream f55656b;

        /* renamed from: c */
        private final Socket f55657c;

        private RunnableC17466b(InputStream inputStream, Socket socket) {
            this.f55656b = inputStream;
            this.f55657c = socket;
        }

        /* renamed from: a */
        public void m18148a() {
            NanoHTTPD.m18188b(this.f55656b);
            NanoHTTPD.m18188b(this.f55657c);
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = this.f55657c.getOutputStream();
                    C17474j jVar = new C17474j(NanoHTTPD.this.f55642w.mo18109a(), this.f55656b, outputStream, this.f55657c.getInetAddress());
                    while (!this.f55657c.isClosed()) {
                        jVar.mo18126a();
                    }
                } catch (Exception e) {
                    if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                        NanoHTTPD.f55635q.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                    }
                }
            } finally {
                NanoHTTPD.m18188b(outputStream);
                NanoHTTPD.m18188b(this.f55656b);
                NanoHTTPD.m18188b(this.f55657c);
                NanoHTTPD.this.f55636h.mo18139a(this);
            }
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$c */
    /* loaded from: classes5.dex */
    public static class C17467c {

        /* renamed from: a */
        private final String f55658a;

        /* renamed from: b */
        private final String f55659b;

        /* renamed from: c */
        private final String f55660c;

        /* renamed from: a */
        public static String m18146a(int i) {
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.f9164c, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            calendar.add(5, i);
            return simpleDateFormat.format(calendar.getTime());
        }

        public C17467c(String str, String str2) {
            this(str, str2, 30);
        }

        public C17467c(String str, String str2, int i) {
            this.f55658a = str;
            this.f55659b = str2;
            this.f55660c = m18146a(i);
        }

        public C17467c(String str, String str2, String str3) {
            this.f55658a = str;
            this.f55659b = str2;
            this.f55660c = str3;
        }

        /* renamed from: a */
        public String m18147a() {
            return String.format("%s=%s; expires=%s", this.f55658a, this.f55659b, this.f55660c);
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$d */
    /* loaded from: classes5.dex */
    public class C17468d implements Iterable<String> {

        /* renamed from: b */
        private final HashMap<String, String> f55662b = new HashMap<>();

        /* renamed from: c */
        private final ArrayList<C17467c> f55663c = new ArrayList<>();

        public C17468d(Map<String, String> map) {
            String str = map.get("cookie");
            if (str != null) {
                for (String str2 : str.split(C2794j.f5764b)) {
                    String[] split = str2.trim().split("=");
                    if (split.length == 2) {
                        this.f55662b.put(split[0], split[1]);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m18143a(String str) {
            m18142a(str, "-delete-", -30);
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f55662b.keySet().iterator();
        }

        /* renamed from: b */
        public String m18141b(String str) {
            return this.f55662b.get(str);
        }

        /* renamed from: a */
        public void m18144a(C17467c cVar) {
            this.f55663c.add(cVar);
        }

        /* renamed from: a */
        public void m18142a(String str, String str2, int i) {
            this.f55663c.add(new C17467c(str, str2, C17467c.m18146a(i)));
        }

        /* renamed from: a */
        public void m18145a(Response response) {
            Iterator<C17467c> it2 = this.f55663c.iterator();
            while (it2.hasNext()) {
                response.m18160a(C20552k.f63511ag, it2.next().m18147a());
            }
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$e */
    /* loaded from: classes5.dex */
    public static class C17469e implements AbstractC17465a {

        /* renamed from: a */
        private long f55664a;

        /* renamed from: b */
        private final List<RunnableC17466b> f55665b = Collections.synchronizedList(new ArrayList());

        /* renamed from: b */
        public List<RunnableC17466b> m18138b() {
            return this.f55665b;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17465a
        /* renamed from: a */
        public void mo18140a() {
            Iterator it2 = new ArrayList(this.f55665b).iterator();
            while (it2.hasNext()) {
                ((RunnableC17466b) it2.next()).m18148a();
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17465a
        /* renamed from: a */
        public void mo18139a(RunnableC17466b bVar) {
            this.f55665b.remove(bVar);
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17465a
        /* renamed from: b */
        public void mo18137b(RunnableC17466b bVar) {
            this.f55664a++;
            Thread thread = new Thread(bVar);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.f55664a + ")");
            this.f55665b.add(bVar);
            thread.start();
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$g */
    /* loaded from: classes5.dex */
    public static class C17471g implements AbstractC17479o {

        /* renamed from: a */
        private final File f55666a;

        /* renamed from: b */
        private final OutputStream f55667b;

        public C17471g(File file) throws IOException {
            this.f55666a = File.createTempFile("NanoHTTPD-", "", file);
            this.f55667b = new FileOutputStream(this.f55666a);
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17479o
        /* renamed from: a */
        public void mo18114a() throws Exception {
            NanoHTTPD.m18188b(this.f55667b);
            if (!this.f55666a.delete()) {
                throw new Exception("could not delete temporary file");
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17479o
        /* renamed from: b */
        public String mo18113b() {
            return this.f55666a.getAbsolutePath();
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17479o
        /* renamed from: c */
        public OutputStream mo18112c() throws Exception {
            return this.f55667b;
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$h */
    /* loaded from: classes5.dex */
    public static class C17472h implements AbstractC17480p {

        /* renamed from: a */
        private final File f55668a = new File(System.getProperty("java.io.tmpdir"));

        /* renamed from: b */
        private final List<AbstractC17479o> f55669b;

        public C17472h() {
            if (!this.f55668a.exists()) {
                this.f55668a.mkdirs();
            }
            this.f55669b = new ArrayList();
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17480p
        /* renamed from: a */
        public void mo18111a() {
            for (AbstractC17479o oVar : this.f55669b) {
                try {
                    oVar.mo18114a();
                } catch (Exception e) {
                    NanoHTTPD.f55635q.log(Level.WARNING, "could not delete file ", (Throwable) e);
                }
            }
            this.f55669b.clear();
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17480p
        /* renamed from: a */
        public AbstractC17479o mo18110a(String str) throws Exception {
            C17471g gVar = new C17471g(this.f55668a);
            this.f55669b.add(gVar);
            return gVar;
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$i */
    /* loaded from: classes5.dex */
    private class C17473i implements AbstractC17481q {
        private C17473i() {
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17481q
        /* renamed from: a */
        public AbstractC17480p mo18109a() {
            return new C17472h();
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$f */
    /* loaded from: classes5.dex */
    public static class C17470f implements AbstractC17478n {
        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17478n
        /* renamed from: a */
        public ServerSocket mo18115a() throws IOException {
            return new ServerSocket();
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$l */
    /* loaded from: classes5.dex */
    public static class C17476l implements AbstractC17478n {

        /* renamed from: a */
        private SSLServerSocketFactory f55689a;

        /* renamed from: b */
        private String[] f55690b;

        public C17476l(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
            this.f55689a = sSLServerSocketFactory;
            this.f55690b = strArr;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17478n
        /* renamed from: a */
        public ServerSocket mo18115a() throws IOException {
            SSLServerSocket sSLServerSocket = (SSLServerSocket) this.f55689a.createServerSocket();
            String[] strArr = this.f55690b;
            if (strArr != null) {
                sSLServerSocket.setEnabledProtocols(strArr);
            } else {
                sSLServerSocket.setEnabledProtocols(sSLServerSocket.getSupportedProtocols());
            }
            sSLServerSocket.setUseClientMode(false);
            sSLServerSocket.setWantClientAuth(false);
            sSLServerSocket.setNeedClientAuth(false);
            return sSLServerSocket;
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$j */
    /* loaded from: classes5.dex */
    protected class C17474j implements AbstractC17475k {

        /* renamed from: a */
        public static final int f55671a = 8192;

        /* renamed from: b */
        public static final int f55672b = 1024;

        /* renamed from: d */
        private static final int f55673d = 512;

        /* renamed from: e */
        private static final int f55674e = 1024;

        /* renamed from: f */
        private final AbstractC17480p f55676f;

        /* renamed from: g */
        private final OutputStream f55677g;

        /* renamed from: h */
        private final BufferedInputStream f55678h;

        /* renamed from: i */
        private int f55679i;

        /* renamed from: j */
        private int f55680j;

        /* renamed from: k */
        private String f55681k;

        /* renamed from: l */
        private Method f55682l;

        /* renamed from: m */
        private Map<String, String> f55683m;

        /* renamed from: n */
        private Map<String, String> f55684n;

        /* renamed from: o */
        private C17468d f55685o;

        /* renamed from: p */
        private String f55686p;

        /* renamed from: q */
        private String f55687q;

        /* renamed from: r */
        private String f55688r;

        public C17474j(AbstractC17480p pVar, InputStream inputStream, OutputStream outputStream) {
            this.f55676f = pVar;
            this.f55678h = new BufferedInputStream(inputStream, 8192);
            this.f55677g = outputStream;
        }

        public C17474j(AbstractC17480p pVar, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            this.f55676f = pVar;
            this.f55678h = new BufferedInputStream(inputStream, 8192);
            this.f55677g = outputStream;
            this.f55687q = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
            this.f55684n = new HashMap();
        }

        /* renamed from: a */
        private void m18136a(BufferedReader bufferedReader, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) throws ResponseException {
            String str;
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                    if (stringTokenizer.hasMoreTokens()) {
                        map.put("method", stringTokenizer.nextToken());
                        if (stringTokenizer.hasMoreTokens()) {
                            String nextToken = stringTokenizer.nextToken();
                            int indexOf = nextToken.indexOf(63);
                            if (indexOf >= 0) {
                                m18134a(nextToken.substring(indexOf + 1), map2);
                                str = NanoHTTPD.m18184c(nextToken.substring(0, indexOf));
                            } else {
                                str = NanoHTTPD.m18184c(nextToken);
                            }
                            if (stringTokenizer.hasMoreTokens()) {
                                this.f55688r = stringTokenizer.nextToken();
                            } else {
                                this.f55688r = C20559q.f63754c;
                                NanoHTTPD.f55635q.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                            }
                            String readLine2 = bufferedReader.readLine();
                            while (readLine2 != null && readLine2.trim().length() > 0) {
                                int indexOf2 = readLine2.indexOf(58);
                                if (indexOf2 >= 0) {
                                    map3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine2.substring(indexOf2 + 1).trim());
                                }
                                readLine2 = bufferedReader.readLine();
                            }
                            map.put("uri", str);
                            return;
                        }
                        throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                    }
                    throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
            } catch (IOException e) {
                Response.Status status = Response.Status.INTERNAL_ERROR;
                throw new ResponseException(status, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
            }
        }

        /* renamed from: a */
        private void m18135a(String str, String str2, ByteBuffer byteBuffer, Map<String, String> map, Map<String, String> map2) throws ResponseException {
            try {
                int[] a = m18131a(byteBuffer, str.getBytes());
                int i = 2;
                if (a.length >= 2) {
                    int i2 = 1024;
                    byte[] bArr = new byte[1024];
                    int i3 = 0;
                    int i4 = 0;
                    while (i4 < a.length - 1) {
                        byteBuffer.position(a[i4]);
                        int remaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                        byteBuffer.get(bArr, i3, remaining);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, remaining), Charset.forName(str2)), remaining);
                        if (bufferedReader.readLine().contains(str)) {
                            String readLine = bufferedReader.readLine();
                            String str3 = null;
                            String str4 = null;
                            String str5 = null;
                            int i5 = 2;
                            while (readLine != null && readLine.trim().length() > 0) {
                                Matcher matcher = NanoHTTPD.f55629k.matcher(readLine);
                                if (matcher.matches()) {
                                    Matcher matcher2 = NanoHTTPD.f55633o.matcher(matcher.group(i));
                                    while (matcher2.find()) {
                                        str3 = str3;
                                        String group = matcher2.group(1);
                                        if (group.equalsIgnoreCase("name")) {
                                            str4 = matcher2.group(2);
                                        } else if (group.equalsIgnoreCase(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME)) {
                                            str3 = matcher2.group(2);
                                        }
                                    }
                                }
                                Matcher matcher3 = NanoHTTPD.f55631m.matcher(readLine);
                                if (matcher3.matches()) {
                                    str5 = matcher3.group(2).trim();
                                }
                                readLine = bufferedReader.readLine();
                                i5++;
                                i = 2;
                            }
                            int i6 = 0;
                            while (true) {
                                i5--;
                                if (i5 <= 0) {
                                    break;
                                }
                                i6 = m18130a(bArr, i6);
                            }
                            if (i6 < remaining - 4) {
                                int i7 = a[i4] + i6;
                                i4++;
                                int i8 = a[i4] - 4;
                                byteBuffer.position(i7);
                                if (str5 == null) {
                                    byte[] bArr2 = new byte[i8 - i7];
                                    byteBuffer.get(bArr2);
                                    map.put(str4, new String(bArr2, str2));
                                } else {
                                    String a2 = m18132a(byteBuffer, i7, i8 - i7, str3);
                                    if (!map2.containsKey(str4)) {
                                        map2.put(str4, a2);
                                    } else {
                                        int i9 = 2;
                                        while (true) {
                                            if (!map2.containsKey(str4 + i9)) {
                                                break;
                                            }
                                            i9++;
                                        }
                                        map2.put(str4 + i9, a2);
                                    }
                                    map.put(str4, str3);
                                }
                                i2 = 1024;
                                i = 2;
                                i3 = 0;
                            } else {
                                throw new ResponseException(Response.Status.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                            }
                        } else {
                            throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                        }
                    }
                    return;
                }
                throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
            } catch (ResponseException e) {
                throw e;
            } catch (Exception e2) {
                throw new ResponseException(Response.Status.INTERNAL_ERROR, e2.toString());
            }
        }

        /* renamed from: a */
        private int m18130a(byte[] bArr, int i) {
            while (bArr[i] != 10) {
                i++;
            }
            return i + 1;
        }

        /* renamed from: a */
        private void m18134a(String str, Map<String, String> map) {
            if (str == null) {
                this.f55686p = "";
                return;
            }
            this.f55686p = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, C2773a.f5664b);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                if (indexOf >= 0) {
                    map.put(NanoHTTPD.m18184c(nextToken.substring(0, indexOf)).trim(), NanoHTTPD.m18184c(nextToken.substring(indexOf + 1)));
                } else {
                    map.put(NanoHTTPD.m18184c(nextToken).trim(), "");
                }
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: a */
        public void mo18126a() throws IOException {
            byte[] bArr;
            boolean z;
            int read;
            Response response = null;
            try {
                try {
                    try {
                        try {
                            bArr = new byte[8192];
                            z = false;
                            this.f55679i = 0;
                            this.f55680j = 0;
                            this.f55678h.mark(8192);
                            try {
                                read = this.f55678h.read(bArr, 0, 8192);
                            } catch (Exception unused) {
                                NanoHTTPD.m18188b(this.f55678h);
                                NanoHTTPD.m18188b(this.f55677g);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } finally {
                            NanoHTTPD.m18188b((Object) null);
                            this.f55676f.mo18111a();
                        }
                    } catch (ResponseException e) {
                        NanoHTTPD.m18208a(e.getStatus(), "text/plain", e.getMessage()).m18164a(this.f55677g);
                        NanoHTTPD.m18188b(this.f55677g);
                    }
                } catch (SocketException e2) {
                    throw e2;
                }
            } catch (SocketTimeoutException e3) {
                throw e3;
            } catch (IOException e4) {
                NanoHTTPD.m18208a(Response.Status.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e4.getMessage()).m18164a(this.f55677g);
                NanoHTTPD.m18188b(this.f55677g);
            }
            if (read != -1) {
                while (read > 0) {
                    this.f55680j += read;
                    this.f55679i = m18129b(bArr, this.f55680j);
                    if (this.f55679i > 0) {
                        break;
                    }
                    read = this.f55678h.read(bArr, this.f55680j, 8192 - this.f55680j);
                }
                if (this.f55679i < this.f55680j) {
                    this.f55678h.reset();
                    this.f55678h.skip(this.f55679i);
                }
                this.f55683m = new HashMap();
                if (this.f55684n == null) {
                    this.f55684n = new HashMap();
                } else {
                    this.f55684n.clear();
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.f55680j)));
                HashMap hashMap = new HashMap();
                m18136a(bufferedReader, hashMap, this.f55683m, this.f55684n);
                if (this.f55687q != null) {
                    this.f55684n.put("remote-addr", this.f55687q);
                    this.f55684n.put("http-client-ip", this.f55687q);
                }
                this.f55682l = Method.lookup(hashMap.get("method"));
                if (this.f55682l != null) {
                    this.f55681k = hashMap.get("uri");
                    this.f55685o = new C17468d(this.f55684n);
                    String str = this.f55684n.get("connection");
                    boolean z2 = this.f55688r.equals(C20559q.f63754c) && (str == null || !str.matches("(?i).*close.*"));
                    response = NanoHTTPD.this.mo18205a((AbstractC17475k) this);
                    if (response != null) {
                        String str2 = this.f55684n.get("accept-encoding");
                        this.f55685o.m18145a(response);
                        response.m18167a(this.f55682l);
                        if (NanoHTTPD.this.m18207a(response) && str2 != null && str2.contains("gzip")) {
                            z = true;
                        }
                        response.m18158a(z);
                        response.m18154b(z2);
                        response.m18164a(this.f55677g);
                        if (!z2 || "close".equalsIgnoreCase(response.m18161a("connection"))) {
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                        return;
                    }
                    throw new ResponseException(Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                }
                throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error.");
            }
            NanoHTTPD.m18188b(this.f55678h);
            NanoHTTPD.m18188b(this.f55677g);
            throw new SocketException("NanoHttpd Shutdown");
        }

        /* renamed from: b */
        private int m18129b(byte[] bArr, int i) {
            int i2;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i4 >= i) {
                    return 0;
                }
                if (bArr[i3] == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                    return i3 + 4;
                }
                if (bArr[i3] == 10 && bArr[i4] == 10) {
                    return i3 + 2;
                }
                i3 = i4;
            }
        }

        /* renamed from: a */
        private int[] m18131a(ByteBuffer byteBuffer, byte[] bArr) {
            int[] iArr = new int[0];
            if (byteBuffer.remaining() < bArr.length) {
                return iArr;
            }
            byte[] bArr2 = new byte[bArr.length + 4096];
            int remaining = byteBuffer.remaining() < bArr2.length ? byteBuffer.remaining() : bArr2.length;
            byteBuffer.get(bArr2, 0, remaining);
            int length = remaining - bArr.length;
            int[] iArr2 = iArr;
            int i = 0;
            while (true) {
                int[] iArr3 = iArr2;
                int i2 = 0;
                while (i2 < length) {
                    int[] iArr4 = iArr3;
                    for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                        if (i3 == bArr.length - 1) {
                            int[] iArr5 = new int[iArr4.length + 1];
                            System.arraycopy(iArr4, 0, iArr5, 0, iArr4.length);
                            iArr5[iArr4.length] = i + i2;
                            iArr4 = iArr5;
                        }
                    }
                    i2++;
                    iArr3 = iArr4;
                }
                i += length;
                System.arraycopy(bArr2, bArr2.length - bArr.length, bArr2, 0, bArr.length);
                length = bArr2.length - bArr.length;
                if (byteBuffer.remaining() < length) {
                    length = byteBuffer.remaining();
                }
                byteBuffer.get(bArr2, bArr.length, length);
                if (length <= 0) {
                    return iArr3;
                }
                iArr2 = iArr3;
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: b */
        public C17468d mo18124b() {
            return this.f55685o;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: c */
        public final Map<String, String> mo18123c() {
            return this.f55684n;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: d */
        public final InputStream mo18122d() {
            return this.f55678h;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: e */
        public final Method mo18121e() {
            return this.f55682l;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: f */
        public final Map<String, String> mo18120f() {
            return this.f55683m;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: g */
        public String mo18119g() {
            return this.f55686p;
        }

        /* renamed from: j */
        private RandomAccessFile m18127j() {
            try {
                return new RandomAccessFile(this.f55676f.mo18110a(null).mo18113b(), "rw");
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: h */
        public final String mo18118h() {
            return this.f55681k;
        }

        /* renamed from: i */
        public long m18128i() {
            if (this.f55684n.containsKey("content-length")) {
                return Long.parseLong(this.f55684n.get("content-length"));
            }
            int i = this.f55679i;
            int i2 = this.f55680j;
            if (i < i2) {
                return i2 - i;
            }
            return 0L;
        }

        @Override // fi.iki.elonen.NanoHTTPD.AbstractC17475k
        /* renamed from: a */
        public void mo18125a(Map<String, String> map) throws IOException, ResponseException {
            RandomAccessFile randomAccessFile;
            Throwable th;
            DataOutput dataOutput;
            ByteArrayOutputStream byteArrayOutputStream;
            ByteBuffer map2;
            StringTokenizer stringTokenizer;
            try {
                long i = m18128i();
                if (i < 1024) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    randomAccessFile = null;
                    dataOutput = new DataOutputStream(byteArrayOutputStream);
                } else {
                    DataOutput j = m18127j();
                    randomAccessFile = j;
                    byteArrayOutputStream = null;
                    dataOutput = j;
                }
                try {
                    byte[] bArr = new byte[512];
                    while (this.f55680j >= 0 && i > 0) {
                        this.f55680j = this.f55678h.read(bArr, 0, (int) Math.min(i, 512L));
                        i -= this.f55680j;
                        if (this.f55680j > 0) {
                            dataOutput.write(bArr, 0, this.f55680j);
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                    } else {
                        map2 = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                        randomAccessFile.seek(0L);
                    }
                    ByteBuffer byteBuffer = map2;
                    if (Method.POST.equals(this.f55682l)) {
                        String str = "";
                        String str2 = this.f55684n.get(AbstractC2772e.f5647d);
                        if (str2 != null) {
                            stringTokenizer = new StringTokenizer(str2, ",; ");
                            if (stringTokenizer.hasMoreTokens()) {
                                str = stringTokenizer.nextToken();
                            }
                        } else {
                            stringTokenizer = null;
                        }
                        if (!C21214b.f65834d.equalsIgnoreCase(str)) {
                            byte[] bArr2 = new byte[byteBuffer.remaining()];
                            byteBuffer.get(bArr2);
                            String trim = new String(bArr2).trim();
                            if ("application/x-www-form-urlencoded".equalsIgnoreCase(str)) {
                                m18134a(trim, this.f55683m);
                            } else if (trim.length() != 0) {
                                map.put(C21421b.f66197a, trim);
                            }
                        } else if (stringTokenizer.hasMoreTokens()) {
                            m18135a(m18133a(str2, NanoHTTPD.f55627i, null), m18133a(str2, NanoHTTPD.f55621b, C6011c.f17781i), byteBuffer, this.f55683m, map);
                        } else {
                            throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                        }
                    } else if (Method.PUT.equals(this.f55682l)) {
                        map.put(C16398a.f51310e, m18132a(byteBuffer, 0, byteBuffer.limit(), (String) null));
                    }
                    NanoHTTPD.m18188b(randomAccessFile);
                } catch (Throwable th2) {
                    th = th2;
                    NanoHTTPD.m18188b(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
            }
        }

        /* renamed from: a */
        private String m18133a(String str, Pattern pattern, String str2) {
            Matcher matcher = pattern.matcher(str);
            return matcher.find() ? matcher.group(2) : str2;
        }

        /* renamed from: a */
        private String m18132a(ByteBuffer byteBuffer, int i, int i2, String str) {
            Throwable th;
            Exception e;
            AbstractC17479o a;
            ByteBuffer duplicate;
            FileOutputStream fileOutputStream;
            if (i2 <= 0) {
                return "";
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    a = this.f55676f.mo18110a(str);
                    duplicate = byteBuffer.duplicate();
                    fileOutputStream = new FileOutputStream(a.mo18113b());
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                FileChannel channel = fileOutputStream.getChannel();
                duplicate.position(i).limit(i + i2);
                channel.write(duplicate.slice());
                String b = a.mo18113b();
                NanoHTTPD.m18188b(fileOutputStream);
                return b;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                throw new Error(e);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                NanoHTTPD.m18188b(fileOutputStream2);
                throw th;
            }
        }
    }

    /* loaded from: classes5.dex */
    public enum Method {
        GET,
        PUT,
        POST,
        DELETE,
        HEAD,
        OPTIONS,
        TRACE,
        CONNECT,
        PATCH;

        static Method lookup(String str) {
            Method[] values;
            for (Method method : values()) {
                if (method.toString().equalsIgnoreCase(str)) {
                    return method;
                }
            }
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public static class Response implements Closeable {

        /* renamed from: a */
        private AbstractC17464b f55644a;

        /* renamed from: b */
        private String f55645b;

        /* renamed from: c */
        private InputStream f55646c;

        /* renamed from: d */
        private long f55647d;

        /* renamed from: e */
        private final Map<String, String> f55648e = new HashMap();

        /* renamed from: f */
        private Method f55649f;

        /* renamed from: g */
        private boolean f55650g;

        /* renamed from: h */
        private boolean f55651h;

        /* renamed from: i */
        private boolean f55652i;

        /* renamed from: fi.iki.elonen.NanoHTTPD$Response$b */
        /* loaded from: classes5.dex */
        public interface AbstractC17464b {
            String getDescription();

            int getRequestStatus();
        }

        /* loaded from: classes5.dex */
        public enum Status implements AbstractC17464b {
            SWITCH_PROTOCOL(101, "Switching Protocols"),
            OK(200, "OK"),
            CREATED(201, "Created"),
            ACCEPTED(202, "Accepted"),
            NO_CONTENT(204, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            REDIRECT(301, "Moved Permanently"),
            NOT_MODIFIED(304, "Not Modified"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(401, "Unauthorized"),
            FORBIDDEN(403, "Forbidden"),
            NOT_FOUND(404, "Not Found"),
            METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
            NOT_ACCEPTABLE(406, "Not Acceptable"),
            REQUEST_TIMEOUT(408, "Request Timeout"),
            CONFLICT(409, "Conflict"),
            RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
            INTERNAL_ERROR(500, "Internal Server Error"),
            NOT_IMPLEMENTED(501, "Not Implemented"),
            UNSUPPORTED_HTTP_VERSION(505, "HTTP Version Not Supported");
            
            private final String description;
            private final int requestStatus;

            Status(int i, String str) {
                this.requestStatus = i;
                this.description = str;
            }

            @Override // fi.iki.elonen.NanoHTTPD.Response.AbstractC17464b
            public String getDescription() {
                return "" + this.requestStatus + ConstantUtils.PLACEHOLDER_STR_ONE + this.description;
            }

            @Override // fi.iki.elonen.NanoHTTPD.Response.AbstractC17464b
            public int getRequestStatus() {
                return this.requestStatus;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: fi.iki.elonen.NanoHTTPD$Response$a */
        /* loaded from: classes5.dex */
        public static class C17463a extends FilterOutputStream {
            public C17463a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                write(new byte[]{(byte) i}, 0, 1);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                write(bArr, 0, bArr.length);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (i2 != 0) {
                    this.out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
                    this.out.write(bArr, i, i2);
                    this.out.write("\r\n".getBytes());
                }
            }

            /* renamed from: a */
            public void m18149a() throws IOException {
                this.out.write("0\r\n\r\n".getBytes());
            }
        }

        protected Response(AbstractC17464b bVar, String str, InputStream inputStream, long j) {
            this.f55644a = bVar;
            this.f55645b = str;
            boolean z = false;
            if (inputStream == null) {
                this.f55646c = new ByteArrayInputStream(new byte[0]);
                this.f55647d = 0L;
            } else {
                this.f55646c = inputStream;
                this.f55647d = j;
            }
            this.f55650g = this.f55647d < 0 ? true : z;
            this.f55652i = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStream = this.f55646c;
            if (inputStream != null) {
                inputStream.close();
            }
        }

        /* renamed from: a */
        public void m18160a(String str, String str2) {
            this.f55648e.put(str, str2);
        }

        /* renamed from: a */
        public InputStream m18168a() {
            return this.f55646c;
        }

        /* renamed from: a */
        public String m18161a(String str) {
            for (String str2 : this.f55648e.keySet()) {
                if (str2.equalsIgnoreCase(str)) {
                    return this.f55648e.get(str2);
                }
            }
            return null;
        }

        /* renamed from: b */
        public String m18157b() {
            return this.f55645b;
        }

        /* renamed from: c */
        public Method m18153c() {
            return this.f55649f;
        }

        /* renamed from: d */
        public AbstractC17464b m18150d() {
            return this.f55644a;
        }

        /* renamed from: a */
        public void m18158a(boolean z) {
            this.f55651h = z;
        }

        /* renamed from: b */
        public void m18154b(boolean z) {
            this.f55652i = z;
        }

        /* renamed from: a */
        private static boolean m18159a(Map<String, String> map, String str) {
            boolean z = false;
            for (String str2 : map.keySet()) {
                z |= str2.equalsIgnoreCase(str);
            }
            return z;
        }

        /* renamed from: a */
        protected void m18164a(OutputStream outputStream) {
            String str = this.f55645b;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.f55644a != null) {
                    PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8")), false);
                    printWriter.print("HTTP/1.1 " + this.f55644a.getDescription() + " \r\n");
                    if (str != null) {
                        printWriter.print("Content-Type: " + str + "\r\n");
                    }
                    if (this.f55648e == null || this.f55648e.get("Date") == null) {
                        printWriter.print("Date: " + simpleDateFormat.format(new Date()) + "\r\n");
                    }
                    if (this.f55648e != null) {
                        for (String str2 : this.f55648e.keySet()) {
                            printWriter.print(str2 + ": " + this.f55648e.get(str2) + "\r\n");
                        }
                    }
                    if (!m18159a(this.f55648e, "connection")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Connection: ");
                        sb.append(this.f55652i ? C20551j.f63430e : "close");
                        sb.append("\r\n");
                        printWriter.print(sb.toString());
                    }
                    if (m18159a(this.f55648e, "content-length")) {
                        this.f55651h = false;
                    }
                    if (this.f55651h) {
                        printWriter.print("Content-Encoding: gzip\r\n");
                        m18151c(true);
                    }
                    long j = this.f55646c != null ? this.f55647d : 0L;
                    if (this.f55649f != Method.HEAD && this.f55650g) {
                        printWriter.print("Transfer-Encoding: chunked\r\n");
                    } else if (!this.f55651h) {
                        j = m18162a(printWriter, this.f55648e, j);
                    }
                    printWriter.print("\r\n");
                    printWriter.flush();
                    m18163a(outputStream, j);
                    outputStream.flush();
                    NanoHTTPD.m18188b(this.f55646c);
                    return;
                }
                throw new Error("sendResponse(): Status can't be null.");
            } catch (IOException e) {
                NanoHTTPD.f55635q.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
            }
        }

        /* renamed from: a */
        private void m18163a(OutputStream outputStream, long j) throws IOException {
            if (this.f55649f == Method.HEAD || !this.f55650g) {
                m18156b(outputStream, j);
                return;
            }
            C17463a aVar = new C17463a(outputStream);
            m18156b(aVar, -1L);
            aVar.m18149a();
        }

        /* renamed from: b */
        private void m18156b(OutputStream outputStream, long j) throws IOException {
            if (this.f55651h) {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                m18152c(gZIPOutputStream, -1L);
                gZIPOutputStream.finish();
                return;
            }
            m18152c(outputStream, j);
        }

        /* renamed from: c */
        private void m18152c(OutputStream outputStream, long j) throws IOException {
            long j2;
            byte[] bArr = new byte[(int) 16384];
            boolean z = j == -1;
            while (true) {
                if (j > 0 || z) {
                    if (z) {
                        j2 = 16384;
                    } else {
                        j2 = Math.min(j, 16384L);
                    }
                    int read = this.f55646c.read(bArr, 0, (int) j2);
                    if (read > 0) {
                        outputStream.write(bArr, 0, read);
                        if (!z) {
                            j -= read;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        protected static long m18162a(PrintWriter printWriter, Map<String, String> map, long j) {
            for (String str : map.keySet()) {
                if (str.equalsIgnoreCase("content-length")) {
                    try {
                        return Long.parseLong(map.get(str));
                    } catch (NumberFormatException unused) {
                        return j;
                    }
                }
            }
            printWriter.print("Content-Length: " + j + "\r\n");
            return j;
        }

        /* renamed from: c */
        public void m18151c(boolean z) {
            this.f55650g = z;
        }

        /* renamed from: a */
        public void m18165a(InputStream inputStream) {
            this.f55646c = inputStream;
        }

        /* renamed from: b */
        public void m18155b(String str) {
            this.f55645b = str;
        }

        /* renamed from: a */
        public void m18167a(Method method) {
            this.f55649f = method;
        }

        /* renamed from: a */
        public void m18166a(AbstractC17464b bVar) {
            this.f55644a = bVar;
        }
    }

    /* loaded from: classes5.dex */
    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;
        private final Response.Status status;

        public ResponseException(Response.Status status, String str) {
            super(str);
            this.status = status;
        }

        public ResponseException(Response.Status status, String str, Exception exc) {
            super(str, exc);
            this.status = status;
        }

        public Response.Status getStatus() {
            return this.status;
        }
    }

    /* renamed from: fi.iki.elonen.NanoHTTPD$m */
    /* loaded from: classes5.dex */
    public class RunnableC17477m implements Runnable {

        /* renamed from: b */
        private final int f55692b;

        /* renamed from: c */
        private IOException f55693c;

        /* renamed from: d */
        private boolean f55694d;

        private RunnableC17477m(int i) {
            this.f55694d = false;
            this.f55692b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NanoHTTPD.this.f55639t.bind(NanoHTTPD.this.f55637r != null ? new InetSocketAddress(NanoHTTPD.this.f55637r, NanoHTTPD.this.f55638s) : new InetSocketAddress(NanoHTTPD.this.f55638s));
                this.f55694d = true;
                do {
                    try {
                        Socket accept = NanoHTTPD.this.f55639t.accept();
                        if (this.f55692b > 0) {
                            accept.setSoTimeout(this.f55692b);
                        }
                        NanoHTTPD.this.f55636h.mo18137b(NanoHTTPD.this.m18197a(accept, accept.getInputStream()));
                    } catch (IOException e) {
                        NanoHTTPD.f55635q.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                    }
                } while (!NanoHTTPD.this.f55639t.isClosed());
            } catch (IOException e2) {
                this.f55693c = e2;
            }
        }
    }

    /* renamed from: a */
    public static Map<String, String> m18213a() {
        if (f55626g == null) {
            f55626g = new HashMap();
            m18193a(f55626g, "META-INF/nanohttpd/default-mimetypes.properties");
            m18193a(f55626g, "META-INF/nanohttpd/mimetypes.properties");
            if (f55626g.isEmpty()) {
                f55635q.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return f55626g;
    }

    /* renamed from: a */
    private static void m18193a(Map<String, String> map, String str) {
        try {
            Enumeration<URL> resources = NanoHTTPD.class.getClassLoader().getResources(str);
            while (resources.hasMoreElements()) {
                URL nextElement = resources.nextElement();
                Properties properties = new Properties();
                InputStream inputStream = null;
                try {
                    inputStream = nextElement.openStream();
                    properties.load(nextElement.openStream());
                } catch (IOException e) {
                    Logger logger = f55635q;
                    Level level = Level.SEVERE;
                    logger.log(level, "could not load mimetypes from " + nextElement, (Throwable) e);
                }
                m18188b(inputStream);
                map.putAll(properties);
            }
        } catch (IOException unused) {
            Logger logger2 = f55635q;
            Level level2 = Level.INFO;
            logger2.log(level2, "no mime types available at " + str);
        }
    }

    /* renamed from: a */
    public static SSLServerSocketFactory m18195a(KeyStore keyStore, KeyManager[] keyManagerArr) throws IOException {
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
    public static SSLServerSocketFactory m18196a(KeyStore keyStore, KeyManagerFactory keyManagerFactory) throws IOException {
        try {
            return m18195a(keyStore, keyManagerFactory.getKeyManagers());
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    public static SSLServerSocketFactory m18198a(String str, char[] cArr) throws IOException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(NanoHTTPD.class.getResourceAsStream(str), cArr);
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keyStore, cArr);
            return m18196a(keyStore, keyManagerFactory);
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    public static String m18200a(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        String str2 = lastIndexOf >= 0 ? m18213a().get(str.substring(lastIndexOf + 1).toLowerCase()) : null;
        return str2 == null ? "application/octet-stream" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m18188b(Object obj) {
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
                f55635q.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    public NanoHTTPD(int i) {
        this(null, i);
    }

    public NanoHTTPD(String str, int i) {
        this.f55640u = new C17470f();
        this.f55637r = str;
        this.f55638s = i;
        m18203a((AbstractC17481q) new C17473i());
        m18206a((AbstractC17465a) new C17469e());
    }

    /* renamed from: b */
    public synchronized void m18191b() {
        m18176i();
    }

    /* renamed from: a */
    protected RunnableC17466b m18197a(Socket socket, InputStream inputStream) {
        return new RunnableC17466b(inputStream, socket);
    }

    /* renamed from: a */
    protected RunnableC17477m m18212a(int i) {
        return new RunnableC17477m(i);
    }

    /* renamed from: a */
    protected static Map<String, List<String>> m18194a(Map<String, String> map) {
        return m18187b(map.get(f55634p));
    }

    /* renamed from: b */
    protected static Map<String, List<String>> m18187b(String str) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, C2773a.f5664b);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                String trim = (indexOf >= 0 ? m18184c(nextToken.substring(0, indexOf)) : m18184c(nextToken)).trim();
                if (!hashMap.containsKey(trim)) {
                    hashMap.put(trim, new ArrayList());
                }
                String c = indexOf >= 0 ? m18184c(nextToken.substring(indexOf + 1)) : null;
                if (c != null) {
                    ((List) hashMap.get(trim)).add(c);
                }
            }
        }
        return hashMap;
    }

    /* renamed from: c */
    protected static String m18184c(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            f55635q.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    /* renamed from: a */
    protected boolean m18207a(Response response) {
        return response.m18157b() != null && response.m18157b().toLowerCase().contains("text/");
    }

    /* renamed from: c */
    public final int m18186c() {
        if (this.f55639t == null) {
            return -1;
        }
        return this.f55639t.getLocalPort();
    }

    /* renamed from: d */
    public final boolean m18183d() {
        return m18175j() && !this.f55639t.isClosed() && this.f55641v.isAlive();
    }

    /* renamed from: e */
    public AbstractC17478n m18180e() {
        return this.f55640u;
    }

    /* renamed from: a */
    public void m18204a(AbstractC17478n nVar) {
        this.f55640u = nVar;
    }

    /* renamed from: f */
    public String m18179f() {
        return this.f55637r;
    }

    /* renamed from: g */
    public AbstractC17481q m18178g() {
        return this.f55642w;
    }

    /* renamed from: a */
    public void m18192a(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
        this.f55640u = new C17476l(sSLServerSocketFactory, strArr);
    }

    /* renamed from: a */
    public static Response m18210a(Response.AbstractC17464b bVar, String str, InputStream inputStream) {
        return new Response(bVar, str, inputStream, -1L);
    }

    /* renamed from: a */
    public static Response m18209a(Response.AbstractC17464b bVar, String str, InputStream inputStream, long j) {
        return new Response(bVar, str, inputStream, j);
    }

    /* renamed from: a */
    public static Response m18208a(Response.AbstractC17464b bVar, String str, String str2) {
        byte[] bArr;
        if (str2 == null) {
            return m18209a(bVar, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            bArr = str2.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            f55635q.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bArr = new byte[0];
        }
        return m18209a(bVar, str, new ByteArrayInputStream(bArr), bArr.length);
    }

    /* renamed from: d */
    public static Response m18181d(String str) {
        return m18208a(Response.Status.OK, "text/html", str);
    }

    /* renamed from: a */
    public Response mo18205a(AbstractC17475k kVar) {
        HashMap hashMap = new HashMap();
        Method e = kVar.mo18121e();
        if (Method.PUT.equals(e) || Method.POST.equals(e)) {
            try {
                kVar.mo18125a(hashMap);
            } catch (ResponseException e2) {
                return m18208a(e2.getStatus(), "text/plain", e2.getMessage());
            } catch (IOException e3) {
                Response.Status status = Response.Status.INTERNAL_ERROR;
                return m18208a(status, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e3.getMessage());
            }
        }
        Map<String, String> f = kVar.mo18120f();
        f.put(f55634p, kVar.mo18119g());
        return m18199a(kVar.mo18118h(), e, kVar.mo18123c(), f, hashMap);
    }

    @Deprecated
    /* renamed from: a */
    public Response m18199a(String str, Method method, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return m18208a(Response.Status.NOT_FOUND, "text/plain", "Not Found");
    }

    /* renamed from: a */
    public void m18206a(AbstractC17465a aVar) {
        this.f55636h = aVar;
    }

    /* renamed from: a */
    public void m18203a(AbstractC17481q qVar) {
        this.f55642w = qVar;
    }

    /* renamed from: h */
    public void m18177h() throws IOException {
        m18190b(5000);
    }

    /* renamed from: b */
    public void m18190b(int i) throws IOException {
        m18211a(i, true);
    }

    /* renamed from: a */
    public void m18211a(int i, boolean z) throws IOException {
        this.f55639t = m18180e().mo18115a();
        this.f55639t.setReuseAddress(true);
        RunnableC17477m a = m18212a(i);
        this.f55641v = new Thread(a);
        this.f55641v.setDaemon(z);
        this.f55641v.setName("NanoHttpd Main Listener");
        this.f55641v.start();
        while (!a.f55694d && a.f55693c == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (a.f55693c != null) {
            throw a.f55693c;
        }
    }

    /* renamed from: i */
    public void m18176i() {
        try {
            m18188b(this.f55639t);
            this.f55636h.mo18140a();
            if (this.f55641v != null) {
                this.f55641v.join();
            }
        } catch (Exception e) {
            f55635q.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
        }
    }

    /* renamed from: j */
    public final boolean m18175j() {
        return (this.f55639t == null || this.f55641v == null) ? false : true;
    }
}
