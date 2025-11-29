package fi.iki.elonen;

import com.alipay.sdk.packet.e;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.i;
import com.amazonaws.services.s3.util.Mimetypes;
import com.amazonaws.util.DateUtils;
import com.facebook.common.util.UriUtil;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import com.slzhibo.library.utils.ConstantUtils;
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
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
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
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpTokens;
import org.eclipse.jetty.http.HttpVersions;
import org.eclipse.jetty.util.StringUtil;

public abstract class NanoHTTPD {
    private static final Pattern CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = Pattern.compile(CONTENT_DISPOSITION_ATTRIBUTE_REGEX);
    private static final String CONTENT_DISPOSITION_ATTRIBUTE_REGEX = "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]";
    private static final Pattern CONTENT_DISPOSITION_PATTERN = Pattern.compile(CONTENT_DISPOSITION_REGEX, 2);
    private static final String CONTENT_DISPOSITION_REGEX = "([ |\t]*Content-Disposition[ |\t]*:)(.*)";
    private static final Pattern CONTENT_TYPE_PATTERN = Pattern.compile(CONTENT_TYPE_REGEX, 2);
    private static final String CONTENT_TYPE_REGEX = "([ |\t]*content-type[ |\t]*:)(.*)";
    private static final Logger LOG = Logger.getLogger(NanoHTTPD.class.getName());
    public static final String MIME_HTML = "text/html";
    public static final String MIME_PLAINTEXT = "text/plain";
    protected static Map<String, String> MIME_TYPES = null;
    private static final String QUERY_STRING_PARAMETER = "NanoHttpd.QUERY_STRING";
    public static final int SOCKET_READ_TIMEOUT = 5000;
    protected AsyncRunner asyncRunner;
    private final String hostname;
    private final int myPort;
    private volatile ServerSocket myServerSocket;
    private Thread myThread;
    private ServerSocketFactory serverSocketFactory;
    private TempFileManagerFactory tempFileManagerFactory;

    public interface AsyncRunner {
        void closeAll();

        void closed(ClientHandler clientHandler);

        void exec(ClientHandler clientHandler);
    }

    public class ClientHandler implements Runnable {
        private final Socket acceptSocket;
        private final InputStream inputStream;

        public ClientHandler(InputStream inputStream, Socket socket) {
            this.inputStream = inputStream;
            this.acceptSocket = socket;
        }

        public void close() {
            NanoHTTPD.safeClose(this.inputStream);
            NanoHTTPD.safeClose(this.acceptSocket);
        }

        public void run() {
            Object obj = null;
            try {
                obj = this.acceptSocket.getOutputStream();
                HTTPSession hTTPSession = new HTTPSession(NanoHTTPD.this.tempFileManagerFactory.create(), this.inputStream, obj, this.acceptSocket.getInetAddress());
                while (!this.acceptSocket.isClosed()) {
                    hTTPSession.execute();
                }
            } catch (Throwable e) {
                if (!(((e instanceof SocketException) && "NanoHttpd Shutdown".equals(e.getMessage())) || (e instanceof SocketTimeoutException))) {
                    NanoHTTPD.LOG.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", e);
                }
            } catch (Throwable th) {
                NanoHTTPD.safeClose(null);
                NanoHTTPD.safeClose(this.inputStream);
                NanoHTTPD.safeClose(this.acceptSocket);
                NanoHTTPD.this.asyncRunner.closed(this);
            }
            NanoHTTPD.safeClose(obj);
            NanoHTTPD.safeClose(this.inputStream);
            NanoHTTPD.safeClose(this.acceptSocket);
            NanoHTTPD.this.asyncRunner.closed(this);
        }
    }

    protected static class ContentType {
        private static final String ASCII_ENCODING = "US-ASCII";
        private static final Pattern BOUNDARY_PATTERN = Pattern.compile(BOUNDARY_REGEX, 2);
        private static final String BOUNDARY_REGEX = "[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?";
        private static final Pattern CHARSET_PATTERN = Pattern.compile(CHARSET_REGEX, 2);
        private static final String CHARSET_REGEX = "[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?";
        private static final String CONTENT_REGEX = "[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)";
        private static final Pattern MIME_PATTERN = Pattern.compile(CONTENT_REGEX, 2);
        private static final String MULTIPART_FORM_DATA_HEADER = "multipart/form-data";
        private final String boundary;
        private final String contentType;
        private final String contentTypeHeader;
        private final String encoding;

        public ContentType(String str) {
            this.contentTypeHeader = str;
            String str2 = "";
            if (str != null) {
                this.contentType = getDetailFromContentHeader(str, MIME_PATTERN, str2, 1);
                this.encoding = getDetailFromContentHeader(str, CHARSET_PATTERN, null, 2);
            } else {
                this.contentType = str2;
                this.encoding = "UTF-8";
            }
            if ("multipart/form-data".equalsIgnoreCase(this.contentType)) {
                this.boundary = getDetailFromContentHeader(str, BOUNDARY_PATTERN, null, 2);
            } else {
                this.boundary = null;
            }
        }

        private String getDetailFromContentHeader(String str, Pattern pattern, String str2, int i) {
            str = pattern.matcher(str);
            return str.find() != null ? str.group(i) : str2;
        }

        public String getContentTypeHeader() {
            return this.contentTypeHeader;
        }

        public String getContentType() {
            return this.contentType;
        }

        public String getEncoding() {
            String str = this.encoding;
            return str == null ? "US-ASCII" : str;
        }

        public String getBoundary() {
            return this.boundary;
        }

        public boolean isMultipart() {
            return "multipart/form-data".equalsIgnoreCase(this.contentType);
        }

        public ContentType tryUTF8() {
            if (this.encoding != null) {
                return this;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.contentTypeHeader);
            stringBuilder.append("; charset=UTF-8");
            return new ContentType(stringBuilder.toString());
        }
    }

    public static class Cookie {
        private final String e;
        private final String n;
        private final String v;

        public static String getHTTPTime(int i) {
            Calendar instance = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.RFC822_DATE_PATTERN, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            instance.add(5, i);
            return simpleDateFormat.format(instance.getTime());
        }

        public Cookie(String str, String str2) {
            this(str, str2, 30);
        }

        public Cookie(String str, String str2, int i) {
            this.n = str;
            this.v = str2;
            this.e = getHTTPTime(i);
        }

        public Cookie(String str, String str2, String str3) {
            this.n = str;
            this.v = str2;
            this.e = str3;
        }

        public String getHTTPHeader() {
            return String.format("%s=%s; expires=%s", new Object[]{this.n, this.v, this.e});
        }
    }

    public class CookieHandler implements Iterable<String> {
        private final HashMap<String, String> cookies = new HashMap();
        private final ArrayList<Cookie> queue = new ArrayList();

        public CookieHandler(Map<String, String> map) {
            String str = (String) map.get("cookie");
            if (str != null) {
                for (String trim : str.split(i.b)) {
                    String[] split = trim.trim().split("=");
                    if (split.length == 2) {
                        this.cookies.put(split[0], split[1]);
                    }
                }
            }
        }

        public void delete(String str) {
            set(str, "-delete-", -30);
        }

        public Iterator<String> iterator() {
            return this.cookies.keySet().iterator();
        }

        public String read(String str) {
            return (String) this.cookies.get(str);
        }

        public void set(Cookie cookie) {
            this.queue.add(cookie);
        }

        public void set(String str, String str2, int i) {
            this.queue.add(new Cookie(str, str2, Cookie.getHTTPTime(i)));
        }

        public void unloadQueue(Response response) {
            Iterator it = this.queue.iterator();
            while (it.hasNext()) {
                response.addHeader(HttpHeaders.SET_COOKIE, ((Cookie) it.next()).getHTTPHeader());
            }
        }
    }

    public static class DefaultAsyncRunner implements AsyncRunner {
        private long requestCount;
        private final List<ClientHandler> running = Collections.synchronizedList(new ArrayList());

