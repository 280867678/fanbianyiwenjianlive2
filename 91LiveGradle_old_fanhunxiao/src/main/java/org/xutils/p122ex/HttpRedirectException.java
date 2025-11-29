package org.xutils.p122ex;

/* renamed from: org.xutils.ex.HttpRedirectException */
public class HttpRedirectException extends HttpException {
    private static final long serialVersionUID = 1;

    public HttpRedirectException(int i, String str, String str2) {
        super(i, str);
        setResult(str2);
    }
}
