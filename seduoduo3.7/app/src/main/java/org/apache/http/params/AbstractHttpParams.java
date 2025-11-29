package org.apache.http.params;

import java.util.Set;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractHttpParams implements HttpParams, HttpParamsNames {
    @Override // org.apache.http.params.HttpParams
    /* renamed from: a */
    public long mo617a(String str, long j) {
        Object parameter = getParameter(str);
        return parameter == null ? j : ((Long) parameter).longValue();
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: b */
    public HttpParams mo613b(String str, long j) {
        setParameter(str, Long.valueOf(j));
        return this;
    }

    @Override // org.apache.http.params.HttpParamsNames
    public Set<String> getNames() {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: b */
    public int mo614b(String str, int i) {
        Object parameter = getParameter(str);
        return parameter == null ? i : ((Integer) parameter).intValue();
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: a */
    public HttpParams mo618a(String str, int i) {
        setParameter(str, Integer.valueOf(i));
        return this;
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: a */
    public HttpParams mo616a(String str, boolean z) {
        setParameter(str, z ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: b */
    public boolean mo612b(String str, boolean z) {
        Object parameter = getParameter(str);
        return parameter == null ? z : ((Boolean) parameter).booleanValue();
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: a */
    public boolean mo619a(String str) {
        return mo612b(str, false);
    }

    @Override // org.apache.http.params.HttpParams
    /* renamed from: b */
    public boolean mo615b(String str) {
        return !mo612b(str, false);
    }
}
