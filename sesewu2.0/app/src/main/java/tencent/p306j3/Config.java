package tencent.p306j3;

import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import tencent.p337k3.DiskUsage;
import tencent.p337k3.FileNameGenerator;
import tencent.p368l3.HeaderInjector;
import tencent.p399m3.SourceInfoStorage;

/* renamed from: tencent.j3.c */
/* loaded from: classes.dex */
public class Config {

    /* renamed from: a */
    public final File f11363a;

    /* renamed from: b */
    public final FileNameGenerator f11364b;

    /* renamed from: c */
    public final DiskUsage f11365c;

    /* renamed from: d */
    public final SourceInfoStorage f11366d;

    /* renamed from: e */
    public final HeaderInjector f11367e;

    /* renamed from: f */
    public final HostnameVerifier f11368f;

    /* renamed from: g */
    public final TrustManager[] f11369g;

    public Config(File file, FileNameGenerator cVar, DiskUsage aVar, SourceInfoStorage cVar2, HeaderInjector bVar, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f11363a = file;
        this.f11364b = cVar;
        this.f11365c = aVar;
        this.f11366d = cVar2;
        this.f11367e = bVar;
        this.f11368f = hostnameVerifier;
        this.f11369g = trustManagerArr;
    }
}
