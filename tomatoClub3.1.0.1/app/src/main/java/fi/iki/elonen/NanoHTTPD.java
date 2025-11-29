package fi.iki.elonen;

import cn.jiguang.net.HttpUtils;
import com.yalantis.ucrop.view.CropImageView;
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
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes2.dex */
public abstract class NanoHTTPD {
    private static final Pattern h = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;]*)['|\"]?", 2);
    private static final Pattern i = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;]*)['|\"]?", 2);
    private static final Pattern j = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    private static final Pattern k = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    private static final Pattern l = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    private static final Logger m = Logger.getLogger(NanoHTTPD.class.getName());
    private final String a;
    private final int b;
    private volatile ServerSocket c;
    private n d;
    private Thread e;
    protected b f;
    private q g;

    /* loaded from: classes2.dex */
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

    /* loaded from: classes2.dex */
    public static class Response implements Closeable {
        private b a;
        private String b;
        private InputStream c;
        private long d;
        private final Map<String, String> e = new HashMap();
        private Method f;
        private boolean g;
        private boolean h;
        private boolean i;

        /* loaded from: classes2.dex */
        public enum Status implements b {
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
            INTERNAL_ERROR(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, "Internal Server Error"),
            NOT_IMPLEMENTED(501, "Not Implemented"),
            UNSUPPORTED_HTTP_VERSION(505, "HTTP Version Not Supported");
            
            private final String description;
            private final int requestStatus;

            Status(int i, String str) {
                this.requestStatus = i;
                this.description = str;
            }

            @Override // fi.iki.elonen.NanoHTTPD.Response.b
            public String getDescription() {
                return "" + this.requestStatus + " " + this.description;
            }

            public int getRequestStatus() {
                return this.requestStatus;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static class a extends FilterOutputStream {
            public a(OutputStream outputStream) {
                super(outputStream);
            }

            public void n() throws IOException {
                ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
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
                    ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                    ((FilterOutputStream) this).out.write("\r\n".getBytes());
                }
            }
        }

        /* loaded from: classes2.dex */
        public interface b {
            String getDescription();
        }

        protected Response(b bVar, String str, InputStream inputStream, long j) {
            this.a = bVar;
            this.b = str;
            boolean z = false;
            if (inputStream == null) {
                this.c = new ByteArrayInputStream(new byte[0]);
                this.d = 0L;
            } else {
                this.c = inputStream;
                this.d = j;
            }
            this.g = this.d < 0 ? true : z;
            this.i = true;
        }

        public void a(String str, String str2) {
            this.e.put(str, str2);
        }

        public String b(String str) {
            for (String str2 : this.e.keySet()) {
                if (str2.equalsIgnoreCase(str)) {
                    return this.e.get(str2);
                }
            }
            return null;
        }

        public void c(boolean z) {
            this.i = z;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
        }

        public String n() {
            return this.b;
        }

        private static boolean a(Map<String, String> map, String str) {
            boolean z = false;
            for (String str2 : map.keySet()) {
                z |= str2.equalsIgnoreCase(str);
            }
            return z;
        }

        private void c(OutputStream outputStream, long j) throws IOException {
            if (this.f == Method.HEAD || !this.g) {
                b(outputStream, j);
                return;
            }
            a aVar = new a(outputStream);
            b(aVar, -1L);
            aVar.n();
        }

        protected void a(OutputStream outputStream) {
            String str = this.b;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.a != null) {
                    PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8")), false);
                    printWriter.print("HTTP/1.1 " + this.a.getDescription() + " \r\n");
                    if (str != null) {
                        printWriter.print("Content-Type: " + str + "\r\n");
                    }
                    if (this.e == null || this.e.get("Date") == null) {
                        printWriter.print("Date: " + simpleDateFormat.format(new Date()) + "\r\n");
                    }
                    if (this.e != null) {
                        for (String str2 : this.e.keySet()) {
                            printWriter.print(str2 + ": " + this.e.get(str2) + "\r\n");
                        }
                    }
                    if (!a(this.e, "connection")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Connection: ");
                        sb.append(this.i ? "keep-alive" : "close");
                        sb.append("\r\n");
                        printWriter.print(sb.toString());
                    }
                    if (a(this.e, "content-length")) {
                        this.h = false;
                    }
                    if (this.h) {
                        printWriter.print("Content-Encoding: gzip\r\n");
                        a(true);
                    }
                    long j = this.c != null ? this.d : 0L;
                    if (this.f != Method.HEAD && this.g) {
                        printWriter.print("Transfer-Encoding: chunked\r\n");
                    } else if (!this.h) {
                        j = a(printWriter, this.e, j);
                    }
                    printWriter.print("\r\n");
                    printWriter.flush();
                    c(outputStream, j);
                    outputStream.flush();
                    NanoHTTPD.b(this.c);
                    return;
                }
                throw new Error("sendResponse(): Status can't be null.");
            } catch (IOException e) {
                NanoHTTPD.m.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
            }
        }

        public void b(boolean z) {
            this.h = z;
        }

        private void b(OutputStream outputStream, long j) throws IOException {
            if (this.h) {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                a(gZIPOutputStream, -1L);
                gZIPOutputStream.finish();
                return;
            }
            a(outputStream, j);
        }

        private void a(OutputStream outputStream, long j) throws IOException {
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
                    int read = this.c.read(bArr, 0, (int) j2);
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

        protected static long a(PrintWriter printWriter, Map<String, String> map, long j) {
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

        public void a(boolean z) {
            this.g = z;
        }

        public void a(Method method) {
            this.f = method;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(c cVar);

        void b(c cVar);
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {
        private final InputStream a;
        private final Socket b;

        public void a() {
            NanoHTTPD.b(this.a);
            NanoHTTPD.b(this.b);
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = this.b.getOutputStream();
                    k kVar = new k(NanoHTTPD.this.g.create(), this.a, outputStream, this.b.getInetAddress());
                    while (!this.b.isClosed()) {
                        kVar.e();
                    }
                } catch (Exception e) {
                    if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                        NanoHTTPD.m.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                    }
                }
            } finally {
                NanoHTTPD.b(outputStream);
                NanoHTTPD.b(this.a);
                NanoHTTPD.b(this.b);
                NanoHTTPD.this.f.b(this);
            }
        }

        private c(InputStream inputStream, Socket socket) {
            this.a = inputStream;
            this.b = socket;
        }
    }

    /* loaded from: classes2.dex */
    public static class d {
        private final String a;
        private final String b;
        private final String c;

        public String a() {
            return String.format("%s=%s; expires=%s", this.a, this.b, this.c);
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Iterable<String> {
        private final HashMap<String, String> a = new HashMap<>();
        private final ArrayList<d> b = new ArrayList<>();

        public e(NanoHTTPD nanoHTTPD, Map<String, String> map) {
            String str = map.get("cookie");
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] split = str2.trim().split(HttpUtils.EQUAL_SIGN);
                    if (split.length == 2) {
                        this.a.put(split[0], split[1]);
                    }
                }
            }
        }

        public void a(Response response) {
            Iterator<d> it2 = this.b.iterator();
            while (it2.hasNext()) {
                response.a("Set-Cookie", it2.next().a());
            }
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.a.keySet().iterator();
        }
    }

    /* loaded from: classes2.dex */
    public static class g implements n {
        @Override // fi.iki.elonen.NanoHTTPD.n
        public ServerSocket create() throws IOException {
            return new ServerSocket();
        }
    }

    /* loaded from: classes2.dex */
    public static class h implements o {
        private final File a;
        private final OutputStream b;

        public h(File file) throws IOException {
            this.a = File.createTempFile("NanoHTTPD-", "", file);
            this.b = new FileOutputStream(this.a);
        }

        @Override // fi.iki.elonen.NanoHTTPD.o
        public void a() throws Exception {
            NanoHTTPD.b(this.b);
            if (!this.a.delete()) {
                throw new Exception("could not delete temporary file");
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.o
        public String getName() {
            return this.a.getAbsolutePath();
        }
    }

    /* loaded from: classes2.dex */
    public static class i implements p {
        private final File a = new File(System.getProperty("java.io.tmpdir"));
        private final List<o> b;

        public i() {
            if (!this.a.exists()) {
                this.a.mkdirs();
            }
            this.b = new ArrayList();
        }

        @Override // fi.iki.elonen.NanoHTTPD.p
        public o a(String str) throws Exception {
            h hVar = new h(this.a);
            this.b.add(hVar);
            return hVar;
        }

        @Override // fi.iki.elonen.NanoHTTPD.p
        public void clear() {
            for (o oVar : this.b) {
                try {
                    oVar.a();
                } catch (Exception e) {
                    NanoHTTPD.m.log(Level.WARNING, "could not delete file ", (Throwable) e);
                }
            }
            this.b.clear();
        }
    }

    /* loaded from: classes2.dex */
    private class j implements q {
        private j(NanoHTTPD nanoHTTPD) {
        }

        @Override // fi.iki.elonen.NanoHTTPD.q
        public p create() {
            return new i();
        }
    }

    /* loaded from: classes2.dex */
    protected class k implements l {
        private final p a;
        private final OutputStream b;
        private final BufferedInputStream c;
        private int d;
        private int e;
        private String f;
        private Method g;
        private Map<String, String> h;
        private Map<String, String> i;
        private e j;
        private String k;
        private String l;
        private String m;

        public k(p pVar, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            this.a = pVar;
            this.c = new BufferedInputStream(inputStream, 8192);
            this.b = outputStream;
            this.l = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
            this.i = new HashMap();
        }

        private void a(BufferedReader bufferedReader, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) throws ResponseException {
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
                                a(nextToken.substring(indexOf + 1), map2);
                                str = NanoHTTPD.a(nextToken.substring(0, indexOf));
                            } else {
                                str = NanoHTTPD.a(nextToken);
                            }
                            if (stringTokenizer.hasMoreTokens()) {
                                this.m = stringTokenizer.nextToken();
                            } else {
                                this.m = "HTTP/1.1";
                                NanoHTTPD.m.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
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

        private int b(byte[] bArr, int i) {
            while (bArr[i] != 10) {
                i++;
            }
            return i + 1;
        }

        private RandomAccessFile g() {
            try {
                return new RandomAccessFile(this.a.a(null).getName(), "rw");
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.l
        public final Method c() {
            return this.g;
        }

        @Override // fi.iki.elonen.NanoHTTPD.l
        public String d() {
            return this.k;
        }

        public void e() throws IOException {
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
                            this.d = 0;
                            this.e = 0;
                            this.c.mark(8192);
                            try {
                                read = this.c.read(bArr, 0, 8192);
                            } catch (Exception unused) {
                                NanoHTTPD.b(this.c);
                                NanoHTTPD.b(this.b);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } finally {
                            NanoHTTPD.b((Object) null);
                            this.a.clear();
                        }
                    } catch (ResponseException e) {
                        NanoHTTPD.a(e.getStatus(), "text/plain", e.getMessage()).a(this.b);
                        NanoHTTPD.b(this.b);
                    }
                } catch (SocketException e2) {
                    throw e2;
                }
            } catch (SocketTimeoutException e3) {
                throw e3;
            } catch (IOException e4) {
                NanoHTTPD.a(Response.Status.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e4.getMessage()).a(this.b);
                NanoHTTPD.b(this.b);
            }
            if (read != -1) {
                while (read > 0) {
                    this.e += read;
                    this.d = a(bArr, this.e);
                    if (this.d > 0) {
                        break;
                    }
                    read = this.c.read(bArr, this.e, 8192 - this.e);
                }
                if (this.d < this.e) {
                    this.c.reset();
                    this.c.skip(this.d);
                }
                this.h = new HashMap();
                if (this.i == null) {
                    this.i = new HashMap();
                } else {
                    this.i.clear();
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.e)));
                HashMap hashMap = new HashMap();
                a(bufferedReader, hashMap, this.h, this.i);
                if (this.l != null) {
                    this.i.put("remote-addr", this.l);
                    this.i.put("http-client-ip", this.l);
                }
                this.g = Method.lookup(hashMap.get("method"));
                if (this.g != null) {
                    this.f = hashMap.get("uri");
                    this.j = new e(NanoHTTPD.this, this.i);
                    String str = this.i.get("connection");
                    boolean z2 = this.m.equals("HTTP/1.1") && (str == null || !str.matches("(?i).*close.*"));
                    response = NanoHTTPD.this.a((l) this);
                    if (response != null) {
                        String str2 = this.i.get("accept-encoding");
                        this.j.a(response);
                        response.a(this.g);
                        if (NanoHTTPD.this.a(response) && str2 != null && str2.contains("gzip")) {
                            z = true;
                        }
                        response.b(z);
                        response.c(z2);
                        response.a(this.b);
                        if (!z2 || "close".equalsIgnoreCase(response.b("connection"))) {
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                        return;
                    }
                    throw new ResponseException(Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                }
                throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error.");
            }
            NanoHTTPD.b(this.c);
            NanoHTTPD.b(this.b);
            throw new SocketException("NanoHttpd Shutdown");
        }

        public long f() {
            if (this.i.containsKey("content-length")) {
                return Long.parseLong(this.i.get("content-length"));
            }
            int i = this.d;
            int i2 = this.e;
            if (i < i2) {
                return i2 - i;
            }
            return 0L;
        }

        @Override // fi.iki.elonen.NanoHTTPD.l
        public final Map<String, String> getHeaders() {
            return this.i;
        }

        @Override // fi.iki.elonen.NanoHTTPD.l
        public final Map<String, String> b() {
            return this.h;
        }

        private void a(String str, String str2, ByteBuffer byteBuffer, Map<String, String> map, Map<String, String> map2) throws ResponseException {
            try {
                int[] a = a(byteBuffer, str.getBytes());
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
                                Matcher matcher = NanoHTTPD.j.matcher(readLine);
                                if (matcher.matches()) {
                                    Matcher matcher2 = NanoHTTPD.l.matcher(matcher.group(i));
                                    while (matcher2.find()) {
                                        str3 = str3;
                                        String group = matcher2.group(1);
                                        if (group.equalsIgnoreCase("name")) {
                                            str4 = matcher2.group(2);
                                        } else if (group.equalsIgnoreCase("filename")) {
                                            str3 = matcher2.group(2);
                                        }
                                    }
                                }
                                Matcher matcher3 = NanoHTTPD.k.matcher(readLine);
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
                                i6 = b(bArr, i6);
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
                                    String a2 = a(byteBuffer, i7, i8 - i7, str3);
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

        private void a(String str, Map<String, String> map) {
            if (str == null) {
                this.k = "";
                return;
            }
            this.k = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, HttpUtils.PARAMETERS_SEPARATOR);
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                if (indexOf >= 0) {
                    map.put(NanoHTTPD.a(nextToken.substring(0, indexOf)).trim(), NanoHTTPD.a(nextToken.substring(indexOf + 1)));
                } else {
                    map.put(NanoHTTPD.a(nextToken).trim(), "");
                }
            }
        }

        private int a(byte[] bArr, int i) {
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

        private int[] a(ByteBuffer byteBuffer, byte[] bArr) {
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

        @Override // fi.iki.elonen.NanoHTTPD.l
        public final String a() {
            return this.f;
        }

        @Override // fi.iki.elonen.NanoHTTPD.l
        public void a(Map<String, String> map) throws IOException, ResponseException {
            RandomAccessFile randomAccessFile;
            Throwable th;
            DataOutput dataOutput;
            ByteArrayOutputStream byteArrayOutputStream;
            ByteBuffer map2;
            StringTokenizer stringTokenizer;
            try {
                long f = f();
                if (f < 1024) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    randomAccessFile = null;
                    dataOutput = new DataOutputStream(byteArrayOutputStream);
                } else {
                    DataOutput g = g();
                    randomAccessFile = g;
                    byteArrayOutputStream = null;
                    dataOutput = g;
                }
                try {
                    byte[] bArr = new byte[512];
                    while (this.e >= 0 && f > 0) {
                        this.e = this.c.read(bArr, 0, (int) Math.min(f, 512L));
                        f -= this.e;
                        if (this.e > 0) {
                            dataOutput.write(bArr, 0, this.e);
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                    } else {
                        map2 = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                        randomAccessFile.seek(0L);
                    }
                    ByteBuffer byteBuffer = map2;
                    if (Method.POST.equals(this.g)) {
                        String str = "";
                        String str2 = this.i.get("content-type");
                        if (str2 != null) {
                            stringTokenizer = new StringTokenizer(str2, ",; ");
                            if (stringTokenizer.hasMoreTokens()) {
                                str = stringTokenizer.nextToken();
                            }
                        } else {
                            stringTokenizer = null;
                        }
                        if (!"multipart/form-data".equalsIgnoreCase(str)) {
                            byte[] bArr2 = new byte[byteBuffer.remaining()];
                            byteBuffer.get(bArr2);
                            String trim = new String(bArr2).trim();
                            if ("application/x-www-form-urlencoded".equalsIgnoreCase(str)) {
                                a(trim, this.h);
                            } else if (trim.length() != 0) {
                                map.put("postData", trim);
                            }
                        } else if (stringTokenizer.hasMoreTokens()) {
                            a(a(str2, NanoHTTPD.i, null), a(str2, NanoHTTPD.h, "US-ASCII"), byteBuffer, this.h, map);
                        } else {
                            throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                        }
                    } else if (Method.PUT.equals(this.g)) {
                        map.put("content", a(byteBuffer, 0, byteBuffer.limit(), (String) null));
                    }
                    NanoHTTPD.b(randomAccessFile);
                } catch (Throwable th2) {
                    th = th2;
                    NanoHTTPD.b(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
            }
        }

        private String a(String str, Pattern pattern, String str2) {
            Matcher matcher = pattern.matcher(str);
            return matcher.find() ? matcher.group(2) : str2;
        }

        private String a(ByteBuffer byteBuffer, int i, int i2, String str) {
            Throwable th;
            Exception e;
            o a;
            ByteBuffer duplicate;
            FileOutputStream fileOutputStream;
            if (i2 <= 0) {
                return "";
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    a = this.a.a(str);
                    duplicate = byteBuffer.duplicate();
                    fileOutputStream = new FileOutputStream(a.getName());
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
                String name = a.getName();
                NanoHTTPD.b(fileOutputStream);
                return name;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                throw new Error(e);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                NanoHTTPD.b(fileOutputStream2);
                throw th;
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface l {
        String a();

        void a(Map<String, String> map) throws IOException, ResponseException;

        Map<String, String> b();

        Method c();

        String d();

        Map<String, String> getHeaders();
    }

    /* loaded from: classes2.dex */
    public class m implements Runnable {
        private final int a;
        private IOException b;
        private boolean c;

        @Override // java.lang.Runnable
        public void run() {
            try {
                NanoHTTPD.this.c.bind(NanoHTTPD.this.a != null ? new InetSocketAddress(NanoHTTPD.this.a, NanoHTTPD.this.b) : new InetSocketAddress(NanoHTTPD.this.b));
                this.c = true;
                do {
                    try {
                        Socket accept = NanoHTTPD.this.c.accept();
                        if (this.a > 0) {
                            accept.setSoTimeout(this.a);
                        }
                        NanoHTTPD.this.f.a(NanoHTTPD.this.a(accept, accept.getInputStream()));
                    } catch (IOException e) {
                        NanoHTTPD.m.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                    }
                } while (!NanoHTTPD.this.c.isClosed());
            } catch (IOException e2) {
                this.b = e2;
            }
        }

        private m(int i) {
            this.c = false;
            this.a = i;
        }
    }

    /* loaded from: classes2.dex */
    public interface n {
        ServerSocket create() throws IOException;
    }

    /* loaded from: classes2.dex */
    public interface o {
        void a() throws Exception;

        String getName();
    }

    /* loaded from: classes2.dex */
    public interface p {
        o a(String str) throws Exception;

        void clear();
    }

    /* loaded from: classes2.dex */
    public interface q {
        p create();
    }

    public NanoHTTPD(int i2) {
        this(null, i2);
    }

    /* loaded from: classes2.dex */
    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;
        private final Response.Status status;

        public ResponseException(Response.Status status, String str) {
            super(str);
            this.status = status;
        }

        public Response.Status getStatus() {
            return this.status;
        }

        public ResponseException(Response.Status status, String str, Exception exc) {
            super(str, exc);
            this.status = status;
        }
    }

    /* loaded from: classes2.dex */
    public static class f implements b {
        private long a;
        private final List<c> b = Collections.synchronizedList(new ArrayList());

        @Override // fi.iki.elonen.NanoHTTPD.b
        public void a() {
            Iterator it2 = new ArrayList(this.b).iterator();
            while (it2.hasNext()) {
                ((c) it2.next()).a();
            }
        }

        @Override // fi.iki.elonen.NanoHTTPD.b
        public void b(c cVar) {
            this.b.remove(cVar);
        }

        @Override // fi.iki.elonen.NanoHTTPD.b
        public void a(c cVar) {
            this.a++;
            Thread thread = new Thread(cVar);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.a + ")");
            this.b.add(cVar);
            thread.start();
        }
    }

    public NanoHTTPD(String str, int i2) {
        this.d = new g();
        this.a = str;
        this.b = i2;
        a((q) new j());
        a((b) new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Object obj) {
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
            } catch (IOException e2) {
                m.log(Level.SEVERE, "Could not close", (Throwable) e2);
            }
        }
    }

    public void c() {
        try {
            b(this.c);
            this.f.a();
            if (this.e != null) {
                this.e.join();
            }
        } catch (Exception e2) {
            m.log(Level.SEVERE, "Could not stop all connections", (Throwable) e2);
        }
    }

    public final boolean d() {
        return (this.c == null || this.e == null) ? false : true;
    }

    protected c a(Socket socket, InputStream inputStream) {
        return new c(inputStream, socket);
    }

    protected m a(int i2) {
        return new m(i2);
    }

    protected static String a(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e2) {
            m.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e2);
            return null;
        }
    }

    protected boolean a(Response response) {
        return response.n() != null && response.n().toLowerCase().contains("text/");
    }

    public n a() {
        return this.d;
    }

    public static Response a(Response.b bVar, String str, InputStream inputStream) {
        return new Response(bVar, str, inputStream, -1L);
    }

    public static Response a(Response.b bVar, String str, InputStream inputStream, long j2) {
        return new Response(bVar, str, inputStream, j2);
    }

    public void b() throws IOException {
        b(5000);
    }

    public static Response a(Response.b bVar, String str, String str2) {
        byte[] bArr;
        if (str2 == null) {
            return a(bVar, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            bArr = str2.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e2) {
            m.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e2);
            bArr = new byte[0];
        }
        return a(bVar, str, new ByteArrayInputStream(bArr), bArr.length);
    }

    public void b(int i2) throws IOException {
        a(i2, true);
    }

    public Response a(l lVar) {
        HashMap hashMap = new HashMap();
        Method c2 = lVar.c();
        if (Method.PUT.equals(c2) || Method.POST.equals(c2)) {
            try {
                lVar.a(hashMap);
            } catch (ResponseException e2) {
                return a(e2.getStatus(), "text/plain", e2.getMessage());
            } catch (IOException e3) {
                Response.Status status = Response.Status.INTERNAL_ERROR;
                return a(status, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e3.getMessage());
            }
        }
        Map<String, String> b2 = lVar.b();
        b2.put("NanoHttpd.QUERY_STRING", lVar.d());
        return a(lVar.a(), c2, lVar.getHeaders(), b2, hashMap);
    }

    @Deprecated
    public Response a(String str, Method method, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return a(Response.Status.NOT_FOUND, "text/plain", "Not Found");
    }

    public void a(b bVar) {
        this.f = bVar;
    }

    public void a(q qVar) {
        this.g = qVar;
    }

    public void a(int i2, boolean z) throws IOException {
        this.c = a().create();
        this.c.setReuseAddress(true);
        m a2 = a(i2);
        this.e = new Thread(a2);
        this.e.setDaemon(z);
        this.e.setName("NanoHttpd Main Listener");
        this.e.start();
        while (!a2.c && a2.b == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (a2.b != null) {
            throw a2.b;
        }
    }
}
