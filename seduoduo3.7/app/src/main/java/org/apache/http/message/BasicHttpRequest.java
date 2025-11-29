package org.apache.http.message;

import org.apache.http.HttpRequest;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicHttpRequest extends AbstractHttpMessage implements HttpRequest {

    /* renamed from: c */
    public final String f44086c;

    /* renamed from: d */
    public final String f44087d;

    /* renamed from: e */
    public RequestLine f44088e;

    public BasicHttpRequest(String str, String str2, ProtocolVersion protocolVersion) {
        this(new BasicRequestLine(str, str2, protocolVersion));
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        return mo702h().mo681c();
    }

    @Override // org.apache.http.HttpRequest
    /* renamed from: h */
    public RequestLine mo702h() {
        if (this.f44088e == null) {
            this.f44088e = new BasicRequestLine(this.f44086c, this.f44087d, HttpVersion.f42566f);
        }
        return this.f44088e;
    }

    public String toString() {
        return this.f44086c + ' ' + this.f44087d + ' ' + this.f44062a;
    }

    public BasicHttpRequest(RequestLine requestLine) {
        Args.m475a(requestLine, "Request line");
        this.f44088e = requestLine;
        this.f44086c = requestLine.getMethod();
        this.f44087d = requestLine.getUri();
    }
}