        public List<ClientHandler> getRunning() {
            return this.running;
        }

        public void closeAll() {
            Iterator it = new ArrayList(this.running).iterator();
            while (it.hasNext()) {
                ((ClientHandler) it.next()).close();
            }
        }

        public void closed(ClientHandler clientHandler) {
            this.running.remove(clientHandler);
        }

        public void exec(ClientHandler clientHandler) {
            this.requestCount++;
            Thread thread = new Thread(clientHandler);
            thread.setDaemon(true);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("NanoHttpd Request Processor (#");
            stringBuilder.append(this.requestCount);
            stringBuilder.append(")");
            thread.setName(stringBuilder.toString());
            this.running.add(clientHandler);
            thread.start();
        }
    }

    public interface ServerSocketFactory {
        ServerSocket create() throws IOException;
    }

    public static class DefaultServerSocketFactory implements ServerSocketFactory {
        public ServerSocket create() throws IOException {
            return new ServerSocket();
        }
    }

    public interface TempFile {
        void delete() throws Exception;

        String getName();

        OutputStream open() throws Exception;
    }

    public static class DefaultTempFile implements TempFile {
        private final File file;
        private final OutputStream fstream = new FileOutputStream(this.file);

        public DefaultTempFile(File file) throws IOException {
            this.file = File.createTempFile("NanoHTTPD-", "", file);
        }

        public void delete() throws Exception {
            NanoHTTPD.safeClose(this.fstream);
            if (!this.file.delete()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("could not delete temporary file: ");
                stringBuilder.append(this.file.getAbsolutePath());
                throw new Exception(stringBuilder.toString());
            }
        }

        public String getName() {
            return this.file.getAbsolutePath();
        }

        public OutputStream open() throws Exception {
            return this.fstream;
        }
    }

    public interface TempFileManager {
        void clear();

        TempFile createTempFile(String str) throws Exception;
    }

    public static class DefaultTempFileManager implements TempFileManager {
        private final List<TempFile> tempFiles;
        private final File tmpdir = new File(System.getProperty("java.io.tmpdir"));

        public DefaultTempFileManager() {
            if (!this.tmpdir.exists()) {
                this.tmpdir.mkdirs();
            }
            this.tempFiles = new ArrayList();
        }

        public void clear() {
            for (TempFile delete : this.tempFiles) {
                try {
                    delete.delete();
                } catch (Throwable e) {
                    NanoHTTPD.LOG.log(Level.WARNING, "could not delete file ", e);
                }
            }
            this.tempFiles.clear();
        }

        public TempFile createTempFile(String str) throws Exception {
            str = new DefaultTempFile(this.tmpdir);
            this.tempFiles.add(str);
            return str;
        }
    }

    public interface TempFileManagerFactory {
        TempFileManager create();
    }

    private class DefaultTempFileManagerFactory implements TempFileManagerFactory {
        private DefaultTempFileManagerFactory() {
        }

        public TempFileManager create() {
            return new DefaultTempFileManager();
        }
    }

    public interface IHTTPSession {
        void execute() throws IOException;

        CookieHandler getCookies();

        Map<String, String> getHeaders();

        InputStream getInputStream();

        Method getMethod();

        Map<String, List<String>> getParameters();

        @Deprecated
        Map<String, String> getParms();

        String getQueryParameterString();

        String getRemoteHostName();

        String getRemoteIpAddress();

        String getUri();

        void parseBody(Map<String, String> map) throws IOException, ResponseException;
    }

    protected class HTTPSession implements IHTTPSession {
        public static final int BUFSIZE = 8192;
        public static final int MAX_HEADER_SIZE = 1024;
        private static final int MEMORY_STORE_LIMIT = 1024;
        private static final int REQUEST_BUFFER_LEN = 512;
        private CookieHandler cookies;
        private Map<String, String> headers;
        private final BufferedInputStream inputStream;
        private Method method;
        private final OutputStream outputStream;
        private Map<String, List<String>> parms;
        private String protocolVersion;
        private String queryParameterString;
        private String remoteHostname;
        private String remoteIp;
        private int rlen;
        private int splitbyte;
        private final TempFileManager tempFileManager;
        private String uri;

        public HTTPSession(TempFileManager tempFileManager, InputStream inputStream, OutputStream outputStream) {
            this.tempFileManager = tempFileManager;
            this.inputStream = new BufferedInputStream(inputStream, 8192);
            this.outputStream = outputStream;
        }

        public HTTPSession(TempFileManager tempFileManager, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            NanoHTTPD str;
            this.tempFileManager = tempFileManager;
            this.inputStream = new BufferedInputStream(inputStream, 8192);
            this.outputStream = outputStream;
            if (inetAddress.isLoopbackAddress() == null) {
                if (inetAddress.isAnyLocalAddress() == null) {
                    str = inetAddress.getHostAddress().toString();
                    this.remoteIp = str;
                    if (inetAddress.isLoopbackAddress() == null) {
                        if (inetAddress.isAnyLocalAddress() != null) {
                            str = inetAddress.getHostName().toString();
                            this.remoteHostname = str;
                            this.headers = new HashMap();
                        }
                    }
                    str = "localhost";
                    this.remoteHostname = str;
                    this.headers = new HashMap();
                }
            }
            str = "127.0.0.1";
            this.remoteIp = str;
            if (inetAddress.isLoopbackAddress() == null) {
                if (inetAddress.isAnyLocalAddress() != null) {
                    str = inetAddress.getHostName().toString();
                    this.remoteHostname = str;
                    this.headers = new HashMap();
                }
            }
            str = "localhost";
            this.remoteHostname = str;
            this.headers = new HashMap();
        }

        private void decodeHeader(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws ResponseException {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                    if (stringTokenizer.hasMoreTokens()) {
                        map.put(e.q, stringTokenizer.nextToken());
                        if (stringTokenizer.hasMoreTokens()) {
                            readLine = stringTokenizer.nextToken();
                            int indexOf = readLine.indexOf(63);
                            if (indexOf >= 0) {
                                decodeParms(readLine.substring(indexOf + 1), map2);
                                map2 = NanoHTTPD.decodePercent(readLine.substring(0, indexOf));
                            } else {
                                map2 = NanoHTTPD.decodePercent(readLine);
                            }
                            if (stringTokenizer.hasMoreTokens()) {
                                this.protocolVersion = stringTokenizer.nextToken();
                            } else {
                                this.protocolVersion = HttpVersions.HTTP_1_1;
                                NanoHTTPD.LOG.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                            }
                            readLine = bufferedReader.readLine();
                            while (readLine != null && !readLine.trim().isEmpty()) {
                                int indexOf2 = readLine.indexOf(58);
                                if (indexOf2 >= 0) {
                                    map3.put(readLine.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine.substring(indexOf2 + 1).trim());
                                }
                                readLine = bufferedReader.readLine();
                            }
                            map.put(AlbumLoader.COLUMN_URI, map2);
                            return;
                        }
                        throw new ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                    }
                    throw new ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
            } catch (BufferedReader bufferedReader2) {
                map2 = Status.INTERNAL_ERROR;
                map3 = new StringBuilder();
                map3.append("SERVER INTERNAL ERROR: IOException: ");
                map3.append(bufferedReader2.getMessage());
                throw new ResponseException(map2, map3.toString(), bufferedReader2);
            }
        }

