package com.liulishuo.filedownloader.p268a;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.filedownloader.a.b */
/* loaded from: classes2.dex */
public interface FileDownloadConnection {

    /* renamed from: a */
    public static final int f27135a = 0;

    /* renamed from: b */
    public static final int f27136b = 1;

    /* renamed from: a */
    InputStream mo6423a() throws IOException;

    /* renamed from: a */
    String mo6422a(String str);

    /* renamed from: a */
    void mo6420a(String str, String str2);

    /* renamed from: a */
    boolean mo6421a(String str, long j);

    /* renamed from: b */
    Map<String, List<String>> mo6419b();

    /* renamed from: b */
    boolean mo6418b(String str) throws ProtocolException;

    /* renamed from: c */
    Map<String, List<String>> mo6417c();

    /* renamed from: d */
    void mo6416d() throws IOException;

    /* renamed from: e */
    int mo6415e() throws IOException;

    /* renamed from: f */
    void mo6414f();
}
