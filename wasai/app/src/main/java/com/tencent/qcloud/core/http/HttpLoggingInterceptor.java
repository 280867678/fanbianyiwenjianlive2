package com.tencent.qcloud.core.http;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.concurrent.TimeUnit;
import p054c.Connection;
import p054c.Headers;
import p054c.Interceptor;
import p054c.MediaType;
import p054c.Protocol;
import p054c.Request;
import p054c.RequestBody;
import p054c.Response;
import p054c.ResponseBody;
import p054c.p055a.p058c.HttpHeaders;
import p054c.p055a.p062g.Platform;
import p462d.Buffer;
import p462d.BufferedSource;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class HttpLoggingInterceptor implements Interceptor {
    private static final Charset UTF8 = Charset.forName("UTF-8");
    private volatile Level level;
    private final Logger logger;

    /* loaded from: classes.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* loaded from: classes.dex */
    public interface Logger {
        public static final Logger DEFAULT = new Logger() { // from class: com.tencent.qcloud.core.http.HttpLoggingInterceptor.Logger.1
            @Override // com.tencent.qcloud.core.http.HttpLoggingInterceptor.Logger
            public void log(String str) {
                Platform.m21225b().mo21233a(4, str, (Throwable) null);
            }
        };

        void log(String str);
    }

    private boolean isContentLengthTooLarge(long j) {
        return j > ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLSX;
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

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        Headers f;
        Level level = this.level;
        Request a = aVar.mo20973a();
        if (level == Level.NONE) {
            return aVar.mo20972a(a);
        }
        boolean z = level == Level.BODY;
        boolean z2 = z || level == Level.HEADERS;
        RequestBody d = a.m21192d();
        boolean z3 = d != null;
        Connection b = aVar.mo20971b();
        String str = "--> " + a.m21194b() + ' ' + a.m21196a() + ' ' + (b != null ? b.mo21102b() : Protocol.HTTP_1_1);
        if (!z2 && z3) {
            str = str + " (" + d.contentLength() + "-byte body)";
        }
        this.logger.log(str);
        if (z2) {
            if (z3) {
                if (d.contentType() != null) {
                    this.logger.log("Content-Type: " + d.contentType());
                }
                if (d.contentLength() != -1) {
                    this.logger.log("Content-Length: " + d.contentLength());
                }
            }
            Headers c = a.m21193c();
            int a2 = c.m21048a();
            for (int i = 0; i < a2; i++) {
                String a3 = c.m21047a(i);
                if (!HttpConstants.Header.CONTENT_TYPE.equalsIgnoreCase(a3) && !HttpConstants.Header.CONTENT_LENGTH.equalsIgnoreCase(a3)) {
                    this.logger.log(a3 + ": " + c.m21042b(i));
                }
            }
            if (!z || !z3 || isContentLengthTooLarge(d.contentLength())) {
                this.logger.log("--> END " + a.m21194b());
            } else if (bodyEncoded(a.m21193c())) {
                this.logger.log("--> END " + a.m21194b() + " (encoded body omitted)");
            } else {
                try {
                    Buffer cVar = new Buffer();
                    d.writeTo(cVar);
                    Charset charset = UTF8;
                    MediaType contentType = d.contentType();
                    if (contentType != null) {
                        charset = contentType.m20968a(UTF8);
                    }
                    this.logger.log("");
                    if (isPlaintext(cVar)) {
                        this.logger.log(cVar.mo226a(charset));
                        this.logger.log("--> END " + a.m21194b() + " (" + d.contentLength() + "-byte body)");
                    } else {
                        this.logger.log("--> END " + a.m21194b() + " (binary " + d.contentLength() + "-byte body omitted)");
                    }
                } catch (Exception unused) {
                    this.logger.log("--> END " + a.m21194b());
                }
            }
        }
        long nanoTime = System.nanoTime();
        try {
            Response a4 = aVar.mo20972a(a);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            ResponseBody g = a4.m21167g();
            boolean z4 = g != null;
            long b2 = z4 ? g.mo21139b() : 0L;
            String str2 = b2 != -1 ? b2 + "-byte" : "unknown-length";
            Logger logger = this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append("<-- ");
            sb.append(a4.m21172b());
            sb.append(' ');
            sb.append(a4.m21170d());
            sb.append(' ');
            sb.append(a4.m21175a().m21196a());
            sb.append(" (");
            sb.append(millis);
            sb.append("ms");
            sb.append(!z2 ? ", " + str2 + " body" : "");
            sb.append(')');
            logger.log(sb.toString());
            if (z2) {
                int a5 = a4.m21168f().m21048a();
                for (int i2 = 0; i2 < a5; i2++) {
                    this.logger.log(f.m21047a(i2) + ": " + f.m21042b(i2));
                }
                if (!z || !HttpHeaders.m21446b(a4) || !z4 || isContentLengthTooLarge(b2)) {
                    this.logger.log("<-- END HTTP");
                } else if (bodyEncoded(a4.m21168f())) {
                    this.logger.log("<-- END HTTP (encoded body omitted)");
                } else {
                    try {
                        BufferedSource d2 = g.mo21138d();
                        d2.mo223b(Long.MAX_VALUE);
                        Buffer b3 = d2.mo224b();
                        Charset charset2 = UTF8;
                        MediaType a6 = g.mo21140a();
                        if (a6 != null) {
                            try {
                                charset2 = a6.m20968a(UTF8);
                            } catch (UnsupportedCharsetException unused2) {
                                this.logger.log("");
                                this.logger.log("Couldn't decode the response body; charset is likely malformed.");
                                this.logger.log("<-- END HTTP");
                                return a4;
                            }
                        }
                        if (!isPlaintext(b3)) {
                            this.logger.log("");
                            this.logger.log("<-- END HTTP (binary " + b3.m312a() + "-byte body omitted)");
                            return a4;
                        }
                        if (b2 != 0) {
                            this.logger.log("");
                            this.logger.log(b3.clone().mo226a(charset2));
                        }
                        this.logger.log("<-- END HTTP (" + b3.m312a() + "-byte body)");
                    } catch (Exception unused3) {
                        this.logger.log("<-- END HTTP");
                    }
                }
            }
            return a4;
        } catch (Exception e) {
            this.logger.log("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    static boolean isPlaintext(Buffer cVar) {
        try {
            Buffer cVar2 = new Buffer();
            cVar.m307a(cVar2, 0L, cVar.m312a() < 64 ? cVar.m312a() : 64L);
            for (int i = 0; i < 16; i++) {
                if (cVar2.mo221d()) {
                    return true;
                }
                int r = cVar2.m281r();
                if (Character.isISOControl(r) && !Character.isWhitespace(r)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    private boolean bodyEncoded(Headers sVar) {
        String a = sVar.m21046a(COSRequestHeaderKey.CONTENT_ENCODING);
        return a != null && !a.equalsIgnoreCase("identity");
    }
}
