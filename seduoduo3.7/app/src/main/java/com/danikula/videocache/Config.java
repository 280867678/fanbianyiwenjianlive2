package com.danikula.videocache;

import com.danikula.videocache.file.DiskUsage;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;

/* loaded from: classes.dex */
public class Config {

    /* renamed from: a */
    public final File f12541a;

    /* renamed from: b */
    public final FileNameGenerator f12542b;

    /* renamed from: c */
    public final DiskUsage f12543c;

    /* renamed from: d */
    public final SourceInfoStorage f12544d;

    /* renamed from: e */
    public final HeaderInjector f12545e;

    /* renamed from: f */
    public final HostnameVerifier f12546f;

    /* renamed from: g */
    public final TrustManager[] f12547g;

    public Config(File file, FileNameGenerator fileNameGenerator, DiskUsage diskUsage, SourceInfoStorage sourceInfoStorage, HeaderInjector headerInjector, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f12541a = file;
        this.f12542b = fileNameGenerator;
        this.f12543c = diskUsage;
        this.f12544d = sourceInfoStorage;
        this.f12545e = headerInjector;
        this.f12546f = hostnameVerifier;
        this.f12547g = trustManagerArr;
    }

    /* renamed from: a */
    public File m31786a(String str) {
        return new File(this.f12541a, this.f12542b.mo31667a(str));
    }
}
