package com.lzy.okgo.exception;

import com.lzy.okgo.model.b;

/* loaded from: classes2.dex */
public class HttpException extends RuntimeException {
    private static final long serialVersionUID = 8773734741709178425L;
    private int code;
    private String message;
    private transient b<?> o0;

    public HttpException(String str) {
        super(str);
    }

    public static HttpException COMMON(String str) {
        return new HttpException(str);
    }

    public static HttpException NET_ERROR() {
        return new HttpException("network error! http response code is 404 or 5xx!");
    }

    private static String a(b<?> bVar) {
        c.f.a.i.b.a(bVar, "response == null");
        return "HTTP " + bVar.b() + " " + bVar.i();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public b<?> response() {
        return this.o0;
    }

    public HttpException(b<?> bVar) {
        super(a(bVar));
        this.code = bVar.b();
        this.message = bVar.i();
        this.o0 = bVar;
    }
}
