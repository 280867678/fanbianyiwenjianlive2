package org.apache.http.params;

@Deprecated
/* loaded from: classes3.dex */
public interface HttpParams {
    /* renamed from: a */
    long mo617a(String str, long j);

    /* renamed from: a */
    HttpParams mo618a(String str, int i);

    /* renamed from: a */
    HttpParams mo616a(String str, boolean z);

    /* renamed from: a */
    boolean mo619a(String str);

    /* renamed from: b */
    int mo614b(String str, int i);

    /* renamed from: b */
    HttpParams mo613b(String str, long j);

    /* renamed from: b */
    boolean mo615b(String str);

    /* renamed from: b */
    boolean mo612b(String str, boolean z);

    /* renamed from: c */
    HttpParams mo611c();

    Object getParameter(String str);

    HttpParams setParameter(String str, Object obj);
}