        private void decodeMultipartFormData(ContentType contentType, ByteBuffer byteBuffer, Map<String, List<String>> map, Map<String, String> map2) throws ResponseException {
            ByteBuffer byteBuffer2 = byteBuffer;
            Map<String, List<String>> map3 = map;
            Map<String, String> map4 = map2;
            try {
                int[] boundaryPositions = getBoundaryPositions(byteBuffer2, contentType.getBoundary().getBytes());
                int i = 2;
                if (boundaryPositions.length >= 2) {
                    int i2 = 1024;
                    byte[] bArr = new byte[1024];
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        int i6 = 1;
                        if (i4 < boundaryPositions.length - 1) {
                            byteBuffer2.position(boundaryPositions[i4]);
                            int remaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                            byteBuffer2.get(bArr, i3, remaining);
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, remaining), Charset.forName(contentType.getEncoding())), remaining);
                            String readLine = bufferedReader.readLine();
                            if (readLine != null && readLine.contains(contentType.getBoundary())) {
                                CharSequence readLine2 = bufferedReader.readLine();
                                String str = null;
                                int i7 = i5;
                                String str2 = null;
                                String str3 = str2;
                                i5 = 2;
                                while (readLine2 != null && readLine2.trim().length() > 0) {
                                    Matcher matcher = NanoHTTPD.CONTENT_DISPOSITION_PATTERN.matcher(readLine2);
                                    if (matcher.matches()) {
                                        Matcher matcher2 = NanoHTTPD.CONTENT_DISPOSITION_ATTRIBUTE_PATTERN.matcher(matcher.group(i));
                                        while (matcher2.find()) {
                                            String group = matcher2.group(i6);
                                            if ("name".equalsIgnoreCase(group)) {
                                                group = matcher2.group(2);
                                            } else {
                                                if ("filename".equalsIgnoreCase(group)) {
                                                    String group2 = matcher2.group(2);
                                                    if (!group2.isEmpty()) {
                                                        if (i7 > 0) {
                                                            StringBuilder stringBuilder = new StringBuilder();
                                                            stringBuilder.append(str);
                                                            int i8 = i7 + 1;
                                                            stringBuilder.append(String.valueOf(i7));
                                                            group = stringBuilder.toString();
                                                            str2 = group2;
                                                            i7 = i8;
                                                        } else {
                                                            i7++;
                                                        }
                                                    }
                                                    str2 = group2;
                                                }
                                                i6 = 1;
                                            }
                                            str = group;
                                            i6 = 1;
                                        }
                                    }
                                    Matcher matcher3 = NanoHTTPD.CONTENT_TYPE_PATTERN.matcher(readLine2);
                                    if (matcher3.matches()) {
                                        str3 = matcher3.group(2).trim();
                                    }
                                    readLine2 = bufferedReader.readLine();
                                    i5++;
                                    i = 2;
                                    i6 = 1;
                                }
                                i2 = 0;
                                while (true) {
                                    i = i5 - 1;
                                    if (i5 <= 0) {
                                        break;
                                    }
                                    i2 = scipOverNewLine(bArr, i2);
                                    i5 = i;
                                }
                                if (i2 < remaining - 4) {
                                    i = boundaryPositions[i4] + i2;
                                    i4++;
                                    i2 = boundaryPositions[i4] - 4;
                                    byteBuffer2.position(i);
                                    List list = (List) map3.get(str);
                                    if (list == null) {
                                        list = new ArrayList();
                                        map3.put(str, list);
                                    }
                                    if (str3 == null) {
                                        byte[] bArr2 = new byte[(i2 - i)];
                                        byteBuffer2.get(bArr2);
                                        list.add(new String(bArr2, contentType.getEncoding()));
                                    } else {
                                        readLine = saveTmpFile(byteBuffer2, i, i2 - i, str2);
                                        if (map4.containsKey(str)) {
                                            StringBuilder stringBuilder2;
                                            i = 2;
                                            while (true) {
                                                stringBuilder2 = new StringBuilder();
                                                stringBuilder2.append(str);
                                                stringBuilder2.append(i);
                                                if (!map4.containsKey(stringBuilder2.toString())) {
                                                    break;
                                                }
                                                i++;
                                            }
                                            stringBuilder2 = new StringBuilder();
                                            stringBuilder2.append(str);
                                            stringBuilder2.append(i);
                                            map4.put(stringBuilder2.toString(), readLine);
                                        } else {
                                            map4.put(str, readLine);
                                        }
                                        list.add(str2);
                                    }
                                    i5 = i7;
                                    i2 = 1024;
                                    i = 2;
                                    i3 = 0;
                                } else {
                                    throw new ResponseException(Status.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    throw new ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                }
                throw new ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
            } catch (ResponseException e) {
                throw e;
            } catch (Exception e2) {
                throw new ResponseException(Status.INTERNAL_ERROR, e2.toString());
            }
        }

        private int scipOverNewLine(byte[] bArr, int i) {
            while (bArr[i] != (byte) 10) {
                i++;
            }
            return i + 1;
        }

        private void decodeParms(String str, Map<String, List<String>> map) {
            String str2 = "";
            if (str == null) {
                this.queryParameterString = str2;
                return;
            }
            this.queryParameterString = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, a.b);
            while (stringTokenizer.hasMoreTokens() != null) {
                Object trim;
                str = stringTokenizer.nextToken();
                int indexOf = str.indexOf(61);
                if (indexOf >= 0) {
                    trim = NanoHTTPD.decodePercent(str.substring(0, indexOf)).trim();
                    str = NanoHTTPD.decodePercent(str.substring(indexOf + 1));
                } else {
                    trim = NanoHTTPD.decodePercent(str).trim();
                    str = str2;
                }
                List list = (List) map.get(trim);
                if (list == null) {
                    list = new ArrayList();
                    map.put(trim, list);
                }
                list.add(str);
            }
        }

