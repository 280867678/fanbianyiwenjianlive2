package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.ProtocolException;
import org.apache.http.entity.HttpEntityWrapper;

@Deprecated
/* loaded from: classes3.dex */
public class EntityEnclosingRequestWrapper extends RequestWrapper implements HttpEntityEnclosingRequest {

    /* renamed from: h */
    public HttpEntity f43283h;

    /* renamed from: i */
    public boolean f43284i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class EntityWrapper extends HttpEntityWrapper {
        public EntityWrapper(HttpEntity httpEntity) {
            super(httpEntity);
        }

        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        public InputStream getContent() throws IOException {
            EntityEnclosingRequestWrapper.this.f43284i = true;
            return super.getContent();
        }

        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        public void writeTo(OutputStream outputStream) throws IOException {
            EntityEnclosingRequestWrapper.this.f43284i = true;
            super.writeTo(outputStream);
        }
    }

    public EntityEnclosingRequestWrapper(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws ProtocolException {
        super(httpEntityEnclosingRequest);
        mo704a(httpEntityEnclosingRequest.mo705a());
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: i */
    public boolean mo703i() {
        Header e = mo727e("Expect");
        return e != null && "100-continue".equalsIgnoreCase(e.getValue());
    }

    @Override // org.apache.http.impl.client.RequestWrapper
    /* renamed from: n */
    public boolean mo1429n() {
        HttpEntity httpEntity = this.f43283h;
        return httpEntity == null || httpEntity.isRepeatable() || !this.f43284i;
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: a */
    public HttpEntity mo705a() {
        return this.f43283h;
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    /* renamed from: a */
    public void mo704a(HttpEntity httpEntity) {
        this.f43283h = httpEntity != null ? new EntityWrapper(httpEntity) : null;
        this.f43284i = false;
    }
}
