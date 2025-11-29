package e.g.a;

import com.danikula.videocache.ProxyCacheException;

/* compiled from: Cache.java */
/* loaded from: classes.dex */
public interface a {
    int a(byte[] bArr, long j, int i2) throws ProxyCacheException;

    void a(byte[] bArr, int i2) throws ProxyCacheException;

    boolean a();

    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;
}
