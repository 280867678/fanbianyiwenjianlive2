package okhttp3.logging;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;
import org.eclipse.jetty.http.HttpHeaderValues;

public final class HttpLoggingInterceptor implements Interceptor {
    private static final Charset UTF8 = Charset.forName("UTF-8");
    private volatile Level level;
    private final Logger logger;

    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface Logger {
        public static final Logger DEFAULT = new Logger() {
            public void log(String str) {
                Platform.get().log(4, str, null);
            }
        };

        void log(String str);
    }

    public HttpLoggingInterceptor() {
        this(Logger.DEFAULT);
    }

    public HttpLoggingInterceptor(Logger logger) {
        this.level = Level.NONE;
        this.logger = logger;
    }

    public HttpLoggingInterceptor setLevel(Level level) {
        if (level != null) {
            this.level = level;
            return this;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    public Level getLevel() {
        return this.level;
    }

    public Response intercept(Chain chain) throws IOException {
        Throwable th;
        Chain chain2 = chain;
        Level level = this.level;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain2.proceed(request);
        }
        Object obj;
        RequestBody body;
        Connection connection;
        StringBuilder stringBuilder;
        String str;
        String stringBuilder2;
        String str2;
        String str3;
        StringBuilder stringBuilder3;
        String str4;
        Logger logger;
        StringBuilder stringBuilder4;
        Headers headers;
        int size;
        int i;
        String name;
        Object obj2;
        StringBuilder stringBuilder5;
        String str5;
        Buffer buffer;
        Charset charset;
        MediaType contentType;
        Logger logger2;
        StringBuilder stringBuilder6;
        long nanoTime;
        Response proceed;
        ResponseBody body2;
        long contentLength;
        String stringBuilder7;
        String str6;
        long j;
        char c;
        String stringBuilder8;
        Headers headers2;
        int size2;
        int i2;
        Buffer buffer2;
        GzipSource gzipSource;
        Charset charset2;
        MediaType contentType2;
        Logger logger3;
        String str7;
        Object obj3 = 1;
        Object obj4 = level == Level.BODY ? 1 : null;
        if (obj4 == null) {
            if (level != Level.HEADERS) {
                obj = null;
                body = request.body();
                if (body != null) {
                    obj3 = null;
                }
                connection = chain.connection();
                stringBuilder = new StringBuilder();
                stringBuilder.append("--> ");
                stringBuilder.append(request.method());
                stringBuilder.append(' ');
                stringBuilder.append(request.url());
                str = "";
                if (connection == null) {
                    StringBuilder stringBuilder9 = new StringBuilder();
                    stringBuilder9.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    stringBuilder9.append(connection.protocol());
                    stringBuilder2 = stringBuilder9.toString();
                } else {
                    stringBuilder2 = str;
                }
                stringBuilder.append(stringBuilder2);
                stringBuilder2 = stringBuilder.toString();
                str2 = "-byte body)";
                str3 = " (";
                if (obj == null && obj3 != null) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder2);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(body.contentLength());
                    stringBuilder3.append(str2);
                    stringBuilder2 = stringBuilder3.toString();
                }
                r1.logger.log(stringBuilder2);
                stringBuilder2 = "-byte body omitted)";
                str4 = ": ";
                if (obj == null) {
                    if (obj3 != null) {
                        if (body.contentType() != null) {
                            logger = r1.logger;
                            stringBuilder4 = new StringBuilder();
                            stringBuilder4.append("Content-Type: ");
                            stringBuilder4.append(body.contentType());
                            logger.log(stringBuilder4.toString());
                        }
                        if (body.contentLength() != -1) {
                            logger = r1.logger;
                            stringBuilder4 = new StringBuilder();
                            stringBuilder4.append("Content-Length: ");
                            stringBuilder4.append(body.contentLength());
                            logger.log(stringBuilder4.toString());
                        }
                    }
                    headers = request.headers();
                    size = headers.size();
                    i = 0;
                    while (i < size) {
                        name = headers.name(i);
                        int i3 = size;
                        if (!"Content-Type".equalsIgnoreCase(name) || "Content-Length".equalsIgnoreCase(name)) {
                            obj2 = obj;
                        } else {
                            Logger logger4 = r1.logger;
                            obj2 = obj;
                            stringBuilder5 = new StringBuilder();
                            stringBuilder5.append(name);
                            stringBuilder5.append(str4);
                            stringBuilder5.append(headers.value(i));
                            logger4.log(stringBuilder5.toString());
                        }
                        i++;
                        size = i3;
                        obj = obj2;
                    }
                    obj2 = obj;
                    str5 = "--> END ";
                    if (obj4 != null) {
                        if (obj3 == null) {
                            if (bodyHasUnknownEncoding(request.headers())) {
                                buffer = new Buffer();
                                body.writeTo(buffer);
                                charset = UTF8;
                                contentType = body.contentType();
                                if (contentType != null) {
                                    charset = contentType.charset(UTF8);
                                }
                                r1.logger.log(str);
                                if (isPlaintext(buffer)) {
                                    logger2 = r1.logger;
                                    stringBuilder6 = new StringBuilder();
                                    stringBuilder6.append(str5);
                                    stringBuilder6.append(request.method());
                                    stringBuilder6.append(" (binary ");
                                    stringBuilder6.append(body.contentLength());
                                    stringBuilder6.append(stringBuilder2);
                                    logger2.log(stringBuilder6.toString());
                                } else {
                                    r1.logger.log(buffer.readString(charset));
                                    logger2 = r1.logger;
                                    stringBuilder6 = new StringBuilder();
                                    stringBuilder6.append(str5);
                                    stringBuilder6.append(request.method());
                                    stringBuilder6.append(str3);
                                    stringBuilder6.append(body.contentLength());
                                    stringBuilder6.append(str2);
                                    logger2.log(stringBuilder6.toString());
                                }
                            } else {
                                logger2 = r1.logger;
                                stringBuilder6 = new StringBuilder();
                                stringBuilder6.append(str5);
                                stringBuilder6.append(request.method());
                                stringBuilder6.append(" (encoded body omitted)");
                                logger2.log(stringBuilder6.toString());
                            }
                        }
                    }
                    logger2 = r1.logger;
                    stringBuilder6 = new StringBuilder();
                    stringBuilder6.append(str5);
                    stringBuilder6.append(request.method());
                    logger2.log(stringBuilder6.toString());
                } else {
                    obj2 = obj;
                }
                nanoTime = System.nanoTime();
                proceed = chain2.proceed(request);
                long toMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
                body2 = proceed.body();
                contentLength = body2.contentLength();
                if (contentLength == -1) {
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(contentLength);
                    stringBuilder4.append("-byte");
                    stringBuilder7 = stringBuilder4.toString();
                } else {
                    stringBuilder7 = "unknown-length";
                }
                Logger logger5 = r1.logger;
                StringBuilder stringBuilder10 = new StringBuilder();
                str6 = str2;
                stringBuilder10.append("<-- ");
                stringBuilder10.append(proceed.code());
                if (proceed.message().isEmpty()) {
                    stringBuilder = new StringBuilder();
                    j = contentLength;
                    c = ' ';
                    stringBuilder.append(' ');
                    stringBuilder.append(proceed.message());
                    stringBuilder8 = stringBuilder.toString();
                } else {
                    j = contentLength;
                    stringBuilder8 = str;
                    c = ' ';
                }
                stringBuilder10.append(stringBuilder8);
                stringBuilder10.append(c);
                stringBuilder10.append(proceed.request().url());
                stringBuilder10.append(str3);
                stringBuilder10.append(toMillis);
                stringBuilder10.append("ms");
                if (obj2 != null) {
                    stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(", ");
                    stringBuilder5.append(stringBuilder7);
                    stringBuilder5.append(" body");
                    str5 = stringBuilder5.toString();
                } else {
                    str5 = str;
                }
                stringBuilder10.append(str5);
                stringBuilder10.append(')');
                logger5.log(stringBuilder10.toString());
                if (obj2 != null) {
                    headers2 = proceed.headers();
                    size2 = headers2.size();
                    for (i2 = 0; i2 < size2; i2++) {
                        Logger logger6 = r1.logger;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(headers2.name(i2));
                        stringBuilder.append(str4);
                        stringBuilder.append(headers2.value(i2));
                        logger6.log(stringBuilder.toString());
                    }
                    if (obj4 != null) {
                        if (!HttpHeaders.hasBody(proceed)) {
                            if (bodyHasUnknownEncoding(proceed.headers())) {
                                BufferedSource source = body2.source();
                                source.request(Long.MAX_VALUE);
                                buffer2 = source.buffer();
                                GzipSource gzipSource2 = null;
                                if (HttpHeaderValues.GZIP.equalsIgnoreCase(headers2.get("Content-Encoding"))) {
                                    obj = null;
                                } else {
                                    obj = Long.valueOf(buffer2.size());
                                    try {
                                        gzipSource = new GzipSource(buffer2.clone());
                                        try {
                                            buffer2 = new Buffer();
                                            buffer2.writeAll(gzipSource);
                                            gzipSource.close();
                                        } catch (Throwable th2) {
                                            th = th2;
                                            gzipSource2 = gzipSource;
                                            if (gzipSource2 != null) {
                                                gzipSource2.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (gzipSource2 != null) {
                                            gzipSource2.close();
                                        }
                                        throw th;
                                    }
                                }
                                charset2 = UTF8;
                                contentType2 = body2.contentType();
                                if (contentType2 != null) {
                                    charset2 = contentType2.charset(UTF8);
                                }
                                if (isPlaintext(buffer2)) {
                                    r1.logger.log(str);
                                    logger3 = r1.logger;
                                    StringBuilder stringBuilder11 = new StringBuilder();
                                    stringBuilder11.append("<-- END HTTP (binary ");
                                    stringBuilder11.append(buffer2.size());
                                    stringBuilder11.append(stringBuilder2);
                                    logger3.log(stringBuilder11.toString());
                                    return proceed;
                                }
                                if (j != 0) {
                                    r1.logger.log(str);
                                    r1.logger.log(buffer2.clone().readString(charset2));
                                }
                                str7 = "<-- END HTTP (";
                                if (obj == null) {
                                    logger2 = r1.logger;
                                    stringBuilder6 = new StringBuilder();
                                    stringBuilder6.append(str7);
                                    stringBuilder6.append(buffer2.size());
                                    stringBuilder6.append("-byte, ");
                                    stringBuilder6.append(obj);
                                    stringBuilder6.append("-gzipped-byte body)");
                                    logger2.log(stringBuilder6.toString());
                                } else {
                                    logger3 = r1.logger;
                                    StringBuilder stringBuilder12 = new StringBuilder();
                                    stringBuilder12.append(str7);
                                    stringBuilder12.append(buffer2.size());
                                    stringBuilder12.append(str6);
                                    logger3.log(stringBuilder12.toString());
                                }
                            } else {
                                r1.logger.log("<-- END HTTP (encoded body omitted)");
                            }
                        }
                    }
                    r1.logger.log("<-- END HTTP");
                }
                return proceed;
            }
        }
        obj = 1;
        body = request.body();
        if (body != null) {
            obj3 = null;
        }
        connection = chain.connection();
        stringBuilder = new StringBuilder();
        stringBuilder.append("--> ");
        stringBuilder.append(request.method());
        stringBuilder.append(' ');
        stringBuilder.append(request.url());
        str = "";
        if (connection == null) {
            stringBuilder2 = str;
        } else {
            StringBuilder stringBuilder92 = new StringBuilder();
            stringBuilder92.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder92.append(connection.protocol());
            stringBuilder2 = stringBuilder92.toString();
        }
        stringBuilder.append(stringBuilder2);
        stringBuilder2 = stringBuilder.toString();
        str2 = "-byte body)";
        str3 = " (";
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append(str3);
        stringBuilder3.append(body.contentLength());
        stringBuilder3.append(str2);
        stringBuilder2 = stringBuilder3.toString();
        r1.logger.log(stringBuilder2);
        stringBuilder2 = "-byte body omitted)";
        str4 = ": ";
        if (obj == null) {
            obj2 = obj;
        } else {
            if (obj3 != null) {
                if (body.contentType() != null) {
                    logger = r1.logger;
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Content-Type: ");
                    stringBuilder4.append(body.contentType());
                    logger.log(stringBuilder4.toString());
                }
                if (body.contentLength() != -1) {
                    logger = r1.logger;
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Content-Length: ");
                    stringBuilder4.append(body.contentLength());
                    logger.log(stringBuilder4.toString());
                }
            }
            headers = request.headers();
            size = headers.size();
            i = 0;
            while (i < size) {
                name = headers.name(i);
                int i32 = size;
                if ("Content-Type".equalsIgnoreCase(name)) {
                }
                obj2 = obj;
                i++;
                size = i32;
                obj = obj2;
            }
            obj2 = obj;
            str5 = "--> END ";
            if (obj4 != null) {
                if (obj3 == null) {
                    if (bodyHasUnknownEncoding(request.headers())) {
                        buffer = new Buffer();
                        body.writeTo(buffer);
                        charset = UTF8;
                        contentType = body.contentType();
                        if (contentType != null) {
                            charset = contentType.charset(UTF8);
                        }
                        r1.logger.log(str);
                        if (isPlaintext(buffer)) {
                            logger2 = r1.logger;
                            stringBuilder6 = new StringBuilder();
                            stringBuilder6.append(str5);
                            stringBuilder6.append(request.method());
                            stringBuilder6.append(" (binary ");
                            stringBuilder6.append(body.contentLength());
                            stringBuilder6.append(stringBuilder2);
                            logger2.log(stringBuilder6.toString());
                        } else {
                            r1.logger.log(buffer.readString(charset));
                            logger2 = r1.logger;
                            stringBuilder6 = new StringBuilder();
                            stringBuilder6.append(str5);
                            stringBuilder6.append(request.method());
                            stringBuilder6.append(str3);
                            stringBuilder6.append(body.contentLength());
                            stringBuilder6.append(str2);
                            logger2.log(stringBuilder6.toString());
                        }
                    } else {
                        logger2 = r1.logger;
                        stringBuilder6 = new StringBuilder();
                        stringBuilder6.append(str5);
                        stringBuilder6.append(request.method());
                        stringBuilder6.append(" (encoded body omitted)");
                        logger2.log(stringBuilder6.toString());
                    }
                }
            }
            logger2 = r1.logger;
            stringBuilder6 = new StringBuilder();
            stringBuilder6.append(str5);
            stringBuilder6.append(request.method());
            logger2.log(stringBuilder6.toString());
        }
        nanoTime = System.nanoTime();
        try {
            proceed = chain2.proceed(request);
            long toMillis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            body2 = proceed.body();
            contentLength = body2.contentLength();
            if (contentLength == -1) {
                stringBuilder7 = "unknown-length";
            } else {
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append(contentLength);
                stringBuilder4.append("-byte");
                stringBuilder7 = stringBuilder4.toString();
            }
            Logger logger52 = r1.logger;
            StringBuilder stringBuilder102 = new StringBuilder();
            str6 = str2;
            stringBuilder102.append("<-- ");
            stringBuilder102.append(proceed.code());
            if (proceed.message().isEmpty()) {
                stringBuilder = new StringBuilder();
                j = contentLength;
                c = ' ';
                stringBuilder.append(' ');
                stringBuilder.append(proceed.message());
                stringBuilder8 = stringBuilder.toString();
            } else {
                j = contentLength;
                stringBuilder8 = str;
                c = ' ';
            }
            stringBuilder102.append(stringBuilder8);
            stringBuilder102.append(c);
            stringBuilder102.append(proceed.request().url());
            stringBuilder102.append(str3);
            stringBuilder102.append(toMillis2);
            stringBuilder102.append("ms");
            if (obj2 != null) {
                str5 = str;
            } else {
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append(", ");
                stringBuilder5.append(stringBuilder7);
                stringBuilder5.append(" body");
                str5 = stringBuilder5.toString();
            }
            stringBuilder102.append(str5);
            stringBuilder102.append(')');
            logger52.log(stringBuilder102.toString());
            if (obj2 != null) {
                headers2 = proceed.headers();
                size2 = headers2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    Logger logger62 = r1.logger;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(headers2.name(i2));
                    stringBuilder.append(str4);
                    stringBuilder.append(headers2.value(i2));
                    logger62.log(stringBuilder.toString());
                }
                if (obj4 != null) {
                    if (!HttpHeaders.hasBody(proceed)) {
                        if (bodyHasUnknownEncoding(proceed.headers())) {
                            BufferedSource source2 = body2.source();
                            source2.request(Long.MAX_VALUE);
                            buffer2 = source2.buffer();
                            GzipSource gzipSource22 = null;
                            if (HttpHeaderValues.GZIP.equalsIgnoreCase(headers2.get("Content-Encoding"))) {
                                obj = null;
                            } else {
                                obj = Long.valueOf(buffer2.size());
                                gzipSource = new GzipSource(buffer2.clone());
                                buffer2 = new Buffer();
                                buffer2.writeAll(gzipSource);
                                gzipSource.close();
                            }
                            charset2 = UTF8;
                            contentType2 = body2.contentType();
                            if (contentType2 != null) {
                                charset2 = contentType2.charset(UTF8);
                            }
                            if (isPlaintext(buffer2)) {
                                if (j != 0) {
                                    r1.logger.log(str);
                                    r1.logger.log(buffer2.clone().readString(charset2));
                                }
                                str7 = "<-- END HTTP (";
                                if (obj == null) {
                                    logger3 = r1.logger;
                                    StringBuilder stringBuilder122 = new StringBuilder();
                                    stringBuilder122.append(str7);
                                    stringBuilder122.append(buffer2.size());
                                    stringBuilder122.append(str6);
                                    logger3.log(stringBuilder122.toString());
                                } else {
                                    logger2 = r1.logger;
                                    stringBuilder6 = new StringBuilder();
                                    stringBuilder6.append(str7);
                                    stringBuilder6.append(buffer2.size());
                                    stringBuilder6.append("-byte, ");
                                    stringBuilder6.append(obj);
                                    stringBuilder6.append("-gzipped-byte body)");
                                    logger2.log(stringBuilder6.toString());
                                }
                            } else {
                                r1.logger.log(str);
                                logger3 = r1.logger;
                                StringBuilder stringBuilder112 = new StringBuilder();
                                stringBuilder112.append("<-- END HTTP (binary ");
                                stringBuilder112.append(buffer2.size());
                                stringBuilder112.append(stringBuilder2);
                                logger3.log(stringBuilder112.toString());
                                return proceed;
                            }
                        }
                        r1.logger.log("<-- END HTTP (encoded body omitted)");
                    }
                }
                r1.logger.log("<-- END HTTP");
            }
            return proceed;
        } catch (Exception e) {
            Exception exception = e;
            Logger logger7 = r1.logger;
            StringBuilder stringBuilder13 = new StringBuilder();
            stringBuilder13.append("<-- HTTP FAILED: ");
            stringBuilder13.append(exception);
            logger7.log(stringBuilder13.toString());
            throw exception;
        }
    }

