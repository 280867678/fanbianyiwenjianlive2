package com.liulishuo.filedownloader.p244a;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.filedownloader.a.b */
/* loaded from: classes2.dex */
public interface FileDownloadConnection {

    /* renamed from: a */
    public static final int f24951a = 0;

    /* renamed from: b */
    public static final int f24952b = 1;

    /* renamed from: a */
    InputStream mo6386a() throws IOException;

    /* renamed from: a */
    String mo6385a(String str);

    /* renamed from: a */
    void mo6383a(String str, String str2);

    /* renamed from: a */
    boolean mo6384a(String str, long j);

    /* renamed from: b */
    Map<String, List<String>> mo6382b();

    /* renamed from: b */
    boolean mo6381b(String str) throws ProtocolException;

    /* renamed from: c */
    Map<String, List<String>> mo6380c();

    /* renamed from: d */
    void mo6379d() throws IOException;

    /* renamed from: e */
    int mo6378e() throws IOException;

    /* renamed from: f */
    void mo6377f();
}
