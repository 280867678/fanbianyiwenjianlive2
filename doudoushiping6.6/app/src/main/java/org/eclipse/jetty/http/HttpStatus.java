package org.eclipse.jetty.http;

import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class HttpStatus {

    /* renamed from: A */
    public static final int f63233A = 407;

    /* renamed from: B */
    public static final int f63234B = 408;

    /* renamed from: C */
    public static final int f63235C = 409;

    /* renamed from: D */
    public static final int f63236D = 410;

    /* renamed from: E */
    public static final int f63237E = 411;

    /* renamed from: F */
    public static final int f63238F = 412;

    /* renamed from: G */
    public static final int f63239G = 413;

    /* renamed from: H */
    public static final int f63240H = 414;

    /* renamed from: I */
    public static final int f63241I = 415;

    /* renamed from: J */
    public static final int f63242J = 416;

    /* renamed from: K */
    public static final int f63243K = 417;

    /* renamed from: L */
    public static final int f63244L = 422;

    /* renamed from: M */
    public static final int f63245M = 423;

    /* renamed from: N */
    public static final int f63246N = 424;

    /* renamed from: O */
    public static final int f63247O = 500;

    /* renamed from: P */
    public static final int f63248P = 501;

    /* renamed from: Q */
    public static final int f63249Q = 502;

    /* renamed from: R */
    public static final int f63250R = 503;

    /* renamed from: S */
    public static final int f63251S = 504;

    /* renamed from: T */
    public static final int f63252T = 505;

    /* renamed from: U */
    public static final int f63253U = 507;

    /* renamed from: V */
    public static final int f63254V = 507;

    /* renamed from: W */
    private static final Code[] f63255W = new Code[TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB];

    /* renamed from: a */
    public static final int f63256a = 100;

    /* renamed from: b */
    public static final int f63257b = 101;

    /* renamed from: c */
    public static final int f63258c = 102;

    /* renamed from: d */
    public static final int f63259d = 200;

    /* renamed from: e */
    public static final int f63260e = 201;

    /* renamed from: f */
    public static final int f63261f = 202;

    /* renamed from: g */
    public static final int f63262g = 203;

    /* renamed from: h */
    public static final int f63263h = 204;

    /* renamed from: i */
    public static final int f63264i = 205;

    /* renamed from: j */
    public static final int f63265j = 206;

    /* renamed from: k */
    public static final int f63266k = 207;

    /* renamed from: l */
    public static final int f63267l = 300;

    /* renamed from: m */
    public static final int f63268m = 301;

    /* renamed from: n */
    public static final int f63269n = 302;

    /* renamed from: o */
    public static final int f63270o = 302;

    /* renamed from: p */
    public static final int f63271p = 303;

    /* renamed from: q */
    public static final int f63272q = 304;

    /* renamed from: r */
    public static final int f63273r = 305;

    /* renamed from: s */
    public static final int f63274s = 307;

    /* renamed from: t */
    public static final int f63275t = 400;

    /* renamed from: u */
    public static final int f63276u = 401;

    /* renamed from: v */
    public static final int f63277v = 402;

    /* renamed from: w */
    public static final int f63278w = 403;

    /* renamed from: x */
    public static final int f63279x = 404;

    /* renamed from: y */
    public static final int f63280y = 405;

    /* renamed from: z */
    public static final int f63281z = 406;

    /* renamed from: c */
    public static boolean m5810c(int i) {
        return 100 <= i && i <= 199;
    }

    /* renamed from: d */
    public static boolean m5809d(int i) {
        return 200 <= i && i <= 299;
    }

    /* renamed from: e */
    public static boolean m5808e(int i) {
        return 300 <= i && i <= 399;
    }

    /* renamed from: f */
    public static boolean m5807f(int i) {
        return 400 <= i && i <= 499;
    }

    /* renamed from: g */
    public static boolean m5806g(int i) {
        return 500 <= i && i <= 599;
    }

    static {
        Code[] values;
        for (Code code : Code.values()) {
            f63255W[code._code] = code;
        }
    }

    /* loaded from: classes.dex */
    public enum Code {
        CONTINUE(100, "Continue"),
        SWITCHING_PROTOCOLS(101, "Switching Protocols"),
        PROCESSING(102, "Processing"),
        OK(200, "OK"),
        CREATED(201, "Created"),
        ACCEPTED(202, "Accepted"),
        NON_AUTHORITATIVE_INFORMATION(203, "Non Authoritative Information"),
        NO_CONTENT(204, "No Content"),
        RESET_CONTENT(205, "Reset Content"),
        PARTIAL_CONTENT(206, "Partial Content"),
        MULTI_STATUS(207, "Multi-Status"),
        MULTIPLE_CHOICES(300, "Multiple Choices"),
        MOVED_PERMANENTLY(301, "Moved Permanently"),
        MOVED_TEMPORARILY(302, "Moved Temporarily"),
        FOUND(302, "Found"),
        SEE_OTHER(303, "See Other"),
        NOT_MODIFIED(304, "Not Modified"),
        USE_PROXY(305, "Use Proxy"),
        TEMPORARY_REDIRECT(307, "Temporary Redirect"),
        BAD_REQUEST(400, "Bad Request"),
        UNAUTHORIZED(401, "Unauthorized"),
        PAYMENT_REQUIRED(402, "Payment Required"),
        FORBIDDEN(403, "Forbidden"),
        NOT_FOUND(404, "Not Found"),
        METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
        NOT_ACCEPTABLE(406, "Not Acceptable"),
        PROXY_AUTHENTICATION_REQUIRED(407, "Proxy Authentication Required"),
        REQUEST_TIMEOUT(408, "Request Timeout"),
        CONFLICT(409, "Conflict"),
        GONE(410, "Gone"),
        LENGTH_REQUIRED(411, "Length Required"),
        PRECONDITION_FAILED(412, "Precondition Failed"),
        REQUEST_ENTITY_TOO_LARGE(413, "Request Entity Too Large"),
        REQUEST_URI_TOO_LONG(414, "Request-URI Too Long"),
        UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
        REQUESTED_RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
        EXPECTATION_FAILED(417, "Expectation Failed"),
        UNPROCESSABLE_ENTITY(HttpStatus.f63244L, "Unprocessable Entity"),
        LOCKED(HttpStatus.f63245M, "Locked"),
        FAILED_DEPENDENCY(HttpStatus.f63246N, "Failed Dependency"),
        INTERNAL_SERVER_ERROR(500, "Server Error"),
        NOT_IMPLEMENTED(501, "Not Implemented"),
        BAD_GATEWAY(502, "Bad Gateway"),
        SERVICE_UNAVAILABLE(503, "Service Unavailable"),
        GATEWAY_TIMEOUT(504, "Gateway Timeout"),
        HTTP_VERSION_NOT_SUPPORTED(505, "HTTP Version Not Supported"),
        INSUFFICIENT_STORAGE(507, "Insufficient Storage");
        
        private final int _code;
        private final String _message;

        Code(int i, String str) {
            this._code = i;
            this._message = str;
        }

        public int getCode() {
            return this._code;
        }

        public String getMessage() {
            return this._message;
        }

        public boolean equals(int i) {
            return this._code == i;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format("[%03d %s]", Integer.valueOf(this._code), getMessage());
        }

        public boolean isInformational() {
            return HttpStatus.m5810c(this._code);
        }

        public boolean isSuccess() {
            return HttpStatus.m5809d(this._code);
        }

        public boolean isRedirection() {
            return HttpStatus.m5808e(this._code);
        }

        public boolean isClientError() {
            return HttpStatus.m5807f(this._code);
        }

        public boolean isServerError() {
            return HttpStatus.m5806g(this._code);
        }
    }

    /* renamed from: a */
    public static Code m5812a(int i) {
        if (i <= 507) {
            return f63255W[i];
        }
        return null;
    }

    /* renamed from: b */
    public static String m5811b(int i) {
        Code a = m5812a(i);
        if (a != null) {
            return a.getMessage();
        }
        return Integer.toString(i);
    }
}
