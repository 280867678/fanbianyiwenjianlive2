package org.nanohttpd.protocols.http;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.p591a.C21420c;
import org.nanohttpd.protocols.http.request.Method;

/* renamed from: org.nanohttpd.protocols.http.c */
/* loaded from: classes.dex */
public interface AbstractC21424c {
    /* renamed from: a */
    void mo1587a() throws IOException;

    /* renamed from: a */
    void mo1586a(Map<String, String> map) throws IOException, NanoHTTPD.ResponseException;

    /* renamed from: b */
    C21420c mo1585b();

    /* renamed from: c */
    Map<String, String> mo1584c();

    /* renamed from: d */
    InputStream mo1583d();

    /* renamed from: e */
    Method mo1582e();

    @Deprecated
    /* renamed from: f */
    Map<String, String> mo1581f();

    /* renamed from: g */
    Map<String, List<String>> mo1580g();

    /* renamed from: h */
    String mo1579h();

    /* renamed from: i */
    String mo1578i();

    /* renamed from: k */
    String mo1577k();

    /* renamed from: l */
    String mo1576l();
}
