package com.one.cucumber.retrofit;

import android.net.ParseException;
import com.google.gson.JsonParseException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONException;
import retrofit2.HttpException;

/* loaded from: classes4.dex */
public class RetrofitException {

    /* renamed from: a */
    private static final int f30908a = 401;

    /* renamed from: b */
    private static final int f30909b = 403;

    /* renamed from: c */
    private static final int f30910c = 404;

    /* renamed from: d */
    private static final int f30911d = 408;

    /* renamed from: e */
    private static final int f30912e = 500;

    /* renamed from: f */
    private static final int f30913f = 502;

    /* renamed from: g */
    private static final int f30914g = 503;

    /* renamed from: h */
    private static final int f30915h = 504;

    /* renamed from: a */
    public static ResponseThrowable m40520a(Throwable th) {
        if (th instanceof HttpException) {
            ResponseThrowable responseThrowable = new ResponseThrowable(th, 1003);
            ((HttpException) th).code();
            responseThrowable.message = "网络错误";
            return responseThrowable;
        } else if (th instanceof ServerException) {
            ServerException serverException = (ServerException) th;
            ResponseThrowable responseThrowable2 = new ResponseThrowable(serverException, serverException.code);
            responseThrowable2.message = serverException.getMessage();
            return responseThrowable2;
        } else if ((th instanceof JsonParseException) || (th instanceof JSONException) || (th instanceof ParseException)) {
            ResponseThrowable responseThrowable3 = new ResponseThrowable(th, 1001);
            responseThrowable3.message = "解析错误";
            return responseThrowable3;
        } else if ((th instanceof ConnectException) || (th instanceof SocketTimeoutException) || (th instanceof UnknownHostException)) {
            ResponseThrowable responseThrowable4 = new ResponseThrowable(th, 1002);
            responseThrowable4.message = "连接失败";
            return responseThrowable4;
        } else if (th instanceof SSLHandshakeException) {
            ResponseThrowable responseThrowable5 = new ResponseThrowable(th, 1005);
            responseThrowable5.message = "证书验证失败";
            return responseThrowable5;
        } else {
            ResponseThrowable responseThrowable6 = new ResponseThrowable(th, 1000);
            responseThrowable6.message = "未知错误";
            return responseThrowable6;
        }
    }

    /* renamed from: com.one.cucumber.retrofit.RetrofitException$a */
    /* loaded from: classes4.dex */
    class C9297a {

        /* renamed from: a */
        public static final int f30916a = 1000;

        /* renamed from: b */
        public static final int f30917b = 1001;

        /* renamed from: c */
        public static final int f30918c = 1002;

        /* renamed from: d */
        public static final int f30919d = 1003;

        /* renamed from: e */
        public static final int f30920e = 1005;

        C9297a() {
        }
    }

    /* loaded from: classes4.dex */
    public static class ResponseThrowable extends Exception {
        public int code;
        public String message;

        public ResponseThrowable(Throwable th, int i) {
            super(th);
            this.code = i;
        }
    }
}
