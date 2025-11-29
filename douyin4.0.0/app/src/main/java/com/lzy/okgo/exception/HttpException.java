package com.lzy.okgo.exception;

import com.lzy.okgo.model.Response;
import com.lzy.okgo.p286f.HttpUtils;

/* loaded from: classes2.dex */
public class HttpException extends RuntimeException {
    private static final long serialVersionUID = 8773734741709178425L;

    /* renamed from: a */
    private transient Response<?> f28353a;
    private int code;
    private String message;

    public HttpException(String str) {
        super(str);
    }

    public HttpException(Response<?> bVar) {
        super(m12625a(bVar));
        this.code = bVar.m12525a();
        this.message = bVar.m12517b();
        this.f28353a = bVar;
    }

    /* renamed from: a */
    private static String m12625a(Response<?> bVar) {
        HttpUtils.m12621a(bVar, "response == null");
        return "HTTP " + bVar.m12525a() + " " + bVar.m12517b();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public Response<?> response() {
        return this.f28353a;
    }

    public static HttpException NET_ERROR() {
        return new HttpException("network error! http response code is 404 or 5xx!");
    }

    public static HttpException COMMON(String str) {
        return new HttpException(str);
    }
}
