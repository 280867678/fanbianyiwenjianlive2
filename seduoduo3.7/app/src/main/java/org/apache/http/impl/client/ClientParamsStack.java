package org.apache.http.impl.client;

import org.apache.http.params.AbstractHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class ClientParamsStack extends AbstractHttpParams {

    /* renamed from: a */
    public final HttpParams f43237a;

    /* renamed from: b */
    public final HttpParams f43238b;

    /* renamed from: c */
    public final HttpParams f43239c;

    /* renamed from: d */
    public final HttpParams f43240d;

    public ClientParamsStack(HttpParams httpParams, HttpParams httpParams2, HttpParams httpParams3, HttpParams httpParams4) {
        this.f43237a = httpParams;
        this.f43238b = httpParams2;
        this.f43239c = httpParams3;
        this.f43240d = httpParams4;
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: c */
    public HttpParams mo611c() {
        return this;
    }

    @Override // org.apache.http.params.HttpParams
    public Object getParameter(String str) {
        HttpParams httpParams;
        HttpParams httpParams2;
        HttpParams httpParams3;
        Args.m475a(str, "Parameter name");
        HttpParams httpParams4 = this.f43240d;
        Object parameter = httpParams4 != null ? httpParams4.getParameter(str) : null;
        if (parameter == null && (httpParams3 = this.f43239c) != null) {
            parameter = httpParams3.getParameter(str);
        }
        if (parameter == null && (httpParams2 = this.f43238b) != null) {
            parameter = httpParams2.getParameter(str);
        }
        return (parameter != null || (httpParams = this.f43237a) == null) ? parameter : httpParams.getParameter(str);
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setParameter(String str, Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Setting parameters in a stack is not supported.");
    }
}
