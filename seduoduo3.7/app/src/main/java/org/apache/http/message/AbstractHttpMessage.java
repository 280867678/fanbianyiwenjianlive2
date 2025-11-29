package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpMessage;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public abstract class AbstractHttpMessage implements HttpMessage {

    /* renamed from: a */
    public HeaderGroup f44062a;
    @Deprecated

    /* renamed from: b */
    public HttpParams f44063b;

    @Deprecated
    public AbstractHttpMessage(HttpParams httpParams) {
        this.f44062a = new HeaderGroup();
        this.f44063b = httpParams;
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public Header[] mo740a(String str) {
        return this.f44062a.m659c(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: b */
    public void mo734b(String str, String str2) {
        Args.m475a(str, "Header name");
        this.f44062a.m658c(new BasicHeader(str, str2));
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public void mo731c(Header header) {
        this.f44062a.m658c(header);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: d */
    public boolean mo729d(String str) {
        return this.f44062a.m665a(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: e */
    public Header mo727e(String str) {
        return this.f44062a.m662b(str);
    }

    @Override // org.apache.http.HttpMessage
    @Deprecated
    public HttpParams getParams() {
        if (this.f44063b == null) {
            this.f44063b = new BasicHttpParams();
        }
        return this.f44063b;
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo738a(Header header) {
        this.f44062a.m664a(header);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public void mo732c(String str) {
        if (str != null) {
            HeaderIterator e = this.f44062a.m655e();
            while (e.hasNext()) {
                if (str.equalsIgnoreCase(e.mo682e().getName())) {
                    e.remove();
                }
            }
        }
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: d */
    public HeaderIterator mo730d() {
        return this.f44062a.m655e();
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: e */
    public Header[] mo728e() {
        return this.f44062a.m657d();
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo739a(String str, String str2) {
        Args.m475a(str, "Header name");
        this.f44062a.m664a(new BasicHeader(str, str2));
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: b */
    public void mo733b(Header header) {
        this.f44062a.m661b(header);
    }

    public AbstractHttpMessage() {
        this(null);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: b */
    public HeaderIterator mo735b(String str) {
        return this.f44062a.m656d(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo736a(Header[] headerArr) {
        this.f44062a.m663a(headerArr);
    }

    @Override // org.apache.http.HttpMessage
    @Deprecated
    /* renamed from: a */
    public void mo737a(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        this.f44063b = httpParams;
    }
}
