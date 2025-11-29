package org.apache.http.impl.client.cache;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.cache.Resource;

/* loaded from: classes3.dex */
public class FileResource implements Resource {

    /* renamed from: a */
    public final File f43559a;

    /* renamed from: b */
    public volatile boolean f43560b = false;

    public FileResource(File file) {
        this.f43559a = file;
    }

    @Override // org.apache.http.client.cache.Resource
    /* renamed from: a */
    public synchronized void mo1212a() {
        if (!this.f43560b) {
            this.f43560b = true;
            this.f43559a.delete();
        }
    }

    /* renamed from: b */
    public synchronized File m1214b() {
        return this.f43559a;
    }

    @Override // org.apache.http.client.cache.Resource
    /* renamed from: k */
    public synchronized InputStream mo1210k() throws IOException {
        return new FileInputStream(this.f43559a);
    }

    @Override // org.apache.http.client.cache.Resource
    public synchronized long length() {
        return this.f43559a.length();
    }
}
