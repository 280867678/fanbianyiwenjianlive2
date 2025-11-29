package com.efs.sdk.net.a.a;

import java.io.InputStream;

/* loaded from: classes7.dex */
public interface f {

    /* loaded from: classes7.dex */
    public interface a extends b {
        String b();

        String c();

        byte[] d();
    }

    /* loaded from: classes7.dex */
    public interface b {
        String a();
    }

    /* loaded from: classes7.dex */
    public interface c extends d {
    }

    /* loaded from: classes7.dex */
    public interface d {
        String a();

        int b();
    }

    InputStream a(String str, String str2, String str3, InputStream inputStream);

    void a();

    void a(a aVar);

    void a(c cVar);

    String b();
}
