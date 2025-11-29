package com.liulishuo.filedownloader.h0;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* compiled from: FileDownloadConnection.java */
/* loaded from: classes2.dex */
public interface b {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7854a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f7855b = 1;

    InputStream a() throws IOException;

    String a(String str);

    void a(String str, String str2);

    boolean a(String str, long j);

    void b() throws IOException;

    boolean b(String str) throws ProtocolException;

    Map<String, List<String>> c();

    int d() throws IOException;

    void e();

    Map<String, List<String>> f();
}
