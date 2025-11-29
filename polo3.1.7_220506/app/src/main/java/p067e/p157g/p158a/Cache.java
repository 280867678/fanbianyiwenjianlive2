package p067e.p157g.p158a;

import com.danikula.videocache.ProxyCacheException;

/* renamed from: e.g.a.a */
/* loaded from: classes.dex */
public interface Cache {
    /* renamed from: a */
    int mo8871a(byte[] bArr, long j, int i) throws ProxyCacheException;

    /* renamed from: a */
    void mo8872a(byte[] bArr, int i) throws ProxyCacheException;

    /* renamed from: a */
    boolean mo8874a();

    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;
}
