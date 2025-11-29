package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.StatusLine;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.BasicStatusLine;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

/* loaded from: classes3.dex */
public final class OptionsHttp11Response extends AbstractHttpMessage implements HttpResponse {

    /* renamed from: c */
    public final StatusLine f43569c = new BasicStatusLine(HttpVersion.f42566f, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS, "");

    /* renamed from: d */
    public final ProtocolVersion f43570d = HttpVersion.f42566f;

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public HttpEntity mo701a() {
        return null;
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public void mo700a(int i) throws IllegalStateException {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo739a(String str, String str2) {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo738a(Header header) {
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public void mo699a(HttpEntity httpEntity) {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo737a(HttpParams httpParams) {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo736a(Header[] headerArr) {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: a */
    public Header[] mo740a(String str) {
        return this.f44062a.m659c(str);
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: b */
    public HeaderIterator mo735b(String str) {
        return this.f44062a.m656d(str);
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: b */
    public void mo734b(String str, String str2) {
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        return this.f43570d;
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: c */
    public void mo732c(String str) {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: c */
    public void mo731c(Header header) {
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: d */
    public boolean mo729d(String str) {
        return this.f44062a.m665a(str);
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: e */
    public Header mo727e(String str) {
        return this.f44062a.m662b(str);
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: f */
    public StatusLine mo696f() {
        return this.f43569c;
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    public HttpParams getParams() {
        if (this.f44063b == null) {
            this.f44063b = new BasicHttpParams();
        }
        return this.f44063b;
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: d */
    public HeaderIterator mo730d() {
        return this.f44062a.m655e();
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    /* renamed from: e */
    public Header[] mo728e() {
        return this.f44062a.m657d();
    }
}
