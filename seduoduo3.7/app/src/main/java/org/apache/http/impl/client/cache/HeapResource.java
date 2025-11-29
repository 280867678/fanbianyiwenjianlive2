package org.apache.http.impl.client.cache;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.apache.http.client.cache.Resource;

/* loaded from: classes3.dex */
public class HeapResource implements Resource {

    /* renamed from: a */
    public final byte[] f43563a;

    public HeapResource(byte[] bArr) {
        this.f43563a = bArr;
    }

    @Override // org.apache.http.client.cache.Resource
    /* renamed from: a */
    public void mo1212a() {
    }

    /* renamed from: b */
    public byte[] m1211b() {
        return this.f43563a;
    }

    @Override // org.apache.http.client.cache.Resource
    /* renamed from: k */
    public InputStream mo1210k() {
        return new ByteArrayInputStream(this.f43563a);
    }

    @Override // org.apache.http.client.cache.Resource
    public long length() {
        return this.f43563a.length;
    }
}
