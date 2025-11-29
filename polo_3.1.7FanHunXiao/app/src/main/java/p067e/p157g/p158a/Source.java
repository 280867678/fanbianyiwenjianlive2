package p067e.p157g.p158a;

import com.danikula.videocache.ProxyCacheException;

/* renamed from: e.g.a.o */
/* loaded from: classes.dex */
public interface Source {
    /* renamed from: a */
    void mo8878a(long j) throws ProxyCacheException;

    void close() throws ProxyCacheException;

    long length() throws ProxyCacheException;

    int read(byte[] bArr) throws ProxyCacheException;
}