    static boolean isPlaintext(okio.Buffer r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r7 = new okio.Buffer;	 Catch:{ EOFException -> 0x0040 }
        r7.<init>();	 Catch:{ EOFException -> 0x0040 }
        r1 = r8.size();	 Catch:{ EOFException -> 0x0040 }
        r3 = 64;	 Catch:{ EOFException -> 0x0040 }
        r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ EOFException -> 0x0040 }
        if (r5 >= 0) goto L_0x0016;	 Catch:{ EOFException -> 0x0040 }
    L_0x0010:
        r1 = r8.size();	 Catch:{ EOFException -> 0x0040 }
        r5 = r1;	 Catch:{ EOFException -> 0x0040 }
        goto L_0x0017;	 Catch:{ EOFException -> 0x0040 }
    L_0x0016:
        r5 = r3;	 Catch:{ EOFException -> 0x0040 }
    L_0x0017:
        r3 = 0;	 Catch:{ EOFException -> 0x0040 }
        r1 = r8;	 Catch:{ EOFException -> 0x0040 }
        r2 = r7;	 Catch:{ EOFException -> 0x0040 }
        r1.copyTo(r2, r3, r5);	 Catch:{ EOFException -> 0x0040 }
        r8 = 0;	 Catch:{ EOFException -> 0x0040 }
    L_0x001f:
        r1 = 16;	 Catch:{ EOFException -> 0x0040 }
        if (r8 >= r1) goto L_0x003e;	 Catch:{ EOFException -> 0x0040 }
    L_0x0023:
        r1 = r7.exhausted();	 Catch:{ EOFException -> 0x0040 }
        if (r1 == 0) goto L_0x002a;	 Catch:{ EOFException -> 0x0040 }
    L_0x0029:
        goto L_0x003e;	 Catch:{ EOFException -> 0x0040 }
    L_0x002a:
        r1 = r7.readUtf8CodePoint();	 Catch:{ EOFException -> 0x0040 }
        r2 = java.lang.Character.isISOControl(r1);	 Catch:{ EOFException -> 0x0040 }
        if (r2 == 0) goto L_0x003b;	 Catch:{ EOFException -> 0x0040 }
    L_0x0034:
        r1 = java.lang.Character.isWhitespace(r1);	 Catch:{ EOFException -> 0x0040 }
        if (r1 != 0) goto L_0x003b;
    L_0x003a:
        return r0;
    L_0x003b:
        r8 = r8 + 1;
        goto L_0x001f;
    L_0x003e:
        r8 = 1;
        return r8;
    L_0x0040:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.logging.HttpLoggingInterceptor.isPlaintext(okio.Buffer):boolean");
    }

    private boolean bodyHasUnknownEncoding(Headers headers) {
        headers = headers.get("Content-Encoding");
        return (headers == null || headers.equalsIgnoreCase("identity") || headers.equalsIgnoreCase(HttpHeaderValues.GZIP) != null) ? null : true;
    }
}
