package org.apache.http.params;

import java.util.HashSet;
import java.util.Set;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class DefaultedHttpParams extends AbstractHttpParams {

    /* renamed from: a */
    public final HttpParams f44127a;

    /* renamed from: b */
    public final HttpParams f44128b;

    public DefaultedHttpParams(HttpParams httpParams, HttpParams httpParams2) {
        Args.m475a(httpParams, "Local HTTP parameters");
        this.f44127a = httpParams;
        this.f44128b = httpParams2;
    }

    /* renamed from: a */
    public final Set<String> m632a(HttpParams httpParams) {
        if (httpParams instanceof HttpParamsNames) {
            return ((HttpParamsNames) httpParams).getNames();
        }
        throw new UnsupportedOperationException("HttpParams instance does not implement HttpParamsNames");
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: c */
    public HttpParams mo611c() {
        return new DefaultedHttpParams(this.f44127a.mo611c(), this.f44128b);
    }

    @Override // org.apache.http.params.AbstractHttpParams, org.apache.http.params.HttpParamsNames
    public Set<String> getNames() {
        HashSet hashSet = new HashSet(m632a(this.f44128b));
        hashSet.addAll(m632a(this.f44127a));
        return hashSet;
    }

    @Override // org.apache.http.params.HttpParams
    public Object getParameter(String str) {
        HttpParams httpParams;
        Object parameter = this.f44127a.getParameter(str);
        return (parameter != null || (httpParams = this.f44128b) == null) ? parameter : httpParams.getParameter(str);
    }

    @Override // org.apache.http.params.HttpParams
    public HttpParams setParameter(String str, Object obj) {
        return this.f44127a.setParameter(str, obj);
    }
}
