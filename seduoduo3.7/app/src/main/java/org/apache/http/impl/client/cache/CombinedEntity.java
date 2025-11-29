package org.apache.http.impl.client.cache;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import org.apache.http.client.cache.Resource;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class CombinedEntity extends AbstractHttpEntity {

    /* renamed from: d */
    public final Resource f43543d;

    /* renamed from: e */
    public final InputStream f43544e;

    /* loaded from: classes3.dex */
    class ResourceStream extends FilterInputStream {
        public ResourceStream(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                super.close();
            } finally {
                CombinedEntity.this.m1232a();
            }
        }
    }

    public CombinedEntity(Resource resource, InputStream inputStream) throws IOException {
        this.f43543d = resource;
        this.f43544e = new SequenceInputStream(new ResourceStream(resource.mo1210k()), inputStream);
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException, IllegalStateException {
        return this.f43544e;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return -1L;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        Args.m475a(outputStream, "Output stream");
        InputStream content = getContent();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = content.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    return;
                }
            }
        } finally {
            content.close();
        }
    }

    /* renamed from: a */
    public final void m1232a() {
        this.f43543d.mo1212a();
    }
}
