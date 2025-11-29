package org.apache.http.entity;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* loaded from: classes3.dex */
public abstract class AbstractHttpEntity implements HttpEntity {

    /* renamed from: a */
    public Header f42931a;

    /* renamed from: b */
    public Header f42932b;

    /* renamed from: c */
    public boolean f42933c;

    /* renamed from: a */
    public void m1747a(Header header) {
        this.f42932b = header;
    }

    /* renamed from: b */
    public void m1744b(Header header) {
        this.f42931a = header;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: c */
    public Header mo815c() {
        return this.f42932b;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: d */
    public boolean mo814d() {
        return this.f42933c;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.f42931a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        if (this.f42931a != null) {
            sb.append("Content-Type: ");
            sb.append(this.f42931a.getValue());
            sb.append(',');
        }
        if (this.f42932b != null) {
            sb.append("Content-Encoding: ");
            sb.append(this.f42932b.getValue());
            sb.append(',');
        }
        long contentLength = getContentLength();
        if (contentLength >= 0) {
            sb.append("Content-Length: ");
            sb.append(contentLength);
            sb.append(',');
        }
        sb.append("Chunked: ");
        sb.append(this.f42933c);
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: a */
    public void m1748a(String str) {
        m1747a(str != null ? new BasicHeader("Content-Encoding", str) : null);
    }

    /* renamed from: b */
    public void m1745b(String str) {
        m1744b(str != null ? new BasicHeader("Content-Type", str) : null);
    }

    /* renamed from: a */
    public void m1746a(boolean z) {
        this.f42933c = z;
    }
}
