package org.apache.http.message;

import java.util.Locale;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.ReasonPhraseCatalog;
import org.apache.http.StatusLine;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicHttpResponse extends AbstractHttpMessage implements HttpResponse {

    /* renamed from: c */
    public StatusLine f44089c;

    /* renamed from: d */
    public ProtocolVersion f44090d;

    /* renamed from: e */
    public int f44091e;

    /* renamed from: f */
    public String f44092f;

    /* renamed from: g */
    public HttpEntity f44093g;

    /* renamed from: h */
    public final ReasonPhraseCatalog f44094h;

    /* renamed from: i */
    public Locale f44095i;

    public BasicHttpResponse(StatusLine statusLine, ReasonPhraseCatalog reasonPhraseCatalog, Locale locale) {
        Args.m475a(statusLine, "Status line");
        this.f44089c = statusLine;
        this.f44090d = statusLine.mo680c();
        this.f44091e = statusLine.mo679d();
        this.f44092f = statusLine.mo678e();
        this.f44094h = reasonPhraseCatalog;
        this.f44095i = locale;
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public HttpEntity mo701a() {
        return this.f44093g;
    }

    /* renamed from: b */
    public String m698b(int i) {
        ReasonPhraseCatalog reasonPhraseCatalog = this.f44094h;
        if (reasonPhraseCatalog == null) {
            return null;
        }
        Locale locale = this.f44095i;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return reasonPhraseCatalog.mo1665a(i, locale);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        return this.f44090d;
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: f */
    public StatusLine mo696f() {
        if (this.f44089c == null) {
            ProtocolVersion protocolVersion = this.f44090d;
            if (protocolVersion == null) {
                protocolVersion = HttpVersion.f42566f;
            }
            int i = this.f44091e;
            String str = this.f44092f;
            if (str == null) {
                str = m698b(i);
            }
            this.f44089c = new BasicStatusLine(protocolVersion, i, str);
        }
        return this.f44089c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo696f());
        sb.append(' ');
        sb.append(this.f44062a);
        if (this.f44093g != null) {
            sb.append(' ');
            sb.append(this.f44093g);
        }
        return sb.toString();
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public void mo700a(int i) {
        Args.m478a(i, "Status code");
        this.f44089c = null;
        this.f44091e = i;
        this.f44092f = null;
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public void mo699a(HttpEntity httpEntity) {
        this.f44093g = httpEntity;
    }

    public BasicHttpResponse(StatusLine statusLine) {
        Args.m475a(statusLine, "Status line");
        this.f44089c = statusLine;
        this.f44090d = statusLine.mo680c();
        this.f44091e = statusLine.mo679d();
        this.f44092f = statusLine.mo678e();
        this.f44094h = null;
        this.f44095i = null;
    }

    public BasicHttpResponse(ProtocolVersion protocolVersion, int i, String str) {
        Args.m478a(i, "Status code");
        this.f44089c = null;
        this.f44090d = protocolVersion;
        this.f44091e = i;
        this.f44092f = str;
        this.f44094h = null;
        this.f44095i = null;
    }
}