        public void execute() throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r10 = this;
            r0 = "method";
            r1 = "NanoHttpd Shutdown";
            r2 = "text/plain";
            r3 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
            r4 = 0;
            r5 = new byte[r3];	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r6 = 0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.splitbyte = r6;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.rlen = r6;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.inputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7.mark(r3);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.inputStream;	 Catch:{ SSLException -> 0x017c, IOException -> 0x016c, ResponseException -> 0x0180 }
            r7 = r7.read(r5, r6, r3);	 Catch:{ SSLException -> 0x017c, IOException -> 0x016c, ResponseException -> 0x0180 }
            r8 = -1;
            if (r7 == r8) goto L_0x015c;
        L_0x001e:
            if (r7 <= 0) goto L_0x003f;
        L_0x0020:
            r8 = r10.rlen;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8 = r8 + r7;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.rlen = r8;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.rlen;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.findHeaderEnd(r5, r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.splitbyte = r7;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.splitbyte;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r7 <= 0) goto L_0x0032;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0031:
            goto L_0x003f;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0032:
            r7 = r10.inputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8 = r10.rlen;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r9 = r10.rlen;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r9 = 8192 - r9;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r7.read(r5, r8, r9);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            goto L_0x001e;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x003f:
            r3 = r10.splitbyte;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.rlen;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r3 >= r7) goto L_0x0052;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0045:
            r3 = r10.inputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.reset();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r10.inputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.splitbyte;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = (long) r7;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.skip(r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0052:
            r3 = new java.util.HashMap;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.<init>();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.parms = r3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r3 != 0) goto L_0x0065;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x005d:
            r3 = new java.util.HashMap;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.<init>();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.headers = r3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            goto L_0x006a;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0065:
            r3 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.clear();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x006a:
            r3 = new java.io.BufferedReader;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = new java.io.InputStreamReader;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8 = new java.io.ByteArrayInputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r9 = r10.rlen;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8.<init>(r5, r6, r9);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7.<init>(r8);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.<init>(r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r5 = new java.util.HashMap;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r5.<init>();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.parms;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.decodeHeader(r3, r5, r7, r8);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r10.remoteIp;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r3 == 0) goto L_0x009d;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x008b:
            r3 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = "remote-addr";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8 = r10.remoteIp;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.put(r7, r8);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = "http-client-ip";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r8 = r10.remoteIp;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3.put(r7, r8);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x009d:
            r3 = r5.get(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = (java.lang.String) r3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = fi.iki.elonen.NanoHTTPD.Method.lookup(r3);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.method = r3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r10.method;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r3 == 0) goto L_0x0138;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00ad:
            r0 = "uri";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r5.get(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = (java.lang.String) r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.uri = r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = new fi.iki.elonen.NanoHTTPD$CookieHandler;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = fi.iki.elonen.NanoHTTPD.this;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r5 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0.<init>(r5);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r10.cookies = r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = "connection";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r0.get(r3);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = (java.lang.String) r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = "HTTP/1.1";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r5 = r10.protocolVersion;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r3.equals(r5);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r5 = 1;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r3 == 0) goto L_0x00e3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00d7:
            if (r0 == 0) goto L_0x00e1;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00d9:
            r3 = "(?i).*close.*";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r0.matches(r3);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r0 != 0) goto L_0x00e3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00e1:
            r0 = 1;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            goto L_0x00e4;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00e3:
            r0 = 0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00e4:
            r3 = fi.iki.elonen.NanoHTTPD.this;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r4 = r3.serve(r10);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r4 == 0) goto L_0x012e;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x00ec:
            r3 = r10.headers;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = "accept-encoding";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r3.get(r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = (java.lang.String) r3;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.cookies;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7.unloadQueue(r4);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r10.method;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r4.setRequestMethod(r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = fi.iki.elonen.NanoHTTPD.this;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = r7.useGzipWhenAccepted(r4);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r7 == 0) goto L_0x0113;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0108:
            if (r3 == 0) goto L_0x0113;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x010a:
            r7 = "gzip";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r3.contains(r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r3 == 0) goto L_0x0113;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0112:
            goto L_0x0114;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0113:
            r5 = 0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0114:
            r4.setGzipEncoding(r5);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r4.setKeepAlive(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = r10.outputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r4.send(r3);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r0 == 0) goto L_0x0128;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0121:
            r0 = r4.isCloseConnection();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            if (r0 != 0) goto L_0x0128;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0127:
            goto L_0x0197;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0128:
            r0 = new java.net.SocketException;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0.<init>(r1);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            throw r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x012e:
            r0 = new fi.iki.elonen.NanoHTTPD$ResponseException;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r1 = fi.iki.elonen.NanoHTTPD.Response.Status.INTERNAL_ERROR;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = "SERVER INTERNAL ERROR: Serve() returned a null response.";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0.<init>(r1, r3);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            throw r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x0138:
            r1 = new fi.iki.elonen.NanoHTTPD$ResponseException;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r3 = fi.iki.elonen.NanoHTTPD.Response.Status.BAD_REQUEST;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r6 = new java.lang.StringBuilder;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r6.<init>();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r7 = "BAD REQUEST: Syntax error. HTTP verb ";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r6.append(r7);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r5.get(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = (java.lang.String) r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r6.append(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = " unhandled.";	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r6.append(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r6.toString();	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r1.<init>(r3, r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            throw r1;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x015c:
            r0 = r10.inputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r10.outputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = new java.net.SocketException;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0.<init>(r1);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            throw r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x016c:
            r0 = r10.inputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = r10.outputStream;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0 = new java.net.SocketException;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            r0.<init>(r1);	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            throw r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x017c:
            r0 = move-exception;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
            throw r0;	 Catch:{ SocketException -> 0x01f1, SocketTimeoutException -> 0x01ef, SSLException -> 0x01c7, IOException -> 0x01a0, ResponseException -> 0x0180 }
        L_0x017e:
            r0 = move-exception;
            goto L_0x01f3;
        L_0x0180:
            r0 = move-exception;
            r1 = r0.getStatus();	 Catch:{ all -> 0x017e }
            r0 = r0.getMessage();	 Catch:{ all -> 0x017e }
            r0 = fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(r1, r2, r0);	 Catch:{ all -> 0x017e }
            r1 = r10.outputStream;	 Catch:{ all -> 0x017e }
            r0.send(r1);	 Catch:{ all -> 0x017e }
            r0 = r10.outputStream;	 Catch:{ all -> 0x017e }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ all -> 0x017e }
        L_0x0197:
            fi.iki.elonen.NanoHTTPD.safeClose(r4);
            r0 = r10.tempFileManager;
            r0.clear();
            goto L_0x01ee;
        L_0x01a0:
            r0 = move-exception;
            r1 = fi.iki.elonen.NanoHTTPD.Response.Status.INTERNAL_ERROR;	 Catch:{ all -> 0x017e }
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017e }
            r3.<init>();	 Catch:{ all -> 0x017e }
            r5 = "SERVER INTERNAL ERROR: IOException: ";	 Catch:{ all -> 0x017e }
            r3.append(r5);	 Catch:{ all -> 0x017e }
            r0 = r0.getMessage();	 Catch:{ all -> 0x017e }
            r3.append(r0);	 Catch:{ all -> 0x017e }
            r0 = r3.toString();	 Catch:{ all -> 0x017e }
            r0 = fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(r1, r2, r0);	 Catch:{ all -> 0x017e }
            r1 = r10.outputStream;	 Catch:{ all -> 0x017e }
            r0.send(r1);	 Catch:{ all -> 0x017e }
            r0 = r10.outputStream;	 Catch:{ all -> 0x017e }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ all -> 0x017e }
            goto L_0x0197;	 Catch:{ all -> 0x017e }
        L_0x01c7:
            r0 = move-exception;	 Catch:{ all -> 0x017e }
            r1 = fi.iki.elonen.NanoHTTPD.Response.Status.INTERNAL_ERROR;	 Catch:{ all -> 0x017e }
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x017e }
            r3.<init>();	 Catch:{ all -> 0x017e }
            r5 = "SSL PROTOCOL FAILURE: ";	 Catch:{ all -> 0x017e }
            r3.append(r5);	 Catch:{ all -> 0x017e }
            r0 = r0.getMessage();	 Catch:{ all -> 0x017e }
            r3.append(r0);	 Catch:{ all -> 0x017e }
            r0 = r3.toString();	 Catch:{ all -> 0x017e }
            r0 = fi.iki.elonen.NanoHTTPD.newFixedLengthResponse(r1, r2, r0);	 Catch:{ all -> 0x017e }
            r1 = r10.outputStream;	 Catch:{ all -> 0x017e }
            r0.send(r1);	 Catch:{ all -> 0x017e }
            r0 = r10.outputStream;	 Catch:{ all -> 0x017e }
            fi.iki.elonen.NanoHTTPD.safeClose(r0);	 Catch:{ all -> 0x017e }
            goto L_0x0197;	 Catch:{ all -> 0x017e }
        L_0x01ee:
            return;	 Catch:{ all -> 0x017e }
        L_0x01ef:
            r0 = move-exception;	 Catch:{ all -> 0x017e }
            throw r0;	 Catch:{ all -> 0x017e }
        L_0x01f1:
            r0 = move-exception;	 Catch:{ all -> 0x017e }
            throw r0;	 Catch:{ all -> 0x017e }
        L_0x01f3:
            fi.iki.elonen.NanoHTTPD.safeClose(r4);
            r1 = r10.tempFileManager;
            r1.clear();
            goto L_0x01fd;
        L_0x01fc:
            throw r0;
        L_0x01fd:
            goto L_0x01fc;
            */
            throw new UnsupportedOperationException("Method not decompiled: fi.iki.elonen.NanoHTTPD.HTTPSession.execute():void");
        }

        private int findHeaderEnd(byte[] bArr, int i) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= i) {
                    return 0;
                }
                if (bArr[i2] == HttpTokens.CARRIAGE_RETURN && bArr[i3] == (byte) 10) {
                    int i4 = i2 + 3;
                    if (i4 < i && bArr[i2 + 2] == HttpTokens.CARRIAGE_RETURN && bArr[i4] == (byte) 10) {
                        return i2 + 4;
                    }
                }
                if (bArr[i2] == (byte) 10 && bArr[i3] == (byte) 10) {
                    return i2 + 2;
                }
                i2 = i3;
            }
        }

        private int[] getBoundaryPositions(ByteBuffer byteBuffer, byte[] bArr) {
            Object obj = new int[0];
            if (byteBuffer.remaining() < bArr.length) {
                return obj;
            }
            Object obj2 = new byte[(bArr.length + 4096)];
            int remaining = byteBuffer.remaining() < obj2.length ? byteBuffer.remaining() : obj2.length;
            byteBuffer.get(obj2, 0, remaining);
            remaining -= bArr.length;
            Object obj3 = obj;
            int i = 0;
            while (true) {
                Object obj4 = obj3;
                int i2 = 0;
                while (i2 < remaining) {
                    Object obj5 = obj4;
                    for (int i3 = 0; i3 < bArr.length; i3++) {
                        if (obj2[i2 + i3] != bArr[i3]) {
                            break;
                        }
                        if (i3 == bArr.length - 1) {
                            Object obj6 = new int[(obj5.length + 1)];
                            System.arraycopy(obj5, 0, obj6, 0, obj5.length);
                            obj6[obj5.length] = i + i2;
                            obj5 = obj6;
                        }
                    }
                    i2++;
                    obj4 = obj5;
                }
                i += remaining;
                System.arraycopy(obj2, obj2.length - bArr.length, obj2, 0, bArr.length);
                remaining = obj2.length - bArr.length;
                if (byteBuffer.remaining() < remaining) {
                    remaining = byteBuffer.remaining();
                }
                byteBuffer.get(obj2, bArr.length, remaining);
                if (remaining <= 0) {
                    return obj4;
                }
                obj3 = obj4;
            }
        }

        public CookieHandler getCookies() {
            return this.cookies;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final InputStream getInputStream() {
            return this.inputStream;
        }

        public final Method getMethod() {
            return this.method;
        }

        @Deprecated
        public final Map<String, String> getParms() {
            Map<String, String> hashMap = new HashMap();
            for (String str : this.parms.keySet()) {
                hashMap.put(str, ((List) this.parms.get(str)).get(0));
            }
            return hashMap;
        }

        public final Map<String, List<String>> getParameters() {
            return this.parms;
        }

        public String getQueryParameterString() {
            return this.queryParameterString;
        }

        private RandomAccessFile getTmpBucket() {
            try {
                return new RandomAccessFile(this.tempFileManager.createTempFile(null).getName(), "rw");
            } catch (Throwable e) {
                throw new Error(e);
            }
        }

        public final String getUri() {
            return this.uri;
        }

        public long getBodySize() {
            String str = "content-length";
            if (this.headers.containsKey(str)) {
                return Long.parseLong((String) this.headers.get(str));
            }
            int i = this.splitbyte;
            int i2 = this.rlen;
            return i < i2 ? (long) (i2 - i) : 0;
        }

        public void parseBody(Map<String, String> map) throws IOException, ResponseException {
            Throwable th;
            HTTPSession hTTPSession = this;
            Map<String, String> map2 = map;
            Object obj;
            try {
                DataOutput dataOutputStream;
                ByteArrayOutputStream byteArrayOutputStream;
                long bodySize = getBodySize();
                if (bodySize < 1024) {
                    OutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
                    byteArrayOutputStream = byteArrayOutputStream2;
                    obj = null;
                } else {
                    obj = getTmpBucket();
                    byteArrayOutputStream = null;
                    dataOutputStream = obj;
                }
                try {
                    ByteBuffer wrap;
                    byte[] bArr = new byte[512];
                    while (hTTPSession.rlen >= 0 && bodySize > 0) {
                        hTTPSession.rlen = hTTPSession.inputStream.read(bArr, 0, (int) Math.min(bodySize, 512));
                        bodySize -= (long) hTTPSession.rlen;
                        if (hTTPSession.rlen > 0) {
                            dataOutputStream.write(bArr, 0, hTTPSession.rlen);
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                    } else {
                        wrap = obj.getChannel().map(MapMode.READ_ONLY, 0, obj.length());
                        obj.seek(0);
                    }
                    if (Method.POST.equals(hTTPSession.method)) {
                        ContentType contentType = new ContentType((String) hTTPSession.headers.get(e.d));
                        if (!contentType.isMultipart()) {
                            byte[] bArr2 = new byte[wrap.remaining()];
                            wrap.get(bArr2);
                            String trim = new String(bArr2, contentType.getEncoding()).trim();
                            if ("application/x-www-form-urlencoded".equalsIgnoreCase(contentType.getContentType())) {
                                decodeParms(trim, hTTPSession.parms);
                            } else if (trim.length() != 0) {
                                map2.put("postData", trim);
                            }
                        } else if (contentType.getBoundary() != null) {
                            decodeMultipartFormData(contentType, wrap, hTTPSession.parms, map2);
                        } else {
                            throw new ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                        }
                    } else if (Method.PUT.equals(hTTPSession.method)) {
                        map2.put(UriUtil.LOCAL_CONTENT_SCHEME, saveTmpFile(wrap, 0, wrap.limit(), null));
                    }
                    NanoHTTPD.safeClose(obj);
                } catch (Throwable th2) {
                    th = th2;
                    NanoHTTPD.safeClose(obj);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = null;
                NanoHTTPD.safeClose(obj);
                throw th;
            }
        }

        private String saveTmpFile(ByteBuffer byteBuffer, int i, int i2, String str) {
            if (i2 <= 0) {
                return "";
            }
            Object obj = null;
            try {
                str = this.tempFileManager.createTempFile(str);
                byteBuffer = byteBuffer.duplicate();
                FileOutputStream fileOutputStream = new FileOutputStream(str.getName());
                try {
                    FileChannel channel = fileOutputStream.getChannel();
                    byteBuffer.position(i).limit(i + i2);
                    channel.write(byteBuffer.slice());
                    byteBuffer = str.getName();
                    NanoHTTPD.safeClose(fileOutputStream);
                    return byteBuffer;
                } catch (Exception e) {
                    byteBuffer = e;
                    obj = fileOutputStream;
                    try {
                        throw new Error(byteBuffer);
                    } catch (Throwable th) {
                        byteBuffer = th;
                        NanoHTTPD.safeClose(obj);
                        throw byteBuffer;
                    }
                } catch (Throwable th2) {
                    byteBuffer = th2;
                    obj = fileOutputStream;
                    NanoHTTPD.safeClose(obj);
                    throw byteBuffer;
                }
            } catch (Exception e2) {
                byteBuffer = e2;
                throw new Error(byteBuffer);
            }
        }

        public String getRemoteIpAddress() {
            return this.remoteIp;
        }

        public String getRemoteHostName() {
            return this.remoteHostname;
        }
    }

    public enum Method {
        GET,
        PUT,
        POST,
        DELETE,
        HEAD,
        OPTIONS,
        TRACE,
        CONNECT,
        PATCH,
        PROPFIND,
        PROPPATCH,
        MKCOL,
        MOVE,
        COPY,
        LOCK,
        UNLOCK;

        static fi.iki.elonen.NanoHTTPD.Method lookup(java.lang.String r1) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = 0;
            if (r1 != 0) goto L_0x0004;
        L_0x0003:
            return r0;
        L_0x0004:
            r1 = valueOf(r1);	 Catch:{ IllegalArgumentException -> 0x0009 }
            return r1;
        L_0x0009:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: fi.iki.elonen.NanoHTTPD.Method.lookup(java.lang.String):fi.iki.elonen.NanoHTTPD$Method");
        }
    }

    public static class Response implements Closeable {
        private boolean chunkedTransfer;
        private long contentLength;
        private InputStream data;
        private boolean encodeAsGzip;
        private final Map<String, String> header = new HashMap<String, String>() {
            public String put(String str, String str2) {
                Response.this.lowerCaseHeader.put(str == null ? str : str.toLowerCase(), str2);
                return (String) super.put(str, str2);
            }
        };
        private boolean keepAlive;
        private final Map<String, String> lowerCaseHeader = new HashMap();
        private String mimeType;
        private Method requestMethod;
        private IStatus status;

        private static class ChunkedOutputStream extends FilterOutputStream {
            public ChunkedOutputStream(OutputStream outputStream) {
                super(outputStream);
            }

            public void write(int i) throws IOException {
                write(new byte[]{(byte) i}, 0, 1);
            }

            public void write(byte[] bArr) throws IOException {
                write(bArr, 0, bArr.length);
            }

            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (i2 != 0) {
                    this.out.write(String.format("%x\r\n", new Object[]{Integer.valueOf(i2)}).getBytes());
                    this.out.write(bArr, i, i2);
                    this.out.write("\r\n".getBytes());
                }
            }

            public void finish() throws IOException {
                this.out.write("0\r\n\r\n".getBytes());
            }
        }

        public interface IStatus {
            String getDescription();

            int getRequestStatus();
        }

        public enum Status implements IStatus {
            SWITCH_PROTOCOL(101, "Switching Protocols"),
            OK(200, r3),
            CREATED(201, "Created"),
            ACCEPTED(202, "Accepted"),
            NO_CONTENT(204, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            MULTI_STATUS(207, "Multi-Status"),
            REDIRECT(301, "Moved Permanently"),
            FOUND(302, "Found"),
            REDIRECT_SEE_OTHER(303, "See Other"),
            NOT_MODIFIED(304, "Not Modified"),
            TEMPORARY_REDIRECT(307, "Temporary Redirect"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(401, "Unauthorized"),
            FORBIDDEN(403, "Forbidden"),
            NOT_FOUND(404, "Not Found"),
            METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
            NOT_ACCEPTABLE(406, "Not Acceptable"),
            REQUEST_TIMEOUT(408, "Request Timeout"),
            CONFLICT(409, "Conflict"),
            GONE(410, "Gone"),
            LENGTH_REQUIRED(411, "Length Required"),
            PRECONDITION_FAILED(412, "Precondition Failed"),
            PAYLOAD_TOO_LARGE(413, "Payload Too Large"),
            UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
            RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
            EXPECTATION_FAILED(417, "Expectation Failed"),
            TOO_MANY_REQUESTS(429, "Too Many Requests"),
            INTERNAL_ERROR(500, "Internal Server Error"),
            NOT_IMPLEMENTED(501, "Not Implemented"),
            SERVICE_UNAVAILABLE(503, "Service Unavailable"),
            UNSUPPORTED_HTTP_VERSION(505, "HTTP Version Not Supported");
            
            private final String description;
            private final int requestStatus;

            private Status(int i, String str) {
                this.requestStatus = i;
                this.description = str;
            }

            public static Status lookup(int i) {
                for (Status status : values()) {
                    if (status.getRequestStatus() == i) {
                        return status;
                    }
                }
                return 0;
            }

            public String getDescription() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(this.requestStatus);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(this.description);
                return stringBuilder.toString();
            }

            public int getRequestStatus() {
                return this.requestStatus;
            }
        }

        protected Response(IStatus iStatus, String str, InputStream inputStream, long j) {
            this.status = iStatus;
            this.mimeType = str;
            boolean z = false;
            if (inputStream == null) {
                this.data = new ByteArrayInputStream(new byte[0]);
                this.contentLength = 0;
            } else {
                this.data = inputStream;
                this.contentLength = j;
            }
            if (this.contentLength < null) {
                z = true;
            }
            this.chunkedTransfer = z;
            this.keepAlive = true;
        }

        public void close() throws IOException {
            InputStream inputStream = this.data;
            if (inputStream != null) {
                inputStream.close();
            }
        }

        public void addHeader(String str, String str2) {
            this.header.put(str, str2);
        }

        public void closeConnection(boolean z) {
            String str = "connection";
            if (z) {
                this.header.put(str, "close");
            } else {
                this.header.remove(str);
            }
        }

        public boolean isCloseConnection() {
            return "close".equals(getHeader("connection"));
        }

        public InputStream getData() {
            return this.data;
        }

        public String getHeader(String str) {
            return (String) this.lowerCaseHeader.get(str.toLowerCase());
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public Method getRequestMethod() {
            return this.requestMethod;
        }

        public IStatus getStatus() {
            return this.status;
        }

        public void setGzipEncoding(boolean z) {
            this.encodeAsGzip = z;
        }

        public void setKeepAlive(boolean z) {
            this.keepAlive = z;
        }

        protected void send(OutputStream outputStream) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.status != null) {
                    PrintWriter printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(outputStream, new ContentType(this.mimeType).getEncoding())), false);
                    printWriter.append("HTTP/1.1 ").append(this.status.getDescription()).append(" \r\n");
                    if (this.mimeType != null) {
                        printHeader(printWriter, "Content-Type", this.mimeType);
                    }
                    if (getHeader("date") == null) {
                        printHeader(printWriter, "Date", simpleDateFormat.format(new Date()));
                    }
                    for (Entry entry : this.header.entrySet()) {
                        printHeader(printWriter, (String) entry.getKey(), (String) entry.getValue());
                    }
                    if (getHeader("connection") == null) {
                        printHeader(printWriter, "Connection", this.keepAlive ? HttpHeaderValues.KEEP_ALIVE : "close");
                    }
                    if (getHeader("content-length") != null) {
                        this.encodeAsGzip = false;
                    }
                    if (this.encodeAsGzip) {
                        printHeader(printWriter, "Content-Encoding", HttpHeaderValues.GZIP);
                        setChunkedTransfer(true);
                    }
                    long j = this.data != null ? this.contentLength : 0;
                    if (this.requestMethod != Method.HEAD && this.chunkedTransfer) {
                        printHeader(printWriter, "Transfer-Encoding", "chunked");
                    } else if (!this.encodeAsGzip) {
                        j = sendContentLengthHeaderIfNotAlreadyPresent(printWriter, j);
                    }
                    printWriter.append("\r\n");
                    printWriter.flush();
                    sendBodyWithCorrectTransferAndEncoding(outputStream, j);
                    outputStream.flush();
                    NanoHTTPD.safeClose(this.data);
                    return;
                }
                throw new Error("sendResponse(): Status can't be null.");
            } catch (OutputStream outputStream2) {
                NanoHTTPD.LOG.log(Level.SEVERE, "Could not send response to the client", outputStream2);
            }
        }

        protected void printHeader(PrintWriter printWriter, String str, String str2) {
            printWriter.append(str).append(": ").append(str2).append("\r\n");
        }

        protected long sendContentLengthHeaderIfNotAlreadyPresent(java.io.PrintWriter r5, long r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r4 = this;
            r0 = "content-length";
            r0 = r4.getHeader(r0);
            if (r0 == 0) goto L_0x0025;
        L_0x0008:
            r6 = java.lang.Long.parseLong(r0);	 Catch:{ NumberFormatException -> 0x000d }
            goto L_0x0025;
        L_0x000d:
            r1 = fi.iki.elonen.NanoHTTPD.LOG;
            r2 = new java.lang.StringBuilder;
            r2.<init>();
            r3 = "content-length was no number ";
            r2.append(r3);
            r2.append(r0);
            r0 = r2.toString();
            r1.severe(r0);
        L_0x0025:
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = "Content-Length: ";
            r0.append(r1);
            r0.append(r6);
            r1 = "\r\n";
            r0.append(r1);
            r0 = r0.toString();
            r5.print(r0);
            return r6;
            */
            throw new UnsupportedOperationException("Method not decompiled: fi.iki.elonen.NanoHTTPD.Response.sendContentLengthHeaderIfNotAlreadyPresent(java.io.PrintWriter, long):long");
        }

        private void sendBodyWithCorrectTransferAndEncoding(OutputStream outputStream, long j) throws IOException {
            if (this.requestMethod == Method.HEAD || !this.chunkedTransfer) {
                sendBodyWithCorrectEncoding(outputStream, j);
                return;
            }
            j = new ChunkedOutputStream(outputStream);
            sendBodyWithCorrectEncoding(j, -1);
            j.finish();
        }

        private void sendBodyWithCorrectEncoding(OutputStream outputStream, long j) throws IOException {
            if (this.encodeAsGzip) {
                j = new GZIPOutputStream(outputStream);
                sendBody(j, -1);
                j.finish();
                return;
            }
            sendBody(outputStream, j);
        }

        private void sendBody(OutputStream outputStream, long j) throws IOException {
            byte[] bArr = new byte[((int) 16384)];
            Object obj = j == -1 ? 1 : null;
            while (true) {
                if (j > 0 || obj != null) {
                    long j2;
                    if (obj != null) {
                        j2 = 16384;
                    } else {
                        j2 = Math.min(j, 16384);
                    }
                    int read = this.data.read(bArr, 0, (int) j2);
                    if (read > 0) {
                        outputStream.write(bArr, 0, read);
                        if (obj == null) {
                            j -= (long) read;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
        }

        public void setChunkedTransfer(boolean z) {
            this.chunkedTransfer = z;
        }

        public void setData(InputStream inputStream) {
            this.data = inputStream;
        }

        public void setMimeType(String str) {
            this.mimeType = str;
        }

        public void setRequestMethod(Method method) {
            this.requestMethod = method;
        }

        public void setStatus(IStatus iStatus) {
            this.status = iStatus;
        }
    }

    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;
        private final Status status;

        public ResponseException(Status status, String str) {
            super(str);
            this.status = status;
        }

        public ResponseException(Status status, String str, Exception exception) {
            super(str, exception);
            this.status = status;
        }

        public Status getStatus() {
            return this.status;
        }
    }

    public static class SecureServerSocketFactory implements ServerSocketFactory {
        private String[] sslProtocols;
        private SSLServerSocketFactory sslServerSocketFactory;

        public SecureServerSocketFactory(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
            this.sslServerSocketFactory = sSLServerSocketFactory;
            this.sslProtocols = strArr;
        }

        public ServerSocket create() throws IOException {
            SSLServerSocket sSLServerSocket = (SSLServerSocket) this.sslServerSocketFactory.createServerSocket();
            String[] strArr = this.sslProtocols;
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

    public class ServerRunnable implements Runnable {
        private IOException bindException;
        private boolean hasBinded = null;
        private final int timeout;

        public ServerRunnable(int i) {
            this.timeout = i;
        }

        public void run() {
            try {
                NanoHTTPD.this.myServerSocket.bind(NanoHTTPD.this.hostname != null ? new InetSocketAddress(NanoHTTPD.this.hostname, NanoHTTPD.this.myPort) : new InetSocketAddress(NanoHTTPD.this.myPort));
                this.hasBinded = true;
                do {
                    try {
                        Socket accept = NanoHTTPD.this.myServerSocket.accept();
                        if (this.timeout > 0) {
                            accept.setSoTimeout(this.timeout);
                        }
                        NanoHTTPD.this.asyncRunner.exec(NanoHTTPD.this.createClientHandler(accept, accept.getInputStream()));
                    } catch (Throwable e) {
                        NanoHTTPD.LOG.log(Level.FINE, "Communication with the client broken", e);
                    }
                } while (!NanoHTTPD.this.myServerSocket.isClosed());
            } catch (IOException e2) {
                this.bindException = e2;
            }
        }
    }

    public void start(int r1, boolean r2) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: fi.iki.elonen.NanoHTTPD.start(int, boolean):void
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
        r0 = this;
        r0 = r2.getServerSocketFactory();
        r0 = r0.create();
        r2.myServerSocket = r0;
        r0 = r2.myServerSocket;
        r1 = 1;
        r0.setReuseAddress(r1);
        r3 = r2.createServerRunnable(r3);
        r0 = new java.lang.Thread;
        r0.<init>(r3);
        r2.myThread = r0;
        r0 = r2.myThread;
        r0.setDaemon(r4);
        r4 = r2.myThread;
        r0 = "NanoHttpd Main Listener";
        r4.setName(r0);
        r4 = r2.myThread;
        r4.start();
        r4 = r3.hasBinded;
        if (r4 != 0) goto L_0x0040;
        r4 = r3.bindException;
        if (r4 != 0) goto L_0x0040;
        r0 = 10;
        java.lang.Thread.sleep(r0);
        goto L_0x002c;
        goto L_0x002c;
        r4 = r3.bindException;
        if (r4 != 0) goto L_0x0047;
        return;
        r3 = r3.bindException;
        goto L_0x004d;
        throw r3;
        goto L_0x004c;
        */
        throw new UnsupportedOperationException("Method not decompiled: fi.iki.elonen.NanoHTTPD.start(int, boolean):void");
    }

    public static Map<String, String> mimeTypes() {
        if (MIME_TYPES == null) {
            MIME_TYPES = new HashMap();
            loadMimeTypes(MIME_TYPES, "META-INF/nanohttpd/default-mimetypes.properties");
            loadMimeTypes(MIME_TYPES, "META-INF/nanohttpd/mimetypes.properties");
            if (MIME_TYPES.isEmpty()) {
                LOG.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return MIME_TYPES;
    }

    private static void loadMimeTypes(java.util.Map<java.lang.String, java.lang.String> r9, java.lang.String r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = fi.iki.elonen.NanoHTTPD.class;	 Catch:{ IOException -> 0x004b }
        r0 = r0.getClassLoader();	 Catch:{ IOException -> 0x004b }
        r0 = r0.getResources(r10);	 Catch:{ IOException -> 0x004b }
    L_0x000a:
        r1 = r0.hasMoreElements();	 Catch:{ IOException -> 0x004b }
        if (r1 == 0) goto L_0x0063;	 Catch:{ IOException -> 0x004b }
    L_0x0010:
        r1 = r0.nextElement();	 Catch:{ IOException -> 0x004b }
        r1 = (java.net.URL) r1;	 Catch:{ IOException -> 0x004b }
        r2 = new java.util.Properties;	 Catch:{ IOException -> 0x004b }
        r2.<init>();	 Catch:{ IOException -> 0x004b }
        r3 = 0;
        r3 = r1.openStream();	 Catch:{ IOException -> 0x0029 }
        r2.load(r3);	 Catch:{ IOException -> 0x0029 }
    L_0x0023:
        safeClose(r3);	 Catch:{ IOException -> 0x004b }
        goto L_0x0043;
    L_0x0027:
        r9 = move-exception;
        goto L_0x0047;
    L_0x0029:
        r4 = move-exception;
        r5 = LOG;	 Catch:{ all -> 0x0027 }
        r6 = java.util.logging.Level.SEVERE;	 Catch:{ all -> 0x0027 }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0027 }
        r7.<init>();	 Catch:{ all -> 0x0027 }
        r8 = "could not load mimetypes from ";	 Catch:{ all -> 0x0027 }
        r7.append(r8);	 Catch:{ all -> 0x0027 }
        r7.append(r1);	 Catch:{ all -> 0x0027 }
        r1 = r7.toString();	 Catch:{ all -> 0x0027 }
        r5.log(r6, r1, r4);	 Catch:{ all -> 0x0027 }
        goto L_0x0023;
    L_0x0043:
        r9.putAll(r2);	 Catch:{ IOException -> 0x004b }
        goto L_0x000a;	 Catch:{ IOException -> 0x004b }
    L_0x0047:
        safeClose(r3);	 Catch:{ IOException -> 0x004b }
        throw r9;	 Catch:{ IOException -> 0x004b }
    L_0x004b:
        r9 = LOG;
        r0 = java.util.logging.Level.INFO;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "no mime types available at ";
        r1.append(r2);
        r1.append(r10);
        r10 = r1.toString();
        r9.log(r0, r10);
    L_0x0063:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: fi.iki.elonen.NanoHTTPD.loadMimeTypes(java.util.Map, java.lang.String):void");
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(KeyStore keyStore, KeyManager[] keyManagerArr) throws IOException {
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init(keyStore);
            keyStore = SSLContext.getInstance("TLS");
            keyStore.init(keyManagerArr, instance.getTrustManagers(), null);
            return keyStore.getServerSocketFactory();
        } catch (KeyStore keyStore2) {
            throw new IOException(keyStore2.getMessage());
        }
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(KeyStore keyStore, KeyManagerFactory keyManagerFactory) throws IOException {
        try {
            return makeSSLSocketFactory(keyStore, keyManagerFactory.getKeyManagers());
        } catch (KeyStore keyStore2) {
            throw new IOException(keyStore2.getMessage());
        }
    }

    public static SSLServerSocketFactory makeSSLSocketFactory(String str, char[] cArr) throws IOException {
        try {
            KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
            InputStream resourceAsStream = NanoHTTPD.class.getResourceAsStream(str);
            if (resourceAsStream != null) {
                instance.load(resourceAsStream, cArr);
                KeyManagerFactory instance2 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                instance2.init(instance, cArr);
                return makeSSLSocketFactory(instance, instance2);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to load keystore from classpath: ");
            stringBuilder.append(str);
            throw new IOException(stringBuilder.toString());
        } catch (String str2) {
            throw new IOException(str2.getMessage());
        }
    }

    public static String getMimeTypeForFile(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        str = lastIndexOf >= 0 ? (String) mimeTypes().get(str.substring(lastIndexOf + 1).toLowerCase()) : null;
        return str == null ? Mimetypes.MIMETYPE_OCTET_STREAM : str;
    }

    private static final void safeClose(Object obj) {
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
            } catch (Object obj2) {
                LOG.log(Level.SEVERE, "Could not close", obj2);
            }
        }
    }

    public NanoHTTPD(int i) {
        this(null, i);
    }

    public NanoHTTPD(String str, int i) {
        this.serverSocketFactory = new DefaultServerSocketFactory();
        this.hostname = str;
        this.myPort = i;
        setTempFileManagerFactory(new DefaultTempFileManagerFactory());
        setAsyncRunner(new DefaultAsyncRunner());
    }

    public synchronized void closeAllConnections() {
        stop();
    }

    protected ClientHandler createClientHandler(Socket socket, InputStream inputStream) {
        return new ClientHandler(inputStream, socket);
    }

    protected ServerRunnable createServerRunnable(int i) {
        return new ServerRunnable(i);
    }

    protected static Map<String, List<String>> decodeParameters(Map<String, String> map) {
        return decodeParameters((String) map.get(QUERY_STRING_PARAMETER));
    }

    protected static Map<String, List<String>> decodeParameters(String str) {
        Map<String, List<String>> hashMap = new HashMap();
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, a.b);
            while (stringTokenizer.hasMoreTokens() != null) {
                str = stringTokenizer.nextToken();
                int indexOf = str.indexOf(61);
                String trim = (indexOf >= 0 ? decodePercent(str.substring(0, indexOf)) : decodePercent(str)).trim();
                if (!hashMap.containsKey(trim)) {
                    hashMap.put(trim, new ArrayList());
                }
                str = indexOf >= 0 ? decodePercent(str.substring(indexOf + 1)) : null;
                if (str != null) {
                    ((List) hashMap.get(trim)).add(str);
                }
            }
        }
        return hashMap;
    }

    protected static String decodePercent(String str) {
        try {
            return URLDecoder.decode(str, StringUtil.__UTF8Alt);
        } catch (String str2) {
            LOG.log(Level.WARNING, "Encoding not supported, ignored", str2);
            return null;
        }
    }

    protected boolean useGzipWhenAccepted(Response response) {
        return (response.getMimeType() == null || (!response.getMimeType().toLowerCase().contains("text/") && response.getMimeType().toLowerCase().contains("/json") == null)) ? null : true;
    }

    public final int getListeningPort() {
        return this.myServerSocket == null ? -1 : this.myServerSocket.getLocalPort();
    }

    public final boolean isAlive() {
        return wasStarted() && !this.myServerSocket.isClosed() && this.myThread.isAlive();
    }

    public ServerSocketFactory getServerSocketFactory() {
        return this.serverSocketFactory;
    }

    public void setServerSocketFactory(ServerSocketFactory serverSocketFactory) {
        this.serverSocketFactory = serverSocketFactory;
    }

    public String getHostname() {
        return this.hostname;
    }

    public TempFileManagerFactory getTempFileManagerFactory() {
        return this.tempFileManagerFactory;
    }

    public void makeSecure(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
        this.serverSocketFactory = new SecureServerSocketFactory(sSLServerSocketFactory, strArr);
    }

    public static Response newChunkedResponse(IStatus iStatus, String str, InputStream inputStream) {
        return new Response(iStatus, str, inputStream, -1);
    }

    public static Response newFixedLengthResponse(IStatus iStatus, String str, InputStream inputStream, long j) {
        return new Response(iStatus, str, inputStream, j);
    }

    public static Response newFixedLengthResponse(IStatus iStatus, String str, String str2) {
        ContentType contentType = new ContentType(str);
        if (str2 == null) {
            return newFixedLengthResponse(iStatus, str, new ByteArrayInputStream(new byte[0]), 0);
        }
        try {
            if (Charset.forName(contentType.getEncoding()).newEncoder().canEncode(str2) == null) {
                contentType = contentType.tryUTF8();
            }
            str = str2.getBytes(contentType.getEncoding());
        } catch (String str3) {
            LOG.log(Level.SEVERE, "encoding problem, responding nothing", str3);
            str3 = new byte[0];
        }
        return newFixedLengthResponse(iStatus, contentType.getContentTypeHeader(), new ByteArrayInputStream(str3), (long) str3.length);
    }

    public static Response newFixedLengthResponse(String str) {
        return newFixedLengthResponse(Status.OK, "text/html", str);
    }

    public Response serve(IHTTPSession iHTTPSession) {
        String str = "text/plain";
        Map hashMap = new HashMap();
        Method method = iHTTPSession.getMethod();
        if (Method.PUT.equals(method) || Method.POST.equals(method)) {
            try {
                iHTTPSession.parseBody(hashMap);
            } catch (IHTTPSession iHTTPSession2) {
                IStatus iStatus = Status.INTERNAL_ERROR;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SERVER INTERNAL ERROR: IOException: ");
                stringBuilder.append(iHTTPSession2.getMessage());
                return newFixedLengthResponse(iStatus, str, stringBuilder.toString());
            } catch (IHTTPSession iHTTPSession22) {
                return newFixedLengthResponse(iHTTPSession22.getStatus(), str, iHTTPSession22.getMessage());
            }
        }
        Map parms = iHTTPSession22.getParms();
        parms.put(QUERY_STRING_PARAMETER, iHTTPSession22.getQueryParameterString());
        return serve(iHTTPSession22.getUri(), method, iHTTPSession22.getHeaders(), parms, hashMap);
    }

    @Deprecated
    public Response serve(String str, Method method, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return newFixedLengthResponse(Status.NOT_FOUND, "text/plain", "Not Found");
    }

    public void setAsyncRunner(AsyncRunner asyncRunner) {
        this.asyncRunner = asyncRunner;
    }

    public void setTempFileManagerFactory(TempFileManagerFactory tempFileManagerFactory) {
        this.tempFileManagerFactory = tempFileManagerFactory;
    }

    public void start() throws IOException {
        start(5000);
    }

    public void start(int i) throws IOException {
        start(i, true);
    }

    public void stop() {
        try {
            safeClose(this.myServerSocket);
            this.asyncRunner.closeAll();
            if (this.myThread != null) {
                this.myThread.join();
            }
        } catch (Throwable e) {
            LOG.log(Level.SEVERE, "Could not stop all connections", e);
        }
    }

    public final boolean wasStarted() {
        return (this.myServerSocket == null || this.myThread == null) ? false : true;
    }
}
