package org.jsoup.helper;

import com.alipay.sdk.util.i;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.seven.movie.common.utils.IOUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.Typography;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.jsoup.Connection;
import org.jsoup.Connection.Method;
import org.jsoup.HttpStatusException;
import org.jsoup.UncheckedIOException;
import org.jsoup.UnsupportedMimeTypeException;
import org.jsoup.internal.ConstrainableInputStream;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;
import org.jsoup.parser.TokenQueue;

public class HttpConnection implements Connection {
    public static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String DEFAULT_UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36";
    private static final String DefaultUploadType = "application/octet-stream";
    public static final String FORM_URL_ENCODED = "application/x-www-form-urlencoded";
    private static final int HTTP_TEMP_REDIR = 307;
    public static final String MULTIPART_FORM_DATA = "multipart/form-data";
    private static final String USER_AGENT = "User-Agent";
    private org.jsoup.Connection.Request req = new Request();
    private org.jsoup.Connection.Response res = new Response();

    private static abstract class Base<T extends org.jsoup.Connection.Base> implements org.jsoup.Connection.Base<T> {
        Map<String, String> cookies;
        Map<String, List<String>> headers;
        Method method = Method.GET;
        URL url;

        private Base() {
            this.headers = new LinkedHashMap();
            this.cookies = new LinkedHashMap();
        }

        public URL url() {
            return this.url;
        }

        public T url(URL url) {
            Validate.notNull(url, "URL must not be null");
            this.url = url;
            return this;
        }

        public Method method() {
            return this.method;
        }

        public T method(Method method) {
            Validate.notNull(method, "Method must not be null");
            this.method = method;
            return this;
        }

        public String header(String str) {
            Validate.notNull(str, "Header name must not be null");
            Collection headersCaseInsensitive = getHeadersCaseInsensitive(str);
            return headersCaseInsensitive.size() > 0 ? StringUtil.join(headersCaseInsensitive, ", ") : null;
        }

        public T addHeader(String str, String str2) {
            Validate.notEmpty(str);
            if (str2 == null) {
                str2 = "";
            }
            List headers = headers(str);
            if (headers.isEmpty()) {
                headers = new ArrayList();
                this.headers.put(str, headers);
            }
            headers.add(fixHeaderEncoding(str2));
            return this;
        }

        public List<String> headers(String str) {
            Validate.notEmpty(str);
            return getHeadersCaseInsensitive(str);
        }

