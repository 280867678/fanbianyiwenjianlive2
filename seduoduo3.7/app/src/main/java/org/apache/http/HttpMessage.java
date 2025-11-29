package org.apache.http;

import org.apache.http.params.HttpParams;

/* loaded from: classes3.dex */
public interface HttpMessage {
    /* renamed from: a */
    void mo739a(String str, String str2);

    /* renamed from: a */
    void mo738a(Header header);

    @Deprecated
    /* renamed from: a */
    void mo737a(HttpParams httpParams);

    /* renamed from: a */
    void mo736a(Header[] headerArr);

    /* renamed from: a */
    Header[] mo740a(String str);

    /* renamed from: b */
    HeaderIterator mo735b(String str);

    /* renamed from: b */
    void mo734b(String str, String str2);

    /* renamed from: b */
    void mo733b(Header header);

    /* renamed from: c */
    ProtocolVersion mo697c();

    /* renamed from: c */
    void mo732c(String str);

    /* renamed from: c */
    void mo731c(Header header);

    /* renamed from: d */
    HeaderIterator mo730d();

    /* renamed from: d */
    boolean mo729d(String str);

    /* renamed from: e */
    Header mo727e(String str);

    /* renamed from: e */
    Header[] mo728e();

    @Deprecated
    HttpParams getParams();
}
