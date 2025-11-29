package com.lzy.okgo.exception;

import com.lzy.okgo.model.Response;
import com.lzy.okgo.p262f.HttpUtils;

/* loaded from: classes2.dex */
public class HttpException extends RuntimeException {
    private static final long serialVersionUID = 8773734741709178425L;

    /* renamed from: a */
    private transient Response<?> f26169a;
    private int code;
    private String message;

    public HttpException(String str) {
        super(str);
    }

    public HttpException(Response<?> bVar) {
        super(m10212a(bVar));
        this.code = bVar.m10113a();
        this.message = bVar.m10105b();
        this.f26169a = bVar;
    }

    /* renamed from: a */
    private static String m10212a(Response<?> bVar) {
        HttpUtils.m10208a(bVar, "response == null");
        return "HTTP " + bVar.m10113a() + " " + bVar.m10105b();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public Response<?> response() {
        return this.f26169a;
    }

    public static HttpException NET_ERROR() {
        return new HttpException("network error! http response code is 404 or 5xx!");
    }

    public static HttpException COMMON(String str) {
        return new HttpException(str);
    }
}