        private static java.lang.String fixHeaderEncoding(java.lang.String r3) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = "ISO-8859-1";	 Catch:{ UnsupportedEncodingException -> 0x0015 }
            r0 = r3.getBytes(r0);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
            r1 = looksLikeUtf8(r0);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
            if (r1 != 0) goto L_0x000d;	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        L_0x000c:
            return r3;	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        L_0x000d:
            r1 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0015 }
            r2 = "UTF-8";	 Catch:{ UnsupportedEncodingException -> 0x0015 }
            r1.<init>(r0, r2);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
            return r1;
        L_0x0015:
            return r3;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.HttpConnection.Base.fixHeaderEncoding(java.lang.String):java.lang.String");
        }

        private static boolean looksLikeUtf8(byte[] bArr) {
            int length;
            byte b;
            int i;
            int i2 = 3;
            if (bArr.length >= 3 && (bArr[0] & 255) == ErrorCode.DECOUPLE_TPATCH_FAIL) {
                if ((((bArr[1] & 255) == 187 ? 1 : 0) & ((bArr[2] & 255) == 191 ? 1 : 0)) != 0) {
                    length = bArr.length;
                    while (i2 < length) {
                        b = bArr[i2];
                        if ((b & 128) == 0) {
                            if ((b & 224) == 192) {
                                i = i2 + 1;
                            } else if ((b & 240) == 224) {
                                i = i2 + 2;
                            } else if ((b & 248) == 240) {
                                return false;
                            } else {
                                i = i2 + 3;
                            }
                            if (i >= bArr.length) {
                                return false;
                            }
                            while (i2 < i) {
                                i2++;
                                if ((bArr[i2] & 192) != 128) {
                                    return false;
                                }
                            }
                            continue;
                        }
                        i2++;
                    }
                    return true;
                }
            }
            i2 = 0;
            length = bArr.length;
            while (i2 < length) {
                b = bArr[i2];
                if ((b & 128) == 0) {
                    if ((b & 224) == 192) {
                        i = i2 + 1;
                    } else if ((b & 240) == 224) {
                        i = i2 + 2;
                    } else if ((b & 248) == 240) {
                        return false;
                    } else {
                        i = i2 + 3;
                    }
                    if (i >= bArr.length) {
                        return false;
                    }
                    while (i2 < i) {
                        i2++;
                        if ((bArr[i2] & 192) != 128) {
                            return false;
                        }
                    }
                    continue;
                }
                i2++;
            }
            return true;
        }

        public T header(String str, String str2) {
            Validate.notEmpty(str, "Header name must not be empty");
            removeHeader(str);
            addHeader(str, str2);
            return this;
        }

        public boolean hasHeader(String str) {
            Validate.notEmpty(str, "Header name must not be empty");
            return getHeadersCaseInsensitive(str).isEmpty() ^ 1;
        }

        public boolean hasHeaderWithValue(String str, String str2) {
            Validate.notEmpty(str);
            Validate.notEmpty(str2);
            for (String equalsIgnoreCase : headers(str)) {
                if (str2.equalsIgnoreCase(equalsIgnoreCase)) {
                    return true;
                }
            }
            return null;
        }

        public T removeHeader(String str) {
            Validate.notEmpty(str, "Header name must not be empty");
            str = scanHeaders(str);
            if (str != null) {
                this.headers.remove(str.getKey());
            }
            return this;
        }

        public Map<String, String> headers() {
            Map linkedHashMap = new LinkedHashMap(this.headers.size());
            for (Entry entry : this.headers.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (list.size() > 0) {
                    linkedHashMap.put(str, list.get(0));
                }
            }
            return linkedHashMap;
        }

        public Map<String, List<String>> multiHeaders() {
            return this.headers;
        }

        private List<String> getHeadersCaseInsensitive(String str) {
            Validate.notNull(str);
            for (Entry entry : this.headers.entrySet()) {
                if (str.equalsIgnoreCase((String) entry.getKey())) {
                    return (List) entry.getValue();
                }
            }
            return Collections.emptyList();
        }

        private Entry<String, List<String>> scanHeaders(String str) {
            str = Normalizer.lowerCase(str);
            for (Entry<String, List<String>> entry : this.headers.entrySet()) {
                if (Normalizer.lowerCase((String) entry.getKey()).equals(str)) {
                    return entry;
                }
            }
            return null;
        }

        public String cookie(String str) {
            Validate.notEmpty(str, "Cookie name must not be empty");
            return (String) this.cookies.get(str);
        }

        public T cookie(String str, String str2) {
            Validate.notEmpty(str, "Cookie name must not be empty");
            Validate.notNull(str2, "Cookie value must not be null");
            this.cookies.put(str, str2);
            return this;
        }

        public boolean hasCookie(String str) {
            Validate.notEmpty(str, "Cookie name must not be empty");
            return this.cookies.containsKey(str);
        }

        public T removeCookie(String str) {
            Validate.notEmpty(str, "Cookie name must not be empty");
            this.cookies.remove(str);
            return this;
        }

        public Map<String, String> cookies() {
            return this.cookies;
        }
    }

    public static class KeyVal implements org.jsoup.Connection.KeyVal {
        private String contentType;
        private String key;
        private InputStream stream;
        private String value;

        public static KeyVal create(String str, String str2) {
            return new KeyVal().key(str).value(str2);
        }

        public static KeyVal create(String str, String str2, InputStream inputStream) {
            return new KeyVal().key(str).value(str2).inputStream(inputStream);
        }

        private KeyVal() {
        }

        public KeyVal key(String str) {
            Validate.notEmpty(str, "Data key must not be empty");
            this.key = str;
            return this;
        }

        public String key() {
            return this.key;
        }

        public KeyVal value(String str) {
            Validate.notNull(str, "Data value must not be null");
            this.value = str;
            return this;
        }

        public String value() {
            return this.value;
        }

        public KeyVal inputStream(InputStream inputStream) {
            Validate.notNull(this.value, "Data input stream must not be null");
            this.stream = inputStream;
            return this;
        }

        public InputStream inputStream() {
            return this.stream;
        }

        public boolean hasInputStream() {
            return this.stream != null;
        }

        public org.jsoup.Connection.KeyVal contentType(String str) {
            Validate.notEmpty(str);
            this.contentType = str;
            return this;
        }

        public String contentType() {
            return this.contentType;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.key);
            stringBuilder.append("=");
            stringBuilder.append(this.value);
            return stringBuilder.toString();
        }
    }

    public static class Request extends Base<org.jsoup.Connection.Request> implements org.jsoup.Connection.Request {
        private String body = null;
        private Collection<org.jsoup.Connection.KeyVal> data = new ArrayList();
        private boolean followRedirects = true;
        private boolean ignoreContentType = false;
        private boolean ignoreHttpErrors = false;
        private int maxBodySizeBytes = 2097152;
        private Parser parser;
        private boolean parserDefined = false;
        private String postDataCharset = "UTF-8";
        private Proxy proxy;
        private SSLSocketFactory sslSocketFactory;
        private int timeoutMilliseconds = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base addHeader(String str, String str2) {
            return super.addHeader(str, str2);
        }

        public /* bridge */ /* synthetic */ String cookie(String str) {
            return super.cookie(str);
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base cookie(String str, String str2) {
            return super.cookie(str, str2);
        }

        public /* bridge */ /* synthetic */ Map cookies() {
            return super.cookies();
        }

        public /* bridge */ /* synthetic */ boolean hasCookie(String str) {
            return super.hasCookie(str);
        }

        public /* bridge */ /* synthetic */ boolean hasHeader(String str) {
            return super.hasHeader(str);
        }

        public /* bridge */ /* synthetic */ boolean hasHeaderWithValue(String str, String str2) {
            return super.hasHeaderWithValue(str, str2);
        }

        public /* bridge */ /* synthetic */ String header(String str) {
            return super.header(str);
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base header(String str, String str2) {
            return super.header(str, str2);
        }

        public /* bridge */ /* synthetic */ List headers(String str) {
            return super.headers(str);
        }

        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base method(Method method) {
            return super.method(method);
        }

        public /* bridge */ /* synthetic */ Method method() {
            return super.method();
        }

        public /* bridge */ /* synthetic */ Map multiHeaders() {
            return super.multiHeaders();
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base removeCookie(String str) {
            return super.removeCookie(str);
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base removeHeader(String str) {
            return super.removeHeader(str);
        }

        public /* bridge */ /* synthetic */ URL url() {
            return super.url();
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base url(URL url) {
            return super.url(url);
        }

        Request() {
            super();
            addHeader(HttpHeaders.ACCEPT_ENCODING, HttpHeaderValues.GZIP);
            addHeader("User-Agent", HttpConnection.DEFAULT_UA);
            this.parser = Parser.htmlParser();
        }

        public Proxy proxy() {
            return this.proxy;
        }

        public Request proxy(Proxy proxy) {
            this.proxy = proxy;
            return this;
        }

        public Request proxy(String str, int i) {
            this.proxy = new Proxy(Type.HTTP, InetSocketAddress.createUnresolved(str, i));
            return this;
        }

        public int timeout() {
            return this.timeoutMilliseconds;
        }

        public Request timeout(int i) {
            Validate.isTrue(i >= 0, "Timeout milliseconds must be 0 (infinite) or greater");
            this.timeoutMilliseconds = i;
            return this;
        }

        public int maxBodySize() {
            return this.maxBodySizeBytes;
        }

        public org.jsoup.Connection.Request maxBodySize(int i) {
            Validate.isTrue(i >= 0, "maxSize must be 0 (unlimited) or larger");
            this.maxBodySizeBytes = i;
            return this;
        }

        public boolean followRedirects() {
            return this.followRedirects;
        }

        public org.jsoup.Connection.Request followRedirects(boolean z) {
            this.followRedirects = z;
            return this;
        }

        public boolean ignoreHttpErrors() {
            return this.ignoreHttpErrors;
        }

        public SSLSocketFactory sslSocketFactory() {
            return this.sslSocketFactory;
        }

        public void sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.sslSocketFactory = sSLSocketFactory;
        }

        public org.jsoup.Connection.Request ignoreHttpErrors(boolean z) {
            this.ignoreHttpErrors = z;
            return this;
        }

        public boolean ignoreContentType() {
            return this.ignoreContentType;
        }

        public org.jsoup.Connection.Request ignoreContentType(boolean z) {
            this.ignoreContentType = z;
            return this;
        }

        public Request data(org.jsoup.Connection.KeyVal keyVal) {
            Validate.notNull(keyVal, "Key val must not be null");
            this.data.add(keyVal);
            return this;
        }

        public Collection<org.jsoup.Connection.KeyVal> data() {
            return this.data;
        }

        public org.jsoup.Connection.Request requestBody(String str) {
            this.body = str;
            return this;
        }

        public String requestBody() {
            return this.body;
        }

        public Request parser(Parser parser) {
            this.parser = parser;
            this.parserDefined = true;
            return this;
        }

        public Parser parser() {
            return this.parser;
        }

        public org.jsoup.Connection.Request postDataCharset(String str) {
            Validate.notNull(str, "Charset must not be null");
            if (Charset.isSupported(str)) {
                this.postDataCharset = str;
                return this;
            }
            throw new IllegalCharsetNameException(str);
        }

        public String postDataCharset() {
            return this.postDataCharset;
        }
    }

    public static class Response extends Base<org.jsoup.Connection.Response> implements org.jsoup.Connection.Response {
        private static final String LOCATION = "Location";
        private static final int MAX_REDIRECTS = 20;
        private static final Pattern xmlContentTypeRxp = Pattern.compile("(application|text)/\\w*\\+?xml.*");
        private InputStream bodyStream;
        private ByteBuffer byteData;
        private String charset;
        private HttpURLConnection conn;
        private String contentType;
        private boolean executed = false;
        private boolean inputStreamRead = false;
        private int numRedirects = 0;
        private org.jsoup.Connection.Request req;
        private int statusCode;
        private String statusMessage;

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base addHeader(String str, String str2) {
            return super.addHeader(str, str2);
        }

        public /* bridge */ /* synthetic */ String cookie(String str) {
            return super.cookie(str);
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base cookie(String str, String str2) {
            return super.cookie(str, str2);
        }

        public /* bridge */ /* synthetic */ Map cookies() {
            return super.cookies();
        }

        public /* bridge */ /* synthetic */ boolean hasCookie(String str) {
            return super.hasCookie(str);
        }

        public /* bridge */ /* synthetic */ boolean hasHeader(String str) {
            return super.hasHeader(str);
        }

        public /* bridge */ /* synthetic */ boolean hasHeaderWithValue(String str, String str2) {
            return super.hasHeaderWithValue(str, str2);
        }

        public /* bridge */ /* synthetic */ String header(String str) {
            return super.header(str);
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base header(String str, String str2) {
            return super.header(str, str2);
        }

        public /* bridge */ /* synthetic */ List headers(String str) {
            return super.headers(str);
        }

        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base method(Method method) {
            return super.method(method);
        }

        public /* bridge */ /* synthetic */ Method method() {
            return super.method();
        }

        public /* bridge */ /* synthetic */ Map multiHeaders() {
            return super.multiHeaders();
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base removeCookie(String str) {
            return super.removeCookie(str);
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base removeHeader(String str) {
            return super.removeHeader(str);
        }

        public /* bridge */ /* synthetic */ URL url() {
            return super.url();
        }

        public /* bridge */ /* synthetic */ org.jsoup.Connection.Base url(URL url) {
            return super.url(url);
        }

        Response() {
            super();
        }

        private Response(Response response) throws IOException {
            super();
            if (response != null) {
                this.numRedirects = response.numRedirects + 1;
                if (this.numRedirects >= 20) {
                    throw new IOException(String.format("Too many redirects occurred trying to load URL %s", new Object[]{response.url()}));
                }
            }
        }

        static Response execute(org.jsoup.Connection.Request request) throws IOException {
            return execute(request, null);
        }

        static Response execute(org.jsoup.Connection.Request request, Response response) throws IOException {
            long nanoTime;
            HttpURLConnection createConnection;
            int responseCode;
            Response response2;
            String str = "Content-Encoding";
            String str2 = "Location";
            Validate.notNull(request, "Request must not be null");
            Validate.notNull(request.url(), "URL must be specified to connect");
            String protocol = request.url().getProtocol();
            if (!protocol.equals("http")) {
                if (!protocol.equals("https")) {
                    throw new MalformedURLException("Only http & https protocols supported");
                }
            }
            boolean hasBody = request.method().hasBody();
            boolean z = request.requestBody() != null;
            if (!hasBody) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Cannot set a request body for HTTP method ");
                stringBuilder.append(request.method());
                Validate.isFalse(z, stringBuilder.toString());
            }
            if (request.data().size() > 0 && (!hasBody || z)) {
                serialiseRequestUrl(request);
            } else if (hasBody) {
                protocol = setOutputContentType(request);
                nanoTime = System.nanoTime();
                createConnection = createConnection(request);
                createConnection.connect();
                if (createConnection.getDoOutput()) {
                    writePost(request, createConnection.getOutputStream(), protocol);
                }
                responseCode = createConnection.getResponseCode();
                response2 = new Response(response);
                try {
                    response2.setupFromConnection(createConnection, response);
                    response2.req = request;
                    if (response2.hasHeader(str2) == null && request.followRedirects() != null) {
                        if (responseCode != 307) {
                            request.method(Method.GET);
                            request.data().clear();
                            request.requestBody(null);
                            request.removeHeader("Content-Type");
                        }
                        String header = response2.header(str2);
                        if (header.startsWith("http:/") && header.charAt(6) != IOUtils.DIR_SEPARATOR_UNIX) {
                            header = header.substring(6);
                        }
                        request.url(HttpConnection.encodeUrl(StringUtil.resolve(request.url(), header)));
                        for (Entry entry : response2.cookies.entrySet()) {
                            request.cookie((String) entry.getKey(), (String) entry.getValue());
                        }
                        return execute(request, response2);
                    } else if ((responseCode >= 200 || responseCode >= 400) && request.ignoreHttpErrors() == null) {
                        throw new HttpStatusException("HTTP error fetching URL", responseCode, request.url().toString());
                    } else {
                        response = response2.contentType();
                        if (!(response == null || request.ignoreContentType() || response.startsWith("text/"))) {
                            if (!xmlContentTypeRxp.matcher(response).matches()) {
                                throw new UnsupportedMimeTypeException("Unhandled content type. Must be text/*, application/xml, or application/*+xml", response, request.url().toString());
                            }
                        }
                        if (!(response == null || xmlContentTypeRxp.matcher(response).matches() == null || (request instanceof Request) == null || ((Request) request).parserDefined != null)) {
                            request.parser(Parser.xmlParser());
                        }
                        response2.charset = DataUtil.getCharsetFromContentType(response2.contentType);
                        if (createConnection.getContentLength() == null || request.method() == Method.HEAD) {
                            response2.byteData = DataUtil.emptyByteBuffer();
                        } else {
                            response2.bodyStream = null;
                            response2.bodyStream = createConnection.getErrorStream() != null ? createConnection.getErrorStream() : createConnection.getInputStream();
                            if (response2.hasHeaderWithValue(str, HttpHeaderValues.GZIP) != null) {
                                response2.bodyStream = new GZIPInputStream(response2.bodyStream);
                            } else if (response2.hasHeaderWithValue(str, "deflate") != null) {
                                response2.bodyStream = new InflaterInputStream(response2.bodyStream, new Inflater(true));
                            }
                            response2.bodyStream = ConstrainableInputStream.wrap(response2.bodyStream, 32768, request.maxBodySize()).timeout(nanoTime, (long) request.timeout());
                        }
                        response2.executed = true;
                        return response2;
                    }
                } catch (IOException e) {
                    request = e;
                    if (response2 != null) {
                        response2.safeClose();
                    }
                    throw request;
                }
            }
            protocol = null;
            nanoTime = System.nanoTime();
            createConnection = createConnection(request);
            try {
                createConnection.connect();
                if (createConnection.getDoOutput()) {
                    writePost(request, createConnection.getOutputStream(), protocol);
                }
                responseCode = createConnection.getResponseCode();
                response2 = new Response(response);
                response2.setupFromConnection(createConnection, response);
                response2.req = request;
                if (response2.hasHeader(str2) == null) {
                }
                if (responseCode >= 200) {
                }
                throw new HttpStatusException("HTTP error fetching URL", responseCode, request.url().toString());
            } catch (IOException e2) {
                request = e2;
                response2 = null;
                if (response2 != null) {
                    response2.safeClose();
                }
                throw request;
            }
        }

        public int statusCode() {
            return this.statusCode;
        }

        public String statusMessage() {
            return this.statusMessage;
        }

        public String charset() {
            return this.charset;
        }

        public Response charset(String str) {
            this.charset = str;
            return this;
        }

        public String contentType() {
            return this.contentType;
        }

        public Document parse() throws IOException {
            Validate.isTrue(this.executed, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            ByteBuffer byteBuffer = this.byteData;
            if (byteBuffer != null) {
                this.bodyStream = new ByteArrayInputStream(byteBuffer.array());
                this.inputStreamRead = false;
            }
            Validate.isFalse(this.inputStreamRead, "Input stream already read and parsed, cannot re-read.");
            Document parseInputStream = DataUtil.parseInputStream(this.bodyStream, this.charset, this.url.toExternalForm(), this.req.parser());
            this.charset = parseInputStream.outputSettings().charset().name();
            this.inputStreamRead = true;
            safeClose();
            return parseInputStream;
        }

        private void prepareByteData() {
            Validate.isTrue(this.executed, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.byteData == null) {
                Validate.isFalse(this.inputStreamRead, "Request has already been read (with .parse())");
                try {
                    this.byteData = DataUtil.readToByteBuffer(this.bodyStream, this.req.maxBodySize());
                    this.inputStreamRead = true;
                    safeClose();
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                } catch (Throwable th) {
                    this.inputStreamRead = true;
                    safeClose();
                }
            }
        }

        public String body() {
            prepareByteData();
            String str = this.charset;
            if (str == null) {
                str = Charset.forName("UTF-8").decode(this.byteData).toString();
            } else {
                str = Charset.forName(str).decode(this.byteData).toString();
            }
            this.byteData.rewind();
            return str;
        }

        public byte[] bodyAsBytes() {
            prepareByteData();
            return this.byteData.array();
        }

        public org.jsoup.Connection.Response bufferUp() {
            prepareByteData();
            return this;
        }

        public BufferedInputStream bodyStream() {
            Validate.isTrue(this.executed, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            Validate.isFalse(this.inputStreamRead, "Request has already been read");
            this.inputStreamRead = true;
            return ConstrainableInputStream.wrap(this.bodyStream, 32768, this.req.maxBodySize());
        }

        private static HttpURLConnection createConnection(org.jsoup.Connection.Request request) throws IOException {
            URLConnection openConnection;
            if (request.proxy() == null) {
                openConnection = request.url().openConnection();
            } else {
                openConnection = request.url().openConnection(request.proxy());
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod(request.method().name());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setConnectTimeout(request.timeout());
            httpURLConnection.setReadTimeout(request.timeout() / 2);
            if (request.sslSocketFactory() != null && (httpURLConnection instanceof HttpsURLConnection)) {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(request.sslSocketFactory());
            }
            if (request.method().hasBody()) {
                httpURLConnection.setDoOutput(true);
            }
            if (request.cookies().size() > 0) {
                httpURLConnection.addRequestProperty(HttpHeaders.COOKIE, getRequestCookieString(request));
            }
            for (Entry entry : request.multiHeaders().entrySet()) {
                for (String addRequestProperty : (List) entry.getValue()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), addRequestProperty);
                }
            }
            return httpURLConnection;
        }

        private void safeClose() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r2 = this;
            r0 = r2.bodyStream;
            r1 = 0;
            if (r0 == 0) goto L_0x000f;
        L_0x0005:
            r0.close();	 Catch:{ IOException -> 0x000d, all -> 0x0009 }
            goto L_0x000d;
        L_0x0009:
            r0 = move-exception;
            r2.bodyStream = r1;
            throw r0;
        L_0x000d:
            r2.bodyStream = r1;
        L_0x000f:
            r0 = r2.conn;
            if (r0 == 0) goto L_0x0018;
        L_0x0013:
            r0.disconnect();
            r2.conn = r1;
        L_0x0018:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.HttpConnection.Response.safeClose():void");
        }

        private void setupFromConnection(HttpURLConnection httpURLConnection, Response response) throws IOException {
            this.conn = httpURLConnection;
            this.method = Method.valueOf(httpURLConnection.getRequestMethod());
            this.url = httpURLConnection.getURL();
            this.statusCode = httpURLConnection.getResponseCode();
            this.statusMessage = httpURLConnection.getResponseMessage();
            this.contentType = httpURLConnection.getContentType();
            processResponseHeaders(createHeaderMap(httpURLConnection));
            if (response != null) {
                for (Entry entry : response.cookies().entrySet()) {
                    if (!hasCookie((String) entry.getKey())) {
                        cookie((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                response.safeClose();
            }
        }

        private static LinkedHashMap<String, List<String>> createHeaderMap(HttpURLConnection httpURLConnection) {
            LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap();
            int i = 0;
            while (true) {
                String headerFieldKey = httpURLConnection.getHeaderFieldKey(i);
                String headerField = httpURLConnection.getHeaderField(i);
                if (headerFieldKey == null && headerField == null) {
                    return linkedHashMap;
                }
                i++;
                if (headerFieldKey != null) {
                    if (headerField != null) {
                        if (linkedHashMap.containsKey(headerFieldKey)) {
                            ((List) linkedHashMap.get(headerFieldKey)).add(headerField);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(headerField);
                            linkedHashMap.put(headerFieldKey, arrayList);
                        }
                    }
                }
            }
        }

        void processResponseHeaders(Map<String, List<String>> map) {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                String str = (String) entry.getKey();
                if (str != null) {
                    List<String> list = (List) entry.getValue();
                    if (str.equalsIgnoreCase(HttpHeaders.SET_COOKIE)) {
                        for (String str2 : list) {
                            String str22;
                            if (str22 != null) {
                                TokenQueue tokenQueue = new TokenQueue(str22);
                                str22 = tokenQueue.chompTo("=").trim();
                                String trim = tokenQueue.consumeTo(i.b).trim();
                                if (str22.length() > 0) {
                                    cookie(str22, trim);
                                }
                            }
                        }
                    }
                    for (String addHeader : list) {
                        addHeader(str, addHeader);
                    }
                }
            }
        }

        private static String setOutputContentType(org.jsoup.Connection.Request request) {
            String str = "Content-Type";
            String str2 = "multipart/form-data; boundary=";
            String mimeBoundary;
            StringBuilder stringBuilder;
            if (request.hasHeader(str)) {
                if (request.header(str).contains(HttpConnection.MULTIPART_FORM_DATA) && !request.header(str).contains("boundary")) {
                    mimeBoundary = DataUtil.mimeBoundary();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(mimeBoundary);
                    request.header(str, stringBuilder.toString());
                    return mimeBoundary;
                }
            } else if (HttpConnection.needsMultipart(request)) {
                mimeBoundary = DataUtil.mimeBoundary();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(mimeBoundary);
                request.header(str, stringBuilder.toString());
                return mimeBoundary;
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("application/x-www-form-urlencoded; charset=");
                stringBuilder2.append(request.postDataCharset());
                request.header(str, stringBuilder2.toString());
            }
            return null;
        }

        private static void writePost(org.jsoup.Connection.Request request, OutputStream outputStream, String str) throws IOException {
            Collection<org.jsoup.Connection.KeyVal> data = request.data();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, request.postDataCharset()));
            org.jsoup.Connection.KeyVal keyVal;
            if (str != null) {
                String str2;
                request = data.iterator();
                while (true) {
                    boolean hasNext = request.hasNext();
                    str2 = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
                    if (!hasNext) {
                        break;
                    }
                    keyVal = (org.jsoup.Connection.KeyVal) request.next();
                    bufferedWriter.write(str2);
                    bufferedWriter.write(str);
                    str2 = "\r\n";
                    bufferedWriter.write(str2);
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(HttpConnection.encodeMimeName(keyVal.key()));
                    bufferedWriter.write("\"");
                    String str3 = "\r\n\r\n";
                    if (keyVal.hasInputStream()) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(HttpConnection.encodeMimeName(keyVal.value()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        bufferedWriter.write(keyVal.contentType() != null ? keyVal.contentType() : "application/octet-stream");
                        bufferedWriter.write(str3);
                        bufferedWriter.flush();
                        DataUtil.crossStreams(keyVal.inputStream(), outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write(str3);
                        bufferedWriter.write(keyVal.value());
                    }
                    bufferedWriter.write(str2);
                }
                bufferedWriter.write(str2);
                bufferedWriter.write(str);
                bufferedWriter.write(str2);
            } else if (request.requestBody() != null) {
                bufferedWriter.write(request.requestBody());
            } else {
                outputStream = true;
                for (org.jsoup.Connection.KeyVal keyVal2 : data) {
                    if (outputStream == null) {
                        bufferedWriter.append(Typography.amp);
                    } else {
                        outputStream = null;
                    }
                    bufferedWriter.write(URLEncoder.encode(keyVal2.key(), request.postDataCharset()));
                    bufferedWriter.write(61);
                    bufferedWriter.write(URLEncoder.encode(keyVal2.value(), request.postDataCharset()));
                }
            }
            bufferedWriter.close();
        }

        private static String getRequestCookieString(org.jsoup.Connection.Request request) {
            StringBuilder borrowBuilder = StringUtil.borrowBuilder();
            Object obj = 1;
            for (Entry entry : request.cookies().entrySet()) {
                if (obj == null) {
                    borrowBuilder.append("; ");
                } else {
                    obj = null;
                }
                borrowBuilder.append((String) entry.getKey());
                borrowBuilder.append('=');
                borrowBuilder.append((String) entry.getValue());
            }
            return StringUtil.releaseBuilder(borrowBuilder);
        }

        private static void serialiseRequestUrl(org.jsoup.Connection.Request request) throws IOException {
            Object obj;
            URL url = request.url();
            StringBuilder borrowBuilder = StringUtil.borrowBuilder();
            borrowBuilder.append(url.getProtocol());
            borrowBuilder.append("://");
            borrowBuilder.append(url.getAuthority());
            borrowBuilder.append(url.getPath());
            borrowBuilder.append("?");
            if (url.getQuery() != null) {
                borrowBuilder.append(url.getQuery());
                obj = null;
            } else {
                obj = 1;
            }
            for (org.jsoup.Connection.KeyVal keyVal : request.data()) {
                Validate.isFalse(keyVal.hasInputStream(), "InputStream data not supported in URL query string.");
                if (obj == null) {
                    borrowBuilder.append(Typography.amp);
                } else {
                    obj = null;
                }
                String str = "UTF-8";
                borrowBuilder.append(URLEncoder.encode(keyVal.key(), str));
                borrowBuilder.append('=');
                borrowBuilder.append(URLEncoder.encode(keyVal.value(), str));
            }
            request.url(new URL(StringUtil.releaseBuilder(borrowBuilder)));
            request.data().clear();
        }
    }

    public static Connection connect(String str) {
        Connection httpConnection = new HttpConnection();
        httpConnection.url(str);
        return httpConnection;
    }

    public static Connection connect(URL url) {
        Connection httpConnection = new HttpConnection();
        httpConnection.url(url);
        return httpConnection;
    }

    private static java.lang.String encodeUrl(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.net.URL;	 Catch:{ Exception -> 0x000d }
        r0.<init>(r1);	 Catch:{ Exception -> 0x000d }
        r0 = encodeUrl(r0);	 Catch:{ Exception -> 0x000d }
        r1 = r0.toExternalForm();	 Catch:{ Exception -> 0x000d }
    L_0x000d:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.HttpConnection.encodeUrl(java.lang.String):java.lang.String");
    }

    static java.net.URL encodeUrl(java.net.URL r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3.toExternalForm();	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r1 = " ";	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r2 = "%20";	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r0 = r0.replace(r1, r2);	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r1 = new java.net.URI;	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r1.<init>(r0);	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r0 = new java.net.URL;	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r1 = r1.toASCIIString();	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        r0.<init>(r1);	 Catch:{ URISyntaxException -> 0x001b, URISyntaxException -> 0x001b }
        return r0;
    L_0x001b:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.helper.HttpConnection.encodeUrl(java.net.URL):java.net.URL");
    }

    private static String encodeMimeName(String str) {
        return str == null ? null : str.replace("\"", "%22");
    }

    public Connection url(URL url) {
        this.req.url(url);
        return this;
    }

    public Connection url(String str) {
        Validate.notEmpty(str, "Must supply a valid URL");
        try {
            this.req.url(new URL(encodeUrl(str)));
            return this;
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Malformed URL: ");
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString(), e);
        }
    }

    public Connection proxy(Proxy proxy) {
        this.req.proxy(proxy);
        return this;
    }

    public Connection proxy(String str, int i) {
        this.req.proxy(str, i);
        return this;
    }

    public Connection userAgent(String str) {
        Validate.notNull(str, "User agent must not be null");
        this.req.header("User-Agent", str);
        return this;
    }

    public Connection timeout(int i) {
        this.req.timeout(i);
        return this;
    }

    public Connection maxBodySize(int i) {
        this.req.maxBodySize(i);
        return this;
    }

    public Connection followRedirects(boolean z) {
        this.req.followRedirects(z);
        return this;
    }

    public Connection referrer(String str) {
        Validate.notNull(str, "Referrer must not be null");
        this.req.header(HttpHeaders.REFERER, str);
        return this;
    }

    public Connection method(Method method) {
        this.req.method(method);
        return this;
    }

    public Connection ignoreHttpErrors(boolean z) {
        this.req.ignoreHttpErrors(z);
        return this;
    }

    public Connection ignoreContentType(boolean z) {
        this.req.ignoreContentType(z);
        return this;
    }

    public Connection data(String str, String str2) {
        this.req.data(KeyVal.create(str, str2));
        return this;
    }

    public Connection sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.req.sslSocketFactory(sSLSocketFactory);
        return this;
    }

    public Connection data(String str, String str2, InputStream inputStream) {
        this.req.data(KeyVal.create(str, str2, inputStream));
        return this;
    }

    public Connection data(String str, String str2, InputStream inputStream, String str3) {
        this.req.data(KeyVal.create(str, str2, inputStream).contentType(str3));
        return this;
    }

    public Connection data(Map<String, String> map) {
        Validate.notNull(map, "Data map must not be null");
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            this.req.data(KeyVal.create((String) entry.getKey(), (String) entry.getValue()));
        }
        return this;
    }

    public Connection data(String... strArr) {
        Validate.notNull(strArr, "Data key value pairs must not be null");
        Validate.isTrue(strArr.length % 2 == 0, "Must supply an even number of key value pairs");
        for (int i = 0; i < strArr.length; i += 2) {
            String str = strArr[i];
            String str2 = strArr[i + 1];
            Validate.notEmpty(str, "Data key must not be empty");
            Validate.notNull(str2, "Data value must not be null");
            this.req.data(KeyVal.create(str, str2));
        }
        return this;
    }

    public Connection data(Collection<org.jsoup.Connection.KeyVal> collection) {
        Validate.notNull(collection, "Data collection must not be null");
        for (org.jsoup.Connection.KeyVal data : collection) {
            this.req.data(data);
        }
        return this;
    }

    public org.jsoup.Connection.KeyVal data(String str) {
        Validate.notEmpty(str, "Data key must not be empty");
        for (org.jsoup.Connection.KeyVal keyVal : request().data()) {
            if (keyVal.key().equals(str)) {
                return keyVal;
            }
        }
        return null;
    }

    public Connection requestBody(String str) {
        this.req.requestBody(str);
        return this;
    }

    public Connection header(String str, String str2) {
        this.req.header(str, str2);
        return this;
    }

    public Connection headers(Map<String, String> map) {
        Validate.notNull(map, "Header map must not be null");
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            this.req.header((String) entry.getKey(), (String) entry.getValue());
        }
        return this;
    }

    public Connection cookie(String str, String str2) {
        this.req.cookie(str, str2);
        return this;
    }

    public Connection cookies(Map<String, String> map) {
        Validate.notNull(map, "Cookie map must not be null");
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Entry entry = (Entry) map.next();
            this.req.cookie((String) entry.getKey(), (String) entry.getValue());
        }
        return this;
    }

    public Connection parser(Parser parser) {
        this.req.parser(parser);
        return this;
    }

    public Document get() throws IOException {
        this.req.method(Method.GET);
        execute();
        return this.res.parse();
    }

    public Document post() throws IOException {
        this.req.method(Method.POST);
        execute();
        return this.res.parse();
    }

    public org.jsoup.Connection.Response execute() throws IOException {
        this.res = Response.execute(this.req);
        return this.res;
    }

    public org.jsoup.Connection.Request request() {
        return this.req;
    }

    public Connection request(org.jsoup.Connection.Request request) {
        this.req = request;
        return this;
    }

    public org.jsoup.Connection.Response response() {
        return this.res;
    }

    public Connection response(org.jsoup.Connection.Response response) {
        this.res = response;
        return this;
    }

    public Connection postDataCharset(String str) {
        this.req.postDataCharset(str);
        return this;
    }

    private static boolean needsMultipart(org.jsoup.Connection.Request request) {
        for (org.jsoup.Connection.KeyVal hasInputStream : request.data()) {
            if (hasInputStream.hasInputStream()) {
                return true;
            }
        }
        return null;
    }
}
