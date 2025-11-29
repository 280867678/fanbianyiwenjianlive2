package com.liulishuo.okdownload.p380a.p383c;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.okdownload.a.c.a */
/* loaded from: classes.dex */
public interface DownloadConnection {

    /* compiled from: DownloadConnection.java */
    /* renamed from: com.liulishuo.okdownload.a.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3613a {
        /* renamed from: b */
        String mo7248b(String str);

        /* renamed from: d */
        int mo7245d() throws IOException;

        /* renamed from: e */
        InputStream mo7244e() throws IOException;

        /* renamed from: f */
        Map<String, List<String>> mo7243f();

        /* renamed from: g */
        String mo7242g();
    }

    /* compiled from: DownloadConnection.java */
    /* renamed from: com.liulishuo.okdownload.a.c.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3614b {
        /* renamed from: a */
        DownloadConnection mo7237a(String str) throws IOException;
    }

    /* renamed from: a */
    AbstractC3613a mo7253a() throws IOException;

    void a(String str, String str2);

    /* renamed from: a */
    boolean mo7251a(String str) throws ProtocolException;

    /* renamed from: b */
    void mo7249b();

    /* renamed from: c */
    Map<String, List<String>> mo7246c();
}
